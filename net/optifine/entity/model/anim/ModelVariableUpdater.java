package net.optifine.entity.model.anim;

import net.minecraft.src.Config;
import net.optifine.expr.ExpressionParser;
import net.optifine.expr.IExpressionFloat;
import net.optifine.expr.ParseException;

public class ModelVariableUpdater {
    private String modelVariableName;
    private String expressionText;
    private ModelVariableFloat modelVariable;
    private IExpressionFloat expression;

    public boolean initialize(IModelResolver par0) {
        this.modelVariable = par0.getModelVariable(this.modelVariableName);
        if (this.modelVariable == null) {
            Config.warn("Model variable not found: " + this.modelVariableName);
            return false;
        }

        try {
            ExpressionParser var2 = new ExpressionParser(par0);
            this.expression = var2.parseFloat(this.expressionText);
            return true;
        } catch (ParseException var3) {
            Config.warn("Error parsing expression: " + this.expressionText);
            Config.warn(var3.getClass().getName() + ": " + var3.getMessage());
            return false;
        }
    }

    public ModelVariableUpdater(String par0, String par1) {
        this.modelVariableName = par0;
        this.expressionText = par1;
    }

    public void update() {
        float var1 = this.expression.eval();
        this.modelVariable.setValue(var1);
    }
}
