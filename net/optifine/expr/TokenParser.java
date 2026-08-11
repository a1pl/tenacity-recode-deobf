package net.optifine.expr;

import java.io.IOException;
import java.io.PushbackReader;
import java.io.StringReader;
import java.util.ArrayList;

public class TokenParser {
    public static Token[] parse(String par0) throws IOException, ParseException {
        StringReader var1 = new StringReader(par0);
        PushbackReader var2 = new PushbackReader(var1);
        ArrayList var3 = new ArrayList();

        while (true) {
            int var4 = var2.read();
            if (var4 < 0) {
                return var3.toArray(new Token[var3.size()]);
            }

            char var5 = (char)var4;
            if (!Character.isWhitespace(var5)) {
                TokenType var6 = TokenType.getTypeByFirstChar(var5);
                if (var6 == null) {
                    throw new ParseException("Invalid character: '" + var5 + "', in: " + par0);
                }

                Token var7 = readToken(var5, var6, var2);
                var3.add(var7);
            }
        }
    }

    private static Token readToken(char par0, TokenType par1, PushbackReader par2) throws IOException {
        StringBuffer var3 = new StringBuffer();
        var3.append(par0);

        while (true) {
            int var4 = par2.read();
            if (var4 < 0) {
                break;
            }

            char var5 = (char)var4;
            if (!par1.hasCharNext(var5)) {
                par2.unread(var5);
                break;
            }

            var3.append(var5);
        }

        return new Token(par1, var3.toString());
    }
}
