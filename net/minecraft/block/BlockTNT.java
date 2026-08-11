package net.minecraft.block;

import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.item.EntityTNTPrimed;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.projectile.EntityArrow;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.Explosion;
import net.minecraft.world.World;

public class BlockTNT extends Block {
    public static final PropertyBool EXPLODE = PropertyBool.create("explode");

    public BlockTNT() {
        super(Material.tnt);
        this.setDefaultState(this.blockState.getBaseState().withProperty(EXPLODE, false));
        this.setCreativeTab(CreativeTabs.tabRedstone);
    }

    @Override
    public void onBlockAdded(World par0, BlockPos par1, IBlockState par2) {
        super.onBlockAdded(par0, par1, par2);
        if (par0.isBlockPowered(par1)) {
            this.onBlockDestroyedByPlayer(par0, par1, par2.withProperty(EXPLODE, true));
            par0.setBlockToAir(par1);
        }
    }

    @Override
    public void onNeighborBlockChange(World par0, BlockPos par1, IBlockState par2, Block par3) {
        if (par0.isBlockPowered(par1)) {
            this.onBlockDestroyedByPlayer(par0, par1, par2.withProperty(EXPLODE, true));
            par0.setBlockToAir(par1);
        }
    }

    @Override
    public void onBlockDestroyedByExplosion(World par0, BlockPos par1, Explosion par2) {
        if (!par0.isRemote) {
            EntityTNTPrimed var4 = new EntityTNTPrimed(
                par0, par1.getX() + 0.5F, par1.getY(), par1.getZ() + 0.5F, par2.getExplosivePlacedBy()
            );
            var4.fuse = par0.rand.nextInt(var4.fuse / 4) + var4.fuse / 8;
            par0.spawnEntityInWorld(var4);
        }
    }

    @Override
    public void onBlockDestroyedByPlayer(World par0, BlockPos par1, IBlockState par2) {
        this.explode(par0, par1, par2, (EntityLivingBase)null);
    }

    public void explode(World par0, BlockPos par1, IBlockState par2, EntityLivingBase par3) {
        if (!par0.isRemote && par2.getValue(EXPLODE)) {
            EntityTNTPrimed var5 = new EntityTNTPrimed(par0, par1.getX() + 0.5F, par1.getY(), par1.getZ() + 0.5F, par3);
            par0.spawnEntityInWorld(var5);
            par0.playSoundAtEntity(var5, "game.tnt.primed", 1.0F, 1.0F);
        }
    }

    @Override
    public boolean onBlockActivated(
        World par0,
        BlockPos par1,
        IBlockState par2,
        EntityPlayer par3,
        EnumFacing par4,
        float par5,
        float par6,
        float par7
    ) {
        if (par3.getCurrentEquippedItem() != null) {
            Item var9 = par3.getCurrentEquippedItem().getItem();
            if (var9 == Items.flint_and_steel || var9 == Items.fire_charge) {
                this.explode(par0, par1, par2.withProperty(EXPLODE, true), par3);
                par0.setBlockToAir(par1);
                if (var9 == Items.flint_and_steel) {
                    par3.getCurrentEquippedItem().damageItem(1, par3);
                } else if (!par3.capabilities.isCreativeMode) {
                    par3.getCurrentEquippedItem().stackSize--;
                }

                return true;
            }
        }

        return super.onBlockActivated(par0, par1, par2, par3, par4, par5, par6, par7);
    }

    @Override
    public void onEntityCollidedWithBlock(World par0, BlockPos par1, IBlockState par2, Entity par3) {
        if (!par0.isRemote && par3 instanceof EntityArrow) {
            EntityArrow var5 = (EntityArrow)par3;
            if (var5.isBurning()) {
                this.explode(
                    par0,
                    par1,
                    par0.getBlockState(par1).withProperty(EXPLODE, true),
                    var5.shootingEntity instanceof EntityLivingBase ? (EntityLivingBase)var5.shootingEntity : null
                );
                par0.setBlockToAir(par1);
            }
        }
    }

    @Override
    public boolean canDropFromExplosion(Explosion par0) {
        return false;
    }

    @Override
    public IBlockState getStateFromMeta(int par0) {
        return this.getDefaultState().withProperty(EXPLODE, (par0 & 1) > 0);
    }

    @Override
    public int getMetaFromState(IBlockState par0) {
        return par0.getValue(EXPLODE) ? 1 : 0;
    }

    @Override
    protected BlockState createBlockState() {
        return new BlockState(this, EXPLODE);
    }
}
