package dev.tenacity.module.impl.render;


import dev.tenacity.utils.tuples.Pair;
import dev.tenacity.event.impl.render.RenderChestEvent;
import dev.tenacity.utils.animations.impl.EaseOutExpo;
import dev.tenacity.utils.misc.MathUtils;
import dev.tenacity.utils.render.LockedResolution;
import dev.tenacity.module.Category;
import dev.tenacity.Client;
import dev.tenacity.event.impl.render.RenderModelEvent;
import dev.tenacity.utils.animations.Animation;
import dev.tenacity.utils.render.ColorUtil;
import dev.tenacity.utils.render.ESPUtil;
import dev.tenacity.utils.render.GLUtil;
import dev.tenacity.utils.render.RenderUtil;
import dev.tenacity.utils.render.ShaderUtil;
import dev.tenacity.module.impl.display.HUDMod;
import dev.tenacity.event.impl.game.WorldEvent;
import dev.tenacity.module.Module;
import dev.tenacity.module.settings.ParentAttribute;
import dev.tenacity.module.settings.impl.BooleanSetting;
import dev.tenacity.module.settings.impl.ColorSetting;
import dev.tenacity.module.settings.impl.ModeSetting;
import dev.tenacity.module.settings.impl.MultipleBoolSetting;
import dev.tenacity.module.settings.impl.NumberSetting;
import java.awt.Color;
import java.nio.Buffer;
import java.nio.FloatBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.shader.Framebuffer;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.monster.EntityMob;
import net.minecraft.entity.passive.EntityAnimal;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.tileentity.TileEntityChest;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL13;
import org.lwjgl.opengl.GL20;

public class GlowESP extends Module {
    private final BooleanSetting f1218 = new BooleanSetting("Kawase Glow", false);
    private final ModeSetting f1219 = new ModeSetting("Color Mode", "Sync", "Sync", "Random", "Custom");
    private final MultipleBoolSetting f1220 = new MultipleBoolSetting(
        "Entities",
        new BooleanSetting("Players", true),
        new BooleanSetting("Animals", true),
        new BooleanSetting("Mobs", true),
        new BooleanSetting("Chests", true)
    );
    private final ColorSetting f1221 = new ColorSetting("Player Color", Client.INSTANCE.getClientColor());
    private final ColorSetting f1222 = new ColorSetting("Animal Color", Client.INSTANCE.getAlternateClientColor());
    private final ColorSetting f1223 = new ColorSetting("Mob Color", Color.RED);
    private final ColorSetting f1224 = new ColorSetting("Chest Color", Color.GREEN);
    private final ColorSetting f1225 = new ColorSetting("Hurt Time Color", Color.RED);
    private final NumberSetting f1226 = new NumberSetting("Radius", 4.0, 20.0, 2.0, 2.0);
    private final NumberSetting f1227 = new NumberSetting("Iterations", 4.0, 10.0, 2.0, 1.0);
    private final NumberSetting f1228 = new NumberSetting("Offset", 4.0, 10.0, 2.0, 1.0);
    private final NumberSetting f1229 = new NumberSetting("Exposure", 2.2, 3.5, 0.5, 0.1);
    private final BooleanSetting f1230 = new BooleanSetting("Seperate Texture", false);
    public static boolean renderNameTags = true;
    private final ShaderUtil f1231 = new ShaderUtil("chams");
    private final ShaderUtil f1232 = new ShaderUtil("Tenacity/Shaders/outline.frag");
    private final ShaderUtil f1233 = new ShaderUtil("glow");
    private final ShaderUtil f1234 = new ShaderUtil("kawaseDownBloom");
    private final ShaderUtil f1235 = new ShaderUtil("kawaseUpGlow");
    public Framebuffer framebuffer;
    public Framebuffer outlineFrameBuffer;
    public Framebuffer glowFrameBuffer;
    public static boolean renderGlint = true;
    private final List<Entity> f1236 = new ArrayList<>();
    private final Map<Object, Color> f1237 = new HashMap<>();
    public static Animation fadeIn;
    private static int f1238;
    private static final List<Framebuffer> f1239 = new ArrayList<>();

