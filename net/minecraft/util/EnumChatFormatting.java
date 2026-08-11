package net.minecraft.util;

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;
import java.util.regex.Pattern;

public enum EnumChatFormatting {
    BLACK("BLACK", '0', 0),
    DARK_BLUE("DARK_BLUE", '1', 1),
    DARK_GREEN("DARK_GREEN", '2', 2),
    DARK_AQUA("DARK_AQUA", '3', 3),
    DARK_RED("DARK_RED", '4', 4),
    DARK_PURPLE("DARK_PURPLE", '5', 5),
    GOLD("GOLD", '6', 6),
    GRAY("GRAY", '7', 7),
    DARK_GRAY("DARK_GRAY", '8', 8),
    BLUE("BLUE", '9', 9),
    GREEN("GREEN", 'a', 10),
    AQUA("AQUA", 'b', 11),
    RED("RED", 'c', 12),
    LIGHT_PURPLE("LIGHT_PURPLE", 'd', 13),
    YELLOW("YELLOW", 'e', 14),
    WHITE("WHITE", 'f', 15),
    OBFUSCATED("OBFUSCATED", 'k', true),
    BOLD("BOLD", 'l', true),
    STRIKETHROUGH("STRIKETHROUGH", 'm', true),
    UNDERLINE("UNDERLINE", 'n', true),
    ITALIC("ITALIC", 'o', true),
    RESET("RESET", 'r', -1);

    private static final Map<String, EnumChatFormatting> nameMapping = Maps.newHashMap();
    private static final Pattern formattingCodePattern = Pattern.compile("(?i)" + String.valueOf('§') + "[0-9A-FK-OR]");
    private final String name;
    public final char formattingCode;
    private final boolean fancyStyling;
    private final String controlString;
    private final int colorIndex;

    private static String func_175745_c(String par0) {
        return par0.toLowerCase().replaceAll("[^a-z]", "");
    }

    EnumChatFormatting(String par2, char par3, int par4) {
        this(par2, par3, false, par4);
    }

    EnumChatFormatting(String par2, char par3, boolean par4) {
        this(par2, par3, par4, -1);
    }

    EnumChatFormatting(String par2, char par3, boolean par4, int par5) {
        this.name = par2;
        this.formattingCode = par3;
        this.fancyStyling = par4;
        this.colorIndex = par5;
        this.controlString = "§" + par3;
    }

    public int getColorIndex() {
        return this.colorIndex;
    }

    public boolean isFancyStyling() {
        return this.fancyStyling;
    }

    public boolean isColor() {
        return !this.fancyStyling && this != RESET;
    }

    public String getFriendlyName() {
        return this.name().toLowerCase();
    }

    @Override
    public String toString() {
        return this.controlString;
    }

    public static String getTextWithoutFormattingCodes(String par0) {
        return par0 == null ? null : formattingCodePattern.matcher(par0).replaceAll("");
    }

    public static EnumChatFormatting getValueByName(String par0) {
        return par0 == null ? null : nameMapping.get(func_175745_c(par0));
    }

    public static EnumChatFormatting func_175744_a(int par0) {
        if (par0 < 0) {
            return RESET;
        }

        for (EnumChatFormatting var4 : values()) {
            if (var4.getColorIndex() == par0) {
                return var4;
            }
        }

        return null;
    }

    public static Collection<String> getValidValues(boolean par0, boolean par1) {
        ArrayList var2 = Lists.newArrayList();

        for (EnumChatFormatting var6 : values()) {
            if ((!var6.isColor() || par0) && (!var6.isFancyStyling() || par1)) {
                var2.add(var6.getFriendlyName());
            }
        }

        return var2;
    }

    static {
        for (EnumChatFormatting var3 : values()) {
            nameMapping.put(func_175745_c(var3.name), var3);
        }
    }
}
