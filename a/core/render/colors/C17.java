package a.core.render.colors;

import java.awt.Color;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.MathHelper;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.opengl.GL11;

/**
 * Wing model renderer for player entities.
 * Renders animated wings with customizable colors and scaling.
 */
public class C17 extends ModelBase {
    
    // ============ CONSTANTS ============
    private static final String WING_BONE = "bone";
    private static final String WING_SKIN = "skin";
    private static final float MODEL_SCALE = 0.0625F;
    private static final float ROTATION_SPEED = 1500.0F; // milliseconds for full cycle
    private static final float WING_ANGLE_X = -1.4F;
    private static final float WING_ANGLE_Y = 0.35F;
    private static final float WING_ANGLE_Z = 0.35F;
    private static final float WINGTIP_ANGLE_Z_MULTIPLIER = 0.75F;
    private static final float SNEAK_TRANSLATION = 0.125;
    private static final float DEFAULT_Y_TRANSLATION = -1.25;
    private static final float CUSTOM_Y_TRANSLATION = -0.65;
    
    // ============ FIELDS ============
    
    /** Texture resource for the wings */
    private final ResourceLocation wingTexture = new ResourceLocation("Tenacity/Models/wings.png");
    
    /** Main wing model (the larger wing section) */
    private final ModelRenderer mainWing;
    
    /** Wingtip model (the smaller end section) - child of mainWing */
    private final ModelRenderer wingtip;

    // ============ CONSTRUCTOR ============
    
    public C17() {
        // Set texture offsets for each part
        this.setTextureOffset("wing.bone", 0, 0);
        this.setTextureOffset("wing.skin", -10, 8);
        this.setTextureOffset("wingtip.bone", 0, 5);
        this.setTextureOffset("wingtip.skin", -10, 18);
        
        // Initialize main wing
        mainWing = new ModelRenderer(this, "wing");
        mainWing.setTextureSize(30, 30);
        mainWing.setRotationPoint(-2.0F, 0.0F, 0.0F);
        mainWing.addBox("bone", -10.0F, -1.0F, -1.0F, 10, 2, 2);
        mainWing.addBox("skin", -10.0F, 0.0F, 0.5F, 10, 0, 10);
        
        // Initialize wingtip (child of main wing)
        wingtip = new ModelRenderer(this, "wingtip");
        wingtip.setTextureSize(30, 30);
        wingtip.setRotationPoint(-10.0F, 0.0F, 0.0F);
        wingtip.addBox("bone", -10.0F, -0.5F, -0.5F, 10, 1, 1);
        wingtip.addBox("skin", -10.0F, 0.0F, 0.5F, 10, 0, 10);
        
        // Attach wingtip to main wing
        mainWing.addChild(wingtip);
    }

    // ============ MAIN RENDER METHOD ============
    
    /**
     * Renders animated wings on a player entity.
     * 
     * @param player The player entity to render wings on
     * @param partialTicks Interpolation value between ticks (0-1)
     * @param scale The scale/size of the wings
     * @param color The color to render the wings in
     */
    public void renderWings(EntityPlayer player, float partialTicks, double scale, Color color) {
        // Calculate the interpolated yaw angle
        float interpolatedYaw = calculateInterpolatedYaw(
            MathHelper.wrapAngleTo180_float(player.prevRenderYawOffset),
            MathHelper.wrapAngleTo180_float(player.renderYawOffset),
            partialTicks
        );
        
        GL11.glPushMatrix();
        
        // Apply scaling
        GL11.glScaled(-scale, -scale, scale);
        
        // Apply rotation based on player's facing direction
        GL11.glRotated(interpolatedYaw + 180.0, 0.0, 1.0, 0.0);
        
        // Apply vertical positioning
        double yTranslation = C366.enabled ? CUSTOM_Y_TRANSLATION : DEFAULT_Y_TRANSLATION / scale;
        GL11.glTranslated(0.0, yTranslation, 0.0);
        
        // Apply forward/backward positioning
        GL11.glTranslated(0.0, 0.0, 0.2 / scale);
        
        // Adjust for sneaking
        if (player.isSneaking()) {
            GL11.glTranslated(0.0, SNEAK_TRANSLATION / scale, 0.0);
        }
        
        // Apply color
        C333.color(color.getRGB());
        
        // Bind wing texture
        Minecraft.getMinecraft().getTextureManager().bindTexture(wingTexture);
        
        // Render both wings (left and right)
        renderWingPair();
        
        // Cleanup
        GL11.glColor3f(1.0F, 1.0F, 1.0F);
        GL11.glPopMatrix();
    }
    
    // ============ WING RENDERING ============
    
    /**
     * Renders a pair of wings (left and right) with animation.
     * Uses face culling for proper rendering on both sides.
     */
    private void renderWingPair() {
        // Calculate animation phase (0 to 2PI over time)
        float animationPhase = (float)(System.currentTimeMillis() % (long)ROTATION_SPEED) 
            / ROTATION_SPEED * MathHelper.PI * 2.0F;
        
        for (int wingSide = 0; wingSide < 2; wingSide++) {
            GL11.glEnable(GL11.GL_CULL_FACE);
            
            // Animate wing movement
            applyWingAnimation(animationPhase);
            
            // Render the wing
            mainWing.render(MODEL_SCALE);
            
            // Flip horizontally for the other wing
            GL11.glScalef(-1.0F, 1.0F, 1.0F);
            
            // Change culling direction for the second wing
            if (wingSide == 0) {
                GL11.glCullFace(GL11.GL_FRONT);
            }
        }
        
        // Reset culling
        GL11.glCullFace(GL11.GL_BACK);
        GL11.glDisable(GL11.GL_CULL_FACE);
    }
    
    /**
     * Applies the current wing animation based on time.
     * Creates a flapping motion with wingtip bending.
     */
    private void applyWingAnimation(float animationPhase) {
        // Main wing flapping motion
        float flapAngle = (float)Math.cos(animationPhase) * 0.2F;
        mainWing.rotateAngleX = WING_ANGLE_X - flapAngle;
        mainWing.rotateAngleY = WING_ANGLE_Y + (float)Math.sin(animationPhase) * 0.4F;
        mainWing.rotateAngleZ = WING_ANGLE_Z;
        
        // Wingtip bending motion (slightly offset and dampened)
        float tipBend = ((float)(Math.sin(animationPhase + 2.0F) + 0.5)) * WINGTIP_ANGLE_Z_MULTIPLIER;
        wingtip.rotateAngleZ = -tipBend;
    }

    // ============ UTILITY METHODS ============
    
    /**
     * Calculates the interpolated yaw angle between previous and current render yaw.
     * Ensures the result is in the range [0, 360).
     */
    private float calculateInterpolatedYaw(float prevYaw, float currentYaw, float partialTicks) {
        float interpolated = (prevYaw + (currentYaw - prevYaw) * partialTicks) % 360.0F;
        
        // Normalize to [0, 360)
        if (interpolated < 0.0F) {
            interpolated += 360.0F;
        }
        
        return interpolated;
    }
}