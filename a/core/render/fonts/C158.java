package a.core.render.fonts;

public class C158 extends C72 {
   public static final C60 yOffset = new C60("Y Offset", 0.0, 250.0, 1.0, 5.0);
   public static final C295 customFont = new C295("Custom Font", false);
   public static final C295 textShadow = new C295("Text Shadow", true);
   public static final C295 redNumbers = new C295("Red Numbers", false);

   public C158() {
      super("Scoreboard", C16.RENDER, "Scoreboard preferences");
      this.addSettings(yOffset, customFont, textShadow, redNumbers);
      this.setToggled(true);
   }
}
