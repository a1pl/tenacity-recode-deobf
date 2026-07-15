package a.modules.impl.render;

import java.util.Arrays;

public class C301 extends C222 {
   private final C316 f1775 = new C316();
   private final C316 f1776;

   public C301() {
      this.f1775
         .faqButtons
         .addAll(
            Arrays.asList(
               new C397(
                  "How do I upload a config to the cloud?",
                  "You can upload your config to the cloud by going to the Config panel and then clicking the \"Upload config\" button. You will then be prompted with a form of information to fill out before you can upload your config."
               ),
               new C397("How do I load an online config?", "To load an online config, click the download icon in the bottom right corner of the config."),
               new C397(
                  "How do I download an online config?",
                  "To download an online config, click the save icon in the bottom right corner of the config next to the load button."
               ),
               new C397(
                  "How do I delete an online config?",
                  "To delete an online config you must first own the config you are trying to delete. There should be an edit icon in the bottom right corner of your config next to the download icon. Click the edit icon and you will be prompted with avalible editing options for the config such as deletion"
               ),
               new C397(
                  "How do I update an online config?",
                  "To update an online config you must first own the config you are trying to update. There should be an edit icon in the bottom right corner of your config next to the download icon. Click the edit icon and you will be prompted with avalible editing options for the config such as updating"
               ),
               new C397(
                  "How do I get my online config pinned?",
                  "To get your config pinned you must make a good enough config for a Developer to notice it and pin it."
               ),
               new C397(
                  "How do I save my config locally?",
                  "To save your config locally, click the \"Save config\" button. You will then be prompted with a text field to name your local config."
               ),
               new C397(
                  "How does relevance ranking in cloud configs work?",
                  "For configs, the relevance ranking is a weighted score system. We take into account the current server you are on, the ratio of upvotes to total votes, if the config was made on the current version, and how recently the config was updated."
               ),
               new C397(
                  "How can I copy my config's share code?",
                  "When hovering over the \"Hover for more information\" text, click while holding the SHIFT key and the share code will be copied to your clipboard."
               )
            )
         );
      this.f1776 = new C316();
      this.f1776
         .faqButtons
         .addAll(
            Arrays.asList(
               new C397(
                  "How do I upload a script to the cloud?",
                  "You can upload your script to the cloud by going to the Script panel and switching to the \"Local\" tab. Your local scripts will have an icon that looks like a cloud uploading. Click this icon to upload that specific script."
               ),
               new C397("How do I download an online script?", "To download an online script, click the file icon in the bottom right corner of the script."),
               new C397(
                  "How do I delete an online script?",
                  "To delete an online script you must first own the script you are trying to delete. There should be an edit icon in the bottom right corner of your script next to the download/save icon. Click the edit icon and you will be prompted with avalible editing options for the config such as deletion."
               ),
               new C397(
                  "How do I update an online script?",
                  "To delete an online script you must first own the script you are trying to update. There should be an edit icon in the bottom right corner of your script next to the download/save icon. Click the edit icon and you will be prompted with avalible editing options for the config such as updating"
               ),
               new C397(
                  "How do I code a script?",
                  "Scripts are coded in JavaScript using the cedoscript engine. You can find more information about all the scripting functionalities by clicking the \"Open documentation\" button."
               ),
               new C397(
                  "What folder should my local scripts be in?",
                  "If you click the \"Open folder\" button the correct file location will open up in your file explorer."
               ),
               new C397("How do I refresh my local scripts?", "To refresh all script and config data, click the refresh icon in the top hotbar."),
               new C397(
                  "How does relevance ranking in cloud scripts work?",
                  "For scripts, the relevance ranking is still a weighted score system. We take into account the ratio of upvotes to total votes and how recently the script was updated."
               ),
               new C397(
                  "How can I copy my scripts's share code?",
                  "When hovering over the \"Hover for more information\" text, click while holding the SHIFT key and the share code will be copied to your clipboard."
               )
            )
         );
   }

   @Override
   public void initGui() {
   }

   @Override
   public void keyTyped(char var1, int var2) {
   }

   @Override
   public void drawScreen(int var1, int var2) {
      tenacityBoldFont40.drawString("Info", this.getX() + 8.0F, this.getY() + 8.0F, this.getTextColor());
      tenacityFont18.drawString("developed by xootw and dotory", this.getX() + 8.0F, this.getY() + 30.0F, C132.applyOpacity(this.getTextColor(), 0.3F));
      float var4 = (this.getWidth() - 24.0F) / 2.0F;
      this.f1775.x = this.getX() + 8.0F;
      this.f1775.y = this.getY() + 40.0F + 8.0F;
      this.f1775.width = var4;
      this.f1775.height = this.getHeight() - 56.0F;
      this.f1775.alpha = this.getAlpha();
      this.f1775.drawScreen(var1, var2);
      this.f1776.x = this.f1775.x + this.f1775.width + 8.0F;
      this.f1776.y = this.getY() + 40.0F + 8.0F;
      this.f1776.width = var4;
      this.f1776.height = this.getHeight() - 56.0F;
      this.f1776.alpha = this.getAlpha();
      this.f1776.drawScreen(var1, var2);
   }

   @Override
   public void mouseClicked(int var1, int var2, int var3) {
      this.f1775.mouseClicked(var1, var2, var3);
      this.f1776.mouseClicked(var1, var2, var3);
   }

   @Override
   public void mouseReleased(int var1, int var2, int var3) {
   }
}
