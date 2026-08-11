package net.minecraft.command;

import com.google.common.collect.Maps;
import java.util.List;
import java.util.Map;
import net.minecraft.block.Block;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.inventory.IInventory;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.JsonToNBT;
import net.minecraft.nbt.NBTException;
import net.minecraft.server.MinecraftServer;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.BlockPos;
import net.minecraft.world.World;

public class CommandReplaceItem extends CommandBase {
    private static final Map<String, Integer> SHORTCUTS = Maps.newHashMap();

    @Override
    public String getCommandName() {
        return "replaceitem";
    }

    @Override
    public int getRequiredPermissionLevel() {
        return 2;
    }

    @Override
    public String getCommandUsage(ICommandSender par0) {
        return "commands.replaceitem.usage";
    }

    @Override
    public void processCommand(ICommandSender par0, String[] par1) throws CommandException {
        if (par1.length < 1) {
            throw new WrongUsageException("commands.replaceitem.usage");
        }

        boolean var3;
        if (par1[0].equals("entity")) {
            var3 = false;
        } else {
            if (!par1[0].equals("block")) {
                throw new WrongUsageException("commands.replaceitem.usage");
            }

            var3 = true;
        }

        int var4;
        if (var3) {
            if (par1.length < 6) {
                throw new WrongUsageException("commands.replaceitem.block.usage");
            }

            var4 = 4;
        } else {
            if (par1.length < 4) {
                throw new WrongUsageException("commands.replaceitem.entity.usage");
            }

            var4 = 2;
        }

        int var5 = this.getSlotForShortcut(par1[var4++]);

        Item var6;
        try {
            var6 = getItemByText(par0, par1[var4]);
        } catch (NumberInvalidException var15) {
            if (Block.getBlockFromName(par1[var4]) != Blocks.air) {
                throw var15;
            }

            var6 = null;
        }

        var4++;
        int var7 = par1.length > var4 ? parseInt(par1[var4++], 1, 64) : 1;
        int var8 = par1.length > var4 ? parseInt(par1[var4++]) : 0;
        ItemStack var9 = new ItemStack(var6, var7, var8);
        if (par1.length > var4) {
            String var10 = getChatComponentFromNthArg(par0, par1, var4).getUnformattedText();

            try {
                var9.setTagCompound(JsonToNBT.getTagFromJson(var10));
            } catch (NBTException var14) {
                throw new CommandException("commands.replaceitem.tagError", var14.getMessage());
            }
        }

        if (var9.getItem() == null) {
            var9 = null;
        }

        if (var3) {
            par0.setCommandStat(CommandResultStats.Type.AFFECTED_ITEMS, 0);
            BlockPos var18 = parseBlockPos(par0, par1, 1, false);
            World var11 = par0.getEntityWorld();
            TileEntity var12 = var11.getTileEntity(var18);
            if (var12 == null || !(var12 instanceof IInventory)) {
                throw new CommandException("commands.replaceitem.noContainer", var18.getX(), var18.getY(), var18.getZ());
            }

            IInventory var13 = (IInventory)var12;
            if (var5 >= 0 && var5 < var13.getSizeInventory()) {
                var13.setInventorySlotContents(var5, var9);
            }
        } else {
            Entity var19 = getEntity(par0, par1[1]);
            par0.setCommandStat(CommandResultStats.Type.AFFECTED_ITEMS, 0);
            if (var19 instanceof EntityPlayer) {
                ((EntityPlayer)var19).inventoryContainer.detectAndSendChanges();
            }

            if (!var19.replaceItemInInventory(var5, var9)) {
                throw new CommandException(
                    "commands.replaceitem.failed", var5, var7, var9 == null ? "Air" : var9.getChatComponent()
                );
            }

            if (var19 instanceof EntityPlayer) {
                ((EntityPlayer)var19).inventoryContainer.detectAndSendChanges();
            }
        }

        par0.setCommandStat(CommandResultStats.Type.AFFECTED_ITEMS, var7);
        notifyOperators(
            par0, this, "commands.replaceitem.success", var5, var7, var9 == null ? "Air" : var9.getChatComponent()
        );
    }

    private int getSlotForShortcut(String par0) throws CommandException {
        if (!SHORTCUTS.containsKey(par0)) {
            throw new CommandException("commands.generic.parameter.invalid", par0);
        } else {
            return SHORTCUTS.get(par0);
        }
    }

    @Override
    public List<String> addTabCompletionOptions(ICommandSender par0, String[] par1, BlockPos par2) {
        return par1.length == 1
            ? getListOfStringsMatchingLastWord(par1, "entity", "block")
            : (
                par1.length == 2 && par1[0].equals("entity")
                    ? getListOfStringsMatchingLastWord(par1, this.getUsernames())
                    : (
                        par1.length >= 2 && par1.length <= 4 && par1[0].equals("block")
                            ? func_175771_a(par1, 1, par2)
                            : (
                                (par1.length != 3 || !par1[0].equals("entity"))
                                        && (par1.length != 5 || !par1[0].equals("block"))
                                    ? (
                                        par1.length == 4 && par1[0].equals("entity")
                                                || par1.length == 6 && par1[0].equals("block")
                                            ? getListOfStringsMatchingLastWord(par1, Item.itemRegistry.getKeys())
                                            : null
                                    )
                                    : getListOfStringsMatchingLastWord(par1, SHORTCUTS.keySet())
                            )
                    )
            );
    }

    protected String[] getUsernames() {
        return MinecraftServer.getServer().getAllUsernames();
    }

    @Override
    public boolean isUsernameIndex(String[] par0, int par1) {
        return par0.length > 0 && par0[0].equals("entity") && par1 == 1;
    }

    static {
        for (int var0 = 0; var0 < 54; var0++) {
            SHORTCUTS.put("slot.container." + var0, var0);
        }

        for (int var1 = 0; var1 < 9; var1++) {
            SHORTCUTS.put("slot.hotbar." + var1, var1);
        }

        for (int var2 = 0; var2 < 27; var2++) {
            SHORTCUTS.put("slot.inventory." + var2, 9 + var2);
        }

        for (int var3 = 0; var3 < 27; var3++) {
            SHORTCUTS.put("slot.enderchest." + var3, 200 + var3);
        }

        for (int var4 = 0; var4 < 8; var4++) {
            SHORTCUTS.put("slot.villager." + var4, 300 + var4);
        }

        for (int var5 = 0; var5 < 15; var5++) {
            SHORTCUTS.put("slot.horse." + var5, 500 + var5);
        }

        SHORTCUTS.put("slot.weapon", 99);
        SHORTCUTS.put("slot.armor.head", 103);
        SHORTCUTS.put("slot.armor.chest", 102);
        SHORTCUTS.put("slot.armor.legs", 101);
        SHORTCUTS.put("slot.armor.feet", 100);
        SHORTCUTS.put("slot.horse.saddle", 400);
        SHORTCUTS.put("slot.horse.armor", 401);
        SHORTCUTS.put("slot.horse.chest", 499);
    }
}
