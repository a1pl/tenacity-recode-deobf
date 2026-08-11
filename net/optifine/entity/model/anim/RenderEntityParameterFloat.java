package net.optifine.entity.model.anim;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.entity.RendererLivingEntity;
import net.minecraft.entity.EntityLivingBase;
import net.optifine.expr.ExpressionType;
import net.optifine.expr.IExpressionFloat;

public enum RenderEntityParameterFloat implements IExpressionFloat {
    LIMB_SWING("limb_swing"),
    LIMB_SWING_SPEED("limb_speed"),
    AGE("age"),
    HEAD_YAW("head_yaw"),
    HEAD_PITCH("head_pitch"),
    SCALE("scale"),
    HEALTH("health"),
    HURT_TIME("hurt_time"),
    IDLE_TIME("idle_time"),
    MAX_HEALTH("max_health"),
    MOVE_FORWARD("move_forward"),
    MOVE_STRAFING("move_strafing"),
    PARTIAL_TICKS("partial_ticks"),
    POS_X("pos_x"),
    POS_Y("pos_y"),
    POS_Z("pos_z"),
    REVENGE_TIME("revenge_time"),
    SWING_PROGRESS("swing_progress");

    private String name;
    private RenderManager renderManager;
    private static final RenderEntityParameterFloat[] VALUES = values();

    RenderEntityParameterFloat(String par2) {
        this.name = par2;
        this.renderManager = Minecraft.getMinecraft().getRenderManager();
    }

    public String getName() {
        return this.name;
    }

    @Override
    public ExpressionType getExpressionType() {
        return ExpressionType.FLOAT;
    }

    @Override
    public float eval() {
        Render var1 = this.renderManager.renderRender;
        if (var1 == null) {
            return 0.0F;
        }

        if (var1 instanceof RendererLivingEntity) {
            RendererLivingEntity var2 = (RendererLivingEntity)var1;
            switch (this) {
                case LIMB_SWING:
                    return var2.renderLimbSwing;
                case LIMB_SWING_SPEED:
                    return var2.renderLimbSwingAmount;
                case AGE:
                    return var2.renderAgeInTicks;
                case HEAD_YAW:
                    return var2.renderHeadYaw;
                case HEAD_PITCH:
                    return var2.renderHeadPitch;
                case SCALE:
                    return var2.renderScaleFactor;
                default:
                    EntityLivingBase var3 = var2.renderEntity;
                    if (var3 == null) {
                        return 0.0F;
                    }

                    switch (this) {
                        case HEALTH:
                            return var3.getHealth();
                        case HURT_TIME:
                            return var3.hurtTime;
                        case IDLE_TIME:
                            return var3.getAge();
                        case MAX_HEALTH:
                            return var3.getMaxHealth();
                        case MOVE_FORWARD:
                            return var3.moveForward;
                        case MOVE_STRAFING:
                            return var3.moveStrafing;
                        case POS_X:
                            return (float)var3.posX;
                        case POS_Y:
                            return (float)var3.posY;
                        case POS_Z:
                            return (float)var3.posZ;
                        case REVENGE_TIME:
                            return var3.getRevengeTimer();
                        case SWING_PROGRESS:
                            return var3.getSwingProgress(var2.renderPartialTicks);
                    }
            }
        }

        return 0.0F;
    }

    public static RenderEntityParameterFloat parse(String par0) {
        if (par0 == null) {
            return null;
        }

        for (int var1 = 0; var1 < VALUES.length; var1++) {
            RenderEntityParameterFloat var2 = VALUES[var1];
            if (var2.getName().equals(par0)) {
                return var2;
            }
        }

        return null;
    }
}
