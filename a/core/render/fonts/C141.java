package a.core.render.fonts;

import com.google.gson.JsonObject;
import java.awt.Color;
import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.Minecraft;
import org.lwjgl.input.Keyboard;

public class C141 implements C292 {
   private float f798;
   private float f799;
   private float f800;
   private float f801;
   private float f802;
   private Color f803;
   private boolean f804;
   private int f805;
   private boolean f806 = true;
   private final C99 f807;
   private final List<C30> f808 = new ArrayList<>();
   private final C24 f809 = new C24();
   private final C119 f810;
   private final C148 f811 = new C324(250, 1.0);

   public C141(C119 var1) {
      this.f810 = var1;
      this.f807 = new C99(var1);
      C359.INSTANCE.getSideGui().getTooltips().add(this.f809);
      this.f808.add(new C30("E", "Download and add this script to local scripts"));
      this.f808.add(new C30("A", "Edit this script"));
   }

   @Override
   public void initGui() {
   }

   @Override
   public void keyTyped(char var1, int var2) {
   }

   @Override
   public void drawScreen(int var1, int var2) {
      Color var3 = C132.applyOpacity(Color.WHITE, this.f802);
      C438.drawRound(this.f798, this.f799, this.f800, this.f801, 5.0F, C132.tripleColor(37, this.f802));
      tenacityBoldFont26.drawString(this.f810.getName(), this.f798 + 3.0F, this.f799 + 3.0F, var3);
      float var4 = this.f804 ? 2.5F : 2.0F;
      tenacityFont16.drawString(this.f810.getAuthor(), this.f798 + 3.0F, this.f799 + var4 + tenacityBoldFont32.getHeight(), this.f803);
      tenacityFont16.drawString(
         C113.getLastEditedTime(this.f810.getLastUpdated()),
         this.f798 + 5.0F + tenacityFont16.getStringWidth(this.f810.getAuthor()),
         this.f799 + var4 + tenacityBoldFont32.getHeight(),
         C132.applyOpacity(var3, 0.5F)
      );
      boolean var5 = C165.isHovering(this.f798, this.f799, this.f800, this.f801, var1, var2);
      this.f811.setDirection(var5 ? C155.FORWARDS : C155.BACKWARDS);
      this.f811.setDuration(var5 ? 150 : 300);
      if (!this.f804) {
         tenacityFont16.drawWrappedText(
            this.f810.getDescription(),
            this.f798 + 3.0F,
            this.f799 + 6.0F + tenacityBoldFont32.getHeight() + tenacityFont16.getHeight(),
            C132.applyOpacity(var3.getRGB(), 0.5F + 0.5F * this.f811.getOutput().floatValue()),
            this.f800 - 12.0F,
            3.0F
         );
      }

      this.f807.setAlpha(this.getAlpha());
      this.f807.setX(this.f798 + this.f800 - (this.f807.getWidth() + 4.0F));
      this.f807.setY(this.f799 + 4.0F);
      this.f807.setAccentColor(this.getAccentColor());
      this.f807.drawScreen(var1, var2);
      float var6 = this.f804 ? 20.0F : 4.0F;
      float var7 = this.f804 ? 3.0F : 4.0F;
      int var8 = 0;

      for (C30 var10 : this.f808) {
         var10.setX(this.f798 + this.f800 - (var10.getWidth() + var6 + var8));
         var10.setY(this.f799 + this.getHeight() - (var10.getHeight() + var7));
         var10.setAlpha(this.getAlpha());
         var10.setIconFont(iconFont20);
         var10.setAccentColor(this.getAccentColor());
         var10.setClickAction(
            () -> {
               String var2x = var10.getIcon();
               switch (var2x) {
                  case "E":
                     JsonObject var4x = C299.getData(this.f810.getShareCode());
                     if (var4x == null) {
                        C432.post(C134.WARNING, "Error", "The online script was invalid!");
                        return;
                     }

                     String var5x = this.f810.getName();
                     String var6x = var4x.get("body").getAsString();
                     File var7x = new File(Minecraft.getMinecraft().mcDataDir + "/Tenacity/Scripts/" + var5x + ".js");
                     C92.runAsync(() -> this.downloadScriptToFile(var7x, var6x));
                     C359.INSTANCE.getSideGui().getTooltips().clear();
                     C359.INSTANCE.getSideGui().getScriptPanel().setRefresh(true);
                     break;
                  case "A":
                     C288 var8x = C359.INSTANCE.getSideGui().displayForm("Edit Script");
                     ((C126)var8x).setup(this.f810, true);
                     var8x.setUploadAction(
                        (var1xx, var2xx) -> C92.runAsync(
                           () -> {
                              C55 var3x = C359.INSTANCE
                                 .getScriptManager()
                                 .getScripts()
                                 .stream()
                                 .filter(var1xxxx -> var1xxxx.getFile().getName().equals(var1xx))
                                 .findFirst()
                                 .orElse(null);
                              if (var3x == null) {
                                 C432.post(C134.WARNING, "Error", "The script you are trying to upload does not exist!");
                              } else {
                                 String var4xx = C410.readFile(var3x.getFile());
                                 if (C299.updateData(this.f810.getShareCode(), var2xx, var4xx, true)) {
                                    C432.post(C134.SUCCESS, "Success", "Script updated successfully!");
                                 } else {
                                    C432.post(C134.DISABLE, "Error", "Error updating script!");
                                 }

                                 C359.INSTANCE.getCloudDataManager().refreshData();
                              }
                           }
                        )
                     );
               }
            }
         );
         if (var10.getIcon().equals("A")) {
            if (this.f810.isOwnership()) {
               var10.drawScreen(var1, var2);
            } else {
               var10.setClickable(false);
            }
         } else {
            var10.drawScreen(var1, var2);
         }

         var8 = (int)(var8 + (var10.getWidth() + 8.0F));
      }

      this.f809.setTip("§a" + "Share Code§r: " + this.f810.getShareCode() + "\n");
      this.f809.setAdditionalInformation(this.f804 ? "§a" + "Description§r: " + this.f810.getDescription() : null);
      boolean var13 = C165.isHovering(
         this.getX() + 3.0F,
         this.getY() + this.getHeight() - (tenacityFont14.getHeight() + 3),
         iconFont20.getStringWidth("m") + 2.0F + tenacityFont14.getStringWidth("Hover for more information"),
         tenacityFont14.getHeight() + 3,
         var1,
         var2
      );
      this.f809.setHovering(var13);
      C148 var11 = this.f809.getFadeInAnimation();
      float var12 = 0.65F * var11.getOutput().floatValue();
      iconFont16.drawString("m", this.getX() + 3.0F, this.getY() + this.getHeight() - (iconFont16.getHeight() + 3), C132.applyOpacity(var3, 0.35F + var12));
      tenacityFont14.drawString(
         "Hover for more information",
         this.getX() + 5.0F + iconFont16.getStringWidth("m"),
         this.getY() + this.getHeight() - (tenacityFont14.getHeight() + 3),
         C132.applyOpacity(var3, 0.35F + var12)
      );
   }

