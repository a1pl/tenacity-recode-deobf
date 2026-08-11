package net.minecraft.item;

import com.google.common.collect.HashMultiset;
import com.google.common.collect.Iterables;
import com.google.common.collect.Multisets;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.block.BlockDirt;
import net.minecraft.block.BlockStone;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.network.Packet;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.storage.MapData;

public class ItemMap extends ItemMapBase {
    protected ItemMap() {
        this.setHasSubtypes(true);
    }

    public static MapData loadMapData(int par0, World par1) {
        String var2 = "map_" + par0;
        MapData var3 = (MapData)par1.loadItemData(MapData.class, var2);
        if (var3 == null) {
            var3 = new MapData(var2);
            par1.setItemData(var2, var3);
        }

        return var3;
    }

    public MapData getMapData(ItemStack par0, World par1) {
        String var3 = "map_" + par0.getMetadata();
        MapData var4 = (MapData)par1.loadItemData(MapData.class, var3);
        if (var4 == null && !par1.isRemote) {
            par0.setItemDamage(par1.getUniqueDataId("map"));
            var3 = "map_" + par0.getMetadata();
            var4 = new MapData(var3);
            var4.scale = 3;
            var4.calculateMapCenter(par1.getWorldInfo().getSpawnX(), par1.getWorldInfo().getSpawnZ(), var4.scale);
            var4.dimension = (byte)par1.provider.getDimensionId();
            var4.markDirty();
            par1.setItemData(var3, var4);
        }

        return var4;
    }

