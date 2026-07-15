package a.core.render.colors;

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

public class C203 extends C72 {
   private final C295 f1170 = new C295("Kawase Glow", false);
   private final C52 f1171 = new C52("Color Mode", "Sync", "Sync", "Random", "Custom");
   private final C214 f1172 = new C214("Entities", new C295("Players", true), new C295("Animals", true), new C295("Mobs", true), new C295("Chests", true));
   private final C96 f1173 = new C96("Player Color", C359.INSTANCE.getClientColor());
   private final C96 f1174 = new C96("Animal Color", C359.INSTANCE.getAlternateClientColor());
   private final C96 f1175 = new C96("Mob Color", Color.RED);
   private final C96 f1176 = new C96("Chest Color", Color.GREEN);
   private final C96 f1177 = new C96("Hurt Time Color", Color.RED);
   private final C60 f1178 = new C60("Radius", 4.0, 20.0, 2.0, 2.0);
   private final C60 f1179 = new C60("Iterations", 4.0, 10.0, 2.0, 1.0);
   private final C60 f1180 = new C60("Offset", 4.0, 10.0, 2.0, 1.0);
   private final C60 f1181 = new C60("Exposure", 2.2, 3.5, 0.5, 0.1);
   private final C295 f1182 = new C295("Seperate Texture", false);
   public static boolean renderNameTags = true;
   private final C449 f1183 = new C449("chams");
   private final C449 f1184 = new C449("Tenacity/Shaders/outline.frag");
   private final C449 f1185 = new C449("glow");
   private final C449 f1186 = new C449("kawaseDownBloom");
   private final C449 f1187 = new C449("kawaseUpGlow");
   public Framebuffer framebuffer;
   public Framebuffer outlineFrameBuffer;
   public Framebuffer glowFrameBuffer;
   public static boolean renderGlint = true;
   private final List<Entity> f1188 = new ArrayList<>();
   private final Map<Object, Color> f1189 = new HashMap<>();
   public static C148 fadeIn;
   private static int f1190;
   private static final List<Framebuffer> f1191 = new ArrayList<>();

   public C203() {
      super("GlowESP", C16.RENDER, "ESP that glows on players");
      this.f1173.addParent(this.f1171, var1 -> var1.is("Custom") && this.f1172.getSetting("Players").isEnabled());
      this.f1174.addParent(this.f1171, var1 -> var1.is("Custom") && this.f1172.getSetting("Animals").isEnabled());
      this.f1175.addParent(this.f1171, var1 -> var1.is("Custom") && this.f1172.getSetting("Mobs").isEnabled());
      this.f1176.addParent(this.f1171, var1 -> var1.is("Custom") && this.f1172.getSetting("Chests").isEnabled());
      this.f1178.addParent(this.f1170, C381.BOOLEAN_CONDITION.negate());
      this.f1179.addParent(this.f1170, C381.BOOLEAN_CONDITION);
      this.f1180.addParent(this.f1170, C381.BOOLEAN_CONDITION);
      this.addSettings(
         this.f1170,
         this.f1171,
         this.f1172,
         this.f1173,
         this.f1174,
         this.f1175,
         this.f1176,
         this.f1177,
         this.f1179,
         this.f1180,
         this.f1178,
         this.f1181,
         this.f1182
      );
   }

   @Override
   public void onWorldEvent(C102 var1) {
      this.f1189.clear();
   }

   @Override
   public void onEnable() {
      super.onEnable();
      this.f1189.clear();
      fadeIn = new C324(250, 1.0);
   }

   public void createFrameBuffers() {
      this.framebuffer = C333.createFrameBuffer(this.framebuffer);
      this.outlineFrameBuffer = C333.createFrameBuffer(this.outlineFrameBuffer);
   }

