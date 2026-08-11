package net.minecraft.util;

public class ChatAllowedCharacters {
    public static final char[] allowedCharactersArray = new char[]{
        '/', '\n', '\r', '\t', '\u0000', '\f', '`', '?', '*', '\\', '<', '>', '|', '"', ':'
    };

    public static boolean isAllowedCharacter(char par0) {
        return par0 != 167 && par0 >= ' ' && par0 != 127;
    }

    public static String filterAllowedCharacters(String par0) {
        StringBuilder var1 = new StringBuilder();

        for (char var5 : par0.toCharArray()) {
            if (isAllowedCharacter(var5)) {
                var1.append(var5);
            }
        }

        return var1.toString();
    }
}
