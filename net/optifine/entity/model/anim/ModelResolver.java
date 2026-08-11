package net.optifine.entity.model.anim;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.src.Config;
import net.minecraft.tileentity.TileEntity;
import net.optifine.entity.model.CustomModelRenderer;
import net.optifine.entity.model.ModelAdapter;
import net.optifine.expr.IExpression;

public class ModelResolver implements IModelResolver {
    private ModelAdapter modelAdapter;
    private ModelBase model;
    private CustomModelRenderer[] customModelRenderers;
    private ModelRenderer thisModelRenderer;
    private ModelRenderer partModelRenderer;
    private IRenderResolver renderResolver;

    public ModelResolver(ModelAdapter par0, ModelBase par1, CustomModelRenderer[] par2) {
        this.modelAdapter = par0;
        this.model = par1;
        this.customModelRenderers = par2;
        Class var4 = par0.getEntityClass();
        if (TileEntity.class.isAssignableFrom(var4)) {
            this.renderResolver = new RenderResolverTileEntity();
        } else {
            this.renderResolver = new RenderResolverEntity();
        }
    }

    @Override
    public IExpression getExpression(String par0) {
        ModelVariableFloat var2 = this.getModelVariable(par0);
        if (var2 != null) {
            return var2;
        }

        IExpression var3 = this.renderResolver.getParameter(par0);
        return var3 != null ? var3 : null;
    }

    @Override
    public ModelRenderer getModelRenderer(String par0) {
        if (par0 == null) {
            return null;
        }

        if (par0.indexOf(":") >= 0) {
            String[] var7 = Config.tokenize(par0, ":");
            ModelRenderer var8 = this.getModelRenderer(var7[0]);

            for (int var9 = 1; var9 < var7.length; var9++) {
                String var10 = var7[var9];
                ModelRenderer var11 = var8.getChildDeep(var10);
                if (var11 == null) {
                    return null;
                }

                var8 = var11;
            }

            return var8;
        } else {
            if (this.thisModelRenderer != null && par0.equals("this")) {
                return this.thisModelRenderer;
            }

            if (this.partModelRenderer != null && par0.equals("part")) {
                return this.partModelRenderer;
            }

            ModelRenderer var2 = this.modelAdapter.getModelRenderer(this.model, par0);
            if (var2 != null) {
                return var2;
            }

            for (int var3 = 0; var3 < this.customModelRenderers.length; var3++) {
                CustomModelRenderer var4 = this.customModelRenderers[var3];
                ModelRenderer var5 = var4.getModelRenderer();
                if (par0.equals(var5.getId())) {
                    return var5;
                }

                ModelRenderer var6 = var5.getChildDeep(par0);
                if (var6 != null) {
                    return var6;
                }
            }

            return null;
        }
    }

    @Override
    public ModelVariableFloat getModelVariable(String par0) {
        String[] var2 = Config.tokenize(par0, ".");
        if (var2.length != 2) {
            return null;
        }

        String var3 = var2[0];
        String var4 = var2[1];
        ModelRenderer var5 = this.getModelRenderer(var3);
        if (var5 == null) {
            return null;
        }

        ModelVariableType var6 = ModelVariableType.parse(var4);
        return var6 == null ? null : new ModelVariableFloat(par0, var5, var6);
    }

    public void setPartModelRenderer(ModelRenderer par0) {
        this.partModelRenderer = par0;
    }

    public void setThisModelRenderer(ModelRenderer par0) {
        this.thisModelRenderer = par0;
    }
}