    public GlowESP() {
        super("GlowESP", Category.RENDER, "ESP that glows on players");
        this.f1221.addParent(this.f1219, par0 -> par0.is("Custom") && this.f1220.getSetting("Players").isEnabled());
        this.f1222.addParent(this.f1219, par0 -> par0.is("Custom") && this.f1220.getSetting("Animals").isEnabled());
        this.f1223.addParent(this.f1219, par0 -> par0.is("Custom") && this.f1220.getSetting("Mobs").isEnabled());
        this.f1224.addParent(this.f1219, par0 -> par0.is("Custom") && this.f1220.getSetting("Chests").isEnabled());
        this.f1226.addParent(this.f1218, ParentAttribute.BOOLEAN_CONDITION.negate());
        this.f1227.addParent(this.f1218, ParentAttribute.BOOLEAN_CONDITION);
        this.f1228.addParent(this.f1218, ParentAttribute.BOOLEAN_CONDITION);
        this.addSettings(
            this.f1218,
            this.f1219,
            this.f1220,
            this.f1221,
            this.f1222,
            this.f1223,
            this.f1224,
            this.f1225,
            this.f1227,
            this.f1228,
            this.f1226,
            this.f1229,
            this.f1230
        );
    }

    @Override
    public void onWorldEvent(WorldEvent par0) {
        this.f1237.clear();
    }

    @Override
    public void onEnable() {
        super.onEnable();
        this.f1237.clear();
        fadeIn = new EaseOutExpo(250, 1.0);
    }

    public void createFrameBuffers() {
        this.framebuffer = RenderUtil.createFrameBuffer(this.framebuffer);
        this.outlineFrameBuffer = RenderUtil.createFrameBuffer(this.outlineFrameBuffer);
    }

    @Override
    public void onRenderChestEvent(RenderChestEvent par0) {
        if (this.f1220.getSetting("Chests").isEnabled() && this.framebuffer != null) {
            this.framebuffer.bindFramebuffer(false);
            this.f1231.init();
            this.f1231.setUniformi("textureIn", 0);
            Color var2 = this.m1059(par0.getEntity());
            RenderUtil.resetColor();
            this.f1231
                .setUniformf("color", var2.getRed() / 255.0F, var2.getGreen() / 255.0F, var2.getBlue() / 255.0F, 1.0F);
            par0.drawChest();
            this.f1231.unload();
            mc.getFramebuffer().bindFramebuffer(false);
        }
    }

    @Override
    public void onRenderModelEvent(RenderModelEvent par0) {
        if (par0.isPost() && this.framebuffer != null) {
            if (!this.f1236.contains(par0.getEntity())) {
                return;
            }

            this.framebuffer.bindFramebuffer(false);
            this.f1231.init();
            this.f1231.setUniformi("textureIn", 0);
            Color var2 = this.m1059(par0.getEntity());
            this.f1231
                .setUniformf("color", var2.getRed() / 255.0F, var2.getGreen() / 255.0F, var2.getBlue() / 255.0F, 1.0F);
            RenderUtil.resetColor();
            GlStateManager.enableCull();
            renderGlint = false;
            par0.drawModel();
            par0.drawLayers();
            renderGlint = true;
            GlStateManager.disableCull();
            this.f1231.unload();
            mc.getFramebuffer().bindFramebuffer(false);
        }
    }

