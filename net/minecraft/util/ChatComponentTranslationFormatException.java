package net.minecraft.util;

public class ChatComponentTranslationFormatException extends IllegalArgumentException {
    public ChatComponentTranslationFormatException(ChatComponentTranslation par0, String par1) {
        super(String.format("Error parsing: %s: %s", par0, par1));
    }

    public ChatComponentTranslationFormatException(ChatComponentTranslation par0, int par1) {
        super(String.format("Invalid index %d requested for %s", par1, par0));
    }

    public ChatComponentTranslationFormatException(ChatComponentTranslation par0, Throwable par1) {
        super(String.format("Error while parsing: %s", par0), par1);
    }
}
