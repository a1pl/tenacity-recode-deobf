package a.modules.impl.render;

import java.awt.Color;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.attribute.BasicFileAttributes;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class C307 implements C292 {
   private float f1808;
   private float f1809;
   private float f1810;
   private float f1811;
   private float f1812;
   private Color f1813;
   private boolean f1814 = true;
   private boolean f1815 = false;
   private BasicFileAttributes f1816 = null;
   private final C24 f1817 = new C24();
   private final List<C30> f1818 = new ArrayList<>();
   private final C55 f1819;
   private final C148 f1820 = new C324(250, 1.0);

   public C307(C55 var1) {
      this.f1819 = var1;
      C359.INSTANCE.getSideGui().addTooltip(this.f1817);
      this.f1818.add(new C30("C", "Upload this script"));
      this.f1818.add(new C30("q", "Delete this script"));

      try {
         this.f1816 = Files.readAttributes(var1.getFile().toPath(), BasicFileAttributes.class);
      } catch (IOException var3) {
         var3.printStackTrace();
      }
   }

   @Override
   public void initGui() {
   }

   @Override
   public void keyTyped(char var1, int var2) {
   }

   @Override
   public void drawScreen(int var1, int var2) {
      Color var3 = C132.applyOpacity(Color.WHITE, this.f1812);
      C438.drawRound(this.f1808, this.f1809, this.f1810, this.f1811, 5.0F, C132.tripleColor(37, this.f1812));
      tenacityBoldFont26.drawString(this.f1819.getName(), this.f1808 + 3.0F, this.f1809 + 3.0F, var3);
      float var4 = this.f1815 ? 2.5F : 2.0F;
      tenacityFont16.drawString(this.f1819.getAuthor(), this.f1808 + 3.0F, this.f1809 + var4 + tenacityBoldFont32.getHeight(), this.f1813);
      if (this.f1816 != null) {
         tenacityFont16.drawString(
            C113.getLastEditedTime(String.valueOf(this.f1816.lastModifiedTime().toMillis() / 1000L)),
            this.f1808 + 5.0F + tenacityFont16.getStringWidth(this.f1819.getAuthor()),
            this.f1809 + var4 + tenacityBoldFont32.getHeight(),
            C132.applyOpacity(var3, 0.5F)
         );
      }

      boolean var5 = C165.isHovering(this.f1808, this.f1809, this.f1810, this.f1811, var1, var2);
      this.f1820.setDirection(var5 ? C155.FORWARDS : C155.BACKWARDS);
      this.f1820.setDuration(var5 ? 150 : 300);
      if (!this.f1815) {
         tenacityFont16.drawWrappedText(
            this.f1819.getDescription(),
            this.f1808 + 3.0F,
            this.f1809 + 6.0F + tenacityBoldFont32.getHeight() + tenacityFont16.getHeight(),
            C132.applyOpacity(var3.getRGB(), 0.5F + 0.5F * this.f1820.getOutput().floatValue()),
            this.f1810 - 12.0F,
            3.0F
         );
      }

      int var6 = 0;

      for (C30 var8 : this.f1818) {
         var8.setX(this.f1808 + this.f1810 - (var8.getWidth() + 4.0F + var6));
         var8.setY(this.f1809 + this.f1811 - (var8.getHeight() + 4.0F));
         var8.setAlpha(this.f1812);
         var8.setIconFont(iconFont20);
         if ("q".equals(var8.getIcon())) {
            var8.setAccentColor(new Color(209, 56, 56));
         } else {
            var8.setAccentColor(this.f1813);
         }

         var8.setClickAction(() -> {
            String var2x = var8.getIcon();
            switch (var2x) {
               case "C":
                  C288 var4x = C359.INSTANCE.getSideGui().displayForm("Upload Script");
                  var4x.setUploadAction((var1xx, var2xx) -> C92.runAsync(() -> {
                     boolean var3x = C359.INSTANCE.getScriptManager().processScriptData(this.f1819.getFile());
                     if (var3x) {
                        String var4xx = C410.readFile(this.f1819.getFile());
                        System.out.println(var4xx);
                        C299.postOnlineScript(var1xx, var2xx, var4xx);
                        C359.INSTANCE.getCloudDataManager().refreshData();
                     }
                  }));
                  break;
               case "q":
                  C250.deleteFile(this.f1819.getFile());
                  C359.INSTANCE.getSideGui().getTooltips().clear();
                  C359.INSTANCE.getSideGui().getScriptPanel().setRefresh(true);
            }
         });
         var8.drawScreen(var1, var2);
         var6 = (int)(var6 + (8.0F + var8.getWidth()));
      }

      if (this.f1816 != null) {
         this.f1817.setTip("§a" + "Last Modified§r: " + this.getCurrentTimeStamp(new Date(this.f1816.lastModifiedTime().toMillis())) + "\n");
         this.f1817.setAdditionalInformation(this.f1815 ? "§a" + "Description§r: " + this.f1819.getDescription() : null);
      }

      boolean var10 = C165.isHovering(
         this.getX() + 3.0F,
         this.getY() + this.getHeight() - (tenacityFont14.getHeight() + 3),
         iconFont20.getStringWidth("m") + 2.0F + tenacityFont14.getStringWidth("Hover for more information"),
         tenacityFont14.getHeight() + 3,
         var1,
         var2
      );
      this.f1817.setHovering(var10);
      C148 var11 = this.f1817.getFadeInAnimation();
      float var9 = 0.65F * var11.getOutput().floatValue();
      iconFont16.drawString("m", this.getX() + 3.0F, this.getY() + this.getHeight() - (iconFont16.getHeight() + 3), C132.applyOpacity(var3, 0.35F + var9));
      tenacityFont14.drawString(
         "Hover for more information",
         this.getX() + 5.0F + iconFont16.getStringWidth("m"),
         this.getY() + this.getHeight() - (tenacityFont14.getHeight() + 3),
         C132.applyOpacity(var3, 0.35F + var9)
      );
   }

   @Override
   public void mouseClicked(int var1, int var2, int var3) {
      if (this.f1814) {
         this.f1818.forEach(var3x -> var3x.mouseClicked(var1, var2, var3));
      }
   }

   @Override
   public void mouseReleased(int var1, int var2, int var3) {
   }

   public String getCurrentTimeStamp(Date var1) {
      SimpleDateFormat var2 = new SimpleDateFormat("MM/dd/yyyy");
      return var2.format(var1);
   }

   public float getX() {
      return this.f1808;
   }

   public float getY() {
      return this.f1809;
   }

   public float getWidth() {
      return this.f1810;
   }

   public float getHeight() {
      return this.f1811;
   }

   public float getAlpha() {
      return this.f1812;
   }

   public Color getAccentColor() {
      return this.f1813;
   }

   public boolean isClickable() {
      return this.f1814;
   }

   public boolean isCompact() {
      return this.f1815;
   }

   public BasicFileAttributes getBfa() {
      return this.f1816;
   }

   public C24 getHoverInformation() {
      return this.f1817;
   }

   public List<C30> getButtons() {
      return this.f1818;
   }

   public C55 getScript() {
      return this.f1819;
   }

   public C148 getHoverAnimation() {
      return this.f1820;
   }

   public void setX(float var1) {
      this.f1808 = var1;
   }

   public void setY(float var1) {
      this.f1809 = var1;
   }

   public void setWidth(float var1) {
      this.f1810 = var1;
   }

   public void setHeight(float var1) {
      this.f1811 = var1;
   }

   public void setAlpha(float var1) {
      this.f1812 = var1;
   }

   public void setAccentColor(Color var1) {
      this.f1813 = var1;
   }

   public void setClickable(boolean var1) {
      this.f1814 = var1;
   }

   public void setCompact(boolean var1) {
      this.f1815 = var1;
   }

   public void setBfa(BasicFileAttributes var1) {
      this.f1816 = var1;
   }
}
