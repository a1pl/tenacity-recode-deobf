package net.optifine.expr;

public class FunctionFloatArray implements IExpressionFloatArray {
    private FunctionType type;
    private IExpression[] arguments;

    public FunctionFloatArray(FunctionType par0, IExpression[] par1) {
        this.type = par0;
        this.arguments = par1;
    }

    @Override
    public float[] eval() {
        return this.type.evalFloatArray(this.arguments);
    }

    @Override
    public ExpressionType getExpressionType() {
        return ExpressionType.FLOAT_ARRAY;
    }

    @Override
    public String toString() {
        return "" + this.type + "()";
    }
}
