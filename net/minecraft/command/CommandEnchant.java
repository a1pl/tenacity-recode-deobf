package net.minecraft.command;

import java.util.List;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.BlockPos;

public class CommandEnchant extends CommandBase {
    @Override
    public String getCommandName() {
        return "enchant";
    }

    @Override
    public int getRequiredPermissionLevel() {
        return 2;
    }

    @Override
    public String getCommandUsage(ICommandSender par0) {
        return "commands.enchant.usage";
    }

    @Override
    public void processCommand(ICommandSender par0, String[] par1) throws CommandException {
        if (par1.length < 2) {
            throw new WrongUsageException("commands.enchant.usage");
        }

        EntityPlayerMP var3 = getPlayer(par0, par1[0]);
        par0.setCommandStat(CommandResultStats.Type.AFFECTED_ITEMS, 0);

        int var4;
        try {
            var4 = parseInt(par1[1], 0);
        } catch (NumberInvalidException var12) {
            Enchantment var6 = Enchantment.getEnchantmentByLocation(par1[1]);
            if (var6 == null) {
                throw var12;
            }

            var4 = var6.effectId;
        }

        int var5 = 1;
        ItemStack var13 = var3.getCurrentEquippedItem();
        if (var13 == null) {
            throw new CommandException("commands.enchant.noItem");
        }

        Enchantment var7 = Enchantment.getEnchantmentById(var4);
        if (var7 == null) {
            throw new NumberInvalidException("commands.enchant.notFound", var4);
        }

        if (!var7.canApply(var13)) {
            throw new CommandException("commands.enchant.cantEnchant");
        }

        if (par1.length >= 3) {
            var5 = parseInt(par1[2], var7.getMinLevel(), var7.getMaxLevel());
        }

        if (var13.hasTagCompound()) {
            NBTTagList var8 = var13.getEnchantmentTagList();
            if (var8 != null) {
                for (int var9 = 0; var9 < var8.tagCount(); var9++) {
                    short var10 = var8.getCompoundTagAt(var9).getShort("id");
                    if (Enchantment.getEnchantmentById(var10) != null) {
                        Enchantment var11 = Enchantment.getEnchantmentById(var10);
                        if (!var11.canApplyTogether(var7)) {
                            throw new CommandException(
                                "commands.enchant.cantCombine",
                                var7.getTranslatedName(var5),
                                var11.getTranslatedName(var8.getCompoundTagAt(var9).getShort("lvl"))
                            );
                        }
                    }
                }
            }
        }

        var13.addEnchantment(var7, var5);
        notifyOperators(par0, this, "commands.enchant.success");
        par0.setCommandStat(CommandResultStats.Type.AFFECTED_ITEMS, 1);
    }

    @Override
    public List<String> addTabCompletionOptions(ICommandSender par0, String[] par1, BlockPos par2) {
        return par1.length == 1
            ? getListOfStringsMatchingLastWord(par1, this.getListOfPlayers())
            : (par1.length == 2 ? getListOfStringsMatchingLastWord(par1, Enchantment.func_181077_c()) : null);
    }

    protected String[] getListOfPlayers() {
        return MinecraftServer.getServer().getAllUsernames();
    }

    @Override
    public boolean isUsernameIndex(String[] par0, int par1) {
        return par1 == 0;
    }
}
