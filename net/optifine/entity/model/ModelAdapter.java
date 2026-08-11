package net.optifine.entity.model;

import java.util.ArrayList;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;

public abstract class ModelAdapter {
    private Class entityClass;
    private String name;
    private float shadowSize;
    private String[] aliases;

    public ModelAdapter(Class par0, String par1, float par2) {
        this.entityClass = par0;
        this.name = par1;
        this.shadowSize = par2;
    }

    public ModelAdapter(Class par0, String par1, float par2, String[] par3) {
        this.entityClass = par0;
        this.name = par1;
        this.shadowSize = par2;
        this.aliases = par3;
    }

    public Class getEntityClass() {
        return this.entityClass;
    }

    public String getName() {
        return this.name;
    }

    public String[] getAliases() {
        return this.aliases;
    }

    public float getShadowSize() {
        return this.shadowSize;
    }

    public abstract ModelBase makeModel();

    public abstract ModelRenderer getModelRenderer(ModelBase par0, String par1);

    public abstract String[] getModelRendererNames();

    public abstract IEntityRenderer makeEntityRender(ModelBase par0, float par1);

    public ModelRenderer[] getModelRenderers(ModelBase par0) {
        String[] var2 = this.getModelRendererNames();
        ArrayList var3 = new ArrayList();

        for (int var4 = 0; var4 < var2.length; var4++) {
            String var5 = var2[var4];
            ModelRenderer var6 = this.getModelRenderer(par0, var5);
            if (var6 != null) {
                var3.add(var6);
            }
        }

        return var3.toArray(new ModelRenderer[var3.size()]);
    }
}
