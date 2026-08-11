package net.minecraft.command;

import java.util.List;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.JsonToNBT;
import net.minecraft.nbt.NBTException;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.BlockPos;

public class CommandGive extends CommandBase {
    @Override
    public String getCommandName() {
        return "give";
    }

    @Override
    public int getRequiredPermissionLevel() {
        return 2;
    }

    @Override
    public String getCommandUsage(ICommandSender par0) {
        return "commands.give.usage";
    }

    @Override
    public void processCommand(ICommandSender par0, String[] par1) throws CommandException {
        if (par1.length < 2) {
            throw new WrongUsageException("commands.give.usage");
        }

        EntityPlayerMP var3 = getPlayer(par0, par1[0]);
        Item var4 = getItemByText(par0, par1[1]);
        int var5 = par1.length >= 3 ? parseInt(par1[2], 1, 64) : 1;
        int var6 = par1.length >= 4 ? parseInt(par1[3]) : 0;
        ItemStack var7 = new ItemStack(var4, var5, var6);
        if (par1.length >= 5) {
            String var8 = getChatComponentFromNthArg(par0, par1, 4).getUnformattedText();

            try {
                var7.setTagCompound(JsonToNBT.getTagFromJson(var8));
            } catch (NBTException var10) {
                throw new CommandException("commands.give.tagError", var10.getMessage());
            }
        }

        boolean var11 = var3.inventory.addItemStackToInventory(var7);
        if (var11) {
            var3.worldObj
                .playSoundAtEntity(
                    var3,
                    "random.pop",
                    0.2F,
                    ((var3.getRNG().nextFloat() - var3.getRNG().nextFloat()) * 0.7F + 1.0F) * 2.0F
                );
            var3.inventoryContainer.detectAndSendChanges();
        }

        if (var11 && var7.stackSize <= 0) {
            var7.stackSize = 1;
            par0.setCommandStat(CommandResultStats.Type.AFFECTED_ITEMS, var5);
            EntityItem var12 = var3.dropPlayerItemWithRandomChoice(var7, false);
            if (var12 != null) {
                var12.func_174870_v();
            }
        } else {
            par0.setCommandStat(CommandResultStats.Type.AFFECTED_ITEMS, var5 - var7.stackSize);
            EntityItem var9 = var3.dropPlayerItemWithRandomChoice(var7, false);
            if (var9 != null) {
                var9.setNoPickupDelay();
                var9.setOwner(var3.getName());
            }
        }

        notifyOperators(par0, this, "commands.give.success", var7.getChatComponent(), var5, var3.getName());
    }

    @Override
    public List<String> addTabCompletionOptions(ICommandSender par0, String[] par1, BlockPos par2) {
        return par1.length == 1
            ? getListOfStringsMatchingLastWord(par1, this.getPlayers())
            : (par1.length == 2 ? getListOfStringsMatchingLastWord(par1, Item.itemRegistry.getKeys()) : null);
    }

    protected String[] getPlayers() {
        return MinecraftServer.getServer().getAllUsernames();
    }

    @Override
    public boolean isUsernameIndex(String[] par0, int par1) {
        return par1 == 0;
    }
}
