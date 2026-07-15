package a.core.render.fonts;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.wrapper.spotify.model_objects.miscellaneous.CurrentlyPlayingContext;
import com.wrapper.spotify.model_objects.specification.ArtistSimplified;
import com.wrapper.spotify.model_objects.specification.Track;
import java.awt.Color;
import java.awt.image.BufferedImage;
import java.io.BufferedWriter;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.IImageBuffer;
import net.minecraft.client.renderer.ThreadDownloadImageData;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.opengl.GL11;

public class C54 extends C72 {
   private final C466 f250 = new C466("Client ID");
   private final C52 f251 = new C52("Background", "Average", "Average", "Spotify Grey", "Sync");
   private final C52 f252 = new C52("Progress Bar", "Green", "Average", "Green", "White");
   private final C336 f253 = C359.INSTANCE.createDrag(this, "spotify", 5.0F, 150.0F);
   public final float height = 50.0F;
   public final float albumCoverSize = 50.0F;
   private final float f254 = 135.0F;
   private final float f255 = 185.0F;
   private final C148 f256 = new C324(10000, 1.0, C155.BACKWARDS);
   private final C148 f257 = new C324(10000, 1.0, C155.BACKWARDS);
   public C148 playAnimation = new C324(250, 1.0);
   public String[] buttons = new String[]{"h", "k", "l"};
   public HashMap<String, C148> buttonAnimations;
   public C368 api;
   private CurrentlyPlayingContext f258;
   private Track f259;
   public boolean playingMusic;
   public boolean hoveringPause;
   private boolean f260;
   private ResourceLocation f261;
   private Color f262 = Color.WHITE;
   private final Color f263 = new Color(30, 30, 30);
   private final Color f264 = new Color(45, 45, 45);
   private final Color f265 = new Color(50, 255, 100);
   private final Color f266 = new Color(195, 195, 195);
   private final Color f267 = new Color(50, 50, 50);

   public C54() {
      super("Spotify", C16.RENDER, "UI for spotify");
      this.addSettings(this.f250, this.f251, this.f252);
   }

   @Override
   public void onShaderEvent(C212 var1) {
      if (this.api.currentTrack != null && this.api.currentPlayingContext != null) {
         float var2 = this.f253.getX();
         float var3 = this.f253.getY();
         if (var1.isBloom()) {
            if (var1.getBloomOptions().getSetting("Spotify").isEnabled()) {
               Color var4 = C132.darker(this.f262, 0.65F);
               String var5 = this.f251.getMode();
               switch (var5) {
                  case "Average":
                     float[] var7 = Color.RGBtoHSB(this.f262.getRed(), this.f262.getGreen(), this.f262.getBlue(), null);
                     if (var7[2] < 0.5F) {
                        var4 = C132.brighter(this.f262, 0.65F);
                     }

                     C438.drawGradientVertical(var2 + 35.0F, var3, 150.0F, 50.0F, 6.0F, var4, this.f262);
                     break;
                  case "Spotify Grey":
                     C438.drawRound(var2 + 35.0F, var3, 150.0F, 50.0F, 6.0F, this.f263);
                     break;
                  case "Sync":
                     C179 var8 = C296.getClientColors();
                     C438.drawGradientCornerLR(var2 + 35.0F, var3, 150.0F, 50.0F, 6.0F, (Color)var8.getFirst(), (Color)var8.getSecond());
               }

               if (this.f261 != null && this.f260) {
                  C333.resetColor();
                  mc.getTextureManager().bindTexture(this.f261);
                  C438.drawRoundTextured(var2, var3, 50.0F, 50.0F, 7.5F, 1.0F);
               }
            } else {
               C438.drawRound(var2, var3, 185.0F, 50.0F, 6.0F, Color.BLACK);
            }
         }
      }
   }

