package net.minecraft.item.crafting;

import net.minecraft.block.BlockDoublePlant;
import net.minecraft.block.BlockFlower;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.EnumDyeColor;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;

public class RecipesDyes {
    public void addRecipes(CraftingManager par0) {
        for (int var2 = 0; var2 < 16; var2++) {
            par0.addShapelessRecipe(
                new ItemStack(Blocks.wool, 1, var2),
                new ItemStack(Items.dye, 1, 15 - var2),
                new ItemStack(Item.getItemFromBlock(Blocks.wool), 1, 0)
            );
            par0.addRecipe(
                new ItemStack(Blocks.stained_hardened_clay, 8, 15 - var2),
                "###",
                "#X#",
                "###",
                '#',
                new ItemStack(Blocks.hardened_clay),
                'X',
                new ItemStack(Items.dye, 1, var2)
            );
            par0.addRecipe(
                new ItemStack(Blocks.stained_glass, 8, 15 - var2),
                "###",
                "#X#",
                "###",
                '#',
                new ItemStack(Blocks.glass),
                'X',
                new ItemStack(Items.dye, 1, var2)
            );
            par0.addRecipe(
                new ItemStack(Blocks.stained_glass_pane, 16, var2),
                "###",
                "###",
                '#',
                new ItemStack(Blocks.stained_glass, 1, var2)
            );
        }

        par0.addShapelessRecipe(
            new ItemStack(Items.dye, 1, EnumDyeColor.YELLOW.getDyeDamage()),
            new ItemStack(Blocks.yellow_flower, 1, BlockFlower.EnumFlowerType.DANDELION.getMeta())
        );
        par0.addShapelessRecipe(
            new ItemStack(Items.dye, 1, EnumDyeColor.RED.getDyeDamage()),
            new ItemStack(Blocks.red_flower, 1, BlockFlower.EnumFlowerType.POPPY.getMeta())
        );
        par0.addShapelessRecipe(new ItemStack(Items.dye, 3, EnumDyeColor.WHITE.getDyeDamage()), Items.bone);
        par0.addShapelessRecipe(
            new ItemStack(Items.dye, 2, EnumDyeColor.PINK.getDyeDamage()),
            new ItemStack(Items.dye, 1, EnumDyeColor.RED.getDyeDamage()),
            new ItemStack(Items.dye, 1, EnumDyeColor.WHITE.getDyeDamage())
        );
        par0.addShapelessRecipe(
            new ItemStack(Items.dye, 2, EnumDyeColor.ORANGE.getDyeDamage()),
            new ItemStack(Items.dye, 1, EnumDyeColor.RED.getDyeDamage()),
            new ItemStack(Items.dye, 1, EnumDyeColor.YELLOW.getDyeDamage())
        );
        par0.addShapelessRecipe(
            new ItemStack(Items.dye, 2, EnumDyeColor.LIME.getDyeDamage()),
            new ItemStack(Items.dye, 1, EnumDyeColor.GREEN.getDyeDamage()),
            new ItemStack(Items.dye, 1, EnumDyeColor.WHITE.getDyeDamage())
        );
        par0.addShapelessRecipe(
            new ItemStack(Items.dye, 2, EnumDyeColor.GRAY.getDyeDamage()),
            new ItemStack(Items.dye, 1, EnumDyeColor.BLACK.getDyeDamage()),
            new ItemStack(Items.dye, 1, EnumDyeColor.WHITE.getDyeDamage())
        );
        par0.addShapelessRecipe(
            new ItemStack(Items.dye, 2, EnumDyeColor.SILVER.getDyeDamage()),
            new ItemStack(Items.dye, 1, EnumDyeColor.GRAY.getDyeDamage()),
            new ItemStack(Items.dye, 1, EnumDyeColor.WHITE.getDyeDamage())
        );
        par0.addShapelessRecipe(
            new ItemStack(Items.dye, 3, EnumDyeColor.SILVER.getDyeDamage()),
            new ItemStack(Items.dye, 1, EnumDyeColor.BLACK.getDyeDamage()),
            new ItemStack(Items.dye, 1, EnumDyeColor.WHITE.getDyeDamage()),
            new ItemStack(Items.dye, 1, EnumDyeColor.WHITE.getDyeDamage())
        );
        par0.addShapelessRecipe(
            new ItemStack(Items.dye, 2, EnumDyeColor.LIGHT_BLUE.getDyeDamage()),
            new ItemStack(Items.dye, 1, EnumDyeColor.BLUE.getDyeDamage()),
            new ItemStack(Items.dye, 1, EnumDyeColor.WHITE.getDyeDamage())
        );
        par0.addShapelessRecipe(
            new ItemStack(Items.dye, 2, EnumDyeColor.CYAN.getDyeDamage()),
            new ItemStack(Items.dye, 1, EnumDyeColor.BLUE.getDyeDamage()),
            new ItemStack(Items.dye, 1, EnumDyeColor.GREEN.getDyeDamage())
        );
        par0.addShapelessRecipe(
            new ItemStack(Items.dye, 2, EnumDyeColor.PURPLE.getDyeDamage()),
            new ItemStack(Items.dye, 1, EnumDyeColor.BLUE.getDyeDamage()),
            new ItemStack(Items.dye, 1, EnumDyeColor.RED.getDyeDamage())
        );
        par0.addShapelessRecipe(
            new ItemStack(Items.dye, 2, EnumDyeColor.MAGENTA.getDyeDamage()),
            new ItemStack(Items.dye, 1, EnumDyeColor.PURPLE.getDyeDamage()),
            new ItemStack(Items.dye, 1, EnumDyeColor.PINK.getDyeDamage())
        );
        par0.addShapelessRecipe(
            new ItemStack(Items.dye, 3, EnumDyeColor.MAGENTA.getDyeDamage()),
            new ItemStack(Items.dye, 1, EnumDyeColor.BLUE.getDyeDamage()),
            new ItemStack(Items.dye, 1, EnumDyeColor.RED.getDyeDamage()),
            new ItemStack(Items.dye, 1, EnumDyeColor.PINK.getDyeDamage())
        );
        par0.addShapelessRecipe(
            new ItemStack(Items.dye, 4, EnumDyeColor.MAGENTA.getDyeDamage()),
            new ItemStack(Items.dye, 1, EnumDyeColor.BLUE.getDyeDamage()),
            new ItemStack(Items.dye, 1, EnumDyeColor.RED.getDyeDamage()),
            new ItemStack(Items.dye, 1, EnumDyeColor.RED.getDyeDamage()),
            new ItemStack(Items.dye, 1, EnumDyeColor.WHITE.getDyeDamage())
        );
        par0.addShapelessRecipe(
            new ItemStack(Items.dye, 1, EnumDyeColor.LIGHT_BLUE.getDyeDamage()),
            new ItemStack(Blocks.red_flower, 1, BlockFlower.EnumFlowerType.BLUE_ORCHID.getMeta())
        );
        par0.addShapelessRecipe(
            new ItemStack(Items.dye, 1, EnumDyeColor.MAGENTA.getDyeDamage()),
            new ItemStack(Blocks.red_flower, 1, BlockFlower.EnumFlowerType.ALLIUM.getMeta())
        );
        par0.addShapelessRecipe(
            new ItemStack(Items.dye, 1, EnumDyeColor.SILVER.getDyeDamage()),
            new ItemStack(Blocks.red_flower, 1, BlockFlower.EnumFlowerType.HOUSTONIA.getMeta())
        );
        par0.addShapelessRecipe(
            new ItemStack(Items.dye, 1, EnumDyeColor.RED.getDyeDamage()),
            new ItemStack(Blocks.red_flower, 1, BlockFlower.EnumFlowerType.RED_TULIP.getMeta())
        );
        par0.addShapelessRecipe(
            new ItemStack(Items.dye, 1, EnumDyeColor.ORANGE.getDyeDamage()),
            new ItemStack(Blocks.red_flower, 1, BlockFlower.EnumFlowerType.ORANGE_TULIP.getMeta())
        );
        par0.addShapelessRecipe(
            new ItemStack(Items.dye, 1, EnumDyeColor.SILVER.getDyeDamage()),
            new ItemStack(Blocks.red_flower, 1, BlockFlower.EnumFlowerType.WHITE_TULIP.getMeta())
        );
        par0.addShapelessRecipe(
            new ItemStack(Items.dye, 1, EnumDyeColor.PINK.getDyeDamage()),
            new ItemStack(Blocks.red_flower, 1, BlockFlower.EnumFlowerType.PINK_TULIP.getMeta())
        );
        par0.addShapelessRecipe(
            new ItemStack(Items.dye, 1, EnumDyeColor.SILVER.getDyeDamage()),
            new ItemStack(Blocks.red_flower, 1, BlockFlower.EnumFlowerType.OXEYE_DAISY.getMeta())
        );
        par0.addShapelessRecipe(
            new ItemStack(Items.dye, 2, EnumDyeColor.YELLOW.getDyeDamage()),
            new ItemStack(Blocks.double_plant, 1, BlockDoublePlant.EnumPlantType.SUNFLOWER.getMeta())
        );
        par0.addShapelessRecipe(
            new ItemStack(Items.dye, 2, EnumDyeColor.MAGENTA.getDyeDamage()),
            new ItemStack(Blocks.double_plant, 1, BlockDoublePlant.EnumPlantType.SYRINGA.getMeta())
        );
        par0.addShapelessRecipe(
            new ItemStack(Items.dye, 2, EnumDyeColor.RED.getDyeDamage()),
            new ItemStack(Blocks.double_plant, 1, BlockDoublePlant.EnumPlantType.ROSE.getMeta())
        );
        par0.addShapelessRecipe(
            new ItemStack(Items.dye, 2, EnumDyeColor.PINK.getDyeDamage()),
            new ItemStack(Blocks.double_plant, 1, BlockDoublePlant.EnumPlantType.PAEONIA.getMeta())
        );

        for (int var3 = 0; var3 < 16; var3++) {
            par0.addRecipe(new ItemStack(Blocks.carpet, 3, var3), "##", '#', new ItemStack(Blocks.wool, 1, var3));
        }
    }
}
