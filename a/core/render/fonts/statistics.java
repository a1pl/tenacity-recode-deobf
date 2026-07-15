package a.core.render.fonts;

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

/**
 * Statistics Module - Displays real-time session statistics and performance metrics.
 * This module shows information about games played, kills, deaths, K/D ratio,
 * play time, and includes a speed graph visualization.
 * 
 * @author Client Team
 * @version 1.0
 * @see C72
 */
public class C370 extends C72 {
    
    /** Total number of games played in the current session */
    public static int gamesPlayed;
    
    /** Total kill count in the current session */
    public static int killCount;
    
    /** Total death count in the current session */
    public static int deathCount;
    
    /** Timestamp when the session started */
    public static long startTime = System.currentTimeMillis();
    
    /** Timestamp when the session ended (-1 if still active) */
    public static long endTime = -1L;
    
    /** Array of kill trigger patterns for detection */
    public static final String[] KILL_TRIGGERS = new String[]{"by *", "para *", "fue destrozado a manos de *"};
    
    /** Map storing the statistics data to display */
    private final Map<String, Double> f2258 = new LinkedHashMap<>();
    
    /** Setting to toggle the speed graph visibility */
    private final C295 f2259 = new C295("Show Speed Graph", true);
    
    /** Setting to toggle separate graph positioning */
    private final C295 f2260 = new C295("Separate Graph", true);
    
    /** Draggable UI component for the main statistics panel */
    private final C336 f2261 = C359.INSTANCE.createDrag(this, "sessionstats", 5.0F, 150.0F);
    
    /** Draggable UI component for the motion/speed graph */
    private final C336 f2262 = C359.INSTANCE.createDrag(this, "motionGraph", 5.0F, 200.0F);
    
    /** Color management handler for the module */
    private final C411 f2263 = new C411();
    
    /** Width of the statistics panel */
    private float f2264;
    
    /** Height of the statistics panel */
    private float f2265;
    
    /** Shader for rendering the circular progress indicators */
    private final C449 f2266 = new C449("Tenacity/Shaders/circle-arc.frag");
    
    /** List storing speed data points for the graph */
    private final List<Float> f2267 = new ArrayList<>();

    /**
     * Constructs the Statistics module with default settings.
     * Initializes the module with the RENDER category and description.
     */
    public C370() {
        super("Statistics", C16.RENDER, "Displays statistics about your session");
        this.f2260.addParent(this.f2259, C381.BOOLEAN_CONDITION);
        this.addSettings(this.f2263.createModeSetting("Color Mode"), this.f2263.getColorSetting(), this.f2259, this.f2260);
    }

    /**
     * Handles shader-based rendering for the statistics panel.
     * Renders gradient backgrounds with bloom effects when enabled.
     * 
     * @param var1 The shader event containing bloom options
     */
    @Override
    public void onShaderEvent(C212 var1) {
        float var2 = this.f2261.getX();
        float var3 = this.f2261.getY();
        boolean var4 = this.f2259.isEnabled() && this.f2260.isEnabled();
        
        if (var1.getBloomOptions().getSetting("Statistics").isEnabled()) {
            C438.drawGradientRound(
                var2, var3, this.f2264, this.f2265, 6.0F, 
                this.f2263.getColor1(), this.f2263.getColor4(), 
                this.f2263.getColor2(), this.f2263.getColor3()
            );
            if (var4) {
                C438.drawGradientRound(
                    this.f2262.getX(),
                    this.f2262.getY(),
                    this.f2262.getWidth(),
                    this.f2262.getHeight(),
                    6.0F,
                    this.f2263.getColor1(),
                    this.f2263.getColor4(),
                    this.f2263.getColor2(),
                    this.f2263.getColor3()
                );
            }
        } else {
            C438.drawRound(var2, var3, this.f2264, this.f2265, 6.0F, Color.BLACK);
            if (var4) {
                C438.drawRound(this.f2262.getX(), this.f2262.getY(), this.f2262.getWidth(), this.f2262.getHeight(), 6.0F, Color.BLACK);
            }
        }
    }

