package net.optifine.entity.model.anim;

import net.minecraft.client.model.ModelRenderer;
import net.optifine.expr.ExpressionType;
import net.optifine.expr.IExpressionFloat;

public class ModelVariableFloat implements IExpressionFloat {
    private String name;
    private ModelRenderer modelRenderer;
    private ModelVariableType enumModelVariable;

    public ModelVariableFloat(String par0, ModelRenderer par1, ModelVariableType par2) {
        this.name = par0;
        this.modelRenderer = par1;
        this.enumModelVariable = par2;
    }

    @Override
    public ExpressionType getExpressionType() {
        return ExpressionType.FLOAT;
    }

    @Override
    public float eval() {
        return this.getValue();
    }

    public float getValue() {
        return this.enumModelVariable.getFloat(this.modelRenderer);
    }

    public void setValue(float par0) {
        this.enumModelVariable.setFloat(this.modelRenderer, par0);
    }

    @Override
    public String toString() {
        return this.name;
    }
}
