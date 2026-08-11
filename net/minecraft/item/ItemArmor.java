package net.minecraft.item;

import com.google.common.base.Predicates;
import java.util.List;
import net.minecraft.block.BlockDispenser;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.dispenser.BehaviorDefaultDispenseItem;
import net.minecraft.dispenser.IBehaviorDispenseItem;
import net.minecraft.dispenser.IBlockSource;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EntitySelectors;
import net.minecraft.world.World;

public class ItemArmor extends Item {
    private static final int[] maxDamageArray = new int[]{11, 16, 15, 13};
    public static final String[] EMPTY_SLOT_NAMES = new String[]{
        "minecraft:items/empty_armor_slot_helmet",
        "minecraft:items/empty_armor_slot_chestplate",
        "minecraft:items/empty_armor_slot_leggings",
        "minecraft:items/empty_armor_slot_boots"
    };
    private static final IBehaviorDispenseItem dispenserBehavior = new BehaviorDefaultDispenseItem() {
        @Override
        protected ItemStack dispenseStack(IBlockSource par0, ItemStack par1) {
            BlockPos var3 = par0.getBlockPos().offset(BlockDispenser.getFacing(par0.getBlockMetadata()));
            int var4 = var3.getX();
            int var5 = var3.getY();
            int var6 = var3.getZ();
            AxisAlignedBB var7 = new AxisAlignedBB(var4, var5, var6, var4 + 1, var5 + 1, var6 + 1);
            List var8 = par0.getWorld()
                .getEntitiesWithinAABB(
                    EntityLivingBase.class,
                    var7,
                    Predicates.and(EntitySelectors.NOT_SPECTATING, new EntitySelectors.ArmoredMob(par1))
                );
            if (var8.size() > 0) {
                EntityLivingBase var9 = (EntityLivingBase)var8.get(0);
                int var10 = var9 instanceof EntityPlayer ? 1 : 0;
                int var11 = EntityLiving.getArmorPosition(par1);
                ItemStack var12 = par1.copy();
                var12.stackSize = 1;
                var9.setCurrentItemOrArmor(var11 - var10, var12);
                if (var9 instanceof EntityLiving) {
                    ((EntityLiving)var9).setEquipmentDropChance(var11, 2.0F);
                }

                par1.stackSize--;
                return par1;
            } else {
                return super.dispenseStack(par0, par1);
            }
        }
    };
    public final int armorType;
    public final int damageReduceAmount;
    public final int renderIndex;
    private final ItemArmor.ArmorMaterial material;

    public ItemArmor(ItemArmor.ArmorMaterial par0, int par1, int par2) {
        this.material = par0;
        this.armorType = par2;
        this.renderIndex = par1;
        this.damageReduceAmount = par0.getDamageReductionAmount(par2);
        this.setMaxDamage(par0.getDurability(par2));
        this.maxStackSize = 1;
        this.setCreativeTab(CreativeTabs.tabCombat);
        BlockDispenser.dispenseBehaviorRegistry.putObject(this, dispenserBehavior);
    }

    @Override
    public int getColorFromItemStack(ItemStack par0, int par1) {
        if (par1 > 0) {
            return 16777215;
        }

        int var3 = this.getColor(par0);
        if (var3 < 0) {
            var3 = 16777215;
        }

        return var3;
    }

    @Override
    public int getItemEnchantability() {
        return this.material.getEnchantability();
    }

    public ItemArmor.ArmorMaterial getArmorMaterial() {
        return this.material;
    }

    public boolean hasColor(ItemStack par0) {
        return this.material != ItemArmor.ArmorMaterial.LEATHER
            ? false
            : (
                !par0.hasTagCompound()
                    ? false
                    : (
                        !par0.getTagCompound().hasKey("display", 10)
                            ? false
                            : par0.getTagCompound().getCompoundTag("display").hasKey("color", 3)
                    )
            );
    }

    public int getColor(ItemStack par0) {
        if (this.material != ItemArmor.ArmorMaterial.LEATHER) {
            return -1;
        }

        NBTTagCompound var2 = par0.getTagCompound();
        if (var2 != null) {
            NBTTagCompound var3 = var2.getCompoundTag("display");
            if (var3 != null && var3.hasKey("color", 3)) {
                return var3.getInteger("color");
            }
        }

        return 10511680;
    }

    public void removeColor(ItemStack par0) {
        if (this.material == ItemArmor.ArmorMaterial.LEATHER) {
            NBTTagCompound var2 = par0.getTagCompound();
            if (var2 != null) {
                NBTTagCompound var3 = var2.getCompoundTag("display");
                if (var3.hasKey("color")) {
                    var3.removeTag("color");
                }
            }
        }
    }

    public void setColor(ItemStack par0, int par1) {
        if (this.material != ItemArmor.ArmorMaterial.LEATHER) {
            throw new UnsupportedOperationException("Can't dye non-leather!");
        }

        NBTTagCompound var3 = par0.getTagCompound();
        if (var3 == null) {
            var3 = new NBTTagCompound();
            par0.setTagCompound(var3);
        }

        NBTTagCompound var4 = var3.getCompoundTag("display");
        if (!var3.hasKey("display", 10)) {
            var3.setTag("display", var4);
        }

        var4.setInteger("color", par1);
    }

    @Override
    public boolean getIsRepairable(ItemStack par0, ItemStack par1) {
        return this.material.getRepairItem() == par1.getItem() ? true : super.getIsRepairable(par0, par1);
    }

    @Override
    public ItemStack onItemRightClick(ItemStack par0, World par1, EntityPlayer par2) {
        int var4 = EntityLiving.getArmorPosition(par0) - 1;
        ItemStack var5 = par2.getCurrentArmor(var4);
        if (var5 == null) {
            par2.setCurrentItemOrArmor(var4, par0.copy());
            par0.stackSize = 0;
        }

        return par0;
    }

    public enum ArmorMaterial {
        LEATHER("leather", 5, new int[]{1, 3, 2, 1}, 15),
        CHAIN("chainmail", 15, new int[]{2, 5, 4, 1}, 12),
        IRON("iron", 15, new int[]{2, 6, 5, 2}, 9),
        GOLD("gold", 7, new int[]{2, 5, 3, 1}, 25),
        DIAMOND("diamond", 33, new int[]{3, 8, 6, 3}, 10);

        private final String name;
        private final int maxDamageFactor;
        private final int[] damageReductionAmountArray;
        private final int enchantability;

        ArmorMaterial(String par2, int par3, int[] par4, int par5) {
            this.name = par2;
            this.maxDamageFactor = par3;
            this.damageReductionAmountArray = par4;
            this.enchantability = par5;
        }

        public int getDurability(int par0) {
            return ItemArmor.maxDamageArray[par0] * this.maxDamageFactor;
        }

        public int getDamageReductionAmount(int par0) {
            return this.damageReductionAmountArray[par0];
        }

        public int getEnchantability() {
            return this.enchantability;
        }

        public Item getRepairItem() {
            return this == LEATHER
                ? Items.leather
                : (
                    this == CHAIN
                        ? Items.iron_ingot
                        : (
                            this == GOLD
                                ? Items.gold_ingot
                                : (this == IRON ? Items.iron_ingot : (this == DIAMOND ? Items.diamond : null))
                        )
                );
        }

        public String getName() {
            return this.name;
        }
    }
}
