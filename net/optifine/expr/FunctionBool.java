package net.optifine.expr;

public class FunctionBool implements IExpressionBool {
    private FunctionType type;
    private IExpression[] arguments;

    public FunctionBool(FunctionType par0, IExpression[] par1) {
        this.type = par0;
        this.arguments = par1;
    }

    @Override
    public boolean eval() {
        return this.type.evalBool(this.arguments);
    }

    @Override
    public ExpressionType getExpressionType() {
        return ExpressionType.BOOL;
    }

    @Override
    public String toString() {
        return "" + this.type + "()";
    }
}
