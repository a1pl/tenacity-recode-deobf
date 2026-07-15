package a.modules.impl.render;

import java.awt.Color;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.attribute.BasicFileAttributes;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class C78 implements C292 {
   private float f399;
   private float f400;
   private float f401;
   private float f402;
   private float f403;
   private Color f404;
   private boolean f405 = true;
   private BasicFileAttributes f406 = null;
   private final List<C30> f407 = new ArrayList<>();
   private final C471 f408;

   public C78(C471 var1) {
      this.f408 = var1;
      this.f407.add(new C30("t", "Load this config"));
      this.f407.add(new C30("u", "Update this config"));
      this.f407.add(new C30("C", "Upload this config"));
      this.f407.add(new C30("q", "Delete this config"));

      try {
         this.f406 = Files.readAttributes(var1.getFile().toPath(), BasicFileAttributes.class);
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
      Color var3 = C132.applyOpacity(Color.WHITE, this.f403);
      C438.drawRound(this.f399, this.f400, this.f401, this.f402, 5.0F, C132.tripleColor(37, this.f403));
      tenacityBoldFont26.drawString(this.f408.getName(), this.f399 + 3.0F, this.f400 + 3.0F, var3);
      if (this.f406 != null) {
         tenacityFont16.drawString(
            C113.getLastEditedTime(String.valueOf(this.f406.lastModifiedTime().toMillis() / 1000L)),
            this.f399 + 4.0F,
            this.f400 + 2.5F + tenacityBoldFont32.getHeight(),
            C132.applyOpacity(var3, 0.5F)
         );
      }

      int var4 = 0;

      for (C30 var6 : this.f407) {
         var6.setX(this.f399 + this.f401 - (var6.getWidth() + 4.0F + var4));
         var6.setY(this.f400 + this.f402 - (var6.getHeight() + 4.0F));
         var6.setAlpha(this.f403);
         var6.setIconFont(iconFont20);
         if ("q".equals(var6.getIcon())) {
            var6.setAccentColor(new Color(209, 56, 56));
         } else {
            var6.setAccentColor(this.f404);
         }

         var6.setClickAction(() -> {
            String var2x = var6.getIcon();
            switch (var2x) {
               case "q":
                  C250.deleteFile(this.f408.getFile());
                  C359.INSTANCE.getSideGui().getTooltips().clear();
                  C359.INSTANCE.getSideGui().getConfigPanel().setRefresh(true);
                  break;
               case "t":
                  C92.runAsync(() -> {
                     String var1xx = C410.readFile(this.f408.getFile());
                     if (C359.INSTANCE.getConfigManager().loadConfig(var1xx, false)) {
                        C432.post(C134.SUCCESS, "Success", "Config loaded successfully!");
                     } else {
                        C432.post(C134.WARNING, "Error", "The online config did not load successfully!");
                     }
                  });
                  break;
               case "u":
                  C92.runAsync(() -> {
                     String var1xx = C359.INSTANCE.getConfigManager().serialize();
                     if (C359.INSTANCE.getConfigManager().saveConfig(this.f408.getName(), var1xx)) {
                        C432.post(C134.SUCCESS, "Success", "Config update successfully!");
                     } else {
                        C432.post(C134.WARNING, "Error", "The config did not update successfully!");
                     }

                     C359.INSTANCE.getSideGui().getTooltips().clear();
                     C359.INSTANCE.getSideGui().getConfigPanel().setRefresh(true);
                  });
                  break;
               case "C":
                  C288 var4x = C359.INSTANCE.getSideGui().displayForm("Upload Config");
                  var4x.setTriUploadAction((var1xx, var2xx, var3x) -> C92.runAsync(() -> {
                     String var4xx = C410.readFile(this.f408.getFile());
                     C299.postOnlineConfig(var1xx, var2xx, var3x, var4xx);
                     C359.INSTANCE.getCloudDataManager().refreshData();
                  }));
            }
         });
         var6.drawScreen(var1, var2);
         var4 = (int)(var4 + (8.0F + var6.getWidth()));
      }
   }

   @Override
   public void mouseClicked(int var1, int var2, int var3) {
      if (this.f405) {
         this.f407.forEach(var3x -> var3x.mouseClicked(var1, var2, var3));
      }
   }

   @Override
   public void mouseReleased(int var1, int var2, int var3) {
   }

   public String getCurrentTimeStamp(Date var1) {
      SimpleDateFormat var2 = new SimpleDateFormat("MM/dd/yyyy");
      return var2.format(var1);
   }

   public void setX(float var1) {
      this.f399 = var1;
   }

   public void setY(float var1) {
      this.f400 = var1;
   }

   public void setWidth(float var1) {
      this.f401 = var1;
   }

   public void setHeight(float var1) {
      this.f402 = var1;
   }

   public void setAlpha(float var1) {
      this.f403 = var1;
   }

   public void setAccentColor(Color var1) {
      this.f404 = var1;
   }

   public void setClickable(boolean var1) {
      this.f405 = var1;
   }

   public void setBfa(BasicFileAttributes var1) {
      this.f406 = var1;
   }

   public float getX() {
      return this.f399;
   }

   public float getY() {
      return this.f400;
   }

   public float getWidth() {
      return this.f401;
   }

   public float getHeight() {
      return this.f402;
   }

   public float getAlpha() {
      return this.f403;
   }

   public Color getAccentColor() {
      return this.f404;
   }

   public boolean isClickable() {
      return this.f405;
   }

   public List<C30> getButtons() {
      return this.f407;
   }

   public C471 getConfig() {
      return this.f408;
   }

   public BasicFileAttributes getBfa() {
      return this.f406;
   }
}
