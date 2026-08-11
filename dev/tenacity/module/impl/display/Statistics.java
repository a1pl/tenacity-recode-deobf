package dev.tenacity.module.impl.display;


import dev.tenacity.event.impl.render.ShaderEvent;
import dev.tenacity.utils.misc.MathUtils;
import dev.tenacity.utils.render.LockedResolution;
import dev.tenacity.module.Category;
import dev.tenacity.Client;
import dev.tenacity.utils.client.addons.rise.Location;
import dev.tenacity.utils.objects.Dragging;
import dev.tenacity.utils.objects.GradientColorWheel;
import dev.tenacity.utils.render.ColorUtil;
import dev.tenacity.utils.render.GLUtil;
import dev.tenacity.utils.render.RenderUtil;
import dev.tenacity.utils.render.RoundedUtil;
import dev.tenacity.utils.render.ShaderUtil;
import dev.tenacity.module.Module;
import dev.tenacity.module.settings.ParentAttribute;
import dev.tenacity.module.settings.impl.BooleanSetting;
import java.awt.Color;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.stream.Collectors;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.ScaledResolution;
import org.lwjgl.opengl.GL11;

public class Statistics extends Module {
    public static int gamesPlayed;
    public static int killCount;
    public static int deathCount;
    public static long startTime = System.currentTimeMillis();
    public static long endTime = -1L;
    public static final String[] KILL_TRIGGERS = new String[]{"by *", "para *", "fue destrozado a manos de *"};
    private final Map<String, Double> f2317 = new LinkedHashMap<>();
    private final BooleanSetting f2318 = new BooleanSetting("Show Speed Graph", true);
    private final BooleanSetting f2319 = new BooleanSetting("Separate Graph", true);
    private final Dragging f2320 = Client.INSTANCE.createDrag(this, "sessionstats", 5.0F, 150.0F);
    private final Dragging f2321 = Client.INSTANCE.createDrag(this, "motionGraph", 5.0F, 200.0F);
    private final GradientColorWheel f2322 = new GradientColorWheel();
    private float f2323;
    private float f2324;
    private final ShaderUtil f2325 = new ShaderUtil("Tenacity/Shaders/circle-arc.frag");
    private final List<Float> f2326 = new ArrayList<>();

    public Statistics() {
        super("Statistics", Category.RENDER, "Displays statistics about your session");
        this.f2319.addParent(this.f2318, ParentAttribute.BOOLEAN_CONDITION);
        this.addSettings(
            this.f2322.createModeSetting("Color Mode"), this.f2322.getColorSetting(), this.f2318, this.f2319
        );
    }

    @Override
    public void onShaderEvent(ShaderEvent par0) {
        float var2 = this.f2320.getX();
        float var3 = this.f2320.getY();
        boolean var4 = this.f2318.isEnabled() && this.f2319.isEnabled();
        if (par0.getBloomOptions().getSetting("Statistics").isEnabled()) {
            RoundedUtil.drawGradientRound(
                var2,
                var3,
                this.f2323,
                this.f2324,
                6.0F,
                this.f2322.getColor1(),
                this.f2322.getColor4(),
                this.f2322.getColor2(),
                this.f2322.getColor3()
            );
            if (var4) {
                RoundedUtil.drawGradientRound(
                    this.f2321.getX(),
                    this.f2321.getY(),
                    this.f2321.getWidth(),
                    this.f2321.getHeight(),
                    6.0F,
                    this.f2322.getColor1(),
                    this.f2322.getColor4(),
                    this.f2322.getColor2(),
                    this.f2322.getColor3()
                );
            }
        } else {
            RoundedUtil.drawRound(var2, var3, this.f2323, this.f2324, 6.0F, Color.BLACK);
            if (var4) {
                RoundedUtil.drawRound(
                    this.f2321.getX(),
                    this.f2321.getY(),
                    this.f2321.getWidth(),
                    this.f2321.getHeight(),
                    6.0F,
                    Color.BLACK
                );
            }
        }
    }

