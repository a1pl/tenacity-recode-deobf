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

   public ChatComponentTranslation(String var1, Object... var2) {
      this.key = var1;
      this.formatArgs = var2;

      for (Object var6 : var2) {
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

   // CFNOTE: Handled exception range with multiple entry points by splitting it
   // CFNOTE: Duplicated exception handlers to handle obfuscated exceptions
   protected void initializeFromFormat(String var1) {
      Matcher var3 = stringVariablePattern.matcher(var1);
      int var4 = 0;
      int var5 = 0;

      while (true) {
         int var6;
         label51: {
            int var10000;
            label50: {
               try {
                  if (!var3.find(var5)) {
                     if (var5 < var1.length()) {
                        ChatComponentText var14 = new ChatComponentText(String.format(var1.substring(var5)));
                        var14.getChatStyle().setParentStyle(this.getChatStyle());
                        this.children.add(var14);
                     }
                     break;
                  }

                  int var7 = var3.start();
                  var6 = var3.end();
                  if (var7 > var5) {
                     ChatComponentText var8 = new ChatComponentText(String.format(var1.substring(var5, var7)));
                     var8.getChatStyle().setParentStyle(this.getChatStyle());
                     this.children.add(var8);
                  }

                  String var15 = var3.group(2);
                  String var9 = var1.substring(var7, var6);
                  if ("%".equals(var15) && "%%".equals(var9)) {
                     ChatComponentText var16 = new ChatComponentText("%");
                     var16.getChatStyle().setParentStyle(this.getChatStyle());
                     this.children.add(var16);
                     break label51;
                  }

                  if (!"s".equals(var15)) {
                     throw new ChatComponentTranslationFormatException(this, "Unsupported format: '" + var9 + "'");
                  }

                  String var10 = var3.group(1);
                  if (var10 != null) {
                     var10000 = Integer.parseInt(var10) - 1;
                     break label50;
                  }
               } catch (IllegalFormatException var13) {
                  throw new ChatComponentTranslationFormatException(this, var13);
               }

               var10000 = var4++;
            }

            try {
               int var11 = var10000;
               if (var11 < this.formatArgs.length) {
                  this.children.add(this.getFormatArgumentAsComponent(var11));
               }
            } catch (IllegalFormatException var12) {
               throw new ChatComponentTranslationFormatException(this, var12);
            }
         }

         var5 = var6;
      }
   }

   private IChatComponent getFormatArgumentAsComponent(int var1) {
      if (var1 >= this.formatArgs.length) {
         throw new ChatComponentTranslationFormatException(this, var1);
      } else {
         Object var2 = this.formatArgs[var1];
         Object var3;
         if (var2 instanceof IChatComponent) {
            var3 = (IChatComponent)var2;
         } else {
            var3 = new ChatComponentText(var2 == null ? "null" : var2.toString());
            ((IChatComponent)var3).getChatStyle().setParentStyle(this.getChatStyle());
         }

         return (IChatComponent)var3;
      }
   }

   @Override
   public IChatComponent setChatStyle(ChatStyle var1) {
      super.setChatStyle(var1);

      for (Object var5 : this.formatArgs) {
         if (var5 instanceof IChatComponent) {
            ((IChatComponent)var5).getChatStyle().setParentStyle(this.getChatStyle());
         }
      }

      if (this.lastTranslationUpdateTimeInMilliseconds > -1L) {
         for (IChatComponent var7 : this.children) {
            var7.getChatStyle().setParentStyle(var1);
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
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof ChatComponentTranslation)) {
         return false;
      } else {
         ChatComponentTranslation var2 = (ChatComponentTranslation)var1;
         return Arrays.equals(this.formatArgs, var2.formatArgs) && this.key.equals(var2.key) && super.equals(var1);
      }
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
