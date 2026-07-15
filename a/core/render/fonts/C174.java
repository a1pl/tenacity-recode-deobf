package a.core.render.fonts;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.stream.Collectors;
import me.xdrop.fuzzywuzzy.FuzzySearch;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.ResourceLocation;
import org.apache.commons.lang3.RandomUtils;
import org.lwjgl.opengl.GL11;

public class C174 extends GuiScreen {
   private final C148 f995 = new C324(250, 1.0);
   private final C356 f996 = new C356(40.0F, 40.0F);
   private final C20 f997 = new C20();
   private float f998 = 400.0F;
   private float f999 = 300.0F;
   public boolean typing;
   private HashMap<C16, ArrayList<C147>> f1000;
   private Color f1001 = Color.BLACK;
   private Color f1002 = Color.BLACK;
   private final List<C147> f1003 = new ArrayList<>();
   private final List<String> f1004 = new ArrayList<>();
   private String f1005;

   @Override
   public void onDrag(int var1, int var2) {
      boolean var3 = C359.INSTANCE.getSideGui().isFocused();
      int var4 = var3 ? 0 : var1;
      int var5 = var3 ? 0 : var2;
      this.f996.onDraw(var4, var5);
      C359.INSTANCE.getSideGui().onDrag(var1, var2);
   }

   @Override
   public void initGui() {
      this.f995.setDirection(C155.FORWARDS);
      this.f998 = 500.0F;
      this.f999 = 350.0F;
      if (this.f1000 != null) {
         this.f1000.forEach((var0, var1) -> var1.forEach(C147::initGui));
      }

      this.f997.initGui();
      C359.INSTANCE.getSideGui().initGui();
   }

   public void bloom() {
      float var1 = this.f996.getX();
      float var2 = this.f996.getY();
      if (!this.f995.isDone()) {
         var1 -= this.width + this.f998 / 2.0F;
         var1 += (this.width + this.f998 / 2.0F) * this.f995.getOutput().floatValue();
      }

      Gui.drawRect2(var1, var2, this.f998, this.f999, new Color(20, 20, 20).getRGB());
   }

   @Override
   protected void keyTyped(char var1, int var2) {
      if (var2 == 1) {
         if (C359.INSTANCE.getSearchBar().isFocused()) {
            C359.INSTANCE.getSearchBar().getSearchField().setText("");
            C359.INSTANCE.getSearchBar().getSearchField().setFocused(false);
            return;
         }

         if (C359.INSTANCE.getSideGui().isFocused()) {
            C359.INSTANCE.getSideGui().setFocused(false);
            return;
         }

         this.f995.setDirection(C155.BACKWARDS);
      }

      this.f997.keyTyped(var1, var2);
      C359.INSTANCE.getSideGui().keyTyped(var1, var2);
      C359.INSTANCE.getSearchBar().keyTyped(var1, var2);
   }

