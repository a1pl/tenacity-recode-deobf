package net.optifine.expr;

public enum TokenType {
   IDENTIFIER("ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789_:."),
   NUMBER("0123456789", "0123456789."),
   OPERATOR("+-*/%!&|<>=", "&|="),
   COMMA(","),
   BRACKET_OPEN("("),
   BRACKET_CLOSE(")");

   private String charsFirst;
   private String charsNext;
   public static final TokenType[] VALUES = values();

   private TokenType(String var3) {
      this(var3, "");
   }

   private TokenType(String var3, String var4) {
      this.charsFirst = var3;
      this.charsNext = var4;
   }

   public String getCharsFirst() {
      return this.charsFirst;
   }

   public String getCharsNext() {
      return this.charsNext;
   }

   public static TokenType getTypeByFirstChar(char var0) {
      for (int var1 = 0; var1 < VALUES.length; var1++) {
         TokenType var2 = VALUES[var1];
         if (var2.getCharsFirst().indexOf(var0) >= 0) {
            return var2;
         }
      }

      return null;
   }

   public boolean hasCharNext(char var1) {
      return this.charsNext.indexOf(var1) >= 0;
   }

   private static class Const {
      static final String ALPHAS = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz";
      static final String DIGITS = "0123456789";
   }
}