   @Override
   public void onRenderChestEvent(C33 var1) {
      if (this.f1172.getSetting("Chests").isEnabled() && this.framebuffer != null) {
         this.framebuffer.bindFramebuffer(false);
         this.f1183.init();
         this.f1183.setUniformi("textureIn", 0);
         Color var2 = this.m1021(var1.getEntity());
         C333.resetColor();
         this.f1183.setUniformf("color", var2.getRed() / 255.0F, var2.getGreen() / 255.0F, var2.getBlue() / 255.0F, 1.0F);
         var1.drawChest();
         this.f1183.unload();
         mc.getFramebuffer().bindFramebuffer(false);
      }
   }

   @Override
   public void onRenderModelEvent(C162 var1) {
      if (var1.isPost() && this.framebuffer != null) {
         if (!this.f1188.contains(var1.getEntity())) {
            return;
         }

         this.framebuffer.bindFramebuffer(false);
         this.f1183.init();
         this.f1183.setUniformi("textureIn", 0);
         Color var2 = this.m1021(var1.getEntity());
         this.f1183.setUniformf("color", var2.getRed() / 255.0F, var2.getGreen() / 255.0F, var2.getBlue() / 255.0F, 1.0F);
         C333.resetColor();
         GlStateManager.enableCull();
         renderGlint = false;
         var1.drawModel();
         var1.drawLayers();
         renderGlint = true;
         GlStateManager.disableCull();
         this.f1183.unload();
         mc.getFramebuffer().bindFramebuffer(false);
      }
   }

   @Override
   public void onRender2DEvent(C435 var1) {
      this.createFrameBuffers();
      this.collectEntities();
      new ScaledResolution(mc);
      if (this.framebuffer != null && this.outlineFrameBuffer != null && (this.f1172.getSetting("Chests").isEnabled() || this.f1188.size() > 0)) {
         C333.setAlphaLimit(0.0F);
         C258.startBlend();
         this.outlineFrameBuffer.framebufferClear();
         this.outlineFrameBuffer.bindFramebuffer(false);
         this.f1184.init();
         this.setupOutlineUniforms(0.0F, 1.0F);
         C333.bindTexture(this.framebuffer.framebufferTexture);
         C449.drawQuads();
         this.f1184.init();
         this.setupOutlineUniforms(1.0F, 0.0F);
         C333.bindTexture(this.framebuffer.framebufferTexture);
         C449.drawQuads();
         this.f1184.unload();
         this.outlineFrameBuffer.unbindFramebuffer();
         if (this.f1170.isEnabled()) {
            int var3 = this.f1180.getValue().intValue();
            if (f1191.isEmpty() || f1190 != 3 || this.framebuffer.framebufferWidth != mc.displayWidth || this.framebuffer.framebufferHeight != mc.displayHeight
               )
             {
               this.m1019(3.0F);
               f1190 = 3;
            }

            C333.setAlphaLimit(0.0F);
            GL11.glBlendFunc(1, 1);
            GL11.glClearColor(0.0F, 0.0F, 0.0F, 0.0F);
            m1020(f1191.get(1), this.outlineFrameBuffer.framebufferTexture, this.f1186, var3);

            for (int var5 = 1; var5 < 3; var5++) {
               m1020(f1191.get(var5 + 1), f1191.get(var5).framebufferTexture, this.f1186, var3);
            }

            for (int var7 = 3; var7 > 1; var7--) {
               m1020(f1191.get(var7 - 1), f1191.get(var7).framebufferTexture, this.f1187, var3);
            }

            Framebuffer var8 = f1191.get(0);
            var8.framebufferClear();
            var8.bindFramebuffer(false);
            this.f1187.init();
            this.f1187.setUniformf("offset", var3, var3);
            this.f1187.setUniformi("inTexture", 0);
            this.f1187.setUniformi("check", this.f1182.isEnabled() ? 1 : 0);
            this.f1187.setUniformf("lastPass", 1.0F);
            this.f1187.setUniformf("exposure", this.f1181.getValue().floatValue() * fadeIn.getOutput().floatValue());
            this.f1187.setUniformi("textureToCheck", 16);
            this.f1187.setUniformf("halfpixel", 1.0F / var8.framebufferWidth, 1.0F / var8.framebufferHeight);
            this.f1187.setUniformf("iResolution", var8.framebufferWidth, var8.framebufferHeight);
            GL13.glActiveTexture(34000);
            C333.bindTexture(this.framebuffer.framebufferTexture);
            GL13.glActiveTexture(33984);
            C333.bindTexture(f1191.get(1).framebufferTexture);
            C449.drawQuads();
            this.f1187.unload();
            GL11.glClearColor(0.0F, 0.0F, 0.0F, 0.0F);
            GL11.glBlendFunc(770, 771);
            this.framebuffer.framebufferClear();
            C333.resetColor();
            mc.getFramebuffer().bindFramebuffer(true);
            C333.bindTexture(f1191.get(0).framebufferTexture);
            C449.drawQuads();
            C333.setAlphaLimit(0.0F);
            GlStateManager.bindTexture(0);
         } else {
            if (!f1191.isEmpty()) {
               for (Framebuffer var4 : f1191) {
                  var4.deleteFramebuffer();
               }

               this.glowFrameBuffer = null;
               f1191.clear();
            }

            this.glowFrameBuffer = C333.createFrameBuffer(this.glowFrameBuffer);
            GL11.glClearColor(0.0F, 0.0F, 0.0F, 0.0F);
            this.glowFrameBuffer.framebufferClear();
            this.glowFrameBuffer.bindFramebuffer(false);
            this.f1185.init();
            this.setupGlowUniforms(1.0F, 0.0F);
            C333.bindTexture(this.outlineFrameBuffer.framebufferTexture);
            GL11.glBlendFunc(1, 1);
            C449.drawQuads();
            this.f1185.unload();
            mc.getFramebuffer().bindFramebuffer(false);
            GL11.glClearColor(0.0F, 0.0F, 0.0F, 0.0F);
            this.f1185.init();
            this.setupGlowUniforms(0.0F, 1.0F);
            if (this.f1182.isEnabled()) {
               GL13.glActiveTexture(34000);
               C333.bindTexture(this.framebuffer.framebufferTexture);
            }

            GL13.glActiveTexture(33984);
            C333.bindTexture(this.glowFrameBuffer.framebufferTexture);
            GL11.glBlendFunc(770, 771);
            C449.drawQuads();
            this.f1185.unload();
            this.framebuffer.framebufferClear();
            mc.getFramebuffer().bindFramebuffer(false);
         }
      }
   }

