package a.core.render.fonts;

import java.awt.Color;

public class C99 implements C292 {
   private final C311 f573 = new C311();
   private final C35 f574;
   private float f575;
   private float f576;
   private float f577;
   private float f578;
   private float f579;
   private Color f580;
   private final C30 f581 = new C30("v");
   private final C30 f582 = new C30("x");
   private int f583;
   private C148 f584;

   public C99(C35 var1) {
      this.f574 = var1;
   }

   @Override
   public void initGui() {
   }

   @Override
   public void keyTyped(char var1, int var2) {
   }

   @Override
   public void drawScreen(int var1, int var2) {
      if (this.f574.getVotes() != null) {
         int var3 = this.f574.getVotes().getTotalVotes();
         this.f577 = 11 + (var3 < 100 && var3 > -100 ? 0 : 5) + (var3 < 1000 && var3 > -1000 ? 0 : 5);
         this.f578 = 30.0F;
         C438.drawRound(this.f575, this.f576, this.f577, this.f578, 4.0F, C132.tripleColor(27, this.f579));
         Color var4 = new Color(191, 191, 191);
         Color var5 = C359.INSTANCE.getSideGui().getGreenEnabledColor();
         Color var6 = new Color(209, 56, 56);
         this.f581.setX(this.f575 + this.f577 / 2.0F - this.f581.getWidth() / 2.0F);
         this.f581.setY(this.f576 + 4.0F);
         this.f581.setAlpha(this.f579);
         this.f581.setAccentColor(var5);
         this.f581.setClickAction(() -> {
            if (this.f573.hasTimeElapsed(300L, true)) {
               C92.runAsync(() -> C299.vote(C22.UP, this.f574));
            }
         });
         this.f581.setIcon(this.f574.isUpvoted() ? "w" : "v");
         this.f581.setTextColor(this.f574.isUpvoted() ? var5 : var4);
         this.f581.drawScreen(var1, var2);
         this.f582.setX(this.f575 + this.f577 / 2.0F - this.f582.getWidth() / 2.0F);
         this.f582.setY(this.f576 + this.f578 - (this.f582.getHeight() + 3.0F));
         this.f582.setAlpha(this.f579);
         this.f582.setAccentColor(var6);
         this.f582.setClickAction(() -> {
            if (this.f573.hasTimeElapsed(300L, true)) {
               C92.runAsync(() -> C299.vote(C22.DOWN, this.f574));
            }
         });
         this.f582.setIcon(this.f574.isDownvoted() ? "y" : "x");
         this.f582.setTextColor(this.f574.isDownvoted() ? var6 : var4);
         this.f582.drawScreen(var1, var2);
         Color var7 = Color.WHITE;
         if (this.f574.isUpvoted()) {
            var7 = var5;
         } else if (this.f574.isDownvoted()) {
            var7 = var6;
         }

         C333.scissorStart(
            this.f575, this.f576 + this.f578 / 2.0F - (tenacityBoldFont16.getHeight() / 2.0F + 1.5), this.f577, tenacityBoldFont16.getHeight() + 3
         );
         this.drawAnimatedVote(var3, var7);
         C333.scissorEnd();
      }
   }

   @Override
   public void mouseClicked(int var1, int var2, int var3) {
      if (this.f574.getVotes() != null) {
         this.f581.mouseClicked(var1, var2, var3);
         this.f582.mouseClicked(var1, var2, var3);
      }
   }

   @Override
   public void mouseReleased(int var1, int var2, int var3) {
   }

   public void drawAnimatedVote(int var1, Color var2) {
      if (this.f583 != var1) {
         int var3 = var1 - this.f583;
         if (var3 > 50 || var3 < -50) {
            this.f583 = var1;
            return;
         }

         if (this.f584 == null) {
            this.f584 = new C324(Math.min(500, 200 * Math.abs(var3)), var3 * (tenacityBoldFont16.getHeight() + 3));
         }

         float var4 = this.f584.getOutput().floatValue();
         int var5 = 0;
         if (var3 > 0) {
            for (int var9 = this.f583; var9 < var1 + 1; var9++) {
               int var10 = var5 * (tenacityBoldFont16.getHeight() + 3);
               float var11 = this.f576 + tenacityBoldFont16.getMiddleOfBox(this.f578) + var10;
               tenacityBoldFont16.drawCenteredString(String.valueOf(var9), this.f575 + this.f577 / 2.0F, var11 - var4, C132.applyOpacity(var2, this.f579));
               var5++;
            }
         } else {
            for (int var6 = this.f583; var6 > var1 - 1; var6--) {
               int var7 = var5 * (tenacityBoldFont16.getHeight() + 3);
               float var8 = this.f576 + tenacityBoldFont16.getMiddleOfBox(this.f578) - var7;
               tenacityBoldFont16.drawCenteredString(String.valueOf(var6), this.f575 + this.f577 / 2.0F, var8 - var4, C132.applyOpacity(var2, this.f579));
               var5++;
            }
         }

         if (this.f584.isDone()) {
            this.f583 = var1;
            this.f584 = null;
         }
      } else {
         tenacityBoldFont16.drawCenteredString(
            String.valueOf(var1), this.f575 + this.f577 / 2.0F, this.f576 + tenacityBoldFont16.getMiddleOfBox(this.f578), C132.applyOpacity(var2, this.f579)
         );
      }
   }

   public void setX(float var1) {
      this.f575 = var1;
   }

   public void setY(float var1) {
      this.f576 = var1;
   }

   public void setWidth(float var1) {
      this.f577 = var1;
   }

   public void setHeight(float var1) {
      this.f578 = var1;
   }

   public void setAlpha(float var1) {
      this.f579 = var1;
   }

   public void setAccentColor(Color var1) {
      this.f580 = var1;
   }

   public void setLastVote(int var1) {
      this.f583 = var1;
   }

   public void setVoteAnimation(C148 var1) {
      this.f584 = var1;
   }

   public C311 getTimer() {
      return this.f573;
   }

   public C35 getCloudData() {
      return this.f574;
   }

   public float getX() {
      return this.f575;
   }

   public float getY() {
      return this.f576;
   }

   public float getWidth() {
      return this.f577;
   }

   public float getHeight() {
      return this.f578;
   }

   public float getAlpha() {
      return this.f579;
   }

   public Color getAccentColor() {
      return this.f580;
   }

   public C30 getUpvoteButton() {
      return this.f581;
   }

   public C30 getDownvoteButton() {
      return this.f582;
   }

   public int getLastVote() {
      return this.f583;
   }

   public C148 getVoteAnimation() {
      return this.f584;
   }
}