   @Override
   public void onRender2DEvent(C435 var1) {
      if (this.api.currentTrack != null && this.api.currentPlayingContext != null) {
         if (this.f259 != this.api.currentTrack || this.f258 != this.api.currentPlayingContext) {
            this.f259 = this.api.currentTrack;
            this.f258 = this.api.currentPlayingContext;
         }

         this.playingMusic = this.f258.getIs_playing();
         float var2 = this.f253.getX();
         float var3 = this.f253.getY();
         this.f253.setWidth(185.0F);
         this.f253.setHeight(50.0F);
         Color var4 = C132.darker(this.f262, 0.65F);
         String var5 = this.f251.getMode();
         switch (var5) {
            case "Average":
               float[] var7 = Color.RGBtoHSB(this.f262.getRed(), this.f262.getGreen(), this.f262.getBlue(), null);
               if (var7[2] < 0.5F) {
                  var4 = C132.brighter(this.f262, 0.65F);
               }

               C438.drawGradientVertical(var2 + 35.0F, var3, 150.0F, 50.0F, 6.0F, var4, this.f262);
               break;
            case "Spotify Grey":
               C438.drawRound(var2 + 35.0F, var3, 150.0F, 50.0F, 6.0F, this.f263);
               break;
            case "Sync":
               C179 var8 = C296.getClientColors();
               C438.drawGradientCornerLR(var2 + 35.0F, var3, 150.0F, 50.0F, 6.0F, (Color)var8.getFirst(), (Color)var8.getSecond());
         }

         int var21 = this.f259.getDurationMs() - this.f258.getProgress_ms();
         long var22 = TimeUnit.MILLISECONDS.toSeconds(var21) % 60L;
         long var23 = TimeUnit.MILLISECONDS.toMinutes(var21) % 60L;
         String var10 = String.format("-%s:%s", var23 < 10L ? "0" + var23 : var23, var22 < 10L ? "0" + var22 : var22);
         C333.scissor(
            var2 + 50.0F,
            var3,
            135.0,
            50.0,
            () -> {
               StringBuilder var3x = new StringBuilder();

               for (int var4x = 0; var4x < this.f259.getArtists().length; var4x++) {
                  ArtistSimplified var5x = this.f259.getArtists()[var4x];
                  var3x.append(var5x.getName()).append(var4x + 1 == this.f259.getArtists().length ? '.' : ", ");
               }

               if (this.f256.finished(C155.BACKWARDS)) {
                  this.f256.reset();
               }

               if (this.f257.finished(C155.BACKWARDS)) {
                  this.f257.reset();
               }

               boolean var8x = tenacityBoldFont26.getStringWidth(this.f259.getName()) > 135.0F;
               boolean var9 = tenacityFont22.getStringWidth(var3x.toString()) > 135.0F;
               float var6 = (float)(
                  var2 + 50.0F - tenacityBoldFont22.getStringWidth(this.f259.getName())
                     + (tenacityBoldFont22.getStringWidth(this.f259.getName()) + 135.0F) * this.f256.getLinearOutput()
               );
               tenacityBoldFont22.drawString(this.f259.getName(), var8x ? var6 : var2 + 50.0F + 3.0F, var3 + 3.0F, -1);
               float var7x = (float)(
                  var2 + 50.0F - tenacityFont18.getStringWidth(var3x.toString())
                     + (tenacityFont18.getStringWidth(var3x.toString()) + 135.0F) * this.f257.getLinearOutput()
               );
               tenacityFont18.drawString(var3x.toString(), var9 ? var7x : var2 + 50.0F + 4.0F, var3 + 17.0F, -1);
            }
         );
         tenacityFont16.drawString(var10, var2 + 185.0F - (tenacityFont16.getStringWidth(var10) + 3.0F), var3 + 50.0F - (tenacityFont16.getHeight() + 3), -1);
         float var13 = 100.0F * ((float)this.f258.getProgress_ms().intValue() / this.f259.getDurationMs().intValue());
         String var15 = this.f252.getMode();
         Color var14;
         switch (var15) {
            case "Average":
               var14 = this.f251.is("Average") ? var4 : this.f262;
               break;
            case "Green":
               var14 = new Color(50, 255, 100);
               break;
            default:
               var14 = Color.WHITE;
         }

         C438.drawRound(var2 + 50.0F + 5.0F, var3 + 50.0F - 7.5F, 100.0F, 3.0F, 1.5F, this.f264);
         C438.drawRound(var2 + 50.0F + 5.0F, var3 + 50.0F - 7.5F, var13, 3.0F, 1.5F, var14);
         float var24 = 0.0F;
         C333.resetColor();

         for (String var19 : this.buttons) {
            Color var20 = var19.equals("l") && this.f258.getShuffle_state() ? this.f265 : Color.WHITE;
            C333.resetColor();
            iconFont.size(20)
               .drawString(
                  var19,
                  var2 + 50.0F + 6.0F + var24,
                  var3 + 50.0F - 19.0F,
                  C132.interpolateColor(var20, this.f266, this.buttonAnimations.get(var19).getOutput().floatValue())
               );
            var24 += 15.0F;
         }

         if (this.f261 != null && this.f260) {
            mc.getTextureManager().bindTexture(this.f261);
            GlStateManager.color(1.0F, 1.0F, 1.0F);
            GL11.glEnable(3042);
            C438.drawRoundTextured(var2, var3, 50.0F, 50.0F, 6.0F, 1.0F);
         }

         if (this.f261 == null || !this.f261.getResourcePath().contains(this.f259.getAlbum().getId())) {
            this.f260 = false;
            ThreadDownloadImageData var26 = new ThreadDownloadImageData(null, this.f259.getAlbum().getImages()[1].getUrl(), null, new IImageBuffer() {
               @Override
               public BufferedImage parseUserSkin(BufferedImage var1) {
                  C54.this.f262 = C132.averageColor(var1, var1.getWidth(), var1.getHeight(), 1);
                  C54.this.f260 = true;
                  return var1;
               }

               @Override
               public void skinAvailable() {
               }
            });
            mc.getTextureManager().loadTexture(this.f261 = new ResourceLocation("spotifyAlbums/" + this.f259.getAlbum().getId()), var26);
         }

         this.playAnimation.setDirection(this.playingMusic && !this.hoveringPause ? C155.BACKWARDS : C155.FORWARDS);
         C438.drawRound(
            var2 + 25.0F - 22.5F,
            var3 + 25.0F - 22.5F,
            45.0F,
            45.0F,
            23.0F,
            C132.applyOpacity(this.f267, (float)(0.47 * this.playAnimation.getOutput().floatValue()))
         );
         C213 var27 = iconFont.size(40);
         String var28 = this.f258.getIs_playing() ? "j" : "i";
         var27.drawCenteredString(
            var28,
            var2 + 25.0F + (var28.equals("j") ? 2 : 0),
            var3 + 25.0F - var27.getHeight() / 2.0F + 2.0F,
            C132.applyOpacity(-1, this.playAnimation.getOutput().floatValue())
         );
      }
   }

