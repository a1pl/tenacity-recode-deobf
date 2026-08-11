package net.minecraft.item;

import net.minecraft.block.BlockEndPortalFrame;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.item.EntityEnderEye;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.stats.StatList;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.world.World;

public class ItemEnderEye extends Item {
    public ItemEnderEye() {
        this.setCreativeTab(CreativeTabs.tabMisc);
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
        if (!par1.canPlayerEdit(par3.offset(par4), par4, par0)
            || var9.getBlock() != Blocks.end_portal_frame
            || var9.getValue(BlockEndPortalFrame.EYE)) {
            return false;
        }

        if (par2.isRemote) {
            return true;
        }

        par2.setBlockState(par3, var9.withProperty(BlockEndPortalFrame.EYE, true), 2);
        par2.updateComparatorOutputLevel(par3, Blocks.end_portal_frame);
        par0.stackSize--;

        for (int var10 = 0; var10 < 16; var10++) {
            double var11 = par3.getX() + (5.0F + itemRand.nextFloat() * 6.0F) / 16.0F;
            double var13 = par3.getY() + 0.8125F;
            double var15 = par3.getZ() + (5.0F + itemRand.nextFloat() * 6.0F) / 16.0F;
            double var17 = 0.0;
            double var19 = 0.0;
            double var21 = 0.0;
            par2.spawnParticle(EnumParticleTypes.SMOKE_NORMAL, var11, var13, var15, var17, var19, var21);
        }

        EnumFacing var23 = var9.getValue(BlockEndPortalFrame.FACING);
        int var24 = 0;
        int var12 = 0;
        boolean var25 = false;
        boolean var14 = true;
        EnumFacing var26 = var23.rotateY();

        for (int var16 = -2; var16 <= 2; var16++) {
            BlockPos var30 = par3.offset(var26, var16);
            IBlockState var18 = par2.getBlockState(var30);
            if (var18.getBlock() == Blocks.end_portal_frame) {
                if (!var18.getValue(BlockEndPortalFrame.EYE)) {
                    var14 = false;
                    break;
                }

                var12 = var16;
                if (!var25) {
                    var24 = var16;
                    var25 = true;
                }
            }
        }

        if (var14 && var12 == var24 + 2) {
            BlockPos var27 = par3.offset(var23, 4);

            for (int var31 = var24; var31 <= var12; var31++) {
                BlockPos var34 = var27.offset(var26, var31);
                IBlockState var37 = par2.getBlockState(var34);
                if (var37.getBlock() != Blocks.end_portal_frame || !var37.getValue(BlockEndPortalFrame.EYE)) {
                    var14 = false;
                    break;
                }
            }

            for (int var32 = var24 - 1; var32 <= var12 + 1; var32 += 4) {
                var27 = par3.offset(var26, var32);

                for (int var35 = 1; var35 <= 3; var35++) {
                    BlockPos var38 = var27.offset(var23, var35);
                    IBlockState var20 = par2.getBlockState(var38);
                    if (var20.getBlock() != Blocks.end_portal_frame || !var20.getValue(BlockEndPortalFrame.EYE)) {
                        var14 = false;
                        break;
                    }
                }
            }

            if (var14) {
                for (int var33 = var24; var33 <= var12; var33++) {
                    var27 = par3.offset(var26, var33);

                    for (int var36 = 1; var36 <= 3; var36++) {
                        BlockPos var39 = var27.offset(var23, var36);
                        par2.setBlockState(var39, Blocks.end_portal.getDefaultState(), 2);
                    }
                }
            }
        }

        return true;
    }

    @Override
    public ItemStack onItemRightClick(ItemStack par0, World par1, EntityPlayer par2) {
        MovingObjectPosition var4 = this.getMovingObjectPositionFromPlayer(par1, par2, false);
        if (var4 != null
            && var4.typeOfHit == MovingObjectPosition.MovingObjectType.BLOCK
            && par1.getBlockState(var4.getBlockPos()).getBlock() == Blocks.end_portal_frame) {
            return par0;
        }

        if (!par1.isRemote) {
            BlockPos var5 = par1.getStrongholdPos("Stronghold", new BlockPos(par2));
            if (var5 != null) {
                EntityEnderEye var6 = new EntityEnderEye(par1, par2.posX, par2.posY, par2.posZ);
                var6.moveTowards(var5);
                par1.spawnEntityInWorld(var6);
                par1.playSoundAtEntity(par2, "random.bow", 0.5F, 0.4F / (itemRand.nextFloat() * 0.4F + 0.8F));
                par1.playAuxSFXAtEntity((EntityPlayer)null, 1002, new BlockPos(par2), 0);
                if (!par2.capabilities.isCreativeMode) {
                    par0.stackSize--;
                }

                par2.triggerAchievement(StatList.objectUseStats[Item.getIdFromItem(this)]);
            }
        }

        return par0;
    }
}
