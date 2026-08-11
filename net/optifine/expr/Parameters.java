package net.optifine.expr;

public class Parameters implements IParameters {
    private ExpressionType[] parameterTypes;

    public Parameters(ExpressionType[] par0) {
        this.parameterTypes = par0;
    }

    @Override
    public ExpressionType[] getParameterTypes(IExpression[] par0) {
        return this.parameterTypes;
    }
}
