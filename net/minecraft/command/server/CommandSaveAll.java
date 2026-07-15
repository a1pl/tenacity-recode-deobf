package net.minecraft.command.server;

import net.minecraft.command.CommandBase;
import net.minecraft.command.CommandException;
import net.minecraft.command.ICommandSender;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.ChatComponentTranslation;
import net.minecraft.util.IProgressUpdate;
import net.minecraft.world.MinecraftException;
import net.minecraft.world.WorldServer;

public class CommandSaveAll extends CommandBase {
   @Override
   public String getCommandName() {
      return "save-all";
   }

   @Override
   public String getCommandUsage(ICommandSender var1) {
      return "commands.save.usage";
   }

   // CFNOTE: Handled exception range with multiple entry points by splitting it
   // CFNOTE: Duplicated exception handlers to handle obfuscated exceptions
   @Override
   public void processCommand(ICommandSender var1, String[] var2) throws CommandException {
      MinecraftServer var3 = MinecraftServer.getServer();
      var1.addChatMessage(new ChatComponentTranslation("commands.save.start"));
      if (var3.getConfigurationManager() != null) {
         var3.getConfigurationManager().saveAllPlayerData();
      }

      int var4 = 0;

      label50:
      while (true) {
         label48: {
            try {
               if (var4 < var3.worldServers.length) {
                  if (var3.worldServers[var4] != null) {
                     WorldServer var10 = var3.worldServers[var4];
                     boolean var11 = var10.disableLevelSaving;
                     var10.disableLevelSaving = false;
                     var10.saveAllChunks(true, (IProgressUpdate)null);
                     var10.disableLevelSaving = var11;
                  }
                  break label48;
               }

               if (var2.length <= 0 || !"flush".equals(var2[0])) {
                  break;
               }

               var1.addChatMessage(new ChatComponentTranslation("commands.save.flushStart"));
               var4 = 0;
            } catch (MinecraftException var8) {
               notifyOperators(var1, this, "commands.save.failed", var8.getMessage());
               return;
            }

            while (true) {
               try {
                  if (var4 >= var3.worldServers.length) {
                     var1.addChatMessage(new ChatComponentTranslation("commands.save.flushEnd"));
                     break label50;
                  }

                  if (var3.worldServers[var4] != null) {
                     WorldServer var5 = var3.worldServers[var4];
                     boolean var6 = var5.disableLevelSaving;
                     var5.disableLevelSaving = false;
                     var5.saveChunkData();
                     var5.disableLevelSaving = var6;
                  }
               } catch (MinecraftException var7) {
                  notifyOperators(var1, this, "commands.save.failed", var7.getMessage());
                  return;
               }

               var4++;
            }
         }

         var4++;
      }

      notifyOperators(var1, this, "commands.save.success");
   }
}
