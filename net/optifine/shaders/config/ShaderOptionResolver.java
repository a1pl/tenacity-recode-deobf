package net.optifine.shaders.config;

import java.util.HashMap;
import java.util.Map;
import net.optifine.expr.IExpression;
import net.optifine.expr.IExpressionResolver;

public class ShaderOptionResolver implements IExpressionResolver {
    private Map<String, ExpressionShaderOptionSwitch> mapOptions = new HashMap<>();

    public ShaderOptionResolver(ShaderOption[] par0) {
        for (int var2 = 0; var2 < par0.length; var2++) {
            ShaderOption var3 = par0[var2];
            if (var3 instanceof ShaderOptionSwitch) {
                ShaderOptionSwitch var4 = (ShaderOptionSwitch)var3;
                ExpressionShaderOptionSwitch var5 = new ExpressionShaderOptionSwitch(var4);
                this.mapOptions.put(var3.getName(), var5);
            }
        }
    }

    @Override
    public IExpression getExpression(String par0) {
        return this.mapOptions.get(par0);
    }
}
