package net.optifine.expr;

import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Deque;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import net.minecraft.src.Config;

public class ExpressionParser {
    private IExpressionResolver expressionResolver;

    public ExpressionParser(IExpressionResolver par0) {
        this.expressionResolver = par0;
    }

    public IExpressionFloat parseFloat(String par0) throws ParseException {
        IExpression var2 = this.parse(par0);
        if (!(var2 instanceof IExpressionFloat)) {
            throw new ParseException("Not a float expression: " + var2.getExpressionType());
        } else {
            return (IExpressionFloat)var2;
        }
    }

    public IExpressionBool parseBool(String par0) throws ParseException {
        IExpression var2 = this.parse(par0);
        if (!(var2 instanceof IExpressionBool)) {
            throw new ParseException("Not a boolean expression: " + var2.getExpressionType());
        } else {
            return (IExpressionBool)var2;
        }
    }

    public IExpression parse(String par0) throws ParseException {
        try {
            Token[] var2 = TokenParser.parse(par0);
            if (var2 == null) {
                return null;
            }

            ArrayDeque var3 = new ArrayDeque<>(Arrays.asList(var2));
            return this.parseInfix(var3);
        } catch (IOException var4) {
            throw new ParseException(var4.getMessage(), var4);
        }
    }

    private IExpression parseInfix(Deque<Token> par0) throws ParseException {
        if (par0.isEmpty()) {
            return null;
        }

        LinkedList var2 = new LinkedList();
        LinkedList var3 = new LinkedList();
        IExpression var4 = this.parseExpression(par0);
        checkNull(var4, "Missing expression");
        var2.add(var4);

        while (true) {
            Token var5 = (Token)par0.poll();
            if (var5 == null) {
                return this.makeInfix(var2, var3);
            }

            if (var5.getType() != TokenType.OPERATOR) {
                throw new ParseException("Invalid operator: " + var5);
            }

            IExpression var6 = this.parseExpression(par0);
            checkNull(var6, "Missing expression");
            var3.add(var5);
            var2.add(var6);
        }
    }

    private IExpression makeInfix(List<IExpression> par0, List<Token> par1) throws ParseException {
        LinkedList var3 = new LinkedList();

        for (Token var5 : par1) {
            FunctionType var6 = FunctionType.parse(var5.getText());
            checkNull(var6, "Invalid operator: " + var5);
            var3.add(var6);
        }

        return this.makeInfixFunc(par0, var3);
    }

    private IExpression makeInfixFunc(List<IExpression> par0, List<FunctionType> par1) throws ParseException {
        if (par0.size() != par1.size() + 1) {
            throw new ParseException(
                "Invalid infix expression, expressions: " + par0.size() + ", operators: " + par1.size()
            );
        }

        if (par0.size() == 1) {
            return (IExpression)par0.get(0);
        }

        int var3 = Integer.MAX_VALUE;
        int var4 = Integer.MIN_VALUE;

        for (FunctionType var6 : par1) {
            var3 = Math.min(var6.getPrecedence(), var3);
            var4 = Math.max(var6.getPrecedence(), var4);
        }

        if (var4 >= var3 && var4 - var3 <= 10) {
            for (int var7 = var4; var7 >= var3; var7--) {
                this.mergeOperators(par0, par1, var7);
            }

            if (par0.size() == 1 && par1.size() == 0) {
                return (IExpression)par0.get(0);
            } else {
                throw new ParseException(
                    "Error merging operators, expressions: " + par0.size() + ", operators: " + par1.size()
                );
            }
        } else {
            throw new ParseException("Invalid infix precedence, min: " + var3 + ", max: " + var4);
        }
    }

    private void mergeOperators(List<IExpression> par0, List<FunctionType> par1, int par2) throws ParseException {
        for (int var4 = 0; var4 < par1.size(); var4++) {
            FunctionType var5 = (FunctionType)par1.get(var4);
            if (var5.getPrecedence() == par2) {
                par1.remove(var4);
                IExpression var6 = (IExpression)par0.remove(var4);
                IExpression var7 = (IExpression)par0.remove(var4);
                IExpression var8 = makeFunction(var5, new IExpression[]{var6, var7});
                par0.add(var4, var8);
                var4--;
            }
        }
    }

    private IExpression parseExpression(Deque<Token> par0) throws ParseException {
        Token var2 = (Token)par0.poll();
        checkNull(var2, "Missing expression");
        switch (var2.getType()) {
            case NUMBER:
                return makeConstantFloat(var2);
            case IDENTIFIER:
                FunctionType var3 = this.getFunctionType(var2, par0);
                if (var3 != null) {
                    return this.makeFunction(var3, par0);
                }

                return this.makeVariable(var2);
            case BRACKET_OPEN:
                return this.makeBracketed(var2, par0);
            case OPERATOR:
                FunctionType var4 = FunctionType.parse(var2.getText());
                checkNull(var4, "Invalid operator: " + var2);
                if (var4 == FunctionType.PLUS) {
                    return this.parseExpression(par0);
                } else if (var4 == FunctionType.MINUS) {
                    IExpression var6 = this.parseExpression(par0);
                    return makeFunction(FunctionType.NEG, new IExpression[]{var6});
                } else if (var4 == FunctionType.NOT) {
                    IExpression var5 = this.parseExpression(par0);
                    return makeFunction(FunctionType.NOT, new IExpression[]{var5});
                }
            default:
                throw new ParseException("Invalid expression: " + var2);
        }
    }