    @Override
    public void onRender2DEvent(LockedResolution par0) {
        float var2 = this.f2320.getX();
        float var3 = this.f2320.getY();
        boolean var4 = this.f2318.isEnabled() && !this.f2319.isEnabled();
        boolean var5 = this.f2318.isEnabled() && this.f2319.isEnabled();
        this.f2321.setWidth(var5 ? this.f2323 : 0.0F);
        this.f2321.setHeight(var5 ? 75.0F : 0.0F);
        this.f2323 = 145.0F;
        float var6 = this.f2317.size() * (tenacityBoldFont18.getHeight() + 6) + 26;
        this.f2324 = var6 + (var4 ? 75 : 0);
        this.f2320.setHeight(this.f2324);
        this.f2320.setWidth(this.f2323);
        this.f2322.setColorsForMode("Dark", ColorUtil.brighter(new Color(30, 30, 30), 0.65F));
        this.f2322.setColors();
        float var7 = this.f2322.getColorMode().is("Dark") ? 1.0F : 0.85F;
        RoundedUtil.drawGradientRound(
            var2,
            var3,
            this.f2323,
            this.f2324,
            6.0F,
            ColorUtil.applyOpacity(this.f2322.getColor1(), var7),
            ColorUtil.applyOpacity(this.f2322.getColor4(), var7),
            ColorUtil.applyOpacity(this.f2322.getColor2(), var7),
            ColorUtil.applyOpacity(this.f2322.getColor3(), var7)
        );
        tenacityBoldFont22.drawString("Statistics", var2 + 5.0F, var3 + 2.0F, -1);
        float var8 = tenacityBoldFont22.getStringWidth("Statistics");
        RoundedUtil.drawRound(
            var2 + 5.0F, var3 + 2.0F + tenacityBoldFont22.getHeight() + 1.0F, var8 - 0.5F, 1.0F, 0.5F, Color.white
        );
        this.f2317.put("Games Played", (double)gamesPlayed);
        this.f2317.put("K/D", deathCount == 0 ? killCount : MathUtils.round((double)killCount / deathCount, 2));
        this.f2317.put("Kills", (double)killCount);
        int var9 = 0;

        for (Entry var11 : this.f2317.entrySet()) {
            String var12 = (String)var11.getKey();
            Double var13 = (Double)var11.getValue();
            int var14 = var9 * (tenacityBoldFont18.getHeight() + 7);
            tenacityBoldFont18.drawString(var12 + ": ", var2 + 5.0F, var3 + var14 + 21.0F, -1);
            tenacityFont18.drawString(
                var12.equals("K/D") ? String.valueOf(var13.doubleValue()) : String.valueOf(var13.intValue()),
                var2 + 5.0F + tenacityBoldFont18.getStringWidth(var12 + ": "),
                var3 + var14 + 21.0F,
                -1
            );
            var9++;
        }

        float var18 = 40.0F;
        float var19 = var2 + this.f2323 - (tenacityBoldFont20.getStringWidth("Play Time") + 6.0F);
        tenacityBoldFont20.drawString(
            "Play Time", var2 + this.f2323 - (tenacityBoldFont20.getStringWidth("Play Time") + 5.0F), var3 + 4.0F, -1
        );
        float var20 = tenacityBoldFont20.getStringWidth("Play Time");
        RoundedUtil.drawRound(
            var2 + this.f2323 - (tenacityBoldFont20.getStringWidth("Play Time") + 5.0F),
            var3 + 4.0F + tenacityBoldFont22.getHeight(),
            var20 - 0.5F,
            1.0F,
            0.5F,
            Color.white
        );
        int[] var21 = getPlayTime();
        float var22 = var3 + 4.0F + tenacityBoldFont22.getHeight() + 2.0F;
        this.m2337(var19 - 1.5F, var22, var18, -2.0F, 1, ColorUtil.applyOpacity(Color.BLACK, 0.5F), 1.0F);
        int[] var15 = getPlayTime();
        boolean var16 = var21[0] % 2 == 0;
        float var17 = (var21[1] + var21[2] / 60.0F) / 60.0F;
        this.m2337(var19 - 1.5F, var22, var18, 1.0F - var17, var16 ? 1 : -1, Color.WHITE, 0.05F);
        this.m2336(var19, var22 + ((var18 + 10.0F) / 2.0F - tenacityFont16.getHeight() / 2.0F), var18 + 10.0F, var15);
        if (this.f2318.isEnabled()) {
            if (var5) {
                RoundedUtil.drawGradientRound(
                    this.f2321.getX(),
                    this.f2321.getY(),
                    this.f2321.getWidth(),
                    this.f2321.getHeight(),
                    6.0F,
                    ColorUtil.applyOpacity(this.f2322.getColor1(), var7),
                    ColorUtil.applyOpacity(this.f2322.getColor4(), var7),
                    ColorUtil.applyOpacity(this.f2322.getColor2(), var7),
                    ColorUtil.applyOpacity(this.f2322.getColor3(), var7)
                );
                this.m2335(this.f2321.getX(), this.f2321.getY(), this.f2321.getWidth(), this.f2321.getHeight());
            } else {
                this.m2335(var2, var3 + this.f2324 - 75.0F, this.f2323, 75.0F);
            }
        }
    }

    @Override
    public void onMotionEvent(Location par0) {
        if (par0.isPre()) {
            if (this.f2326.size() - 1 >= 100) {
                this.f2326.remove(0);
            }

            this.f2326.add(this.m2338());
        }
    }