   @Override
   public void onEnable() {
      if (mc.thePlayer == null) {
         this.toggle();
      } else {
         if (this.buttonAnimations == null) {
            this.buttonAnimations = new HashMap<>();

            for (String var4 : this.buttons) {
               this.buttonAnimations.put(var4, new C324(250, 1.0, C155.BACKWARDS));
            }
         }

         String var5 = this.f250.getString();
         if (this.api == null) {
            this.api = new C368();
         }

         if (var5.equals("")) {
            var5 = this.getClientIDFromJson();
            if (var5.equals("")) {
               this.toggleSilent();
               return;
            }
         }

         this.api.build(var5);
         this.setClientID(var5);
         this.api.startConnection();
         super.onEnable();
      }
   }

   public void setClientID(String var1) {
      JsonObject var2 = new JsonObject();
      var2.addProperty("clientID", var1);

      BufferedWriter var3;
      try {
         var3 = new BufferedWriter(new FileWriter(C368.CLIENT_ID_DIR));
         C368.GSON.toJson(var2, var3);
         var3.flush();
      } catch (IOException var4) {
         var4.printStackTrace();
         return;
      }

      var3.close();
   }

   public String getClientIDFromJson() {
      try {
         JsonObject var1 = JsonParser.parseReader(new FileReader(C368.CLIENT_ID_DIR)).getAsJsonObject();
         if (var1.has("clientID")) {
            return var1.get("clientID").getAsString();
         }
      } catch (FileNotFoundException var3) {
         var3.printStackTrace();
      }

      this.openYoutubeTutorial();
      C432.post(C134.WARNING, "Error", "No Client ID found");
      return "";
   }

   public void openYoutubeTutorial() {
      C250.openLink("https://www.youtube.com/watch?v=3jOR29h1i40");
   }
}
