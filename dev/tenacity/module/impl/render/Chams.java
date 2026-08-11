package dev.tenacity.module.impl.render;


import dev.tenacity.utils.tuples.Pair;
import dev.tenacity.event.impl.render.RenderChestEvent;
import dev.tenacity.module.Category;
import dev.tenacity.event.impl.render.RenderModelEvent;
import dev.tenacity.utils.render.ColorUtil;
import dev.tenacity.utils.render.RenderUtil;
import dev.tenacity.module.impl.display.HUDMod;
import dev.tenacity.module.Module;
import dev.tenacity.module.settings.ParentAttribute;
import dev.tenacity.module.settings.impl.BooleanSetting;
import dev.tenacity.module.settings.impl.ColorSetting;
import dev.tenacity.module.settings.impl.ModeSetting;
import dev.tenacity.module.settings.impl.MultipleBoolSetting;
import java.awt.Color;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.entity.Entity;
import net.minecraft.entity.monster.EntityMob;
import net.minecraft.entity.passive.EntityAnimal;
import net.minecraft.entity.player.EntityPlayer;
import org.lwjgl.opengl.GL11;

public class Chams extends Module {
    private final MultipleBoolSetting f1687 = new MultipleBoolSetting("Entities", "Players", "Animals", "Mobs", "Chests");
    private final BooleanSetting f1688 = new BooleanSetting("Lighting", true);
    private final BooleanSetting f1689 = new BooleanSetting("Only behind walls", false);
    private final ModeSetting f1690 = new ModeSetting("Not Visible", "Sync", "Sync", "Opposite", "Red", "Custom");
    private final ColorSetting f1691 = new ColorSetting("Not Visible Color", Color.red);
    private final ModeSetting f1692 = new ModeSetting("Visible", "Sync", "Sync", "Custom");
    private final ColorSetting f1693 = new ColorSetting("Visible Color", Color.BLUE);

    public Chams() {
        super("Chams", Category.RENDER, "See people through walls");
        this.f1691.addParent(this.f1690, par0 -> par0.is("Custom"));
        this.f1692.addParent(this.f1689, ParentAttribute.BOOLEAN_CONDITION.negate());
        this.f1693.addParent(this.f1692, par0 -> par0.is("Custom"));
        this.addSettings(this.f1687, this.f1688, this.f1689, this.f1690, this.f1691, this.f1692, this.f1693);
    }

    @Override
    public void onRenderChestEvent(RenderChestEvent par0) {
        if (this.f1687.isEnabled("Chests")) {
            Color var2 = Color.WHITE;
            Pair var3 = HUDMod.getClientColors();
            switch (this.f1690.getMode()) {
                case "Sync":
                    var2 = (Color)var3.getSecond();
                    break;
                case "Opposite":
                    var2 = ColorUtil.getOppositeColor((Color)var3.getFirst());
                    break;
                case "Red":
                    var2 = new Color(-1104346);
                    break;
                case "Custom":
                    var2 = this.f1691.getColor();
            }

            Color var7 = Color.WHITE;
            switch (this.f1692.getMode()) {
                case "Sync":
                    var7 = (Color)var3.getFirst();
                    break;
                case "Custom":
                    var7 = this.f1693.getColor();
            }

            GL11.glPushMatrix();
            GL11.glDisable(2929);
            GL11.glDepthMask(false);
            GL11.glDisable(3553);
            RenderUtil.color(var2.getRGB());
            if (!this.f1688.isEnabled()) {
                GL11.glDisable(2896);
            }

            par0.drawChest();
            GL11.glDepthMask(true);
            GL11.glEnable(2929);
            RenderUtil.resetColor();
            if (!this.f1689.isEnabled()) {
                RenderUtil.color(var7.getRGB());
                par0.drawChest();
                par0.cancel();
            }

            GL11.glEnable(2896);
            GL11.glEnable(3553);
            GL11.glPolygonOffset(1.0F, -1000000.0F);
            GL11.glDisable(10754);
            GL11.glPopMatrix();
        }
    }

    @Override
    public void onRenderModelEvent(RenderModelEvent par0) {
        if (this.m1529(par0.getEntity())) {
            Pair var2 = HUDMod.getClientColors();
            if (par0.isPre()) {
                Color var3 = Color.WHITE;
                switch (this.f1690.getMode()) {
                    case "Sync":
                        var3 = (Color)var2.getSecond();
                        break;
                    case "Opposite":
                        var3 = ColorUtil.getOppositeColor((Color)var2.getFirst());
                        break;
                    case "Red":
                        var3 = new Color(-1104346);
                        break;
                    case "Custom":
                        var3 = this.f1691.getColor();
                }

                GL11.glPushMatrix();
                GL11.glEnable(10754);
                GL11.glPolygonOffset(1.0F, 1000000.0F);
                GL11.glDisable(3553);
                if (!this.f1688.isEnabled()) {
                    GL11.glDisable(2896);
                }

                RenderUtil.color(var3.getRGB());
                OpenGlHelper.setLightmapTextureCoords(OpenGlHelper.lightmapTexUnit, 240.0F, 240.0F);
                GL11.glDisable(2929);
                GL11.glDepthMask(false);
            } else {
                GL11.glEnable(2929);
                GL11.glDepthMask(true);
                Color var6 = Color.WHITE;
                switch (this.f1692.getMode()) {
                    case "Sync":
                        var6 = (Color)var2.getFirst();
                        break;
                    case "Custom":
                        var6 = this.f1693.getColor();
                }

                if (this.f1689.isEnabled()) {
                    GL11.glDisable(3042);
                    GL11.glEnable(3553);
                    GL11.glEnable(2896);
                    GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
                } else {
                    if (!this.f1688.isEnabled()) {
                        GL11.glDisable(2896);
                    }

                    RenderUtil.color(var6.getRGB());
                }

                par0.drawModel();
                GL11.glEnable(3553);
                GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
                GL11.glDisable(3042);
                GL11.glEnable(2896);
                GL11.glPolygonOffset(1.0F, -1000000.0F);
                GL11.glDisable(10754);
                GL11.glPopMatrix();
            }
        }
    }

    private boolean m1529(Entity par0) {
        return this.f1687.isEnabled("Players") && par0 instanceof EntityPlayer
            || this.f1687.isEnabled("Animals") && par0 instanceof EntityAnimal
            || this.f1687.isEnabled("Mobs") && par0 instanceof EntityMob;
    }
}
