package net.minecraft.item;

import net.minecraft.block.BlockDispenser;
import net.minecraft.block.BlockRailBase;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.dispenser.BehaviorDefaultDispenseItem;
import net.minecraft.dispenser.IBehaviorDispenseItem;
import net.minecraft.dispenser.IBlockSource;
import net.minecraft.entity.item.EntityMinecart;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.World;

public class ItemMinecart extends Item {
    private static final IBehaviorDispenseItem dispenserMinecartBehavior = new BehaviorDefaultDispenseItem() {
        private final BehaviorDefaultDispenseItem behaviourDefaultDispenseItem = new BehaviorDefaultDispenseItem();

        @Override
        public ItemStack dispenseStack(IBlockSource par0, ItemStack par1) {
            EnumFacing var3 = BlockDispenser.getFacing(par0.getBlockMetadata());
            World var4 = par0.getWorld();
            double var5 = par0.getX() + var3.getFrontOffsetX() * 1.125;
            double var7 = Math.floor(par0.getY()) + var3.getFrontOffsetY();
            double var9 = par0.getZ() + var3.getFrontOffsetZ() * 1.125;
            BlockPos var11 = par0.getBlockPos().offset(var3);
            IBlockState var12 = var4.getBlockState(var11);
            BlockRailBase.EnumRailDirection var13 = var12.getBlock() instanceof BlockRailBase
                ? var12.getValue(((BlockRailBase)var12.getBlock()).getShapeProperty())
                : BlockRailBase.EnumRailDirection.NORTH_SOUTH;
            double var14;
            if (BlockRailBase.isRailBlock(var12)) {
                if (var13.isAscending()) {
                    var14 = 0.6;
                } else {
                    var14 = 0.1;
                }
            } else {
                if (var12.getBlock().getMaterial() != Material.air
                    || !BlockRailBase.isRailBlock(var4.getBlockState(var11.down()))) {
                    return this.behaviourDefaultDispenseItem.dispense(par0, par1);
                }

                IBlockState var16 = var4.getBlockState(var11.down());
                BlockRailBase.EnumRailDirection var17 = var16.getBlock() instanceof BlockRailBase
                    ? var16.getValue(((BlockRailBase)var16.getBlock()).getShapeProperty())
                    : BlockRailBase.EnumRailDirection.NORTH_SOUTH;
                if (var3 != EnumFacing.DOWN && var17.isAscending()) {
                    var14 = -0.4;
                } else {
                    var14 = -0.9;
                }
            }

            EntityMinecart var18 = EntityMinecart.getMinecart(
                var4, var5, var7 + var14, var9, ((ItemMinecart)par1.getItem()).minecartType
            );
            if (par1.hasDisplayName()) {
                var18.setCustomNameTag(par1.getDisplayName());
            }

            var4.spawnEntityInWorld(var18);
            par1.splitStack(1);
            return par1;
        }

        @Override
        protected void playDispenseSound(IBlockSource par0) {
            par0.getWorld().playAuxSFX(1000, par0.getBlockPos(), 0);
        }
    };
    private final EntityMinecart.EnumMinecartType minecartType;

    public ItemMinecart(EntityMinecart.EnumMinecartType par0) {
        this.maxStackSize = 1;
        this.minecartType = par0;
        this.setCreativeTab(CreativeTabs.tabTransport);
        BlockDispenser.dispenseBehaviorRegistry.putObject(this, dispenserMinecartBehavior);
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
        if (BlockRailBase.isRailBlock(var9)) {
            if (!par2.isRemote) {
                BlockRailBase.EnumRailDirection var10 = var9.getBlock() instanceof BlockRailBase
                    ? var9.getValue(((BlockRailBase)var9.getBlock()).getShapeProperty())
                    : BlockRailBase.EnumRailDirection.NORTH_SOUTH;
                double var11 = 0.0;
                if (var10.isAscending()) {
                    var11 = 0.5;
                }

                EntityMinecart var13 = EntityMinecart.getMinecart(
                    par2, par3.getX() + 0.5, par3.getY() + 0.0625 + var11, par3.getZ() + 0.5, this.minecartType
                );
                if (par0.hasDisplayName()) {
                    var13.setCustomNameTag(par0.getDisplayName());
                }

                par2.spawnEntityInWorld(var13);
            }

            par0.stackSize--;
            return true;
        } else {
            return false;
        }
    }
}