   @Override
   public void drawScreen(int var1, int var2, float var3) {
      if (!C342.reloadModules && this.f1000 != null) {
         this.typing = this.f997.typing
            || C359.INSTANCE.getSideGui().isFocused() && C359.INSTANCE.getSideGui().isTyping()
            || C359.INSTANCE.getSearchBar().isTyping();
         if (C451.walk.isEnabled() && !this.typing) {
            C230.updateStates();
         }

         boolean var23 = C359.INSTANCE.getSideGui().isFocused();
         int var24 = var23 ? 0 : var1;
         int var25 = var23 ? 0 : var2;
         float var26 = this.f996.getX();
         float var28 = this.f996.getY();
         if (!this.f995.isDone()) {
            var26 -= this.width + this.f998 / 2.0F;
            var26 += (this.width + this.f998 / 2.0F) * this.f995.getOutput().floatValue();
         } else if (this.f995.getDirection().equals(C155.BACKWARDS)) {
            mc.displayGuiScreen(null);
            return;
         }

         this.f998 = 475.0F;
         this.f999 = 300.0F;
         Gui.drawRect2(var26, var28, this.f998, this.f999, new Color(27, 27, 27).getRGB());
         Gui.drawRect2(var26, var28, 90.0, this.f999, new Color(39, 39, 39).getRGB());
         GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
         GL11.glEnable(3042);
         mc.getTextureManager().bindTexture(new ResourceLocation("Tenacity/modernlogo.png"));
         Gui.drawModalRectWithCustomSizedTexture(var26 + 5.0F, var28 + 5.0F, 0.0F, 0.0F, 20.5F, 20.5F, 20.5F, 20.5F);
         C150.tenacityBoldFont22.drawString("Tenacity", var26 + 33.0F, var28 + 7.0F, -1);
         C150.tenacityFont16.drawCenteredString("5.12.4", var26 + 31.0F + C150.tenacityBoldFont22.getStringWidth("Tenacity") / 2.0F, var28 + 19.0F, -1);
         boolean var29 = C359.INSTANCE.getSearchBar().isFocused();
         Gui.drawRect2(var26 + 5.0F, var28 + 31.0F, 80.0, 0.5, new Color(110, 110, 110).getRGB());
         Gui.drawRect2(var26 + 5.0F, var28 + this.f999 - 40.5F, 80.0, 0.5, new Color(110, 110, 110).getRGB());
         if (C359.INSTANCE.getDiscordAccount() != null) {
            C65 var11 = C359.INSTANCE.getDiscordAccount();
            boolean var14 = C424.isHovering(var26, var28 + this.f999 - 37.5F, 90.0F, 37.5F, var24, var25);
            if (var11.discordBanner != null) {
               float var15 = 50.0F + (var14 ? 120 : 0);
               mc.getTextureManager().bindTexture(var11.discordBanner);
               GlStateManager.color(1.0F, 1.0F, 1.0F, var15 / 255.0F);
               GL11.glEnable(3042);
               Gui.drawModalRectWithCustomSizedTexture(var26, var28 + this.f999 - 37.5F, 0.0F, 0.0F, 90.0F, 37.5F, 90.0F, 37.5F);
            } else {
               String var32 = "ff" + var11.bannerColor;
               int var16 = (int)Long.parseLong(var32, 16);
               GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
               float var17 = var14 ? 170.0F : 0.0F;
               Gui.drawRect2(var26, var28 + this.f999 - 37.5F, 90.0, 37.5, C132.applyOpacity(var16, var17 / 255.0F));
            }

            mc.getTextureManager().bindTexture(var11.discordAvatar);
            C438.drawRoundTextured(var26 + 5.0F, var28 + this.f999 - 35.0F, 20.0F, 20.0F, 10.0F, 1.0F);
            String var33 = C359.INSTANCE.getIntentAccount().discord_tag;
            float var36 = var28 + this.f999 - 11.0F;
            C150.tenacityBoldFont18.drawString(var33.substring(0, var33.indexOf("#")), var26 + 5.0F, var36, -1);
            Color var39 = var14 ? C132.tripleColor(175) : Color.WHITE;
            if (var33.length() - 4 > 13) {
               C150.tenacityFont14
                  .drawString(
                     var33.substring(var33.indexOf("#")),
                     var26
                        + 5.0F
                        + C150.tenacityBoldFont18.getStringWidth(var33.substring(0, var33.indexOf("#")))
                        - C150.tenacityFont14.getStringWidth(var33.substring(var33.indexOf("#"))),
                     var36 - 6.0F,
                     var39
                  );
            } else {
               C150.tenacityFont14
                  .drawString(
                     var33.substring(var33.indexOf("#")),
                     var26 + 5.0F + C150.tenacityBoldFont18.getStringWidth(var33.substring(0, var33.indexOf("#"))),
                     var36 + 2.0F,
                     var39
                  );
            }
         }

         float var30 = 73.5F;
         C451 var12 = C359.INSTANCE.getModuleCollection().getModule(C451.class);
         float var13 = (this.f999 - var30) / C16.values().length;
         float var31 = 0.0F;

         for (C16 var18 : C16.values()) {
            float var19 = var28 + 33.0F + var31;
            boolean var20 = C424.isHovering(var26, var19 + 8.0F, 90.0F, var13 - 16.0F, var24, var25);
            Color var21 = var20 ? C132.tripleColor(110).brighter() : C132.tripleColor(110);
            Color var22 = var12.getActiveCategory() == var18 ? Color.WHITE : var21;
            if (!var29 && var12.getActiveCategory() == var18) {
               Gui.drawRect2(var26, var19, 90.0, var13, new Color(27, 27, 27).getRGB());
            }

            C333.resetColor();
            tenacityBoldFont22.drawString(var18.name, var26 + 8.0F, var19 + tenacityFont22.getMiddleOfBox(var13), var22.getRGB());
            C333.resetColor();
            var31 += var13;
         }

         this.f997.currentCat = var29 ? null : var12.getActiveCategory();
         this.f997.moduleRects = this.getModuleRects(var12.getActiveCategory());
         this.f997.x = var26;
         this.f997.y = var28;
         this.f997.rectHeight = this.f999;
         this.f997.rectWidth = this.f998;
         C414.initStencilToWrite();
         Gui.drawRect2(var26, var28, this.f998, this.f999, -1);
         C414.readStencilBuffer(1);
         this.f997.drawScreen(var24, var25);
         C414.uninitStencilBuffer();
         this.f997.drawTooltips(var24, var25);
         C165 var35 = C359.INSTANCE.getSideGui();
         var35.getOpenAnimation().setDirection(this.f995.getDirection());
         var35.drawScreen(var1, var2);
         C4 var38 = C359.INSTANCE.getSearchBar();
         var38.setAlpha(this.f995.getOutput().floatValue() * (1.0F - var35.getClickAnimation().getOutput().floatValue()));
         var38.drawScreen(var24, var25);
      } else {
         if (this.f1000 == null) {
            this.f1000 = new HashMap<>();
         } else {
            this.f1000.clear();
         }

         for (C16 var7 : C16.values()) {
            ArrayList var8 = new ArrayList();

            for (C72 var10 : C359.INSTANCE.getModuleCollection().getModulesInCategory(var7)) {
               var8.add(new C147(var10));
            }

            this.f1000.put(var7, var8);
         }

         this.f1000.forEach((var0, var1x) -> var1x.forEach(C147::initGui));
         C342.reloadModules = false;
      }
   }

