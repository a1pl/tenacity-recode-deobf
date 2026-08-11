package net.minecraft.command.server;

import java.util.EnumSet;
import java.util.List;
import net.minecraft.command.CommandBase;
import net.minecraft.command.CommandException;
import net.minecraft.command.ICommandSender;
import net.minecraft.command.WrongUsageException;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.network.play.server.S08PacketPlayerPosLook;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MathHelper;

public class CommandTeleport extends CommandBase {
    @Override
    public String getCommandName() {
        return "tp";
    }

    @Override
    public int getRequiredPermissionLevel() {
        return 2;
    }

    @Override
    public String getCommandUsage(ICommandSender par0) {
        return "commands.tp.usage";
    }

    @Override
    public void processCommand(ICommandSender par0, String[] par1) throws CommandException {
        if (par1.length < 1) {
            throw new WrongUsageException("commands.tp.usage");
        }

        byte var3 = 0;
        Entity var4;
        if (par1.length != 2 && par1.length != 4 && par1.length != 6) {
            var4 = getCommandSenderAsPlayer(par0);
        } else {
            var4 = getEntity(par0, par1[0]);
            var3 = 1;
        }

        if (par1.length != 1 && par1.length != 2) {
            if (par1.length < var3 + 3) {
                throw new WrongUsageException("commands.tp.usage");
            }

            if (var4.worldObj != null) {
                int var14 = var3 + 1;
                CommandBase.CoordinateArg var6 = parseCoordinate(var4.posX, par1[var3], true);
                CommandBase.CoordinateArg var7 = parseCoordinate(var4.posY, par1[var14++], 0, 0, false);
                CommandBase.CoordinateArg var8 = parseCoordinate(var4.posZ, par1[var14++], true);
                CommandBase.CoordinateArg var9 = parseCoordinate(
                    var4.rotationYaw, par1.length > var14 ? par1[var14++] : "~", false
                );
                CommandBase.CoordinateArg var10 = parseCoordinate(
                    var4.rotationPitch, par1.length > var14 ? par1[var14] : "~", false
                );
                if (var4 instanceof EntityPlayerMP) {
                    EnumSet var17 = EnumSet.noneOf(S08PacketPlayerPosLook.EnumFlags.class);
                    if (var6.func_179630_c()) {
                        var17.add(S08PacketPlayerPosLook.EnumFlags.X);
                    }

                    if (var7.func_179630_c()) {
                        var17.add(S08PacketPlayerPosLook.EnumFlags.Y);
                    }

                    if (var8.func_179630_c()) {
                        var17.add(S08PacketPlayerPosLook.EnumFlags.Z);
                    }

                    if (var10.func_179630_c()) {
                        var17.add(S08PacketPlayerPosLook.EnumFlags.X_ROT);
                    }

                    if (var9.func_179630_c()) {
                        var17.add(S08PacketPlayerPosLook.EnumFlags.Y_ROT);
                    }

                    float var18 = (float)var9.func_179629_b();
                    if (!var9.func_179630_c()) {
                        var18 = MathHelper.wrapAngleTo180_float(var18);
                    }

                    float var13 = (float)var10.func_179629_b();
                    if (!var10.func_179630_c()) {
                        var13 = MathHelper.wrapAngleTo180_float(var13);
                    }

                    if (var13 > 90.0F || var13 < -90.0F) {
                        var13 = MathHelper.wrapAngleTo180_float(180.0F - var13);
                        var18 = MathHelper.wrapAngleTo180_float(var18 + 180.0F);
                    }

                    var4.mountEntity((Entity)null);
                    ((EntityPlayerMP)var4)
                        .playerNetServerHandler
                        .setPlayerLocation(
                            var6.func_179629_b(), var7.func_179629_b(), var8.func_179629_b(), var18, var13, var17
                        );
                    var4.setRotationYawHead(var18);
                } else {
                    float var11 = (float)MathHelper.wrapAngleTo180_double(var9.func_179628_a());
                    float var12 = (float)MathHelper.wrapAngleTo180_double(var10.func_179628_a());
                    if (var12 > 90.0F || var12 < -90.0F) {
                        var12 = MathHelper.wrapAngleTo180_float(180.0F - var12);
                        var11 = MathHelper.wrapAngleTo180_float(var11 + 180.0F);
                    }

                    var4.setLocationAndAngles(
                        var6.func_179628_a(), var7.func_179628_a(), var8.func_179628_a(), var11, var12
                    );
                    var4.setRotationYawHead(var11);
                }

                notifyOperators(
                    par0,
                    this,
                    "commands.tp.success.coordinates",
                    var4.getName(),
                    var6.func_179628_a(),
                    var7.func_179628_a(),
                    var8.func_179628_a()
                );
            }
        } else {
            Entity var5 = getEntity(par0, par1[par1.length - 1]);
            if (var5.worldObj != var4.worldObj) {
                throw new CommandException("commands.tp.notSameDimension");
            }

            var4.mountEntity((Entity)null);
            if (var4 instanceof EntityPlayerMP) {
                ((EntityPlayerMP)var4)
                    .playerNetServerHandler
                    .setPlayerLocation(var5.posX, var5.posY, var5.posZ, var5.rotationYaw, var5.rotationPitch);
            } else {
                var4.setLocationAndAngles(var5.posX, var5.posY, var5.posZ, var5.rotationYaw, var5.rotationPitch);
            }

            notifyOperators(par0, this, "commands.tp.success", var4.getName(), var5.getName());
        }
    }

    @Override
    public List<String> addTabCompletionOptions(ICommandSender par0, String[] par1, BlockPos par2) {
        return par1.length != 1 && par1.length != 2
            ? null
            : getListOfStringsMatchingLastWord(par1, MinecraftServer.getServer().getAllUsernames());
    }

    @Override
    public boolean isUsernameIndex(String[] par0, int par1) {
        return par1 == 0;
    }
}
