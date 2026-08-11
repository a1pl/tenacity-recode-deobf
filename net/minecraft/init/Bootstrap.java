package net.minecraft.init;

import com.mojang.authlib.GameProfile;
import java.io.PrintStream;
import java.util.Random;
import java.util.UUID;
import net.minecraft.block.Block;
import net.minecraft.block.BlockDispenser;
import net.minecraft.block.BlockFire;
import net.minecraft.block.BlockLiquid;
import net.minecraft.block.BlockPumpkin;
import net.minecraft.block.BlockSkull;
import net.minecraft.block.BlockTNT;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.dispenser.BehaviorDefaultDispenseItem;
import net.minecraft.dispenser.BehaviorProjectileDispense;
import net.minecraft.dispenser.IBehaviorDispenseItem;
import net.minecraft.dispenser.IBlockSource;
import net.minecraft.dispenser.IPosition;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.IProjectile;
import net.minecraft.entity.item.EntityBoat;
import net.minecraft.entity.item.EntityExpBottle;
import net.minecraft.entity.item.EntityFireworkRocket;
import net.minecraft.entity.item.EntityTNTPrimed;
import net.minecraft.entity.projectile.EntityArrow;
import net.minecraft.entity.projectile.EntityEgg;
import net.minecraft.entity.projectile.EntityPotion;
import net.minecraft.entity.projectile.EntitySmallFireball;
import net.minecraft.entity.projectile.EntitySnowball;
import net.minecraft.item.EnumDyeColor;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBucket;
import net.minecraft.item.ItemDye;
import net.minecraft.item.ItemMonsterPlacer;
import net.minecraft.item.ItemPotion;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTUtil;
import net.minecraft.stats.StatList;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.tileentity.TileEntityDispenser;
import net.minecraft.tileentity.TileEntitySkull;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.LoggingPrintStream;
import net.minecraft.util.StringUtils;
import net.minecraft.world.World;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class Bootstrap {
    private static final PrintStream SYSOUT = System.out;
    private static boolean alreadyRegistered = false;
    private static final Logger LOGGER = LogManager.getLogger();

    public static boolean isRegistered() {
        return alreadyRegistered;
    }

    static void registerDispenserBehaviors() {
        BlockDispenser.dispenseBehaviorRegistry.putObject(Items.arrow, new BehaviorProjectileDispense() {
            @Override
            protected IProjectile getProjectileEntity(World par0, IPosition par1) {
                EntityArrow var3 = new EntityArrow(par0, par1.getX(), par1.getY(), par1.getZ());
                var3.canBePickedUp = 1;
                return var3;
            }
        });
        BlockDispenser.dispenseBehaviorRegistry.putObject(Items.egg, new BehaviorProjectileDispense() {
            @Override
            protected IProjectile getProjectileEntity(World par0, IPosition par1) {
                return new EntityEgg(par0, par1.getX(), par1.getY(), par1.getZ());
            }
        });
        BlockDispenser.dispenseBehaviorRegistry.putObject(Items.snowball, new BehaviorProjectileDispense() {
            @Override
            protected IProjectile getProjectileEntity(World par0, IPosition par1) {
                return new EntitySnowball(par0, par1.getX(), par1.getY(), par1.getZ());
            }
        });
        BlockDispenser.dispenseBehaviorRegistry.putObject(Items.experience_bottle, new BehaviorProjectileDispense() {
            @Override
            protected IProjectile getProjectileEntity(World par0, IPosition par1) {
                return new EntityExpBottle(par0, par1.getX(), par1.getY(), par1.getZ());
            }

            @Override
            protected float func_82498_a() {
                return super.func_82498_a() * 0.5F;
            }

            @Override
            protected float func_82500_b() {
                return super.func_82500_b() * 1.25F;
            }
        });
        BlockDispenser.dispenseBehaviorRegistry.putObject(Items.potionitem, new IBehaviorDispenseItem() {
            private final BehaviorDefaultDispenseItem field_150843_b = new BehaviorDefaultDispenseItem();

            @Override
            public ItemStack dispense(IBlockSource par0, ItemStack par1) {
                return ItemPotion.isSplash(par1.getMetadata()) ? (new BehaviorProjectileDispense() {
                    @Override
                    protected IProjectile getProjectileEntity(World par0, IPosition par1) {
                        return new EntityPotion(par0, par1.getX(), par1.getY(), par1.getZ(), par1.copy());
                    }

                    @Override
                    protected float func_82498_a() {
                        return super.func_82498_a() * 0.5F;
                    }

                    @Override
                    protected float func_82500_b() {
                        return super.func_82500_b() * 1.25F;
                    }
                }).dispense(par0, par1) : this.field_150843_b.dispense(par0, par1);
            }
        });
        BlockDispenser.dispenseBehaviorRegistry.putObject(Items.spawn_egg, new BehaviorDefaultDispenseItem() {
            @Override
            public ItemStack dispenseStack(IBlockSource par0, ItemStack par1) {
                EnumFacing var3 = BlockDispenser.getFacing(par0.getBlockMetadata());
                double var4 = par0.getX() + var3.getFrontOffsetX();
                double var6 = par0.getBlockPos().getY() + 0.2F;
                double var8 = par0.getZ() + var3.getFrontOffsetZ();
                Entity var10 = ItemMonsterPlacer.spawnCreature(par0.getWorld(), par1.getMetadata(), var4, var6, var8);
                if (var10 instanceof EntityLivingBase && par1.hasDisplayName()) {
                    ((EntityLiving)var10).setCustomNameTag(par1.getDisplayName());
                }

                par1.splitStack(1);
                return par1;
            }
        });
        BlockDispenser.dispenseBehaviorRegistry.putObject(Items.fireworks, new BehaviorDefaultDispenseItem() {
            @Override
            public ItemStack dispenseStack(IBlockSource par0, ItemStack par1) {
                EnumFacing var3 = BlockDispenser.getFacing(par0.getBlockMetadata());
                double var4 = par0.getX() + var3.getFrontOffsetX();
                double var6 = par0.getBlockPos().getY() + 0.2F;
                double var8 = par0.getZ() + var3.getFrontOffsetZ();
                EntityFireworkRocket var10 = new EntityFireworkRocket(par0.getWorld(), var4, var6, var8, par1);
                par0.getWorld().spawnEntityInWorld(var10);
                par1.splitStack(1);
                return par1;
            }

            @Override
            protected void playDispenseSound(IBlockSource par0) {
                par0.getWorld().playAuxSFX(1002, par0.getBlockPos(), 0);
            }
        });
        BlockDispenser.dispenseBehaviorRegistry.putObject(Items.fire_charge, new BehaviorDefaultDispenseItem() {
            @Override
            public ItemStack dispenseStack(IBlockSource par0, ItemStack par1) {
                EnumFacing var3 = BlockDispenser.getFacing(par0.getBlockMetadata());
                IPosition var4 = BlockDispenser.getDispensePosition(par0);
                double var5 = var4.getX() + var3.getFrontOffsetX() * 0.3F;
                double var7 = var4.getY() + var3.getFrontOffsetY() * 0.3F;
                double var9 = var4.getZ() + var3.getFrontOffsetZ() * 0.3F;
                World var11 = par0.getWorld();
                Random var12 = var11.rand;
                double var13 = var12.nextGaussian() * 0.05 + var3.getFrontOffsetX();
                double var15 = var12.nextGaussian() * 0.05 + var3.getFrontOffsetY();
                double var17 = var12.nextGaussian() * 0.05 + var3.getFrontOffsetZ();
                var11.spawnEntityInWorld(new EntitySmallFireball(var11, var5, var7, var9, var13, var15, var17));
                par1.splitStack(1);
                return par1;
            }

            @Override
            protected void playDispenseSound(IBlockSource par0) {
                par0.getWorld().playAuxSFX(1009, par0.getBlockPos(), 0);
            }
        });
        BlockDispenser.dispenseBehaviorRegistry
            .putObject(
                Items.boat,
                new BehaviorDefaultDispenseItem() {
                    private final BehaviorDefaultDispenseItem field_150842_b = new BehaviorDefaultDispenseItem();

                    @Override
                    public ItemStack dispenseStack(IBlockSource par0, ItemStack par1) {
                        EnumFacing var3 = BlockDispenser.getFacing(par0.getBlockMetadata());
                        World var4 = par0.getWorld();
                        double var5 = par0.getX() + var3.getFrontOffsetX() * 1.125F;
                        double var7 = par0.getY() + var3.getFrontOffsetY() * 1.125F;
                        double var9 = par0.getZ() + var3.getFrontOffsetZ() * 1.125F;
                        BlockPos var11 = par0.getBlockPos().offset(var3);
                        Material var12 = var4.getBlockState(var11).getBlock().getMaterial();
                        double var13;
                        if (Material.water.equals(var12)) {
                            var13 = 1.0;
                        } else {
                            if (!Material.air.equals(var12)
                                || !Material.water.equals(var4.getBlockState(var11.down()).getBlock().getMaterial())) {
                                return this.field_150842_b.dispense(par0, par1);
                            }

                            var13 = 0.0;
                        }

                        EntityBoat var15 = new EntityBoat(var4, var5, var7 + var13, var9);
                        var4.spawnEntityInWorld(var15);
                        par1.splitStack(1);
                        return par1;
                    }

                    @Override
                    protected void playDispenseSound(IBlockSource par0) {
                        par0.getWorld().playAuxSFX(1000, par0.getBlockPos(), 0);
                    }
                }
            );
        BehaviorDefaultDispenseItem var0 = new BehaviorDefaultDispenseItem() {
            private final BehaviorDefaultDispenseItem field_150841_b = new BehaviorDefaultDispenseItem();

            @Override
            public ItemStack dispenseStack(IBlockSource par0, ItemStack par1) {
                ItemBucket var3 = (ItemBucket)par1.getItem();
                BlockPos var4 = par0.getBlockPos().offset(BlockDispenser.getFacing(par0.getBlockMetadata()));
                if (var3.tryPlaceContainedLiquid(par0.getWorld(), var4)) {
                    par1.setItem(Items.bucket);
                    par1.stackSize = 1;
                    return par1;
                } else {
                    return this.field_150841_b.dispense(par0, par1);
                }
            }
        };
        BlockDispenser.dispenseBehaviorRegistry.putObject(Items.lava_bucket, var0);
        BlockDispenser.dispenseBehaviorRegistry.putObject(Items.water_bucket, var0);
        BlockDispenser.dispenseBehaviorRegistry
            .putObject(
                Items.bucket,
                new BehaviorDefaultDispenseItem() {
                    private final BehaviorDefaultDispenseItem field_150840_b = new BehaviorDefaultDispenseItem();

                    @Override
                    public ItemStack dispenseStack(IBlockSource par0, ItemStack par1) {
                        World var3 = par0.getWorld();
                        BlockPos var4 = par0.getBlockPos().offset(BlockDispenser.getFacing(par0.getBlockMetadata()));
                        IBlockState var5 = var3.getBlockState(var4);
                        Block var6 = var5.getBlock();
                        Material var7 = var6.getMaterial();
                        Item var8;
                        if (Material.water.equals(var7)
                            && var6 instanceof BlockLiquid
                            && var5.getValue(BlockLiquid.LEVEL) == 0) {
                            var8 = Items.water_bucket;
                        } else {
                            if (!Material.lava.equals(var7)
                                || !(var6 instanceof BlockLiquid)
                                || var5.getValue(BlockLiquid.LEVEL) != 0) {
                                return super.dispenseStack(par0, par1);
                            }

                            var8 = Items.lava_bucket;
                        }

                        var3.setBlockToAir(var4);
                        if (--par1.stackSize == 0) {
                            par1.setItem(var8);
                            par1.stackSize = 1;
                        } else if (par0.<TileEntityDispenser>getBlockTileEntity().addItemStack(new ItemStack(var8)) < 0
                            )
                         {
                            this.field_150840_b.dispense(par0, new ItemStack(var8));
                        }

                        return par1;
                    }
                }
            );
        BlockDispenser.dispenseBehaviorRegistry
            .putObject(
                Items.flint_and_steel,
                new BehaviorDefaultDispenseItem() {
                    private boolean field_150839_b = true;

                    @Override
                    protected ItemStack dispenseStack(IBlockSource par0, ItemStack par1) {
                        World var3 = par0.getWorld();
                        BlockPos var4 = par0.getBlockPos().offset(BlockDispenser.getFacing(par0.getBlockMetadata()));
                        if (var3.isAirBlock(var4)) {
                            var3.setBlockState(var4, Blocks.fire.getDefaultState());
                            if (par1.attemptDamageItem(1, var3.rand)) {
                                par1.stackSize = 0;
                            }
                        } else if (var3.getBlockState(var4).getBlock() == Blocks.tnt) {
                            Blocks.tnt
                                .onBlockDestroyedByPlayer(
                                    var3, var4, Blocks.tnt.getDefaultState().withProperty(BlockTNT.EXPLODE, true)
                                );
                            var3.setBlockToAir(var4);
                        } else {
                            this.field_150839_b = false;
                        }

                        return par1;
                    }

                    @Override
                    protected void playDispenseSound(IBlockSource par0) {
                        if (this.field_150839_b) {
                            par0.getWorld().playAuxSFX(1000, par0.getBlockPos(), 0);
                        } else {
                            par0.getWorld().playAuxSFX(1001, par0.getBlockPos(), 0);
                        }
                    }
                }
            );
        BlockDispenser.dispenseBehaviorRegistry.putObject(Items.dye, new BehaviorDefaultDispenseItem() {
            private boolean field_150838_b = true;

            @Override
            protected ItemStack dispenseStack(IBlockSource par0, ItemStack par1) {
                if (EnumDyeColor.WHITE == EnumDyeColor.byDyeDamage(par1.getMetadata())) {
                    World var3 = par0.getWorld();
                    BlockPos var4 = par0.getBlockPos().offset(BlockDispenser.getFacing(par0.getBlockMetadata()));
                    if (ItemDye.applyBonemeal(par1, var3, var4)) {
                        if (!var3.isRemote) {
                            var3.playAuxSFX(2005, var4, 0);
                        }
                    } else {
                        this.field_150838_b = false;
                    }

                    return par1;
                } else {
                    return super.dispenseStack(par0, par1);
                }
            }

            @Override
            protected void playDispenseSound(IBlockSource par0) {
                if (this.field_150838_b) {
                    par0.getWorld().playAuxSFX(1000, par0.getBlockPos(), 0);
                } else {
                    par0.getWorld().playAuxSFX(1001, par0.getBlockPos(), 0);
                }
            }
        });
        BlockDispenser.dispenseBehaviorRegistry
            .putObject(
                Item.getItemFromBlock(Blocks.tnt),
                new BehaviorDefaultDispenseItem() {
                    @Override
                    protected ItemStack dispenseStack(IBlockSource par0, ItemStack par1) {
                        World var3 = par0.getWorld();
                        BlockPos var4 = par0.getBlockPos().offset(BlockDispenser.getFacing(par0.getBlockMetadata()));
                        EntityTNTPrimed var5 = new EntityTNTPrimed(
                            var3, var4.getX() + 0.5, var4.getY(), var4.getZ() + 0.5, (EntityLivingBase)null
                        );
                        var3.spawnEntityInWorld(var5);
                        var3.playSoundAtEntity(var5, "game.tnt.primed", 1.0F, 1.0F);
                        par1.stackSize--;
                        return par1;
                    }
                }
            );
        BlockDispenser.dispenseBehaviorRegistry.putObject(Items.skull, new BehaviorDefaultDispenseItem() {
            private boolean field_179240_b = true;

            @Override
            protected ItemStack dispenseStack(IBlockSource par0, ItemStack par1) {
                World var3 = par0.getWorld();
                EnumFacing var4 = BlockDispenser.getFacing(par0.getBlockMetadata());
                BlockPos var5 = par0.getBlockPos().offset(var4);
                BlockSkull var6 = Blocks.skull;
                if (!var3.isAirBlock(var5) || !var6.canDispenserPlace(var3, var5, par1)) {
                    this.field_179240_b = false;
                } else if (!var3.isRemote) {
                    var3.setBlockState(var5, var6.getDefaultState().withProperty(BlockSkull.FACING, EnumFacing.UP), 3);
                    TileEntity var7 = var3.getTileEntity(var5);
                    if (var7 instanceof TileEntitySkull) {
                        if (par1.getMetadata() == 3) {
                            GameProfile var8 = null;
                            if (par1.hasTagCompound()) {
                                NBTTagCompound var9 = par1.getTagCompound();
                                if (var9.hasKey("SkullOwner", 10)) {
                                    var8 = NBTUtil.readGameProfileFromNBT(var9.getCompoundTag("SkullOwner"));
                                } else if (var9.hasKey("SkullOwner", 8)) {
                                    String var10 = var9.getString("SkullOwner");
                                    if (!StringUtils.isNullOrEmpty(var10)) {
                                        var8 = new GameProfile((UUID)null, var10);
                                    }
                                }
                            }

                            ((TileEntitySkull)var7).setPlayerProfile(var8);
                        } else {
                            ((TileEntitySkull)var7).setType(par1.getMetadata());
                        }

                        ((TileEntitySkull)var7).setSkullRotation(var4.getOpposite().getHorizontalIndex() * 4);
                        Blocks.skull.checkWitherSpawn(var3, var5, (TileEntitySkull)var7);
                    }

                    par1.stackSize--;
                }

                return par1;
            }

            @Override
            protected void playDispenseSound(IBlockSource par0) {
                if (this.field_179240_b) {
                    par0.getWorld().playAuxSFX(1000, par0.getBlockPos(), 0);
                } else {
                    par0.getWorld().playAuxSFX(1001, par0.getBlockPos(), 0);
                }
            }
        });
        BlockDispenser.dispenseBehaviorRegistry
            .putObject(Item.getItemFromBlock(Blocks.pumpkin), new BehaviorDefaultDispenseItem() {
                private boolean field_179241_b = true;

                @Override
                protected ItemStack dispenseStack(IBlockSource par0, ItemStack par1) {
                    World var3 = par0.getWorld();
                    BlockPos var4 = par0.getBlockPos().offset(BlockDispenser.getFacing(par0.getBlockMetadata()));
                    BlockPumpkin var5 = (BlockPumpkin)Blocks.pumpkin;
                    if (var3.isAirBlock(var4) && var5.canDispenserPlace(var3, var4)) {
                        if (!var3.isRemote) {
                            var3.setBlockState(var4, var5.getDefaultState(), 3);
                        }

                        par1.stackSize--;
                    } else {
                        this.field_179241_b = false;
                    }

                    return par1;
                }

                @Override
                protected void playDispenseSound(IBlockSource par0) {
                    if (this.field_179241_b) {
                        par0.getWorld().playAuxSFX(1000, par0.getBlockPos(), 0);
                    } else {
                        par0.getWorld().playAuxSFX(1001, par0.getBlockPos(), 0);
                    }
                }
            });
    }

    public static void register() {
        if (!alreadyRegistered) {
            alreadyRegistered = true;
            if (LOGGER.isDebugEnabled()) {
                redirectOutputToLog();
            }

            Block.registerBlocks();
            BlockFire.init();
            Item.registerItems();
            StatList.init();
            registerDispenserBehaviors();
        }
    }

    private static void redirectOutputToLog() {
        System.setErr(new LoggingPrintStream("STDERR", System.err));
        System.setOut(new LoggingPrintStream("STDOUT", SYSOUT));
    }

    public static void printToSYSOUT(String par0) {
        SYSOUT.println(par0);
    }
}