   private void m1019(float var1) {
      for (Framebuffer var3 : f1191) {
         var3.deleteFramebuffer();
      }

      f1191.clear();
      f1191.add(this.glowFrameBuffer = C333.createFrameBuffer(null));

      for (int var4 = 1; var4 <= var1; var4++) {
         Framebuffer var5 = new Framebuffer((int)(mc.displayWidth / Math.pow(2.0, var4)), (int)(mc.displayHeight / Math.pow(2.0, var4)), true);
         var5.setFramebufferFilter(9729);
         GlStateManager.bindTexture(var5.framebufferTexture);
         GL11.glTexParameteri(3553, 10242, 33648);
         GL11.glTexParameteri(3553, 10243, 33648);
         GlStateManager.bindTexture(0);
         f1191.add(var5);
      }
   }

   private static void m1020(Framebuffer var0, int var1, C449 var2, float var3) {
      var0.framebufferClear();
      var0.bindFramebuffer(false);
      var2.init();
      C333.bindTexture(var1);
      var2.setUniformf("offset", var3, var3);
      var2.setUniformi("inTexture", 0);
      var2.setUniformi("check", 0);
      var2.setUniformf("lastPass", 0.0F);
      var2.setUniformf("halfpixel", 1.0F / var0.framebufferWidth, 1.0F / var0.framebufferHeight);
      var2.setUniformf("iResolution", var0.framebufferWidth, var0.framebufferHeight);
      C449.drawQuads();
      var2.unload();
   }