   @Override
   protected void mouseClicked(int var1, int var2, int var3) {
      if (!C359.INSTANCE.getSideGui().isFocused()) {
         this.f996.onClick(var1, var2, var3, C424.isHovering(this.f996.getX(), this.f996.getY(), this.f998, 10.0F, var1, var2));
         C451 var6 = C359.INSTANCE.getModuleCollection().getModule(C451.class);
         if (C424.isHovering(this.f996.getX(), this.f996.getY() + this.f999 - 37.5F, 90.0F, 37.5F, var1, var2)) {
            if (RandomUtils.nextBoolean()) {
               C250.openLink("https://www.youtube.com/channel/UC2tPaPIMGeDETMTr1FQuMSA?sub_confirmation=1");
            } else {
               C250.openLink("https://www.youtube.com/channel/UCC5eswf_s4GMyH4W-K0RUuA?sub_confirmation=1");
            }
         }

         int var7 = 0;
         float var8 = 73.5F;
         float var9 = (this.f999 - var8) / C16.values().length;

         for (C16 var13 : C16.values()) {
            float var14 = this.f996.getY() + 33.0F + var7;
            boolean var15 = C424.isHovering(this.f996.getX(), var14 + 8.0F, 90.0F, var9 - 16.0F, var1, var2);
            if (var15) {
               var6.setActiveCategory(var13);
            }

            var7 = (int)(var7 + var9);
         }

         this.f997.mouseClicked(var1, var2, var3);
         C359.INSTANCE.getSearchBar().mouseClicked(var1, var2, var3);
      }

      C359.INSTANCE.getSideGui().mouseClicked(var1, var2, var3);
   }

   @Override
   protected void mouseReleased(int var1, int var2, int var3) {
      if (!C359.INSTANCE.getSideGui().isFocused()) {
         this.f996.onRelease(var3);
         this.f997.mouseReleased(var1, var2, var3);
      }

      C359.INSTANCE.getSideGui().mouseReleased(var1, var2, var3);
   }

   @Override
   public boolean doesGuiPauseGame() {
      return false;
   }

   public List<C147> getModuleRects(C16 var1) {
      if (!C359.INSTANCE.getSearchBar().isFocused()) {
         return this.f1000.get(var1);
      } else {
         String var2 = C359.INSTANCE.getSearchBar().getSearchField().getText();
         if (var2.equals(this.f1005)) {
            return this.f1003;
         } else {
            this.f1005 = var2;
            List var3 = this.f1000.values().stream().flatMap(Collection::stream).collect(Collectors.toList());
            this.f1003.clear();
            var3.forEach(var2x -> {
               this.f1004.clear();
               C72 var3x = var2x.module;
               this.f1004.add(var3x.getName());
               this.f1004.add(var3x.getCategory().name);
               if (!var3x.getAuthor().isEmpty()) {
                  this.f1004.add(var3x.getAuthor());
               }

               for (C41 var5 : var3x.getSettingsList()) {
                  this.f1004.add(var5.name);
               }

               var2x.setSearchScore(FuzzySearch.extractOne(var2, this.f1004).getScore());
            });
            this.f1003
               .addAll(
                  var3.stream()
                     .filter(var0 -> var0.getSearchScore() > 60)
                     .sorted(Comparator.comparingInt(C147::getSearchScore).reversed())
                     .collect(Collectors.toList())
               );
            return this.f1003;
         }
      }
   }
}
