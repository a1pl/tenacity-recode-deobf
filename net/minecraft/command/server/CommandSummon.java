package net.minecraft.command.server;

import java.util.List;
import net.minecraft.command.CommandBase;
import net.minecraft.command.CommandException;
import net.minecraft.command.ICommandSender;
import net.minecraft.command.WrongUsageException;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityList;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.IEntityLivingData;
import net.minecraft.entity.effect.EntityLightningBolt;
import net.minecraft.nbt.JsonToNBT;
import net.minecraft.nbt.NBTException;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.BlockPos;
import net.minecraft.util.IChatComponent;
import net.minecraft.util.Vec3;
import net.minecraft.world.World;

public class CommandSummon extends CommandBase {
    @Override
    public String getCommandName() {
        return "summon";
    }

    @Override
    public int getRequiredPermissionLevel() {
        return 2;
    }

    @Override
    public String getCommandUsage(ICommandSender par0) {
        return "commands.summon.usage";
    }

    @Override
    public void processCommand(ICommandSender par0, String[] par1) throws CommandException {
        if (par1.length < 1) {
            throw new WrongUsageException("commands.summon.usage");
        }

        String var3 = par1[0];
        BlockPos var4 = par0.getPosition();
        Vec3 var5 = par0.getPositionVector();
        double var6 = var5.xCoord;
        double var8 = var5.yCoord;
        double var10 = var5.zCoord;
        if (par1.length >= 4) {
            var6 = parseDouble(var6, par1[1], true);
            var8 = parseDouble(var8, par1[2], false);
            var10 = parseDouble(var10, par1[3], true);
            var4 = new BlockPos(var6, var8, var10);
        }

        World var12 = par0.getEntityWorld();
        if (!var12.isBlockLoaded(var4)) {
            throw new CommandException("commands.summon.outOfWorld");
        }

        if ("LightningBolt".equals(var3)) {
            var12.addWeatherEffect(new EntityLightningBolt(var12, var6, var8, var10));
            notifyOperators(par0, this, "commands.summon.success");
        } else {
            NBTTagCompound var13 = new NBTTagCompound();
            boolean var14 = false;
            if (par1.length >= 5) {
                IChatComponent var15 = getChatComponentFromNthArg(par0, par1, 4);

                try {
                    var13 = JsonToNBT.getTagFromJson(var15.getUnformattedText());
                    var14 = true;
                } catch (NBTException var20) {
                    throw new CommandException("commands.summon.tagError", var20.getMessage());
                }
            }

            var13.setString("id", var3);

            Entity var21;
            try {
                var21 = EntityList.createEntityFromNBT(var13, var12);
            } catch (RuntimeException var19) {
                throw new CommandException("commands.summon.failed");
            }

            if (var21 == null) {
                throw new CommandException("commands.summon.failed");
            }

            var21.setLocationAndAngles(var6, var8, var10, var21.rotationYaw, var21.rotationPitch);
            if (!var14 && var21 instanceof EntityLiving) {
                ((EntityLiving)var21)
                    .onInitialSpawn(var12.getDifficultyForLocation(new BlockPos(var21)), (IEntityLivingData)null);
            }

            var12.spawnEntityInWorld(var21);
            Entity var16 = var21;

            for (NBTTagCompound var17 = var13;
                var16 != null && var17.hasKey("Riding", 10);
                var17 = var17.getCompoundTag("Riding")
            ) {
                Entity var18 = EntityList.createEntityFromNBT(var17.getCompoundTag("Riding"), var12);
                if (var18 != null) {
                    var18.setLocationAndAngles(var6, var8, var10, var18.rotationYaw, var18.rotationPitch);
                    var12.spawnEntityInWorld(var18);
                    var16.mountEntity(var18);
                }

                var16 = var18;
            }

            notifyOperators(par0, this, "commands.summon.success");
        }
    }

    @Override
    public List<String> addTabCompletionOptions(ICommandSender par0, String[] par1, BlockPos par2) {
        return par1.length == 1
            ? getListOfStringsMatchingLastWord(par1, EntityList.getEntityNameList())
            : (par1.length > 1 && par1.length <= 4 ? func_175771_a(par1, 1, par2) : null);
    }
}
