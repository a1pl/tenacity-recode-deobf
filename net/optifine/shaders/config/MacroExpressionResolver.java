package net.optifine.shaders.config;

import java.util.Map;
import net.minecraft.src.Config;
import net.optifine.expr.ConstantFloat;
import net.optifine.expr.FunctionBool;
import net.optifine.expr.FunctionType;
import net.optifine.expr.IExpression;
import net.optifine.expr.IExpressionResolver;

public class MacroExpressionResolver implements IExpressionResolver {
    private Map<String, String> mapMacroValues = null;

    public MacroExpressionResolver(Map<String, String> par0) {
        this.mapMacroValues = par0;
    }

    @Override
    public IExpression getExpression(String par0) {
        String var2 = "defined_";
        if (par0.startsWith(var2)) {
            String var5 = par0.substring(var2.length());
            return this.mapMacroValues.containsKey(var5)
                ? new FunctionBool(FunctionType.TRUE, (IExpression[])null)
                : new FunctionBool(FunctionType.FALSE, (IExpression[])null);
        }

        while (this.mapMacroValues.containsKey(par0)) {
            String var3 = this.mapMacroValues.get(par0);
            if (var3 == null || var3.equals(par0)) {
                break;
            }

            par0 = var3;
        }

        int var4 = Config.parseInt(par0, Integer.MIN_VALUE);
        if (var4 == Integer.MIN_VALUE) {
            Config.warn("Unknown macro value: " + par0);
            return new ConstantFloat(0.0F);
        } else {
            return new ConstantFloat(var4);
        }
    }
}
