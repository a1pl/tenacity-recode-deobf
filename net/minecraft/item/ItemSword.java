package net.minecraft.item;

import com.google.common.collect.Multimap;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.util.BlockPos;
import net.minecraft.world.World;

public class ItemSword extends Item {
    private float attackDamage;
    private final Item.ToolMaterial material;

    public ItemSword(Item.ToolMaterial par0) {
        this.material = par0;
        this.maxStackSize = 1;
        this.setMaxDamage(par0.getMaxUses());
        this.setCreativeTab(CreativeTabs.tabCombat);
        this.attackDamage = 4.0F + par0.getDamageVsEntity();
    }

    public float getDamageVsEntity() {
        return this.material.getDamageVsEntity();
    }

    @Override
    public float getStrVsBlock(ItemStack par0, Block par1) {
        if (par1 == Blocks.web) {
            return 15.0F;
        }

        Material var3 = par1.getMaterial();
        return var3 != Material.plants
                && var3 != Material.vine
                && var3 != Material.coral
                && var3 != Material.leaves
                && var3 != Material.gourd
            ? 1.0F
            : 1.5F;
    }

    @Override
    public boolean hitEntity(ItemStack par0, EntityLivingBase par1, EntityLivingBase par2) {
        par0.damageItem(1, par2);
        return true;
    }

    @Override
    public boolean onBlockDestroyed(ItemStack par0, World par1, Block par2, BlockPos par3, EntityLivingBase par4) {
        if (par2.getBlockHardness() != 0.0) {
            par0.damageItem(2, par4);
        }

        return true;
    }

    @Override
    public boolean isFull3D() {
        return true;
    }

    @Override
    public EnumAction getItemUseAction(ItemStack par0) {
        return EnumAction.BLOCK;
    }

    @Override
    public int getMaxItemUseDuration(ItemStack par0) {
        return 72000;
    }

    @Override
    public ItemStack onItemRightClick(ItemStack par0, World par1, EntityPlayer par2) {
        par2.setItemInUse(par0, this.getMaxItemUseDuration(par0));
        return par0;
    }

    @Override
    public boolean canHarvestBlock(Block par0) {
        return par0 == Blocks.web;
    }

    @Override
    public int getItemEnchantability() {
        return this.material.getEnchantability();
    }

    public String getToolMaterialName() {
        return this.material.toString();
    }

    @Override
    public boolean getIsRepairable(ItemStack par0, ItemStack par1) {
        return this.material.getRepairItem() == par1.getItem() ? true : super.getIsRepairable(par0, par1);
    }

    @Override
    public Multimap<String, AttributeModifier> getItemAttributeModifiers() {
        Multimap var1 = super.getItemAttributeModifiers();
        var1.put(
            SharedMonsterAttributes.attackDamage.getAttributeUnlocalizedName(),
            new AttributeModifier(itemModifierUUID, "Weapon modifier", this.attackDamage, 0)
        );
        return var1;
    }
}