    @Override
    public void onRender2DEvent(LockedResolution par0) {
        this.createFrameBuffers();
        this.collectEntities();
        new ScaledResolution(mc);
        if (this.framebuffer != null
            && this.outlineFrameBuffer != null
            && (this.f1220.getSetting("Chests").isEnabled() || this.f1236.size() > 0)) {
            RenderUtil.setAlphaLimit(0.0F);
            GLUtil.startBlend();
            this.outlineFrameBuffer.framebufferClear();
            this.outlineFrameBuffer.bindFramebuffer(false);
            this.f1232.init();
            this.setupOutlineUniforms(0.0F, 1.0F);
            RenderUtil.bindTexture(this.framebuffer.framebufferTexture);
            ShaderUtil.drawQuads();
            this.f1232.init();
            this.setupOutlineUniforms(1.0F, 0.0F);
            RenderUtil.bindTexture(this.framebuffer.framebufferTexture);
            ShaderUtil.drawQuads();
            this.f1232.unload();
            this.outlineFrameBuffer.unbindFramebuffer();
            if (this.f1218.isEnabled()) {
                int var3 = this.f1228.getValue().intValue();
                byte var4 = 3;
                if (f1239.isEmpty()
                    || f1238 != var4
                    || this.framebuffer.framebufferWidth != mc.displayWidth
                    || this.framebuffer.framebufferHeight != mc.displayHeight) {
                    this.m1057(var4);
                    f1238 = var4;
                }

                RenderUtil.setAlphaLimit(0.0F);
                GL11.glBlendFunc(1, 1);
                GL11.glClearColor(0.0F, 0.0F, 0.0F, 0.0F);
                m1058(f1239.get(1), this.outlineFrameBuffer.framebufferTexture, this.f1234, var3);

                for (int var5 = 1; var5 < var4; var5++) {
                    m1058(f1239.get(var5 + 1), f1239.get(var5).framebufferTexture, this.f1234, var3);
                }

                for (int var8 = var4; var8 > 1; var8--) {
                    m1058(f1239.get(var8 - 1), f1239.get(var8).framebufferTexture, this.f1235, var3);
                }

                Framebuffer var9 = f1239.get(0);
                var9.framebufferClear();
                var9.bindFramebuffer(false);
                this.f1235.init();
                this.f1235.setUniformf("offset", var3, var3);
                this.f1235.setUniformi("inTexture", 0);
                this.f1235.setUniformi("check", this.f1230.isEnabled() ? 1 : 0);
                this.f1235.setUniformf("lastPass", 1.0F);
                this.f1235
                    .setUniformf("exposure", this.f1229.getValue().floatValue() * fadeIn.getOutput().floatValue());
                this.f1235.setUniformi("textureToCheck", 16);
                this.f1235.setUniformf("halfpixel", 1.0F / var9.framebufferWidth, 1.0F / var9.framebufferHeight);
                this.f1235.setUniformf("iResolution", var9.framebufferWidth, var9.framebufferHeight);
                GL13.glActiveTexture(34000);
                RenderUtil.bindTexture(this.framebuffer.framebufferTexture);
                GL13.glActiveTexture(33984);
                RenderUtil.bindTexture(f1239.get(1).framebufferTexture);
                ShaderUtil.drawQuads();
                this.f1235.unload();
                GL11.glClearColor(0.0F, 0.0F, 0.0F, 0.0F);
                GL11.glBlendFunc(770, 771);
                this.framebuffer.framebufferClear();
                RenderUtil.resetColor();
                mc.getFramebuffer().bindFramebuffer(true);
                RenderUtil.bindTexture(f1239.get(0).framebufferTexture);
                ShaderUtil.drawQuads();
                RenderUtil.setAlphaLimit(0.0F);
                GlStateManager.bindTexture(0);
            } else {
                if (!f1239.isEmpty()) {
                    for (Framebuffer var7 : f1239) {
                        var7.deleteFramebuffer();
                    }

                    this.glowFrameBuffer = null;
                    f1239.clear();
                }

                this.glowFrameBuffer = RenderUtil.createFrameBuffer(this.glowFrameBuffer);
                GL11.glClearColor(0.0F, 0.0F, 0.0F, 0.0F);
                this.glowFrameBuffer.framebufferClear();
                this.glowFrameBuffer.bindFramebuffer(false);
                this.f1233.init();
                this.setupGlowUniforms(1.0F, 0.0F);
                RenderUtil.bindTexture(this.outlineFrameBuffer.framebufferTexture);
                GL11.glBlendFunc(1, 1);
                ShaderUtil.drawQuads();
                this.f1233.unload();
                mc.getFramebuffer().bindFramebuffer(false);
                GL11.glClearColor(0.0F, 0.0F, 0.0F, 0.0F);
                this.f1233.init();
                this.setupGlowUniforms(0.0F, 1.0F);
                if (this.f1230.isEnabled()) {
                    GL13.glActiveTexture(34000);
                    RenderUtil.bindTexture(this.framebuffer.framebufferTexture);
                }

                GL13.glActiveTexture(33984);
                RenderUtil.bindTexture(this.glowFrameBuffer.framebufferTexture);
                GL11.glBlendFunc(770, 771);
                ShaderUtil.drawQuads();
                this.f1233.unload();
                this.framebuffer.framebufferClear();
                mc.getFramebuffer().bindFramebuffer(false);
            }
        }
    }

    private void m1057(float par0) {
        for (Framebuffer var3 : f1239) {
            var3.deleteFramebuffer();
        }

        f1239.clear();
        f1239.add(this.glowFrameBuffer = RenderUtil.createFrameBuffer(null));

        for (int var4 = 1; var4 <= par0; var4++) {
            Framebuffer var5 = new Framebuffer(
                (int)(mc.displayWidth / Math.pow(2.0, var4)), (int)(mc.displayHeight / Math.pow(2.0, var4)), true
            );
            var5.setFramebufferFilter(9729);
            GlStateManager.bindTexture(var5.framebufferTexture);
            GL11.glTexParameteri(3553, 10242, 33648);
            GL11.glTexParameteri(3553, 10243, 33648);
            GlStateManager.bindTexture(0);
            f1239.add(var5);
        }
    }

