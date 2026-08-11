package net.minecraft.util;

import com.google.common.base.Function;
import com.google.common.collect.Iterators;
import com.google.common.collect.Lists;
import java.util.Iterator;
import java.util.List;

public abstract class ChatComponentStyle implements IChatComponent {
    protected List<IChatComponent> siblings = Lists.newArrayList();
    private ChatStyle style;

    @Override
    public IChatComponent appendSibling(IChatComponent par0) {
        par0.getChatStyle().setParentStyle(this.getChatStyle());
        this.siblings.add(par0);
        return this;
    }

    @Override
    public List<IChatComponent> getSiblings() {
        return this.siblings;
    }

    @Override
    public IChatComponent appendText(String par0) {
        return this.appendSibling(new ChatComponentText(par0));
    }

    @Override
    public IChatComponent setChatStyle(ChatStyle par0) {
        this.style = par0;

        for (IChatComponent var3 : this.siblings) {
            var3.getChatStyle().setParentStyle(this.getChatStyle());
        }

        return this;
    }

    @Override
    public ChatStyle getChatStyle() {
        if (this.style == null) {
            this.style = new ChatStyle();

            for (IChatComponent var2 : this.siblings) {
                var2.getChatStyle().setParentStyle(this.style);
            }
        }

        return this.style;
    }

    @Override
    public Iterator<IChatComponent> iterator() {
        return Iterators.concat(
            Iterators.forArray(new ChatComponentStyle[]{this}), createDeepCopyIterator(this.siblings)
        );
    }

    @Override
    public final String getUnformattedText() {
        StringBuilder var1 = new StringBuilder();

        for (IChatComponent var3 : this) {
            var1.append(var3.getUnformattedTextForChat());
        }

        return var1.toString();
    }

    @Override
    public final String getFormattedText() {
        StringBuilder var1 = new StringBuilder();

        for (IChatComponent var3 : this) {
            var1.append(var3.getChatStyle().getFormattingCode());
            var1.append(var3.getUnformattedTextForChat());
            var1.append(EnumChatFormatting.RESET);
        }

        return var1.toString();
    }

    public static Iterator<IChatComponent> createDeepCopyIterator(Iterable<IChatComponent> par0) {
        Iterator var1 = Iterators.concat(
            Iterators.transform(par0.iterator(), new Function<IChatComponent, Iterator<IChatComponent>>() {
                public Iterator<IChatComponent> apply(IChatComponent par0) {
                    return par0.iterator();
                }
            })
        );
        return Iterators.transform(var1, new Function<IChatComponent, IChatComponent>() {
            public IChatComponent apply(IChatComponent par0) {
                IChatComponent var2 = par0.createCopy();
                var2.setChatStyle(var2.getChatStyle().createDeepCopy());
                return var2;
            }
        });
    }

    @Override
    public boolean equals(Object par0) {
        if (this == par0) {
            return true;
        }

        if (!(par0 instanceof ChatComponentStyle)) {
            return false;
        }

        ChatComponentStyle var2 = (ChatComponentStyle)par0;
        return this.siblings.equals(var2.siblings) && this.getChatStyle().equals(var2.getChatStyle());
    }

    @Override
    public int hashCode() {
        return 31 * this.style.hashCode() + this.siblings.hashCode();
    }

    @Override
    public String toString() {
        return "BaseComponent{style=" + this.style + ", siblings=" + this.siblings + '}';
    }
}