    private void m2335(float par0, float par1, float par2, float par3) {
        float var5 = par0 + 5.0F;
        tenacityBoldFont20.drawString("Speed", var5, par1 + 3.0F, -1);
        float var6 = tenacityBoldFont20.getStringWidth("Speed");
        double var7 = this.f2326.stream().collect(Collectors.averagingDouble(par0x -> par0x.doubleValue() * 50.0));
        var7 = Math.round(var7 * 100.0) / 100.0;
        String var9 = "Average: " + var7 + " BPS";
        tenacityFont18.drawString(var9, par0 + par2 - (tenacityFont18.getStringWidth(var9) + 5.0F), par1 + 3.5F, -1);
        float var10 = par3 - (tenacityBoldFont20.getHeight() + 16);
        float var11 = par2 - 10.0F;
        float var12 = par0 + 5.0F;
        float var13 = par1 + par3 - 5.0F;
        float var14 = 8 + tenacityBoldFont20.getHeight();
        RoundedUtil.drawRound(
            var12 - 3.0F,
            par1 + var14,
            var11 + 6.0F,
            par3 - (var14 + 2.0F),
            5.0F,
            ColorUtil.applyOpacity(Color.BLACK, 0.25F)
        );
        GL11.glPushMatrix();
        GLUtil.setup2DRendering();
        GL11.glEnable(2848);
        GL11.glHint(3154, 4354);
        GL11.glLineWidth(1.5F);
        GL11.glBegin(1);
        int var15 = 0;
        if (this.f2326.size() > 3) {
            for (float var17 : this.f2326) {
                if (var15 < this.f2326.size() - 1) {
                    RenderUtil.color(-1);
                    float var18 = var17 * var10;
                    float var19 = this.f2326.get(var15 + 1) * var10;
                    float var20 = var11 / (this.f2326.size() - 1);
                    GL11.glVertex2f(var12 + var15 * var20, var13 - Math.min(var18, var10));
                    GL11.glVertex2f(var12 + (var15 + 1) * var20, var13 - Math.min(var19, var10));
                    var15++;
                }
            }
        }

        GL11.glEnd();
        GL11.glDisable(2848);
        GLUtil.end2DRendering();
        GL11.glPopMatrix();
    }

    private void m2336(float par0, float par1, float par2, int[] par3) {
        String var5 = (par3[2] < 10 ? "0" : "") + par3[2];
        String var6 = (par3[1] < 10 ? "0" : "") + par3[1];
        StringBuilder var7 = new StringBuilder(var5);
        if (par3[1] > 0 || par3[0] > 0) {
            var7.insert(0, var6 + ":");
        }

        if (par3[0] > 0) {
            var7.insert(0, par3[0] + ":");
        }

        tenacityFont16.drawCenteredString(var7.toString(), par0 - 1.5F + par2 / 2.0F, par1, -1);
    }

    private void m2337(float par0, float par1, float par2, float par3, int par4, Color par5, float par6) {
        GLUtil.startBlend();
        float var8 = 1.0F;
        this.f2325.init();
        this.f2325.setUniformf("radialSmoothness", par6);
        this.f2325.setUniformf("radius", par2);
        this.f2325.setUniformf("borderThickness", var8);
        this.f2325.setUniformf("progress", par3);
        this.f2325.setUniformi("change", par4);
        this.f2325
            .setUniformf(
                "color",
                par5.getRed() / 255.0F,
                par5.getGreen() / 255.0F,
                par5.getBlue() / 255.0F,
                par5.getAlpha() / 255.0F
            );
        float var9 = par2 + 10.0F;
        ScaledResolution var10 = new ScaledResolution(mc);
        this.f2325
            .setUniformf(
                "pos",
                (par0 + (var9 / 2.0F - (par2 + var8) / 2.0F)) * var10.getScaleFactor(),
                Minecraft.getMinecraft().displayHeight
                    - (par2 + var8) * var10.getScaleFactor()
                    - (par1 + (var9 / 2.0F - (par2 + var8) / 2.0F)) * var10.getScaleFactor()
            );
        ShaderUtil.drawQuads(par0, par1, var9, var9);
        this.f2325.unload();
        GLUtil.endBlend();
    }

    public static int[] getPlayTime() {
        long var0 = getTimeDiff();
        long var2 = 0L;
        long var4 = 0L;
        long var6 = 0L;
        if (var0 > 0L) {
            var2 = var0 / 1000L % 60L;
            var4 = var0 / 60000L % 60L;
            var6 = var0 / 3600000L % 24L;
        }

        return new int[]{(int)var6, (int)var4, (int)var2};
    }

    public static long getTimeDiff() {
        return (endTime == -1L ? System.currentTimeMillis() : endTime) - startTime;
    }

    public static void reset() {
        startTime = System.currentTimeMillis();
        endTime = -1L;
        gamesPlayed = 0;
        killCount = 0;
    }

    private float m2338() {
        double var1 = Math.hypot(mc.thePlayer.posX - mc.thePlayer.prevPosX, mc.thePlayer.posZ - mc.thePlayer.prevPosZ)
            * mc.timer.timerSpeed
            * 20.0;
        return (float)var1 / 50.0F;
    }

    @Override
    public void onEnable() {
        this.f2326.clear();
        super.onEnable();
    }
}
