package net.optifine.expr;

public enum TokenType {
    IDENTIFIER(
        "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz",
        "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789_:."
    ),
    NUMBER("0123456789", "0123456789."),
    OPERATOR("+-*/%!&|<>=", "&|="),
    COMMA(","),
    BRACKET_OPEN("("),
    BRACKET_CLOSE(")");

    private String charsFirst;
    private String charsNext;
    public static final TokenType[] VALUES = values();

    TokenType(String par2) {
        this(par2, "");
    }

    TokenType(String par2, String par3) {
        this.charsFirst = par2;
        this.charsNext = par3;
    }

    public String getCharsFirst() {
        return this.charsFirst;
    }

    public String getCharsNext() {
        return this.charsNext;
    }

    public static TokenType getTypeByFirstChar(char par0) {
        for (int var1 = 0; var1 < VALUES.length; var1++) {
            TokenType var2 = VALUES[var1];
            if (var2.getCharsFirst().indexOf(par0) >= 0) {
                return var2;
            }
        }

        return null;
    }

    public boolean hasCharNext(char par0) {
        return this.charsNext.indexOf(par0) >= 0;
    }

    private static class Const {
        static final String ALPHAS = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz";
        static final String DIGITS = "0123456789";
    }
}
