package net.minecraft.command;

import com.google.gson.JsonParseException;
import java.util.List;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.network.play.server.S45PacketTitle;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.BlockPos;
import net.minecraft.util.ChatComponentProcessor;
import net.minecraft.util.IChatComponent;
import org.apache.commons.lang3.exception.ExceptionUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class CommandTitle extends CommandBase {
    private static final Logger LOGGER = LogManager.getLogger();

    @Override
    public String getCommandName() {
        return "title";
    }

    @Override
    public int getRequiredPermissionLevel() {
        return 2;
    }

    @Override
    public String getCommandUsage(ICommandSender par0) {
        return "commands.title.usage";
    }

    @Override
    public void processCommand(ICommandSender par0, String[] par1) throws CommandException {
        if (par1.length < 2) {
            throw new WrongUsageException("commands.title.usage");
        }

        if (par1.length < 3) {
            if ("title".equals(par1[1]) || "subtitle".equals(par1[1])) {
                throw new WrongUsageException("commands.title.usage.title");
            }

            if ("times".equals(par1[1])) {
                throw new WrongUsageException("commands.title.usage.times");
            }
        }

        EntityPlayerMP var3 = getPlayer(par0, par1[0]);
        S45PacketTitle.Type var4 = S45PacketTitle.Type.byName(par1[1]);
        if (var4 == S45PacketTitle.Type.CLEAR || var4 == S45PacketTitle.Type.RESET) {
            if (par1.length != 2) {
                throw new WrongUsageException("commands.title.usage");
            }

            S45PacketTitle var11 = new S45PacketTitle(var4, (IChatComponent)null);
            var3.playerNetServerHandler.sendPacket(var11);
            notifyOperators(par0, this, "commands.title.success");
        } else if (var4 == S45PacketTitle.Type.TIMES) {
            if (par1.length != 5) {
                throw new WrongUsageException("commands.title.usage");
            }

            int var5 = parseInt(par1[2]);
            int var6 = parseInt(par1[3]);
            int var7 = parseInt(par1[4]);
            S45PacketTitle var8 = new S45PacketTitle(var5, var6, var7);
            var3.playerNetServerHandler.sendPacket(var8);
            notifyOperators(par0, this, "commands.title.success");
        } else {
            if (par1.length < 3) {
                throw new WrongUsageException("commands.title.usage");
            }

            String var10 = buildString(par1, 2);

            IChatComponent var12;
            try {
                var12 = IChatComponent.Serializer.jsonToComponent(var10);
            } catch (JsonParseException var9) {
                Throwable var14 = ExceptionUtils.getRootCause(var9);
                throw new SyntaxErrorException(
                    "commands.tellraw.jsonException", var14 == null ? "" : var14.getMessage()
                );
            }

            S45PacketTitle var13 = new S45PacketTitle(var4, ChatComponentProcessor.processComponent(par0, var12, var3));
            var3.playerNetServerHandler.sendPacket(var13);
            notifyOperators(par0, this, "commands.title.success");
        }
    }

    @Override
    public List<String> addTabCompletionOptions(ICommandSender par0, String[] par1, BlockPos par2) {
        return par1.length == 1
            ? getListOfStringsMatchingLastWord(par1, MinecraftServer.getServer().getAllUsernames())
            : (par1.length == 2 ? getListOfStringsMatchingLastWord(par1, S45PacketTitle.Type.getNames()) : null);
    }

    @Override
    public boolean isUsernameIndex(String[] par0, int par1) {
        return par1 == 0;
    }
}
