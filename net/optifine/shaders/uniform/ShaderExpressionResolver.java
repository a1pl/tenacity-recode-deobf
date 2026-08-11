package net.optifine.shaders.uniform;

import java.util.HashMap;
import java.util.Map;
import net.minecraft.world.biome.BiomeGenBase;
import net.optifine.expr.ConstantFloat;
import net.optifine.expr.IExpression;
import net.optifine.expr.IExpressionResolver;
import net.optifine.shaders.SMCLog;

public class ShaderExpressionResolver implements IExpressionResolver {
    private Map<String, IExpression> mapExpressions = new HashMap<>();

    public ShaderExpressionResolver(Map<String, IExpression> par0) {
        this.registerExpressions();

        for (String var3 : par0.keySet()) {
            IExpression var4 = (IExpression)par0.get(var3);
            this.registerExpression(var3, var4);
        }
    }

    private void registerExpressions() {
        ShaderParameterFloat[] var1 = ShaderParameterFloat.values();

        for (int var2 = 0; var2 < var1.length; var2++) {
            ShaderParameterFloat var3 = var1[var2];
            this.addParameterFloat(this.mapExpressions, var3);
        }

        ShaderParameterBool[] var8 = ShaderParameterBool.values();

        for (int var9 = 0; var9 < var8.length; var9++) {
            ShaderParameterBool var4 = var8[var9];
            this.mapExpressions.put(var4.getName(), var4);
        }

        for (BiomeGenBase var11 : BiomeGenBase.BIOME_ID_MAP.values()) {
            String var5 = var11.biomeName.trim();
            var5 = "BIOME_" + var5.toUpperCase().replace(' ', '_');
            int var6 = var11.biomeID;
            ConstantFloat var7 = new ConstantFloat(var6);
            this.registerExpression(var5, var7);
        }
    }

    private void addParameterFloat(Map<String, IExpression> par0, ShaderParameterFloat par1) {
        String[] var3 = par1.getIndexNames1();
        if (var3 == null) {
            par0.put(par1.getName(), new ShaderParameterIndexed(par1));
        } else {
            for (int var4 = 0; var4 < var3.length; var4++) {
                String var5 = var3[var4];
                String[] var6 = par1.getIndexNames2();
                if (var6 == null) {
                    par0.put(par1.getName() + "." + var5, new ShaderParameterIndexed(par1, var4));
                } else {
                    for (int var7 = 0; var7 < var6.length; var7++) {
                        String var8 = var6[var7];
                        par0.put(par1.getName() + "." + var5 + "." + var8, new ShaderParameterIndexed(par1, var4, var7));
                    }
                }
            }
        }
    }

    public boolean registerExpression(String par0, IExpression par1) {
        if (this.mapExpressions.containsKey(par0)) {
            SMCLog.warning("Expression already defined: " + par0);
            return false;
        } else {
            this.mapExpressions.put(par0, par1);
            return true;
        }
    }

    @Override
    public IExpression getExpression(String par0) {
        return this.mapExpressions.get(par0);
    }

    public boolean hasExpression(String par0) {
        return this.mapExpressions.containsKey(par0);
    }
}