   @Override
   public void mouseClicked(int var1, int var2, int var3) {
      if (this.f806) {
         if (var3 == 0 && this.f809.isHovering() && Keyboard.isKeyDown(42)) {
            C250.copy(this.f810.getShareCode());
            C432.post(C134.SUCCESS, "Success", "Script share-code copied to clipboard!");
            return;
         }

         this.f807.mouseClicked(var1, var2, var3);
         this.f808.forEach(var3x -> var3x.mouseClicked(var1, var2, var3));
      }
   }

   @Override
   public void mouseReleased(int var1, int var2, int var3) {
   }

   public void downloadScriptToFile(File var1, String var2) {
      try {
         Files.write(var1.toPath(), var2.getBytes(StandardCharsets.UTF_8));
         C432.post(C134.SUCCESS, "Success", "Script downloaded to " + var1.getPath(), 7.0F);
      } catch (IOException var4) {
         var4.printStackTrace();
         C432.post(C134.DISABLE, "Error", "Could not download script to " + var1.getAbsolutePath(), 7.0F);
      }
   }

   public float getX() {
      return this.f798;
   }

   public float getY() {
      return this.f799;
   }

   public float getWidth() {
      return this.f800;
   }

   public float getHeight() {
      return this.f801;
   }

   public float getAlpha() {
      return this.f802;
   }

   public Color getAccentColor() {
      return this.f803;
   }

   public boolean isCompact() {
      return this.f804;
   }

   public int getSearchScore() {
      return this.f805;
   }

   public boolean isClickable() {
      return this.f806;
   }

   public C99 getVoteRect() {
      return this.f807;
   }

   public List<C30> getIconButtons() {
      return this.f808;
   }

   public C24 getHoverInformation() {
      return this.f809;
   }

   public C119 getScript() {
      return this.f810;
   }

   public C148 getHoverAnimation() {
      return this.f811;
   }

   public void setX(float var1) {
      this.f798 = var1;
   }

   public void setY(float var1) {
      this.f799 = var1;
   }

   public void setWidth(float var1) {
      this.f800 = var1;
   }

   public void setHeight(float var1) {
      this.f801 = var1;
   }

   public void setAlpha(float var1) {
      this.f802 = var1;
   }

   public void setAccentColor(Color var1) {
      this.f803 = var1;
   }

   public void setCompact(boolean var1) {
      this.f804 = var1;
   }

   public void setSearchScore(int var1) {
      this.f805 = var1;
   }

   public void setClickable(boolean var1) {
      this.f806 = var1;
   }
}
