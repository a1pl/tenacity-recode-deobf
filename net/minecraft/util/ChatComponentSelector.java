package net.minecraft.util;

public class ChatComponentSelector extends ChatComponentStyle {
    private final String selector;

    public ChatComponentSelector(String par0) {
        this.selector = par0;
    }

    public String getSelector() {
        return this.selector;
    }

    @Override
    public String getUnformattedTextForChat() {
        return this.selector;
    }

    public ChatComponentSelector createCopy() {
        ChatComponentSelector var1 = new ChatComponentSelector(this.selector);
        var1.setChatStyle(this.getChatStyle().createShallowCopy());

        for (IChatComponent var3 : this.getSiblings()) {
            var1.appendSibling(var3.createCopy());
        }

        return var1;
    }

    @Override
    public boolean equals(Object par0) {
        if (this == par0) {
            return true;
        }

        if (!(par0 instanceof ChatComponentSelector)) {
            return false;
        }

        ChatComponentSelector var2 = (ChatComponentSelector)par0;
        return this.selector.equals(var2.selector) && super.equals(par0);
    }

    @Override
    public String toString() {
        return "SelectorComponent{pattern='"
            + this.selector
            + '\''
            + ", siblings="
            + this.siblings
            + ", style="
            + this.getChatStyle()
            + '}';
    }
}
