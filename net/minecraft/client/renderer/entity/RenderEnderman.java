package net.minecraft.client.renderer.entity;

import java.util.Random;
import net.minecraft.block.material.Material;
import net.minecraft.client.model.ModelEnderman;
import net.minecraft.client.renderer.entity.layers.LayerEndermanEyes;
import net.minecraft.client.renderer.entity.layers.LayerHeldBlock;
import net.minecraft.entity.monster.EntityEnderman;
import net.minecraft.util.ResourceLocation;

public class RenderEnderman extends RenderLiving<EntityEnderman> {
    private static final ResourceLocation endermanTextures = new ResourceLocation(
        "textures/entity/enderman/enderman.png"
    );
    private ModelEnderman endermanModel;
    private Random rnd = new Random();

    public RenderEnderman(RenderManager par0) {
        super(par0, new ModelEnderman(0.0F), 0.5F);
        this.endermanModel = (ModelEnderman)super.mainModel;
        this.addLayer(new LayerEndermanEyes(this));
        this.addLayer(new LayerHeldBlock(this));
    }

    public void doRender(EntityEnderman par0, double par1, double par2, double par3, float par4, float par5) {
        this.endermanModel.isCarrying = par0.getHeldBlockState().getBlock().getMaterial() != Material.air;
        this.endermanModel.isAttacking = par0.isScreaming();
        if (par0.isScreaming()) {
            double var10 = 0.02;
            par1 += this.rnd.nextGaussian() * var10;
            par5 += this.rnd.nextGaussian() * var10;
        }

        super.doRender(par0, par1, par3, (double)par5, par4, par5);
    }

    protected ResourceLocation getEntityTexture(EntityEnderman par0) {
        return endermanTextures;
    }
}
