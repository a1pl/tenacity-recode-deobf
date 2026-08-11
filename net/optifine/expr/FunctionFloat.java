package net.optifine.expr;

import net.optifine.shaders.uniform.Smoother;

public class FunctionFloat implements IExpressionFloat {
    private FunctionType type;
    private IExpression[] arguments;
    private int smoothId = -1;

    public FunctionFloat(FunctionType par0, IExpression[] par1) {
        this.type = par0;
        this.arguments = par1;
    }

    @Override
    public float eval() {
        IExpression[] var1 = this.arguments;
        switch (this.type) {
            case SMOOTH:
                IExpression var2 = var1[0];
                if (!(var2 instanceof ConstantFloat)) {
                    float var3 = evalFloat(var1, 0);
                    float var4 = var1.length > 1 ? evalFloat(var1, 1) : 1.0F;
                    float var5 = var1.length > 2 ? evalFloat(var1, 2) : var4;
                    if (this.smoothId < 0) {
                        this.smoothId = Smoother.getNextId();
                    }

                    return Smoother.getSmoothValue(this.smoothId, var3, var4, var5);
                }
            default:
                return this.type.evalFloat(this.arguments);
        }
    }

    private static float evalFloat(IExpression[] par0, int par1) {
        IExpressionFloat var2 = (IExpressionFloat)par0[par1];
        return var2.eval();
    }

    @Override
    public ExpressionType getExpressionType() {
        return ExpressionType.FLOAT;
    }

    @Override
    public String toString() {
        return "" + this.type + "()";
    }
}
