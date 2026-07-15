package net.optifine.shaders;

import java.nio.IntBuffer;
import java.util.Arrays;
import net.optifine.render.GlAlphaState;
import net.optifine.render.GlBlendState;
import net.optifine.shaders.config.RenderScale;

public class Program {
   private final int index;
   private final String name;
   private final ProgramStage programStage;
   private final Program programBackup;
   private GlAlphaState alphaState;
   private GlBlendState blendState;
   private RenderScale renderScale;
   private final Boolean[] buffersFlip = new Boolean[8];
   private int id;
   private int ref;
   private String drawBufSettings;
   private IntBuffer drawBuffers;
   private IntBuffer drawBuffersBuffer;
   private int compositeMipmapSetting;
   private int countInstances;
   private final boolean[] toggleColorTextures = new boolean[8];

   public Program(int var1, String var2, ProgramStage var3, Program var4) {
      this.index = var1;
      this.name = var2;
      this.programStage = var3;
      this.programBackup = var4;
   }

   public Program(int var1, String var2, ProgramStage var3, boolean var4) {
      this.index = var1;
      this.name = var2;
      this.programStage = var3;
      this.programBackup = var4 ? this : null;
   }

   public void resetProperties() {
      this.alphaState = null;
      this.blendState = null;
      this.renderScale = null;
      Arrays.fill(this.buffersFlip, null);
   }

   public void resetId() {
      this.id = 0;
      this.ref = 0;
   }

   public void resetConfiguration() {
      this.drawBufSettings = null;
      this.compositeMipmapSetting = 0;
      this.countInstances = 0;
      if (this.drawBuffersBuffer == null) {
         this.drawBuffersBuffer = Shaders.nextIntBuffer(8);
      }
   }

   public void copyFrom(Program var1) {
      this.id = var1.getId();
      this.alphaState = var1.getAlphaState();
      this.blendState = var1.getBlendState();
      this.renderScale = var1.getRenderScale();
      System.arraycopy(var1.getBuffersFlip(), 0, this.buffersFlip, 0, this.buffersFlip.length);
      this.drawBufSettings = var1.getDrawBufSettings();
      this.drawBuffers = var1.getDrawBuffers();
      this.compositeMipmapSetting = var1.getCompositeMipmapSetting();
      this.countInstances = var1.getCountInstances();
      System.arraycopy(var1.getToggleColorTextures(), 0, this.toggleColorTextures, 0, this.toggleColorTextures.length);
   }

   public int getIndex() {
      return this.index;
   }

   public String getName() {
      return this.name;
   }

   public ProgramStage getProgramStage() {
      return this.programStage;
   }

   public Program getProgramBackup() {
      return this.programBackup;
   }

   public int getId() {
      return this.id;
   }

   public int getRef() {
      return this.ref;
   }

   public String getDrawBufSettings() {
      return this.drawBufSettings;
   }

   public IntBuffer getDrawBuffers() {
      return this.drawBuffers;
   }

   public IntBuffer getDrawBuffersBuffer() {
      return this.drawBuffersBuffer;
   }

   public int getCompositeMipmapSetting() {
      return this.compositeMipmapSetting;
   }

   public int getCountInstances() {
      return this.countInstances;
   }

   public GlAlphaState getAlphaState() {
      return this.alphaState;
   }

   public GlBlendState getBlendState() {
      return this.blendState;
   }

   public RenderScale getRenderScale() {
      return this.renderScale;
   }

   public Boolean[] getBuffersFlip() {
      return this.buffersFlip;
   }

   public boolean[] getToggleColorTextures() {
      return this.toggleColorTextures;
   }

   public void setId(int var1) {
      this.id = var1;
   }

   public void setRef(int var1) {
      this.ref = var1;
   }

   public void setDrawBufSettings(String var1) {
      this.drawBufSettings = var1;
   }

   public void setDrawBuffers(IntBuffer var1) {
      this.drawBuffers = var1;
   }

   public void setCompositeMipmapSetting(int var1) {
      this.compositeMipmapSetting = var1;
   }

   public void setCountInstances(int var1) {
      this.countInstances = var1;
   }

   public void setAlphaState(GlAlphaState var1) {
      this.alphaState = var1;
   }

   public void setBlendState(GlBlendState var1) {
      this.blendState = var1;
   }

   public void setRenderScale(RenderScale var1) {
      this.renderScale = var1;
   }

   public String getRealProgramName() {
      if (this.id == 0) {
         return "none";
      } else {
         Program var1;
         for (var1 = this; var1.getRef() != this.id; var1 = var1.getProgramBackup()) {
            if (var1.getProgramBackup() == null || var1.getProgramBackup() == var1) {
               return "unknown";
            }
         }

         return var1.getName();
      }
   }

   @Override
   public String toString() {
      return "name: " + this.name + ", id: " + this.id + ", ref: " + this.ref + ", real: " + this.getRealProgramName();
   }
}
