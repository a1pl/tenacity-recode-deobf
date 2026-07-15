package a.core.render.colors;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import java.awt.Color;
import java.util.List;
import net.minecraft.client.gui.ScaledResolution;

public class C336 implements C387 {
   @Expose
   @SerializedName("x")
   private float xPos;
   @Expose
   @SerializedName("y")
   private float yPos;
   public float initialXVal;
   public float initialYVal;
   private float f2076;
   private float f2077;
   private float f2078;
   private float f2079;
   private boolean f2080;
   private float f2081;
   private float f2082;
   @Expose
   @SerializedName("name")
   private String name;
   private final C72 f2083;
   public C148 hoverAnimation = new C324(250, 1.0, C155.BACKWARDS);
   private String f2084;

   public C336(C72 var1, String var2, float var3, float var4) {
      this.f2083 = var1;
      this.name = var2;
      this.xPos = var3;
      this.yPos = var4;
      this.initialXVal = var3;
      this.initialYVal = var4;
   }

   public C72 getModule() {
      return this.f2083;
   }

   public String getName() {
      return this.name;
   }

   public float getWidth() {
      return this.f2081;
   }

   public void setWidth(float var1) {
      this.f2081 = var1;
   }

   public float getHeight() {
      return this.f2082;
   }

   public void setHeight(float var1) {
      this.f2082 = var1;
   }

   public float getX() {
      return this.xPos;
   }

   public void setX(float var1) {
      this.xPos = var1;
   }

   public float getY() {
      return this.yPos;
   }

   public void setY(float var1) {
      this.yPos = var1;
   }

   public final void onDraw(int var1, int var2) {
      boolean var3 = C424.isHovering(this.xPos, this.yPos, this.f2081, this.f2082, var1, var2);
      if (this.f2080) {
         this.xPos = var1 - this.f2076;
         this.yPos = var2 - this.f2077;
      }

      this.hoverAnimation.setDirection(var3 ? C155.FORWARDS : C155.BACKWARDS);
      if (!this.hoverAnimation.isDone() || this.hoverAnimation.finished(C155.FORWARDS)) {
         C438.drawRoundOutline(
            this.xPos - 4.0F,
            this.yPos - 4.0F,
            this.f2081 + 8.0F,
            this.f2082 + 8.0F,
            10.0F,
            2.0F,
            C132.applyOpacity(Color.WHITE, 0.0F),
            C132.applyOpacity(Color.WHITE, this.hoverAnimation.getOutput().floatValue())
         );
      }
   }

   public final void onDrawArraylist(C457 var1, int var2, int var3) {
      ScaledResolution var4 = C333.getScaledResolution();
      List var5 = C359.INSTANCE.getModuleCollection().getArraylistModules(var1, var1.modules);
      String var6 = this.m2092(var1);
      this.f2081 = (float)C42.roundToHalf(var1.font.getStringWidth(var6) + 5.0F);
      this.f2082 = (float)C42.roundToHalf((var1.height.getValue() + 1.0) * var5.size());
      float var7 = var1.font.getStringWidth(var6);
      float var8 = var4.getScaledWidth() - (var7 + 8.0F + this.xPos);
      if (var4.getScaledWidth() - this.xPos <= var4.getScaledWidth() / 2.0F) {
         var8 += var7 - 2.0F;
      }

      boolean var9 = C424.isHovering(var8, this.yPos - 8.0F, this.f2081 + 20.0F, this.f2082 + 16.0F, var2, var3);
      if (this.f2080) {
         this.xPos = -(var2 - this.f2076);
         this.yPos = var3 - this.f2077;
      }

      this.hoverAnimation.setDirection(var9 ? C155.FORWARDS : C155.BACKWARDS);
      if (!this.hoverAnimation.isDone() || this.hoverAnimation.finished(C155.FORWARDS)) {
         C438.drawRoundOutline(
            var8,
            this.yPos - 8.0F,
            this.f2081 + 20.0F,
            this.f2082 + 16.0F,
            10.0F,
            2.0F,
            C132.applyOpacity(Color.BLACK, 0.0F * this.hoverAnimation.getOutput().floatValue()),
            C132.applyOpacity(Color.WHITE, this.hoverAnimation.getOutput().floatValue())
         );
      }
   }

   public final void onClick(int var1, int var2, int var3) {
      boolean var4 = C424.isHovering(this.xPos, this.yPos, this.f2081, this.f2082, var1, var2);
      if (var3 == 0 && var4) {
         this.f2080 = true;
         this.f2078 = this.xPos;
         this.f2079 = this.yPos;
         this.f2076 = (int)(var1 - this.xPos);
         this.f2077 = (int)(var2 - this.yPos);
      }
   }

   public final void onClickArraylist(C457 var1, int var2, int var3, int var4) {
      ScaledResolution var5 = C333.getScaledResolution();
      String var6 = this.m2092(var1);
      float var7 = var1.font.getStringWidth(var6);
      float var8 = var5.getScaledWidth() - (var7 + 8.0F + this.xPos);
      if (var5.getScaledWidth() - this.xPos <= var5.getScaledWidth() / 2.0F) {
         var8 += var7 - 2.0F;
      }

      boolean var9 = C424.isHovering(var8, this.yPos - 8.0F, this.f2081 + 20.0F, this.f2082 + 16.0F, var2, var3);
      if (var4 == 0 && var9) {
         this.f2080 = true;
         this.f2078 = this.xPos;
         this.f2079 = this.yPos;
         this.f2076 = (int)(var2 + this.xPos);
         this.f2077 = (int)(var3 - this.yPos);
      }
   }

   public final void onRelease(int var1) {
      if (var1 == 0 && this.f2080) {
         this.f2080 = false;
         if (this.xPos != this.f2078 || this.yPos != this.f2079) {
            C321.markDirty();
         }
      }
   }

   private String m2092(C457 var1) {
      return var1.longest;
   }
}
