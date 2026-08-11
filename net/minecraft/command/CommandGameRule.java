package net.minecraft.command;

import java.util.List;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.network.play.server.S19PacketEntityStatus;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.BlockPos;
import net.minecraft.util.ChatComponentText;
import net.minecraft.world.GameRules;

public class CommandGameRule extends CommandBase {
    @Override
    public String getCommandName() {
        return "gamerule";
    }

    @Override
    public int getRequiredPermissionLevel() {
        return 2;
    }

    @Override
    public String getCommandUsage(ICommandSender par0) {
        return "commands.gamerule.usage";
    }

    @Override
    public void processCommand(ICommandSender par0, String[] par1) throws CommandException {
        GameRules var3 = this.getGameRules();
        String var4 = par1.length > 0 ? par1[0] : "";
        String var5 = par1.length > 1 ? buildString(par1, 1) : "";
        switch (par1.length) {
            case 0:
                par0.addChatMessage(new ChatComponentText(joinNiceString(var3.getRules())));
                break;
            case 1:
                if (!var3.hasRule(var4)) {
                    throw new CommandException("commands.gamerule.norule", var4);
                }

                String var6 = var3.getString(var4);
                par0.addChatMessage(new ChatComponentText(var4).appendText(" = ").appendText(var6));
                par0.setCommandStat(CommandResultStats.Type.QUERY_RESULT, var3.getInt(var4));
                break;
            default:
                if (var3.areSameType(var4, GameRules.ValueType.BOOLEAN_VALUE)
                    && !"true".equals(var5)
                    && !"false".equals(var5)) {
                    throw new CommandException("commands.generic.boolean.invalid", var5);
                }

                var3.setOrCreateGameRule(var4, var5);
                func_175773_a(var3, var4);
                notifyOperators(par0, this, "commands.gamerule.success");
        }
    }

    public static void func_175773_a(GameRules par0, String par1) {
        if ("reducedDebugInfo".equals(par1)) {
            byte var2 = (byte)(par0.getBoolean(par1) ? 22 : 23);

            for (EntityPlayerMP var4 : MinecraftServer.getServer().getConfigurationManager().getPlayerList()) {
                var4.playerNetServerHandler.sendPacket(new S19PacketEntityStatus(var4, var2));
            }
        }
    }

    @Override
    public List<String> addTabCompletionOptions(ICommandSender par0, String[] par1, BlockPos par2) {
        if (par1.length == 1) {
            return getListOfStringsMatchingLastWord(par1, this.getGameRules().getRules());
        }

        if (par1.length == 2) {
            GameRules var4 = this.getGameRules();
            if (var4.areSameType(par1[0], GameRules.ValueType.BOOLEAN_VALUE)) {
                return getListOfStringsMatchingLastWord(par1, "true", "false");
            }
        }

        return null;
    }

    private GameRules getGameRules() {
        return MinecraftServer.getServer().worldServerForDimension(0).getGameRules();
    }
}
