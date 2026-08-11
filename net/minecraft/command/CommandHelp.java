package net.minecraft.command;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.event.ClickEvent;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.BlockPos;
import net.minecraft.util.ChatComponentTranslation;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.MathHelper;

public class CommandHelp extends CommandBase {
    @Override
    public String getCommandName() {
        return "help";
    }

    @Override
    public int getRequiredPermissionLevel() {
        return 0;
    }

    @Override
    public String getCommandUsage(ICommandSender par0) {
        return "commands.help.usage";
    }

    @Override
    public List<String> getCommandAliases() {
        return Arrays.asList("?");
    }

    @Override
    public void processCommand(ICommandSender par0, String[] par1) throws CommandException {
        List var3 = this.getSortedPossibleCommands(par0);
        byte var4 = 7;
        int var5 = (var3.size() - 1) / 7;
        int var6 = 0;

        try {
            var6 = par1.length == 0 ? 0 : parseInt(par1[0], 1, var5 + 1) - 1;
        } catch (NumberInvalidException var12) {
            Map var8 = this.getCommands();
            ICommand var9 = (ICommand)var8.get(par1[0]);
            if (var9 != null) {
                throw new WrongUsageException(var9.getCommandUsage(par0));
            }

            if (MathHelper.parseIntWithDefault(par1[0], -1) != -1) {
                throw var12;
            }

            throw new CommandNotFoundException();
        }

        int var7 = Math.min((var6 + 1) * 7, var3.size());
        ChatComponentTranslation var14 = new ChatComponentTranslation("commands.help.header", var6 + 1, var5 + 1);
        var14.getChatStyle().setColor(EnumChatFormatting.DARK_GREEN);
        par0.addChatMessage(var14);

        for (int var15 = var6 * 7; var15 < var7; var15++) {
            ICommand var10 = (ICommand)var3.get(var15);
            ChatComponentTranslation var11 = new ChatComponentTranslation(var10.getCommandUsage(par0));
            var11.getChatStyle()
                .setChatClickEvent(
                    new ClickEvent(ClickEvent.Action.SUGGEST_COMMAND, "/" + var10.getCommandName() + " ")
                );
            par0.addChatMessage(var11);
        }

        if (var6 == 0 && par0 instanceof EntityPlayer) {
            ChatComponentTranslation var16 = new ChatComponentTranslation("commands.help.footer");
            var16.getChatStyle().setColor(EnumChatFormatting.GREEN);
            par0.addChatMessage(var16);
        }
    }

    protected List<ICommand> getSortedPossibleCommands(ICommandSender par0) {
        List var2 = MinecraftServer.getServer().getCommandManager().getPossibleCommands(par0);
        Collections.sort(var2);
        return var2;
    }

    protected Map<String, ICommand> getCommands() {
        return MinecraftServer.getServer().getCommandManager().getCommands();
    }

    @Override
    public List<String> addTabCompletionOptions(ICommandSender par0, String[] par1, BlockPos par2) {
        if (par1.length == 1) {
            Set var4 = this.getCommands().keySet();
            return getListOfStringsMatchingLastWord(par1, var4.toArray(new String[var4.size()]));
        } else {
            return null;
        }
    }
}
