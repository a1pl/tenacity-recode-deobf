package net.minecraft.command;

import java.util.List;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.item.Item;
import net.minecraft.nbt.JsonToNBT;
import net.minecraft.nbt.NBTException;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.BlockPos;
import net.minecraft.util.ChatComponentTranslation;

public class CommandClearInventory extends CommandBase {
    @Override
    public String getCommandName() {
        return "clear";
    }

    @Override
    public String getCommandUsage(ICommandSender par0) {
        return "commands.clear.usage";
    }

    @Override
    public int getRequiredPermissionLevel() {
        return 2;
    }

    @Override
    public void processCommand(ICommandSender par0, String[] par1) throws CommandException {
        EntityPlayerMP var3 = par1.length == 0 ? getCommandSenderAsPlayer(par0) : getPlayer(par0, par1[0]);
        Item var4 = par1.length >= 2 ? getItemByText(par0, par1[1]) : null;
        int var5 = par1.length >= 3 ? parseInt(par1[2], -1) : -1;
        int var6 = par1.length >= 4 ? parseInt(par1[3], -1) : -1;
        NBTTagCompound var7 = null;
        if (par1.length >= 5) {
            try {
                var7 = JsonToNBT.getTagFromJson(buildString(par1, 4));
            } catch (NBTException var9) {
                throw new CommandException("commands.clear.tagError", var9.getMessage());
            }
        }

        if (par1.length >= 2 && var4 == null) {
            throw new CommandException("commands.clear.failure", var3.getName());
        }

        int var8 = var3.inventory.clearMatchingItems(var4, var5, var6, var7);
        var3.inventoryContainer.detectAndSendChanges();
        if (!var3.capabilities.isCreativeMode) {
            var3.updateHeldItem();
        }

        par0.setCommandStat(CommandResultStats.Type.AFFECTED_ITEMS, var8);
        if (var8 == 0) {
            throw new CommandException("commands.clear.failure", var3.getName());
        }

        if (var6 == 0) {
            par0.addChatMessage(new ChatComponentTranslation("commands.clear.testing", var3.getName(), var8));
        } else {
            notifyOperators(par0, this, "commands.clear.success", var3.getName(), var8);
        }
    }

    @Override
    public List<String> addTabCompletionOptions(ICommandSender par0, String[] par1, BlockPos par2) {
        return par1.length == 1
            ? getListOfStringsMatchingLastWord(par1, this.func_147209_d())
            : (par1.length == 2 ? getListOfStringsMatchingLastWord(par1, Item.itemRegistry.getKeys()) : null);
    }

    protected String[] func_147209_d() {
        return MinecraftServer.getServer().getAllUsernames();
    }

    @Override
    public boolean isUsernameIndex(String[] par0, int par1) {
        return par1 == 0;
    }
}
