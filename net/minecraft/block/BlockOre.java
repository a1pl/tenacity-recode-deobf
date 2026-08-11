package net.minecraft.block;

import java.util.Random;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.EnumDyeColor;
import net.minecraft.item.Item;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;

public class BlockOre extends Block {
    public BlockOre() {
        this(Material.rock.getMaterialMapColor());
    }

    public BlockOre(MapColor par0) {
        super(Material.rock, par0);
        this.setCreativeTab(CreativeTabs.tabBlock);
    }

    @Override
    public Item getItemDropped(IBlockState par0, Random par1, int par2) {
        return this == Blocks.coal_ore
            ? Items.coal
            : (
                this == Blocks.diamond_ore
                    ? Items.diamond
                    : (
                        this == Blocks.lapis_ore
                            ? Items.dye
                            : (
                                this == Blocks.emerald_ore
                                    ? Items.emerald
                                    : (this == Blocks.quartz_ore ? Items.quartz : Item.getItemFromBlock(this))
                            )
                    )
            );
    }

    @Override
    public int quantityDropped(Random par0) {
        return this == Blocks.lapis_ore ? 4 + par0.nextInt(5) : 1;
    }

    @Override
    public int quantityDroppedWithBonus(int par0, Random par1) {
        if (par0 > 0
            && Item.getItemFromBlock(this)
                != this.getItemDropped((IBlockState)this.getBlockState().getValidStates().iterator().next(), par1, par0)
            )
         {
            int var3 = par1.nextInt(par0 + 2) - 1;
            if (var3 < 0) {
                var3 = 0;
            }

            return this.quantityDropped(par1) * (var3 + 1);
        } else {
            return this.quantityDropped(par1);
        }
    }

    @Override
    public void dropBlockAsItemWithChance(World par0, BlockPos par1, IBlockState par2, float par3, int par4) {
        super.dropBlockAsItemWithChance(par0, par1, par2, par3, par4);
        if (this.getItemDropped(par2, par0.rand, par4) != Item.getItemFromBlock(this)) {
            int var6 = 0;
            if (this == Blocks.coal_ore) {
                var6 = MathHelper.getRandomIntegerInRange(par0.rand, 0, 2);
            } else if (this == Blocks.diamond_ore) {
                var6 = MathHelper.getRandomIntegerInRange(par0.rand, 3, 7);
            } else if (this == Blocks.emerald_ore) {
                var6 = MathHelper.getRandomIntegerInRange(par0.rand, 3, 7);
            } else if (this == Blocks.lapis_ore) {
                var6 = MathHelper.getRandomIntegerInRange(par0.rand, 2, 5);
            } else if (this == Blocks.quartz_ore) {
                var6 = MathHelper.getRandomIntegerInRange(par0.rand, 2, 5);
            }

            this.dropXpOnBlockBreak(par0, par1, var6);
        }
    }

    @Override
    public int getDamageValue(World par0, BlockPos par1) {
        return 0;
    }

    @Override
    public int damageDropped(IBlockState par0) {
        return this == Blocks.lapis_ore ? EnumDyeColor.BLUE.getDyeDamage() : 0;
    }
}