    public void updateMapData(World par0, Entity par1, MapData par2) {
        if (par0.provider.getDimensionId() == par2.dimension && par1 instanceof EntityPlayer) {
            int var4 = 1 << par2.scale;
            int var5 = par2.xCenter;
            int var6 = par2.zCenter;
            int var7 = MathHelper.floor_double(par1.posX - var5) / var4 + 64;
            int var8 = MathHelper.floor_double(par1.posZ - var6) / var4 + 64;
            int var9 = 128 / var4;
            if (par0.provider.getHasNoSky()) {
                var9 /= 2;
            }

            MapData.MapInfo var10 = par2.getMapInfo((EntityPlayer)par1);
            var10.field_82569_d++;
            boolean var11 = false;

            for (int var12 = var7 - var9 + 1; var12 < var7 + var9; var12++) {
                if ((var12 & 15) == (var10.field_82569_d & 15) || var11) {
                    var11 = false;
                    double var13 = 0.0;

                    for (int var15 = var8 - var9 - 1; var15 < var8 + var9; var15++) {
                        if (var12 >= 0 && var15 >= -1 && var12 < 128 && var15 < 128) {
                            int var16 = var12 - var7;
                            int var17 = var15 - var8;
                            boolean var18 = var16 * var16 + var17 * var17 > (var9 - 2) * (var9 - 2);
                            int var19 = (var5 / var4 + var12 - 64) * var4;
                            int var20 = (var6 / var4 + var15 - 64) * var4;
                            HashMultiset var21 = HashMultiset.create();
                            Chunk var22 = par0.getChunkFromBlockCoords(new BlockPos(var19, 0, var20));
                            if (!var22.isEmpty()) {
                                int var23 = var19 & 15;
                                int var24 = var20 & 15;
                                int var25 = 0;
                                double var26 = 0.0;
                                if (par0.provider.getHasNoSky()) {
                                    int var28 = var19 + var20 * 231871;
                                    var28 = var28 * var28 * 31287121 + var28 * 11;
                                    if ((var28 >> 20 & 1) == 0) {
                                        var21.add(
                                            Blocks.dirt
                                                .getMapColor(
                                                    Blocks.dirt
                                                        .getDefaultState()
                                                        .withProperty(BlockDirt.VARIANT, BlockDirt.DirtType.DIRT)
                                                ),
                                            10
                                        );
                                    } else {
                                        var21.add(
                                            Blocks.stone
                                                .getMapColor(
                                                    Blocks.stone
                                                        .getDefaultState()
                                                        .withProperty(BlockStone.VARIANT, BlockStone.EnumType.STONE)
                                                ),
                                            100
                                        );
                                    }

                                    var26 = 100.0;
                                } else {
                                    BlockPos.MutableBlockPos var37 = new BlockPos.MutableBlockPos();

                                    for (int var29 = 0; var29 < var4; var29++) {
                                        for (int var30 = 0; var30 < var4; var30++) {
                                            int var31 = var22.getHeightValue(var29 + var23, var30 + var24) + 1;
                                            IBlockState var32 = Blocks.air.getDefaultState();
                                            if (var31 > 1) {
                                                do {
                                                    var32 = var22.getBlockState(
                                                        var37.set(var29 + var23, --var31, var30 + var24)
                                                    );
                                                } while (
                                                    var32.getBlock().getMapColor(var32) == MapColor.airColor
                                                        && var31 > 0
                                                );

                                                if (var31 > 0 && var32.getBlock().getMaterial().isLiquid()) {
                                                    int var33 = var31 - 1;

                                                    Block var34;
                                                    do {
                                                        var34 = var22.getBlock(var29 + var23, var33--, var30 + var24);
                                                        var25++;
                                                    } while (var33 > 0 && var34.getMaterial().isLiquid());
                                                }
                                            }

                                            var26 += (double)var31 / (var4 * var4);
                                            var21.add(var32.getBlock().getMapColor(var32));
                                        }
                                    }
                                }

                                var25 /= var4 * var4;
                                double var38 = (var26 - var13) * 4.0 / (var4 + 4) + ((var12 + var15 & 1) - 0.5) * 0.4;
                                byte var40 = 1;
                                if (var38 > 0.6) {
                                    var40 = 2;
                                }

                                if (var38 < -0.6) {
                                    var40 = 0;
                                }

                                MapColor var41 = (MapColor)Iterables.getFirst(
                                    Multisets.copyHighestCountFirst(var21), MapColor.airColor
                                );
                                if (var41 == MapColor.waterColor) {
                                    var38 = var25 * 0.1 + (var12 + var15 & 1) * 0.2;
                                    var40 = 1;
                                    if (var38 < 0.5) {
                                        var40 = 2;
                                    }

                                    if (var38 > 0.9) {
                                        var40 = 0;
                                    }
                                }

                                var13 = var26;
                                if (var15 >= 0
                                    && var16 * var16 + var17 * var17 < var9 * var9
                                    && (!var18 || (var12 + var15 & 1) != 0)) {
                                    byte var42 = par2.colors[var12 + var15 * 128];
                                    byte var43 = (byte)(var41.colorIndex * 4 + var40);
                                    if (var42 != var43) {
                                        par2.colors[var12 + var15 * 128] = var43;
                                        par2.updateMapData(var12, var15);
                                        var11 = true;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    @Override
    public void onUpdate(ItemStack par0, World par1, Entity par2, int par3, boolean par4) {
        if (!par1.isRemote) {
            MapData var6 = this.getMapData(par0, par1);
            if (par2 instanceof EntityPlayer) {
                EntityPlayer var7 = (EntityPlayer)par2;
                var6.updateVisiblePlayers(var7, par0);
            }

            if (par4) {
                this.updateMapData(par1, par2, var6);
            }
        }
    }

    @Override
    public Packet createMapDataPacket(ItemStack par0, World par1, EntityPlayer par2) {
        return this.getMapData(par0, par1).getMapPacket(par0, par1, par2);
    }

    @Override
    public void onCreated(ItemStack par0, World par1, EntityPlayer par2) {
        if (par0.hasTagCompound() && par0.getTagCompound().getBoolean("map_is_scaling")) {
            MapData var4 = Items.filled_map.getMapData(par0, par1);
            par0.setItemDamage(par1.getUniqueDataId("map"));
            MapData var5 = new MapData("map_" + par0.getMetadata());
            var5.scale = (byte)(var4.scale + 1);
            if (var5.scale > 4) {
                var5.scale = 4;
            }

            var5.calculateMapCenter(var4.xCenter, var4.zCenter, var5.scale);
            var5.dimension = var4.dimension;
            var5.markDirty();
            par1.setItemData("map_" + par0.getMetadata(), var5);
        }
    }

    @Override
    public void addInformation(ItemStack par0, EntityPlayer par1, List<String> par2, boolean par3) {
        MapData var5 = this.getMapData(par0, par1.worldObj);
        if (par3) {
            if (var5 == null) {
                par2.add("Unknown map");
            } else {
                par2.add("Scaling at 1:" + (1 << var5.scale));
                par2.add("(Level " + var5.scale + "/" + 4 + ")");
            }
        }
    }
}
