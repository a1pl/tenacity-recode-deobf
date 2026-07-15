package a.core.render.fonts;

public class C24 implements C292 {
   private boolean f97 = false;
   private boolean f98 = true;
   private final C148 f99 = new C324(250, 1.0).setDirection(C155.BACKWARDS);
   private String f100;
   private String f101;
   private float f102 = 150.0F;
   private float f103 = 40.0F;

   public C24(String var1) {
      this.f100 = var1;
   }

   public C24() {
   }

   @Override
   public void initGui() {
   }

   @Override
   public void keyTyped(char var1, int var2) {
   }

   @Override
   public void drawScreen(int var1, int var2) {
      this.f99.setDirection(this.f97 ? C155.FORWARDS : C155.BACKWARDS);
      float var3 = var1 - 2;
      float var4 = var2 + 13;
      float var5 = this.f99.getOutput().floatValue();
      if (this.f100 != null && !this.f99.finished(C155.BACKWARDS)) {
         if (this.f100.contains("\n")) {
            C333.scissorStart(var3 - 1.5F, var4 - 1.5F, (this.f102 + 4.0F) * var5, this.f103 + 4.0F);
            C438.drawRound(var3 - 0.75F, var4 - 0.75F, this.f102 + 1.5F, this.f103 + 1.5F, 3.0F, C132.tripleColor(45, var5));
            C438.drawRound(var3, var4, this.f102, this.f103, 2.5F, C132.applyOpacity(C132.tripleColor(15), var5));
            C357 var6 = tenacityFont14.drawNewLineText(this.f100, var3 + 2.0F, var4 + 2.0F, C132.applyOpacity(-1, var5), 3.0F);
            float var7 = 0.0F;
            if (this.f101 != null) {
               var7 = tenacityFont14.drawWrappedText(
                  this.f101, var3 + 2.0F, var4 + 1.5F + (Float)var6.getSecond(), C132.applyOpacity(-1, var5), this.f102, 3.0F
               );
            }

            C333.scissorEnd();
            if (this.f101 != null) {
               this.f102 = Math.max(150.0F, (Float)var6.getFirst() + 4.0F);
            } else {
               this.f102 = (Float)var6.getFirst() + 4.0F;
            }

            this.f103 = (Float)var6.getSecond() + var7;
         } else {
            this.f102 = tenacityFont14.getStringWidth(this.f100) + 4.0F;
            this.f103 = tenacityFont14.getHeight() + 2;
            C333.scissorStart(var3 - 1.5F, var4 - 1.5F, (this.f102 + 4.0F) * var5, this.f103 + 4.0F);
            if (this.f98) {
               C438.drawRound(var3 - 0.75F, var4 - 0.75F, this.f102 + 1.5F, this.f103 + 1.5F, 3.0F, C132.tripleColor(45, var5));
               C438.drawRound(var3, var4, this.f102, this.f103, 2.5F, C132.applyOpacity(C132.tripleColor(15), var5));
            } else {
               C333.drawBorderedRect(var3, var4, this.f102, this.f103, 1.0F, C132.tripleColor(15, var5).getRGB(), C132.tripleColor(45, var5).getRGB());
            }

            tenacityFont14.drawCenteredString(this.f100, var3 + this.f102 / 2.0F, var4 + tenacityFont14.getMiddleOfBox(this.f103), C132.applyOpacity(-1, var5));
            C333.scissorEnd();
         }
      }
   }

   @Override
   public void mouseClicked(int var1, int var2, int var3) {
   }

   @Override
   public void mouseReleased(int var1, int var2, int var3) {
   }

   public void setTip(String var1) {
      this.f100 = var1;
   }

   public void setAdditionalInformation(String var1) {
      this.f101 = var1;
   }

   public void setHovering(boolean var1) {
      this.f97 = var1;
   }

   public boolean isHovering() {
      return this.f97;
   }

   public void setRound(boolean var1) {
      this.f98 = var1;
   }

   public C148 getFadeInAnimation() {
      return this.f99;
   }
}
