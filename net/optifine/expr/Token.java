package net.optifine.expr;

public class Token {
    private TokenType type;
    private String text;

    public Token(TokenType par0, String par1) {
        this.type = par0;
        this.text = par1;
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
