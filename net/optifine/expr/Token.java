package net.optifine.expr;

public class Token {
   private TokenType type;
   private String text;

   public Token(TokenType var1, String var2) {
      this.type = var1;
      this.text = var2;
   }

   public TokenType getType() {
      return this.type;
   }

   public String getText() {
      return this.text;
   }

   @Override
   public String toString() {
      return this.text;
   }
}