    private static IExpression makeConstantFloat(Token par0) throws ParseException {
        float var1 = Config.parseFloat(par0.getText(), Float.NaN);
        if (var1 == Float.NaN) {
            throw new ParseException("Invalid float value: " + par0);
        } else {
            return new ConstantFloat(var1);
        }
    }

    private FunctionType getFunctionType(Token par0, Deque<Token> par1) throws ParseException {
        Token var3 = (Token)par1.peek();
        if (var3 != null && var3.getType() == TokenType.BRACKET_OPEN) {
            FunctionType var5 = FunctionType.parse(par0.getText());
            checkNull(var5, "Unknown function: " + par0);
            return var5;
        } else {
            FunctionType var4 = FunctionType.parse(par0.getText());
            if (var4 == null) {
                return null;
            } else if (var4.getParameterCount(new IExpression[0]) > 0) {
                throw new ParseException("Missing arguments: " + var4);
            } else {
                return var4;
            }
        }
    }

    private IExpression makeFunction(FunctionType par0, Deque<Token> par1) throws ParseException {
        if (par0.getParameterCount(new IExpression[0]) == 0) {
            Token var3 = (Token)par1.peek();
            if (var3 == null || var3.getType() != TokenType.BRACKET_OPEN) {
                return makeFunction(par0, new IExpression[0]);
            }
        }

        Token var6 = (Token)par1.poll();
        Deque var4 = getGroup(par1, TokenType.BRACKET_CLOSE, true);
        IExpression[] var5 = this.parseExpressions(var4);
        return makeFunction(par0, var5);
    }

    private IExpression[] parseExpressions(Deque<Token> par0) throws ParseException {
        ArrayList var2 = new ArrayList();

        while (true) {
            Deque var3 = getGroup(par0, TokenType.COMMA, false);
            IExpression var4 = this.parseInfix(var3);
            if (var4 == null) {
                return var2.toArray(new IExpression[var2.size()]);
            }

            var2.add(var4);
        }
    }

    private static IExpression makeFunction(FunctionType par0, IExpression[] par1) throws ParseException {
        ExpressionType[] var2 = par0.getParameterTypes(par1);
        if (par1.length != var2.length) {
            throw new ParseException(
                "Invalid number of arguments, function: \""
                    + par0.getName()
                    + "\", count arguments: "
                    + par1.length
                    + ", should be: "
                    + var2.length
            );
        }

        for (int var3 = 0; var3 < par1.length; var3++) {
            IExpression var4 = par1[var3];
            ExpressionType var5 = var4.getExpressionType();
            ExpressionType var6 = var2[var3];
            if (var5 != var6) {
                throw new ParseException(
                    "Invalid argument type, function: \""
                        + par0.getName()
                        + "\", index: "
                        + var3
                        + ", type: "
                        + var5
                        + ", should be: "
                        + var6
                );
            }
        }

        if (par0.getExpressionType() == ExpressionType.FLOAT) {
            return new FunctionFloat(par0, par1);
        } else if (par0.getExpressionType() == ExpressionType.BOOL) {
            return new FunctionBool(par0, par1);
        } else if (par0.getExpressionType() == ExpressionType.FLOAT_ARRAY) {
            return new FunctionFloatArray(par0, par1);
        } else {
            throw new ParseException(
                "Unknown function type: " + par0.getExpressionType() + ", function: " + par0.getName()
            );
        }
    }

    private IExpression makeVariable(Token par0) throws ParseException {
        if (this.expressionResolver == null) {
            throw new ParseException("Model variable not found: " + par0);
        } else {
            IExpression var2 = this.expressionResolver.getExpression(par0.getText());
            if (var2 == null) {
                throw new ParseException("Model variable not found: " + par0);
            } else {
                return var2;
            }
        }
    }

    private IExpression makeBracketed(Token par0, Deque<Token> par1) throws ParseException {
        Deque var3 = getGroup(par1, TokenType.BRACKET_CLOSE, true);
        return this.parseInfix(var3);
    }

    private static Deque<Token> getGroup(Deque<Token> par0, TokenType par1, boolean par2) throws ParseException {
        ArrayDeque var3 = new ArrayDeque();
        int var4 = 0;
        Iterator var5 = par0.iterator();

        while (var5.hasNext()) {
            Token var6 = (Token)var5.next();
            var5.remove();
            if (var4 == 0 && var6.getType() == par1) {
                return var3;
            }

            var3.add(var6);
            if (var6.getType() == TokenType.BRACKET_OPEN) {
                var4++;
            }

            if (var6.getType() == TokenType.BRACKET_CLOSE) {
                var4--;
            }
        }

        if (par2) {
            throw new ParseException("Missing end token: " + par1);
        } else {
            return var3;
        }
    }

    private static void checkNull(Object par0, String par1) throws ParseException {
        if (par0 == null) {
            throw new ParseException(par1);
        }
    }
}
