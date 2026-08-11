package net.minecraft.command;

import java.util.List;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.Vec3;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;

public class CommandParticle extends CommandBase {
    @Override
    public String getCommandName() {
        return "particle";
    }

    @Override
    public int getRequiredPermissionLevel() {
        return 2;
    }

    @Override
    public String getCommandUsage(ICommandSender par0) {
        return "commands.particle.usage";
    }

    @Override
    public void processCommand(ICommandSender par0, String[] par1) throws CommandException {
        if (par1.length < 8) {
            throw new WrongUsageException("commands.particle.usage");
        }

        boolean var3 = false;
        EnumParticleTypes var4 = null;

        for (EnumParticleTypes var8 : EnumParticleTypes.values()) {
            if (var8.hasArguments()) {
                if (par1[0].startsWith(var8.getParticleName())) {
                    var3 = true;
                    var4 = var8;
                    break;
                }
            } else if (par1[0].equals(var8.getParticleName())) {
                var3 = true;
                var4 = var8;
                break;
            }
        }

        if (!var3) {
            throw new CommandException("commands.particle.notFound", par1[0]);
        }

        String var30 = par1[0];
        Vec3 var31 = par0.getPositionVector();
        double var32 = (float)parseDouble(var31.xCoord, par1[1], true);
        double var9 = (float)parseDouble(var31.yCoord, par1[2], true);
        double var11 = (float)parseDouble(var31.zCoord, par1[3], true);
        double var13 = (float)parseDouble(par1[4]);
        double var15 = (float)parseDouble(par1[5]);
        double var17 = (float)parseDouble(par1[6]);
        double var19 = (float)parseDouble(par1[7]);
        int var21 = 0;
        if (par1.length > 8) {
            var21 = parseInt(par1[8], 0);
        }

        boolean var22 = false;
        if (par1.length > 9 && "force".equals(par1[9])) {
            var22 = true;
        }

        World var23 = par0.getEntityWorld();
        if (var23 instanceof WorldServer) {
            WorldServer var24 = (WorldServer)var23;
            int[] var25 = new int[var4.getArgumentCount()];
            if (var4.hasArguments()) {
                String[] var26 = par1[0].split("_", 3);

                for (int var27 = 1; var27 < var26.length; var27++) {
                    try {
                        var25[var27 - 1] = Integer.parseInt(var26[var27]);
                    } catch (NumberFormatException var29) {
                        throw new CommandException("commands.particle.notFound", par1[0]);
                    }
                }
            }

            var24.spawnParticle(var4, var22, var32, var9, var11, var21, var13, var15, var17, var19, var25);
            notifyOperators(par0, this, "commands.particle.success", var30, Math.max(var21, 1));
        }
    }

    @Override
    public List<String> addTabCompletionOptions(ICommandSender par0, String[] par1, BlockPos par2) {
        return par1.length == 1
            ? getListOfStringsMatchingLastWord(par1, EnumParticleTypes.getParticleNames())
            : (
                par1.length > 1 && par1.length <= 4
                    ? func_175771_a(par1, 1, par2)
                    : (par1.length == 10 ? getListOfStringsMatchingLastWord(par1, "normal", "force") : null)
            );
    }
}
