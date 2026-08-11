package net.minecraft.item;

import com.google.common.collect.Maps;
import java.util.List;
import java.util.Map;
import net.minecraft.block.BlockJukebox;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.stats.StatList;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.StatCollector;
import net.minecraft.world.World;

public class ItemRecord extends Item {
    private static final Map<String, ItemRecord> RECORDS = Maps.newHashMap();
    public final String recordName;

    protected ItemRecord(String par0) {
        this.recordName = par0;
        this.maxStackSize = 1;
        this.setCreativeTab(CreativeTabs.tabMisc);
        RECORDS.put("records." + par0, this);
    }

    @Override
    public boolean onItemUse(
        ItemStack par0,
        EntityPlayer par1,
        World par2,
        BlockPos par3,
        EnumFacing par4,
        float par5,
        float par6,
        float par7
    ) {
        IBlockState var9 = par2.getBlockState(par3);
        if (var9.getBlock() != Blocks.jukebox || var9.getValue(BlockJukebox.HAS_RECORD)) {
            return false;
        }

        if (par2.isRemote) {
            return true;
        }

        ((BlockJukebox)Blocks.jukebox).insertRecord(par2, par3, var9, par0);
        par2.playAuxSFXAtEntity((EntityPlayer)null, 1005, par3, Item.getIdFromItem(this));
        par0.stackSize--;
        par1.triggerAchievement(StatList.field_181740_X);
        return true;
    }

    @Override
    public void addInformation(ItemStack par0, EntityPlayer par1, List<String> par2, boolean par3) {
        par2.add(this.getRecordNameLocal());
    }

    public String getRecordNameLocal() {
        return StatCollector.translateToLocal("item.record." + this.recordName + ".desc");
    }

    @Override
    public EnumRarity getRarity(ItemStack par0) {
        return EnumRarity.RARE;
    }

    public static ItemRecord getRecord(String par0) {
        return RECORDS.get(par0);
    }
}
