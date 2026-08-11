package net.optifine.entity.model.anim;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.entity.RendererLivingEntity;
import net.minecraft.entity.EntityLivingBase;
import net.optifine.expr.ExpressionType;
import net.optifine.expr.IExpressionBool;

public enum RenderEntityParameterBool implements IExpressionBool {
    IS_ALIVE("is_alive"),
    IS_BURNING("is_burning"),
    IS_CHILD("is_child"),
    IS_GLOWING("is_glowing"),
    IS_HURT("is_hurt"),
    IS_IN_LAVA("is_in_lava"),
    IS_IN_WATER("is_in_water"),
    IS_INVISIBLE("is_invisible"),
    IS_ON_GROUND("is_on_ground"),
    IS_RIDDEN("is_ridden"),
    IS_RIDING("is_riding"),
    IS_SNEAKING("is_sneaking"),
    IS_SPRINTING("is_sprinting"),
    IS_WET("is_wet");

    private String name;
    private RenderManager renderManager;
    private static final RenderEntityParameterBool[] VALUES = values();

    RenderEntityParameterBool(String par2) {
        this.name = par2;
        this.renderManager = Minecraft.getMinecraft().getRenderManager();
    }

    public String getName() {
        return this.name;
    }

    @Override
    public ExpressionType getExpressionType() {
        return ExpressionType.BOOL;
    }

    @Override
    public boolean eval() {
        Render var1 = this.renderManager.renderRender;
        if (var1 == null) {
            return false;
        }

        if (var1 instanceof RendererLivingEntity) {
            RendererLivingEntity var2 = (RendererLivingEntity)var1;
            EntityLivingBase var3 = var2.renderEntity;
            if (var3 == null) {
                return false;
            }

            switch (this) {
                case IS_ALIVE:
                    return var3.isEntityAlive();
                case IS_BURNING:
                    return var3.isBurning();
                case IS_CHILD:
                    return var3.isChild();
                case IS_HURT:
                    return var3.hurtTime > 0;
                case IS_IN_LAVA:
                    return var3.isInLava();
                case IS_IN_WATER:
                    return var3.isInWater();
                case IS_INVISIBLE:
                    return var3.isInvisible();
                case IS_ON_GROUND:
                    return var3.onGround;
                case IS_RIDDEN:
                    return var3.riddenByEntity != null;
                case IS_RIDING:
                    return var3.isRiding();
                case IS_SNEAKING:
                    return var3.isSneaking();
                case IS_SPRINTING:
                    return var3.isSprinting();
                case IS_WET:
                    return var3.isWet();
            }
        }

        return false;
    }

    public static RenderEntityParameterBool parse(String par0) {
        if (par0 == null) {
            return null;
        }

        for (int var1 = 0; var1 < VALUES.length; var1++) {
            RenderEntityParameterBool var2 = VALUES[var1];
            if (var2.getName().equals(par0)) {
                return var2;
            }
        }

        return null;
    }
}
