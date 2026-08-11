package net.optifine.shaders.config;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.StringTokenizer;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.minecraft.src.Config;
import net.optifine.expr.ExpressionParser;
import net.optifine.expr.ExpressionType;
import net.optifine.expr.IExpression;
import net.optifine.expr.IExpressionBool;
import net.optifine.expr.IExpressionFloat;
import net.optifine.expr.ParseException;

public class MacroState {
    private boolean active = true;
    private Deque<Boolean> dequeState = new ArrayDeque<>();
    private Deque<Boolean> dequeResolved = new ArrayDeque<>();
    private Map<String, String> mapMacroValues = new HashMap<>();
    private static final Pattern PATTERN_DIRECTIVE = Pattern.compile("\\s*#\\s*(\\w+)\\s*(.*)");
    private static final Pattern PATTERN_DEFINED = Pattern.compile("defined\\s+(\\w+)");
    private static final Pattern PATTERN_DEFINED_FUNC = Pattern.compile("defined\\s*\\(\\s*(\\w+)\\s*\\)");
    private static final Pattern PATTERN_MACRO = Pattern.compile("(\\w+)");
    private static final String DEFINE = "define";
    private static final String UNDEF = "undef";
    private static final String IFDEF = "ifdef";
    private static final String IFNDEF = "ifndef";
    private static final String IF = "if";
    private static final String ELSE = "else";
    private static final String ELIF = "elif";
    private static final String ENDIF = "endif";
    private static final List<String> MACRO_NAMES = Arrays.asList(
        "define", "undef", "ifdef", "ifndef", "if", "else", "elif", "endif"
    );

    public boolean processLine(String par0) {
        Matcher var2 = PATTERN_DIRECTIVE.matcher(par0);
        if (!var2.matches()) {
            return this.active;
        }

        String var3 = var2.group(1);
        String var4 = var2.group(2);
        int var5 = var4.indexOf("//");
        if (var5 >= 0) {
            var4 = var4.substring(0, var5);
        }

        boolean var6 = this.active;
        this.processMacro(var3, var4);
        this.active = !this.dequeState.contains(Boolean.FALSE);
        return this.active || var6;
    }

    public static boolean isMacroLine(String par0) {
        Matcher var1 = PATTERN_DIRECTIVE.matcher(par0);
        if (!var1.matches()) {
            return false;
        }

        String var2 = var1.group(1);
        return MACRO_NAMES.contains(var2);
    }

    private void processMacro(String par0, String par1) {
        StringTokenizer var3 = new StringTokenizer(par1, " \t");
        String var4 = var3.hasMoreTokens() ? var3.nextToken() : "";
        String var5 = var3.hasMoreTokens() ? var3.nextToken("").trim() : "";
        if (par0.equals("define")) {
            this.mapMacroValues.put(var4, var5);
        } else if (par0.equals("undef")) {
            this.mapMacroValues.remove(var4);
        } else if (par0.equals("ifdef")) {
            boolean var6 = this.mapMacroValues.containsKey(var4);
            this.dequeState.add(var6);
            this.dequeResolved.add(var6);
        } else if (par0.equals("ifndef")) {
            boolean var9 = !this.mapMacroValues.containsKey(var4);
            this.dequeState.add(var9);
            this.dequeResolved.add(var9);
        } else if (par0.equals("if")) {
            boolean var10 = this.eval(par1);
            this.dequeState.add(var10);
            this.dequeResolved.add(var10);
        } else if (!this.dequeState.isEmpty()) {
            if (par0.equals("elif")) {
                boolean var11 = this.dequeState.removeLast();
                boolean var7 = this.dequeResolved.removeLast();
                if (var7) {
                    this.dequeState.add(false);
                    this.dequeResolved.add(var7);
                } else {
                    boolean var8 = this.eval(par1);
                    this.dequeState.add(var8);
                    this.dequeResolved.add(var8);
                }
            } else if (par0.equals("else")) {
                boolean var12 = this.dequeState.removeLast();
                boolean var13 = this.dequeResolved.removeLast();
                boolean var14 = !var13;
                this.dequeState.add(var14);
                this.dequeResolved.add(true);
            } else if (par0.equals("endif")) {
                this.dequeState.removeLast();
                this.dequeResolved.removeLast();
            }
        }
    }

    private boolean eval(String par0) {
        Matcher var2 = PATTERN_DEFINED.matcher(par0);
        par0 = var2.replaceAll("defined_$1");
        Matcher var3 = PATTERN_DEFINED_FUNC.matcher(par0);
        par0 = var3.replaceAll("defined_$1");
        boolean var4 = false;
        int var5 = 0;

        do {
            var4 = false;
            Matcher var6 = PATTERN_MACRO.matcher(par0);

            while (var6.find()) {
                String var7 = var6.group();
                if (var7.length() > 0) {
                    char var8 = var7.charAt(0);
                    if ((Character.isLetter(var8) || var8 == '_') && this.mapMacroValues.containsKey(var7)) {
                        String var9 = this.mapMacroValues.get(var7);
                        if (var9 == null) {
                            var9 = "1";
                        }

                        int var10 = var6.start();
                        int var11 = var6.end();
                        par0 = par0.substring(0, var10) + " " + var9 + " " + par0.substring(var11);
                        var4 = true;
                        var5++;
                        break;
                    }
                }
            }
        } while (var4 && var5 < 100);

        if (var5 >= 100) {
            Config.warn("Too many iterations: " + var5 + ", when resolving: " + par0);
            return true;
        }

        try {
            MacroExpressionResolver var16 = new MacroExpressionResolver(this.mapMacroValues);
            ExpressionParser var17 = new ExpressionParser(var16);
            IExpression var18 = var17.parse(par0);
            if (var18.getExpressionType() == ExpressionType.BOOL) {
                IExpressionBool var20 = (IExpressionBool)var18;
                return var20.eval();
            } else if (var18.getExpressionType() == ExpressionType.FLOAT) {
                IExpressionFloat var19 = (IExpressionFloat)var18;
                float var21 = var19.eval();
                return var21 != 0.0F;
            } else {
                throw new ParseException("Not a boolean or float expression: " + var18.getExpressionType());
            }
        } catch (ParseException var12) {
            Config.warn("Invalid macro expression: " + par0);
            Config.warn("Error: " + var12.getMessage());
            return false;
        }
    }
}
