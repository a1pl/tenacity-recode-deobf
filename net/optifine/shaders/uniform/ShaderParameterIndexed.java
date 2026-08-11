package net.optifine.shaders.uniform;

import net.optifine.expr.ExpressionType;
import net.optifine.expr.IExpressionFloat;

public class ShaderParameterIndexed implements IExpressionFloat {
    private ShaderParameterFloat type;
    private int index1;
    private int index2;

    public ShaderParameterIndexed(ShaderParameterFloat par0) {
        this(par0, 0, 0);
    }

    public ShaderParameterIndexed(ShaderParameterFloat par0, int par1) {
        this(par0, par1, 0);
    }

    public ShaderParameterIndexed(ShaderParameterFloat par0, int par1, int par2) {
        this.type = par0;
        this.index1 = par1;
        this.index2 = par2;
    }

    @Override
    public float eval() {
        return this.type.eval(this.index1, this.index2);
    }

    @Override
    public ExpressionType getExpressionType() {
        return ExpressionType.FLOAT;
    }

    @Override
    public String toString() {
        return this.type.getIndexNames1() == null
            ? "" + this.type
            : (
                this.type.getIndexNames2() == null
                    ? "" + this.type + "." + this.type.getIndexNames1()[this.index1]
                    : ""
                        + this.type
                        + "."
                        + this.type.getIndexNames1()[this.index1]
                        + "."
                        + this.type.getIndexNames2()[this.index2]
            );
    }
}
