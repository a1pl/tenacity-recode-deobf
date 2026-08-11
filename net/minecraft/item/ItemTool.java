package net.minecraft.item;

import com.google.common.collect.Multimap;
import java.util.Set;
import net.minecraft.block.Block;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import net.minecraft.util.BlockPos;
import net.minecraft.world.World;

public class ItemTool extends Item {
    private Set<Block> effectiveBlocks;
    protected float efficiencyOnProperMaterial = 4.0F;
    private float damageVsEntity;
    protected Item.ToolMaterial toolMaterial;

    protected ItemTool(float par0, Item.ToolMaterial par1, Set<Block> par2) {
        this.toolMaterial = par1;
        this.effectiveBlocks = par2;
        this.maxStackSize = 1;
        this.setMaxDamage(par1.getMaxUses());
        this.efficiencyOnProperMaterial = par1.getEfficiencyOnProperMaterial();
        this.damageVsEntity = par0 + par1.getDamageVsEntity();
        this.setCreativeTab(CreativeTabs.tabTools);
    }

    @Override
    public float getStrVsBlock(ItemStack par0, Block par1) {
        return this.effectiveBlocks.contains(par1) ? this.efficiencyOnProperMaterial : 1.0F;
    }

    @Override
    public boolean hitEntity(ItemStack par0, EntityLivingBase par1, EntityLivingBase par2) {
        par0.damageItem(2, par2);
        return true;
    }

    @Override
    public boolean onBlockDestroyed(ItemStack par0, World par1, Block par2, BlockPos par3, EntityLivingBase par4) {
        if (par2.getBlockHardness() != 0.0) {
            par0.damageItem(1, par4);
        }

        return true;
    }

    @Override
    public boolean isFull3D() {
        return true;
    }

    public Item.ToolMaterial getToolMaterial() {
        return this.toolMaterial;
    }

    @Override
    public int getItemEnchantability() {
        return this.toolMaterial.getEnchantability();
    }

    public String getToolMaterialName() {
        return this.toolMaterial.toString();
    }

    @Override
    public boolean getIsRepairable(ItemStack par0, ItemStack par1) {
        return this.toolMaterial.getRepairItem() == par1.getItem() ? true : super.getIsRepairable(par0, par1);
    }

    @Override
    public Multimap<String, AttributeModifier> getItemAttributeModifiers() {
        Multimap var1 = super.getItemAttributeModifiers();
        var1.put(
            SharedMonsterAttributes.attackDamage.getAttributeUnlocalizedName(),
            new AttributeModifier(itemModifierUUID, "Tool modifier", this.damageVsEntity, 0)
        );
        return var1;
    }
}
