package net.optifine.shaders.uniform;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.optifine.expr.ExpressionType;
import net.optifine.expr.IExpressionBool;

public enum ShaderParameterBool implements IExpressionBool {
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
    private static final ShaderParameterBool[] VALUES = values();

    ShaderParameterBool(String par2) {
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
        Entity var1 = Minecraft.getMinecraft().getRenderViewEntity();
        if (var1 instanceof EntityLivingBase) {
            EntityLivingBase var2 = (EntityLivingBase)var1;
            switch (this) {
                case IS_ALIVE:
                    return var2.isEntityAlive();
                case IS_BURNING:
                    return var2.isBurning();
                case IS_CHILD:
                    return var2.isChild();
                case IS_HURT:
                    return var2.hurtTime > 0;
                case IS_IN_LAVA:
                    return var2.isInLava();
                case IS_IN_WATER:
                    return var2.isInWater();
                case IS_INVISIBLE:
                    return var2.isInvisible();
                case IS_ON_GROUND:
                    return var2.onGround;
                case IS_RIDDEN:
                    return var2.riddenByEntity != null;
                case IS_RIDING:
                    return var2.isRiding();
                case IS_SNEAKING:
                    return var2.isSneaking();
                case IS_SPRINTING:
                    return var2.isSprinting();
                case IS_WET:
                    return var2.isWet();
            }
        }

        return false;
    }

    public static ShaderParameterBool parse(String par0) {
        if (par0 == null) {
            return null;
        }

        for (int var1 = 0; var1 < VALUES.length; var1++) {
            ShaderParameterBool var2 = VALUES[var1];
            if (var2.getName().equals(par0)) {
                return var2;
            }
        }

        return null;
    }
}
