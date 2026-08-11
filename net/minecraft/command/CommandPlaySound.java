package net.minecraft.command;

import java.util.List;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.network.play.server.S29PacketSoundEffect;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.BlockPos;
import net.minecraft.util.Vec3;

public class CommandPlaySound extends CommandBase {
    @Override
    public String getCommandName() {
        return "playsound";
    }

    @Override
    public int getRequiredPermissionLevel() {
        return 2;
    }

    @Override
    public String getCommandUsage(ICommandSender par0) {
        return "commands.playsound.usage";
    }

    @Override
    public void processCommand(ICommandSender par0, String[] par1) throws CommandException {
        if (par1.length < 2) {
            throw new WrongUsageException(this.getCommandUsage(par0));
        }

        int var3 = 0;
        String var4 = par1[var3++];
        EntityPlayerMP var5 = getPlayer(par0, par1[var3++]);
        Vec3 var6 = par0.getPositionVector();
        double var7 = var6.xCoord;
        if (par1.length > var3) {
            var7 = parseDouble(var7, par1[var3++], true);
        }

        double var9 = var6.yCoord;
        if (par1.length > var3) {
            var9 = parseDouble(var9, par1[var3++], 0, 0, false);
        }

        double var11 = var6.zCoord;
        if (par1.length > var3) {
            var11 = parseDouble(var11, par1[var3++], true);
        }

        double var13 = 1.0;
        if (par1.length > var3) {
            var13 = parseDouble(par1[var3++], 0.0, Float.MAX_VALUE);
        }

        double var15 = 1.0;
        if (par1.length > var3) {
            var15 = parseDouble(par1[var3++], 0.0, 2.0);
        }

        double var17 = 0.0;
        if (par1.length > var3) {
            var17 = parseDouble(par1[var3], 0.0, 1.0);
        }

        double var19 = var13 > 1.0 ? var13 * 16.0 : 16.0;
        double var21 = var5.getDistance(var7, var9, var11);
        if (var21 > var19) {
            if (var17 <= 0.0) {
                throw new CommandException("commands.playsound.playerTooFar", var5.getName());
            }

            double var23 = var7 - var5.posX;
            double var25 = var9 - var5.posY;
            double var27 = var11 - var5.posZ;
            double var29 = Math.sqrt(var23 * var23 + var25 * var25 + var27 * var27);
            if (var29 > 0.0) {
                var7 = var5.posX + var23 / var29 * 2.0;
                var9 = var5.posY + var25 / var29 * 2.0;
                var11 = var5.posZ + var27 / var29 * 2.0;
            }

            var13 = var17;
        }

        var5.playerNetServerHandler
            .sendPacket(new S29PacketSoundEffect(var4, var7, var9, var11, (float)var13, (float)var15));
        notifyOperators(par0, this, "commands.playsound.success", var4, var5.getName());
    }

    @Override
    public List<String> addTabCompletionOptions(ICommandSender par0, String[] par1, BlockPos par2) {
        return par1.length == 2
            ? getListOfStringsMatchingLastWord(par1, MinecraftServer.getServer().getAllUsernames())
            : (par1.length > 2 && par1.length <= 5 ? func_175771_a(par1, 2, par2) : null);
    }

    @Override
    public boolean isUsernameIndex(String[] par0, int par1) {
        return par1 == 1;
    }
}