    /**
     * Main rendering method for the statistics panel.
     * Draws all statistics, play time, speed graph, and handles layout.
     * 
     * @param var1 The render event
     */
    @Override
    public void onRender2DEvent(C435 var1) {
        float var2 = this.f2261.getX();
        float var3 = this.f2261.getY();
        boolean var4 = this.f2259.isEnabled() && !this.f2260.isEnabled();
        boolean var5 = this.f2259.isEnabled() && this.f2260.isEnabled();
        
        this.f2262.setWidth(var5 ? this.f2264 : 0.0F);
        this.f2262.setHeight(var5 ? 75.0F : 0.0F);
        this.f2264 = 145.0F;
        float var6 = this.f2258.size() * (tenacityBoldFont18.getHeight() + 6) + 26;
        this.f2265 = var6 + (var4 ? 75 : 0);
        this.f2261.setHeight(this.f2265);
        this.f2261.setWidth(this.f2264);
        this.f2263.setColorsForMode("Dark", C132.brighter(new Color(30, 30, 30), 0.65F));
        this.f2263.setColors();
        float var7 = this.f2263.getColorMode().is("Dark") ? 1.0F : 0.85F;
        
        C438.drawGradientRound(
            var2,
            var3,
            this.f2264,
            this.f2265,
            6.0F,
            C132.applyOpacity(this.f2263.getColor1(), var7),
            C132.applyOpacity(this.f2263.getColor4(), var7),
            C132.applyOpacity(this.f2263.getColor2(), var7),
            C132.applyOpacity(this.f2263.getColor3(), var7)
        );
        
        tenacityBoldFont22.drawString("Statistics", var2 + 5.0F, var3 + 2.0F, -1);
        float var8 = tenacityBoldFont22.getStringWidth("Statistics");
        C438.drawRound(var2 + 5.0F, var3 + 2.0F + tenacityBoldFont22.getHeight() + 1.0F, var8 - 0.5F, 1.0F, 0.5F, Color.white);
        
        this.f2258.put("Games Played", (double)gamesPlayed);
        this.f2258.put("K/D", deathCount == 0 ? killCount : C42.round((double)killCount / deathCount, 2));
        this.f2258.put("Kills", (double)killCount);
        
        int var9 = 0;
        for (Entry var11 : this.f2258.entrySet()) {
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

        float var18 = var2 + this.f2264 - (tenacityBoldFont20.getStringWidth("Play Time") + 6.0F);
        tenacityBoldFont20.drawString("Play Time", var2 + this.f2264 - (tenacityBoldFont20.getStringWidth("Play Time") + 5.0F), var3 + 4.0F, -1);
        float var19 = tenacityBoldFont20.getStringWidth("Play Time");
        C438.drawRound(
            var2 + this.f2264 - (tenacityBoldFont20.getStringWidth("Play Time") + 5.0F),
            var3 + 4.0F + tenacityBoldFont22.getHeight(),
            var19 - 0.5F,
            1.0F,
            0.5F,
            Color.white
        );
        
        int[] var20 = getPlayTime();
        float var21 = var3 + 4.0F + tenacityBoldFont22.getHeight() + 2.0F;
        this.m2279(var18 - 1.5F, var21, 40.0F, -2.0F, 1, C132.applyOpacity(Color.BLACK, 0.5F), 1.0F);
        int[] var15 = getPlayTime();
        boolean var16 = var20[0] % 2 == 0;
        float var17 = (var20[1] + var20[2] / 60.0F) / 60.0F;
        this.m2279(var18 - 1.5F, var21, 40.0F, 1.0F - var17, var16 ? 1 : -1, Color.WHITE, 0.05F);
        this.m2278(var18, var21 + (25.0F - tenacityFont16.getHeight() / 2.0F), 50.0F, var15);
        
        if (this.f2259.isEnabled()) {
            if (var5) {
                C438.drawGradientRound(
                    this.f2262.getX(),
                    this.f2262.getY(),
                    this.f2262.getWidth(),
                    this.f2262.getHeight(),
                    6.0F,
                    C132.applyOpacity(this.f2263.getColor1(), var7),
                    C132.applyOpacity(this.f2263.getColor4(), var7),
                    C132.applyOpacity(this.f2263.getColor2(), var7),
                    C132.applyOpacity(this.f2263.getColor3(), var7)
                );
                this.m2277(this.f2262.getX(), this.f2262.getY(), this.f2262.getWidth(), this.f2262.getHeight());
            } else {
                this.m2277(var2, var3 + this.f2265 - 75.0F, this.f2264, 75.0F);
            }
        }
    }

    /**
     * Handles motion events to track player speed for the graph.
     * 
     * @param var1 The motion event
     */
    @Override
    public void onMotionEvent(C108 var1) {
        if (var1.isPre()) {
            if (this.f2267.size() - 1 >= 100) {
                this.f2267.remove(0);
            }
            this.f2267.add(this.m2280());
        }
    }

    /**
     * Renders the speed graph with line visualization.
     * 
     * @param var1 X position of the graph
     * @param var2 Y position of the graph
     * @param var3 Width of the graph
     * @param var4 Height of the graph
     */
    private void m2277(float var1, float var2, float var3, float var4) {
        float var5 = var1 + 5.0F;
        tenacityBoldFont20.drawString("Speed", var5, var2 + 3.0F, -1);
        tenacityBoldFont20.getStringWidth("Speed");
        
        double var7 = this.f2267.stream().collect(Collectors.averagingDouble(var0 -> var0.doubleValue() * 50.0));
        var7 = Math.round(var7 * 100.0) / 100.0;
        String var9 = "Average: " + var7 + " BPS";
        tenacityFont18.drawString(var9, var1 + var3 - (tenacityFont18.getStringWidth(var9) + 5.0F), var2 + 3.5F, -1);
        
        float var10 = var4 - (tenacityBoldFont20.getHeight() + 16);
        float var11 = var3 - 10.0F;
        float var12 = var1 + 5.0F;
        float var13 = var2 + var4 - 5.0F;
        float var14 = 8 + tenacityBoldFont20.getHeight();
        
        C438.drawRound(var12 - 3.0F, var2 + var14, var11 + 6.0F, var4 - (var14 + 2.0F), 5.0F, C132.applyOpacity(Color.BLACK, 0.25F));
        
        GL11.glPushMatrix();
        C258.setup2DRendering();
        GL11.glEnable(2848);
        GL11.glHint(3154, 4354);
        GL11.glLineWidth(1.5F);
        GL11.glBegin(1);
        
        int var15 = 0;
        if (this.f2267.size() > 3) {
            for (float var17 : this.f2267) {
                if (var15 < this.f2267.size() - 1) {
                    C333.color(-1);
                    float var18 = var17 * var10;
                    float var19 = this.f2267.get(var15 + 1) * var10;
                    float var20 = var11 / (this.f2267.size() - 1);
                    GL11.glVertex2f(var12 + var15 * var20, var13 - Math.min(var18, var10));
                    GL11.glVertex2f(var12 + (var15 + 1) * var20, var13 - Math.min(var19, var10));
                    var15++;
                }
            }
        }

        GL11.glEnd();
        GL11.glDisable(2848);
        C258.end2DRendering();
        GL11.glPopMatrix();
    }

    /**
     * Renders the play time text in the statistics panel.
     * 
     * @param var1 X position
     * @param var2 Y position
     * @param var3 Width
     * @param var4 Array containing [hours, minutes, seconds]
     */
    private void m2278(float var1, float var2, float var3, int[] var4) {
        String var5 = (var4[2] < 10 ? "0" : "") + var4[2];
        String var6 = (var4[1] < 10 ? "0" : "") + var4[1];
        StringBuilder var7 = new StringBuilder(var5);
        if (var4[1] > 0 || var4[0] > 0) {
            var7.insert(0, var6 + ":");
        }
        if (var4[0] > 0) {
            var7.insert(0, var4[0] + ":");
        }
        tenacityFont16.drawCenteredString(var7.toString(), var1 - 1.5F + var3 / 2.0F, var2, -1);
    }

    /**
     * Renders a circular arc progress indicator using shaders.
     * 
     * @param var1 X position
     * @param var2 Y position
     * @param var3 Radius of the circle
     * @param var4 Progress value (0.0-1.0)
     * @param var5 Direction change flag
     * @param var6 Color of the arc
     * @param var7 Radial smoothness
     */
    private void m2279(float var1, float var2, float var3, float var4, int var5, Color var6, float var7) {
        C258.startBlend();
        this.f2266.init();
        this.f2266.setUniformf("radialSmoothness", var7);
        this.f2266.setUniformf("radius", var3);
        this.f2266.setUniformf("borderThickness", 1.0F);
        this.f2266.setUniformf("progress", var4);
        this.f2266.setUniformi("change", var5);
        this.f2266.setUniformf("color", var6.getRed() / 255.0F, var6.getGreen() / 255.0F, var6.getBlue() / 255.0F, var6.getAlpha() / 255.0F);
        
        float var9 = var3 + 10.0F;
        ScaledResolution var10 = new ScaledResolution(mc);
        this.f2266.setUniformf(
            "pos",
            (var1 + (var9 / 2.0F - (var3 + 1.0F) / 2.0F)) * var10.getScaleFactor(),
            Minecraft.getMinecraft().displayHeight
                - (var3 + 1.0F) * var10.getScaleFactor()
                - (var2 + (var9 / 2.0F - (var3 + 1.0F) / 2.0F)) * var10.getScaleFactor()
        );
        C449.drawQuads(var1, var2, var9, var9);
        this.f2266.unload();
        C258.endBlend();
    }

    /**
     * Calculates the current session play time.
     * 
     * @return Array containing [hours, minutes, seconds] of play time
     */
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

    /**
     * Calculates the total time elapsed in the current session.
     * 
     * @return Time in milliseconds since session start, or until end time
     */
    public static long getTimeDiff() {
        return (endTime == -1L ? System.currentTimeMillis() : endTime) - startTime;
    }

    /**
     * Resets all session statistics to their initial state.
     */
    public static void reset() {
        startTime = System.currentTimeMillis();
        endTime = -1L;
        gamesPlayed = 0;
        killCount = 0;
    }

    /**
     * Calculates the player's current speed in blocks per second.
     * 
     * @return The current speed value
     */
    private float m2280() {
        double var1 = Math.hypot(mc.thePlayer.posX - mc.thePlayer.prevPosX, mc.thePlayer.posZ - mc.thePlayer.prevPosZ) * mc.timer.timerSpeed * 20.0;
        return (float)var1 / 50.0F;
    }

    /**
     * Called when the module is enabled.
     * Clears the speed graph data.
     */
    @Override
    public void onEnable() {
        this.f2267.clear();
        super.onEnable();
    }
}