   public void setupGlowUniforms(float var1, float var2) {
      this.f1185.setUniformi("texture", 0);
      if (this.f1182.isEnabled()) {
         this.f1185.setUniformi("textureToCheck", 16);
      }

      this.f1185.setUniformf("radius", this.f1178.getValue().floatValue());
      this.f1185.setUniformf("texelSize", 1.0F / mc.displayWidth, 1.0F / mc.displayHeight);
      this.f1185.setUniformf("direction", var1, var2);
      this.f1185.setUniformf("exposure", this.f1181.getValue().floatValue() * fadeIn.getOutput().floatValue());
      this.f1185.setUniformi("avoidTexture", this.f1182.isEnabled() ? 1 : 0);
      FloatBuffer var3 = BufferUtils.createFloatBuffer(256);

      for (int var4 = 1; var4 <= this.f1178.getValue().floatValue(); var4++) {
         var3.put(C42.calculateGaussianValue(var4, this.f1178.getValue().floatValue() / 2.0F));
      }

      ((Buffer)var3).rewind();
      GL20.glUniform1(this.f1185.getUniform("weights"), var3);
   }

   public void setupOutlineUniforms(float var1, float var2) {
      this.f1184.setUniformi("textureIn", 0);
      float var3 = this.f1170.isEnabled() ? this.f1179.getValue().floatValue() * 2.0F : this.f1178.getValue().floatValue() / 1.5F;
      this.f1184.setUniformf("radius", var3);
      this.f1184.setUniformf("texelSize", 1.0F / mc.displayWidth, 1.0F / mc.displayHeight);
      this.f1184.setUniformf("direction", var1, var2);
   }

   private Color m1021(Object var1) {
      Color var2 = Color.WHITE;
      String var3 = this.f1171.getMode();
      switch (var3) {
         case "Custom":
            if (var1 instanceof EntityPlayer) {
               var2 = this.f1173.getColor();
            }

            if (var1 instanceof EntityMob) {
               var2 = this.f1175.getColor();
            }

            if (var1 instanceof EntityAnimal) {
               var2 = this.f1174.getColor();
            }

            if (var1 instanceof TileEntityChest) {
               var2 = this.f1176.getColor();
            }
            break;
         case "Sync":
            C179 var5 = C296.getClientColors();
            if (C296.isRainbowTheme()) {
               var2 = (Color)var5.getFirst();
            } else {
               var2 = C132.interpolateColorsBackAndForth(15, 0, (Color)var5.getFirst(), (Color)var5.getSecond(), false);
            }
            break;
         case "Random":
            if (this.f1189.containsKey(var1)) {
               var2 = this.f1189.get(var1);
            } else {
               var2 = C132.getRandomColor();
               this.f1189.put(var1, var2);
            }
      }

      if (var1 instanceof EntityLivingBase) {
         EntityLivingBase var6 = (EntityLivingBase)var1;
         if (var6.hurtTime > 0) {
            var2 = C132.interpolateColorC(var2, this.f1177.getColor(), (float)Math.sin(var6.hurtTime * (Math.PI / 10)));
         }
      }

      return var2;
   }

   public void collectEntities() {
      this.f1188.clear();

      for (Entity var2 : mc.theWorld.getLoadedEntityList()) {
         if (C169.isInView(var2) && (var2 != mc.thePlayer || mc.gameSettings.thirdPersonView != 0)) {
            if (var2 instanceof EntityAnimal && this.f1172.getSetting("animals").isEnabled()) {
               this.f1188.add(var2);
            }

            if (var2 instanceof EntityPlayer && this.f1172.getSetting("players").isEnabled()) {
               this.f1188.add(var2);
            }

            if (var2 instanceof EntityMob && this.f1172.getSetting("mobs").isEnabled()) {
               this.f1188.add(var2);
            }
         }
      }
   }
}
