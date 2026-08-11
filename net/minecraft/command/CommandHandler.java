package net.minecraft.command;

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import net.minecraft.entity.Entity;
import net.minecraft.util.BlockPos;
import net.minecraft.util.ChatComponentTranslation;
import net.minecraft.util.EnumChatFormatting;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class CommandHandler implements ICommandManager {
    private static final Logger logger = LogManager.getLogger();
    private final Map<String, ICommand> commandMap = Maps.newHashMap();
    private final Set<ICommand> commandSet = Sets.newHashSet();

    @Override
    public int executeCommand(ICommandSender par0, String par1) {
        par1 = par1.trim();
        if (par1.startsWith("/")) {
            par1 = par1.substring(1);
        }

        String[] var3 = par1.split(" ");
        String var4 = var3[0];
        var3 = dropFirstString(var3);
        ICommand var5 = this.commandMap.get(var4);
        int var6 = this.getUsernameIndex(var5, var3);
        int var7 = 0;
        if (var5 == null) {
            ChatComponentTranslation var8 = new ChatComponentTranslation("commands.generic.notFound");
            var8.getChatStyle().setColor(EnumChatFormatting.RED);
            par0.addChatMessage(var8);
        } else if (var5.canCommandSenderUseCommand(par0)) {
            if (var6 > -1) {
                List var14 = PlayerSelector.matchEntities(par0, var3[var6], Entity.class);
                String var9 = var3[var6];
                par0.setCommandStat(CommandResultStats.Type.AFFECTED_ENTITIES, var14.size());

                for (Entity var11 : var14) {
                    var3[var6] = var11.getUniqueID().toString();
                    if (this.tryExecute(par0, var3, var5, par1)) {
                        var7++;
                    }
                }

                var3[var6] = var9;
            } else {
                par0.setCommandStat(CommandResultStats.Type.AFFECTED_ENTITIES, 1);
                if (this.tryExecute(par0, var3, var5, par1)) {
                    var7++;
                }
            }
        } else {
            ChatComponentTranslation var15 = new ChatComponentTranslation("commands.generic.permission");
            var15.getChatStyle().setColor(EnumChatFormatting.RED);
            par0.addChatMessage(var15);
        }

        par0.setCommandStat(CommandResultStats.Type.SUCCESS_COUNT, var7);
        return var7;
    }

    protected boolean tryExecute(ICommandSender par0, String[] par1, ICommand par2, String par3) {
        try {
            par2.processCommand(par0, par1);
            return true;
        } catch (WrongUsageException var7) {
            ChatComponentTranslation var11 = new ChatComponentTranslation(
                "commands.generic.usage", new ChatComponentTranslation(var7.getMessage(), var7.getErrorObjects())
            );
            var11.getChatStyle().setColor(EnumChatFormatting.RED);
            par0.addChatMessage(var11);
        } catch (CommandException var8) {
            ChatComponentTranslation var10 = new ChatComponentTranslation(var8.getMessage(), var8.getErrorObjects());
            var10.getChatStyle().setColor(EnumChatFormatting.RED);
            par0.addChatMessage(var10);
        } catch (Throwable var9) {
            ChatComponentTranslation var6 = new ChatComponentTranslation("commands.generic.exception");
            var6.getChatStyle().setColor(EnumChatFormatting.RED);
            par0.addChatMessage(var6);
            logger.warn("Couldn't process command: '" + par3 + "'");
        }

        return false;
    }

    public ICommand registerCommand(ICommand par0) {
        this.commandMap.put(par0.getCommandName(), par0);
        this.commandSet.add(par0);

        for (String var3 : par0.getCommandAliases()) {
            ICommand var4 = this.commandMap.get(var3);
            if (var4 == null || !var4.getCommandName().equals(var3)) {
                this.commandMap.put(var3, par0);
            }
        }

        return par0;
    }

    private static String[] dropFirstString(String[] par0) {
        String[] var1 = new String[par0.length - 1];
        System.arraycopy(par0, 1, var1, 0, par0.length - 1);
        return var1;
    }

    @Override
    public List<String> getTabCompletionOptions(ICommandSender par0, String par1, BlockPos par2) {
        String[] var4 = par1.split(" ", -1);
        String var5 = var4[0];
        if (var4.length == 1) {
            ArrayList var9 = Lists.newArrayList();

            for (Entry var8 : this.commandMap.entrySet()) {
                if (CommandBase.doesStringStartWith(var5, (String)var8.getKey())
                    && ((ICommand)var8.getValue()).canCommandSenderUseCommand(par0)) {
                    var9.add(var8.getKey());
                }
            }

            return var9;
        } else {
            if (var4.length > 1) {
                ICommand var6 = this.commandMap.get(var5);
                if (var6 != null && var6.canCommandSenderUseCommand(par0)) {
                    return var6.addTabCompletionOptions(par0, dropFirstString(var4), par2);
                }
            }

            return null;
        }
    }

    @Override
    public List<ICommand> getPossibleCommands(ICommandSender par0) {
        ArrayList var2 = Lists.newArrayList();

        for (ICommand var4 : this.commandSet) {
            if (var4.canCommandSenderUseCommand(par0)) {
                var2.add(var4);
            }
        }

        return var2;
    }

    @Override
    public Map<String, ICommand> getCommands() {
        return this.commandMap;
    }

    private int getUsernameIndex(ICommand par0, String[] par1) {
        if (par0 == null) {
            return -1;
        }

        for (int var3 = 0; var3 < par1.length; var3++) {
            if (par0.isUsernameIndex(par1, var3) && PlayerSelector.matchesMultiplePlayers(par1[var3])) {
                return var3;
            }
        }

        return -1;
    }
}