    private static void m1058(Framebuffer par0, int par1, ShaderUtil par2, float par3) {
        par0.framebufferClear();
        par0.bindFramebuffer(false);
        par2.init();
        RenderUtil.bindTexture(par1);
        par2.setUniformf("offset", par3, par3);
        par2.setUniformi("inTexture", 0);
        par2.setUniformi("check", 0);
        par2.setUniformf("lastPass", 0.0F);
        par2.setUniformf("halfpixel", 1.0F / par0.framebufferWidth, 1.0F / par0.framebufferHeight);
        par2.setUniformf("iResolution", par0.framebufferWidth, par0.framebufferHeight);
        ShaderUtil.drawQuads();
        par2.unload();
    }

    public void setupGlowUniforms(float par0, float par1) {
        this.f1233.setUniformi("texture", 0);
        if (this.f1230.isEnabled()) {
            this.f1233.setUniformi("textureToCheck", 16);
        }

        this.f1233.setUniformf("radius", this.f1226.getValue().floatValue());
        this.f1233.setUniformf("texelSize", 1.0F / mc.displayWidth, 1.0F / mc.displayHeight);
        this.f1233.setUniformf("direction", par0, par1);
        this.f1233.setUniformf("exposure", this.f1229.getValue().floatValue() * fadeIn.getOutput().floatValue());
        this.f1233.setUniformi("avoidTexture", this.f1230.isEnabled() ? 1 : 0);
        FloatBuffer var3 = BufferUtils.createFloatBuffer(256);

        for (int var4 = 1; var4 <= this.f1226.getValue().floatValue(); var4++) {
            var3.put(MathUtils.calculateGaussianValue(var4, this.f1226.getValue().floatValue() / 2.0F));
        }

        ((Buffer)var3).rewind();
        GL20.glUniform1(this.f1233.getUniform("weights"), var3);
    }

    public void setupOutlineUniforms(float par0, float par1) {
        this.f1232.setUniformi("textureIn", 0);
        float var3 = this.f1218.isEnabled()
            ? this.f1227.getValue().floatValue() * 2.0F
            : this.f1226.getValue().floatValue() / 1.5F;
        this.f1232.setUniformf("radius", var3);
        this.f1232.setUniformf("texelSize", 1.0F / mc.displayWidth, 1.0F / mc.displayHeight);
        this.f1232.setUniformf("direction", par0, par1);
    }

    private Color m1059(Object par0) {
        Color var2 = Color.WHITE;
        switch (this.f1219.getMode()) {
            case "Custom":
                if (par0 instanceof EntityPlayer) {
                    var2 = this.f1221.getColor();
                }

                if (par0 instanceof EntityMob) {
                    var2 = this.f1223.getColor();
                }

                if (par0 instanceof EntityAnimal) {
                    var2 = this.f1222.getColor();
                }

                if (par0 instanceof TileEntityChest) {
                    var2 = this.f1224.getColor();
                }
                break;
            case "Sync":
                Pair var5 = HUDMod.getClientColors();
                if (HUDMod.isRainbowTheme()) {
                    var2 = (Color)var5.getFirst();
                } else {
                    var2 = ColorUtil.interpolateColorsBackAndForth(
                        15, 0, (Color)var5.getFirst(), (Color)var5.getSecond(), false
                    );
                }
                break;
            case "Random":
                if (this.f1237.containsKey(par0)) {
                    var2 = this.f1237.get(par0);
                } else {
                    var2 = ColorUtil.getRandomColor();
                    this.f1237.put(par0, var2);
                }
        }

        if (par0 instanceof EntityLivingBase) {
            EntityLivingBase var6 = (EntityLivingBase)par0;
            if (var6.hurtTime > 0) {
                var2 = ColorUtil.interpolateColorC(
                    var2, this.f1225.getColor(), (float)Math.sin(var6.hurtTime * (Math.PI / 10))
                );
            }
        }

        return var2;
    }

    public void collectEntities() {
        this.f1236.clear();

        for (Entity var2 : mc.theWorld.getLoadedEntityList()) {
            if (ESPUtil.isInView(var2) && (var2 != mc.thePlayer || mc.gameSettings.thirdPersonView != 0)) {
                if (var2 instanceof EntityAnimal && this.f1220.getSetting("animals").isEnabled()) {
                    this.f1236.add(var2);
                }

                if (var2 instanceof EntityPlayer && this.f1220.getSetting("players").isEnabled()) {
                    this.f1236.add(var2);
                }

                if (var2 instanceof EntityMob && this.f1220.getSetting("mobs").isEnabled()) {
                    this.f1236.add(var2);
                }
            }
        }
    }
}
