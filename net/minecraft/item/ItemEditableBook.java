package net.minecraft.item;

import java.util.List;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.inventory.Slot;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagString;
import net.minecraft.network.play.server.S2FPacketSetSlot;
import net.minecraft.stats.StatList;
import net.minecraft.util.ChatComponentProcessor;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.IChatComponent;
import net.minecraft.util.StatCollector;
import net.minecraft.util.StringUtils;
import net.minecraft.world.World;

public class ItemEditableBook extends Item {
    public ItemEditableBook() {
        this.setMaxStackSize(1);
    }

    public static boolean validBookTagContents(NBTTagCompound par0) {
        if (!ItemWritableBook.isNBTValid(par0)) {
            return false;
        }

        if (!par0.hasKey("title", 8)) {
            return false;
        }

        String var1 = par0.getString("title");
        return var1 != null && var1.length() <= 32 ? par0.hasKey("author", 8) : false;
    }

    public static int getGeneration(ItemStack par0) {
        return par0.getTagCompound().getInteger("generation");
    }

    @Override
    public String getItemStackDisplayName(ItemStack par0) {
        if (par0.hasTagCompound()) {
            NBTTagCompound var2 = par0.getTagCompound();
            String var3 = var2.getString("title");
            if (!StringUtils.isNullOrEmpty(var3)) {
                return var3;
            }
        }

        return super.getItemStackDisplayName(par0);
    }

    @Override
    public void addInformation(ItemStack par0, EntityPlayer par1, List<String> par2, boolean par3) {
        if (par0.hasTagCompound()) {
            NBTTagCompound var5 = par0.getTagCompound();
            String var6 = var5.getString("author");
            if (!StringUtils.isNullOrEmpty(var6)) {
                par2.add(EnumChatFormatting.GRAY + StatCollector.translateToLocalFormatted("book.byAuthor", var6));
            }

            par2.add(
                EnumChatFormatting.GRAY
                    + StatCollector.translateToLocal("book.generation." + var5.getInteger("generation"))
            );
        }
    }

    @Override
    public ItemStack onItemRightClick(ItemStack par0, World par1, EntityPlayer par2) {
        if (!par1.isRemote) {
            this.resolveContents(par0, par2);
        }

        par2.displayGUIBook(par0);
        par2.triggerAchievement(StatList.objectUseStats[Item.getIdFromItem(this)]);
        return par0;
    }

    private void resolveContents(ItemStack par0, EntityPlayer par1) {
        if (par0 != null && par0.getTagCompound() != null) {
            NBTTagCompound var3 = par0.getTagCompound();
            if (!var3.getBoolean("resolved")) {
                var3.setBoolean("resolved", true);
                if (validBookTagContents(var3)) {
                    NBTTagList var4 = var3.getTagList("pages", 8);

                    for (int var5 = 0; var5 < var4.tagCount(); var5++) {
                        String var6 = var4.getStringTagAt(var5);

                        IChatComponent var7;
                        try {
                            var7 = IChatComponent.Serializer.jsonToComponent(var6);
                            var7 = ChatComponentProcessor.processComponent(par1, var7, par1);
                        } catch (Exception var9) {
                            var7 = new ChatComponentText(var6);
                        }

                        var4.set(var5, new NBTTagString(IChatComponent.Serializer.componentToJson(var7)));
                    }

                    var3.setTag("pages", var4);
                    if (par1 instanceof EntityPlayerMP && par1.getCurrentEquippedItem() == par0) {
                        Slot var10 = par1.openContainer
                            .getSlotFromInventory(par1.inventory, par1.inventory.currentItem);
                        ((EntityPlayerMP)par1)
                            .playerNetServerHandler
                            .sendPacket(new S2FPacketSetSlot(0, var10.slotNumber, par0));
                    }
                }
            }
        }
    }

    @Override
    public boolean hasEffect(ItemStack par0) {
        return true;
    }
}
