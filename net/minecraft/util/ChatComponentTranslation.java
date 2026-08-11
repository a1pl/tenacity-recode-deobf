package net.minecraft.util;

import com.google.common.collect.Iterators;
import com.google.common.collect.Lists;
import java.util.Arrays;
import java.util.IllegalFormatException;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class ChatComponentTranslation extends ChatComponentStyle {
    private final String key;
    private final Object[] formatArgs;
    private final Object syncLock = new Object();
    private long lastTranslationUpdateTimeInMilliseconds = -1L;
    List<IChatComponent> children = Lists.newArrayList();
    public static final Pattern stringVariablePattern = Pattern.compile("%(?:(\\d+)\\$)?([A-Za-z%]|$)");

    public ChatComponentTranslation(String par0, Object... par1) {
        this.key = par0;
        this.formatArgs = par1;

        for (Object var6 : par1) {
            if (var6 instanceof IChatComponent) {
                ((IChatComponent)var6).getChatStyle().setParentStyle(this.getChatStyle());
            }
        }
    }

    synchronized void ensureInitialized() {
        synchronized (this.syncLock) {
            long var2 = StatCollector.getLastTranslationUpdateTimeInMilliseconds();
            if (var2 == this.lastTranslationUpdateTimeInMilliseconds) {
                return;
            }

            this.lastTranslationUpdateTimeInMilliseconds = var2;
            this.children.clear();
        }

        try {
            this.initializeFromFormat(StatCollector.translateToLocal(this.key));
        } catch (ChatComponentTranslationFormatException var6) {
            this.children.clear();

            try {
                this.initializeFromFormat(StatCollector.translateToFallback(this.key));
            } catch (ChatComponentTranslationFormatException var5) {
                throw var6;
            }
        }
    }

    protected void initializeFromFormat(String par0) {
        boolean var2 = false;
        Matcher var3 = stringVariablePattern.matcher(par0);
        int var4 = 0;
        int var5 = 0;

        try {
            while (var3.find(var5)) {
                int var7 = var3.start();
                int var6 = var3.end();
                if (var7 > var5) {
                    ChatComponentText var8 = new ChatComponentText(String.format(par0.substring(var5, var7)));
                    var8.getChatStyle().setParentStyle(this.getChatStyle());
                    this.children.add(var8);
                }

                String var14 = var3.group(2);
                String var9 = par0.substring(var7, var6);
                if ("%".equals(var14) && "%%".equals(var9)) {
                    ChatComponentText var15 = new ChatComponentText("%");
                    var15.getChatStyle().setParentStyle(this.getChatStyle());
                    this.children.add(var15);
                } else {
                    if (!"s".equals(var14)) {
                        throw new ChatComponentTranslationFormatException(this, "Unsupported format: '" + var9 + "'");
                    }

                    String var10 = var3.group(1);
                    int var11 = var10 != null ? Integer.parseInt(var10) - 1 : var4++;
                    if (var11 < this.formatArgs.length) {
                        this.children.add(this.getFormatArgumentAsComponent(var11));
                    }
                }

                var5 = var6;
            }

            if (var5 < par0.length()) {
                ChatComponentText var13 = new ChatComponentText(String.format(par0.substring(var5)));
                var13.getChatStyle().setParentStyle(this.getChatStyle());
                this.children.add(var13);
            }
        } catch (IllegalFormatException var12) {
            throw new ChatComponentTranslationFormatException(this, var12);
        }
    }

    private IChatComponent getFormatArgumentAsComponent(int par0) {
        if (par0 >= this.formatArgs.length) {
            throw new ChatComponentTranslationFormatException(this, par0);
        }

        Object var2 = this.formatArgs[par0];
        IChatComponent var3;
        if (var2 instanceof IChatComponent) {
            var3 = (IChatComponent)var2;
        } else {
            var3 = new ChatComponentText(var2 == null ? "null" : var2.toString());
            var3.getChatStyle().setParentStyle(this.getChatStyle());
        }

        return var3;
    }

    @Override
    public IChatComponent setChatStyle(ChatStyle par0) {
        super.setChatStyle(par0);

        for (Object var5 : this.formatArgs) {
            if (var5 instanceof IChatComponent) {
                ((IChatComponent)var5).getChatStyle().setParentStyle(this.getChatStyle());
            }
        }

        if (this.lastTranslationUpdateTimeInMilliseconds > -1L) {
            for (IChatComponent var7 : this.children) {
                var7.getChatStyle().setParentStyle(par0);
            }
        }

        return this;
    }

    @Override
    public Iterator<IChatComponent> iterator() {
        this.ensureInitialized();
        return Iterators.concat(createDeepCopyIterator(this.children), createDeepCopyIterator(this.siblings));
    }

    @Override
    public String getUnformattedTextForChat() {
        this.ensureInitialized();
        StringBuilder var1 = new StringBuilder();

        for (IChatComponent var3 : this.children) {
            var1.append(var3.getUnformattedTextForChat());
        }

        return var1.toString();
    }

    public ChatComponentTranslation createCopy() {
        Object[] var1 = new Object[this.formatArgs.length];

        for (int var2 = 0; var2 < this.formatArgs.length; var2++) {
            if (this.formatArgs[var2] instanceof IChatComponent) {
                var1[var2] = ((IChatComponent)this.formatArgs[var2]).createCopy();
            } else {
                var1[var2] = this.formatArgs[var2];
            }
        }

        ChatComponentTranslation var5 = new ChatComponentTranslation(this.key, var1);
        var5.setChatStyle(this.getChatStyle().createShallowCopy());

        for (IChatComponent var4 : this.getSiblings()) {
            var5.appendSibling(var4.createCopy());
        }

        return var5;
    }

    @Override
    public boolean equals(Object par0) {
        if (this == par0) {
            return true;
        }

        if (!(par0 instanceof ChatComponentTranslation)) {
            return false;
        }

        ChatComponentTranslation var2 = (ChatComponentTranslation)par0;
        return Arrays.equals(this.formatArgs, var2.formatArgs) && this.key.equals(var2.key) && super.equals(par0);
    }

    @Override
    public int hashCode() {
        int var1 = super.hashCode();
        var1 = 31 * var1 + this.key.hashCode();
        return 31 * var1 + Arrays.hashCode(this.formatArgs);
    }

    @Override
    public String toString() {
        return "TranslatableComponent{key='"
            + this.key
            + '\''
            + ", args="
            + Arrays.toString(this.formatArgs)
            + ", siblings="
            + this.siblings
            + ", style="
            + this.getChatStyle()
            + '}';
    }

    public String getKey() {
        return this.key;
    }

    public Object[] getFormatArgs() {
        return this.formatArgs;
    }
}
