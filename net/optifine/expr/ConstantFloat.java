package net.optifine.expr;

public class ConstantFloat implements IExpressionFloat {
    private float value;

    public ConstantFloat(float par0) {
        this.value = par0;
    }

    @Override
    public float eval() {
        return this.value;
    }

    @Override
    public ExpressionType getExpressionType() {
        return ExpressionType.FLOAT;
    }

    @Override
    public String toString() {
        return "" + this.value;
    }
}
