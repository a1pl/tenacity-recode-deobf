package net.minecraft.tileentity;

import com.google.common.collect.Maps;
import java.util.Map;
import net.minecraft.block.Block;
import net.minecraft.block.BlockJukebox;
import net.minecraft.block.state.IBlockState;
import net.minecraft.crash.CrashReportCategory;
import net.minecraft.init.Blocks;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.Packet;
import net.minecraft.util.BlockPos;
import net.minecraft.world.World;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public abstract class TileEntity {
    private static final Logger logger = LogManager.getLogger();
    private static final Map<String, Class<? extends TileEntity>> nameToClassMap = Maps.newHashMap();
    private static final Map<Class<? extends TileEntity>, String> classToNameMap = Maps.newHashMap();
    protected World worldObj;
    protected BlockPos pos = BlockPos.ORIGIN;
    protected boolean tileEntityInvalid;
    private int blockMetadata = -1;
    protected Block blockType;

    private static void addMapping(Class<? extends TileEntity> par0, String par1) {
        if (nameToClassMap.containsKey(par1)) {
            throw new IllegalArgumentException("Duplicate id: " + par1);
        }

        nameToClassMap.put(par1, par0);
        classToNameMap.put(par0, par1);
    }

    public World getWorld() {
        return this.worldObj;
    }

    public void setWorldObj(World par0) {
        this.worldObj = par0;
    }

    public boolean hasWorldObj() {
        return this.worldObj != null;
    }

    public void readFromNBT(NBTTagCompound par0) {
        this.pos = new BlockPos(par0.getInteger("x"), par0.getInteger("y"), par0.getInteger("z"));
    }

    public void writeToNBT(NBTTagCompound par0) {
        String var2 = classToNameMap.get(this.getClass());
        if (var2 == null) {
            throw new RuntimeException(this.getClass() + " is missing a mapping! This is a bug!");
        }

        par0.setString("id", var2);
        par0.setInteger("x", this.pos.getX());
        par0.setInteger("y", this.pos.getY());
        par0.setInteger("z", this.pos.getZ());
    }

    public static TileEntity createAndLoadEntity(NBTTagCompound par0) {
        TileEntity var1 = null;

        try {
            Class var2 = nameToClassMap.get(par0.getString("id"));
            if (var2 != null) {
                var1 = (TileEntity)var2.newInstance();
            }
        } catch (Exception var3) {
            var3.printStackTrace();
        }

        if (var1 != null) {
            var1.readFromNBT(par0);
        } else {
            logger.warn("Skipping BlockEntity with id " + par0.getString("id"));
        }

        return var1;
    }

    public int getBlockMetadata() {
        if (this.blockMetadata == -1) {
            IBlockState var1 = this.worldObj.getBlockState(this.pos);
            this.blockMetadata = var1.getBlock().getMetaFromState(var1);
        }

        return this.blockMetadata;
    }

    public void markDirty() {
        if (this.worldObj != null) {
            IBlockState var1 = this.worldObj.getBlockState(this.pos);
            this.blockMetadata = var1.getBlock().getMetaFromState(var1);
            this.worldObj.markChunkDirty(this.pos, this);
            if (this.getBlockType() != Blocks.air) {
                this.worldObj.updateComparatorOutputLevel(this.pos, this.getBlockType());
            }
        }
    }

    public double getDistanceSq(double par0, double par1, double par2) {
        double var7 = this.pos.getX() + 0.5 - par0;
        double var9 = this.pos.getY() + 0.5 - par2;
        double var11 = this.pos.getZ() + 0.5 - par2;
        return var7 * var7 + var9 * var9 + var11 * var11;
    }

    public double getMaxRenderDistanceSquared() {
        return 4096.0;
    }

    public BlockPos getPos() {
        return this.pos;
    }

    public Block getBlockType() {
        if (this.blockType == null) {
            this.blockType = this.worldObj.getBlockState(this.pos).getBlock();
        }

        return this.blockType;
    }

    public Packet getDescriptionPacket() {
        return null;
    }

    public boolean isInvalid() {
        return this.tileEntityInvalid;
    }

    public void invalidate() {
        this.tileEntityInvalid = true;
    }

    public void validate() {
        this.tileEntityInvalid = false;
    }

    public boolean receiveClientEvent(int par0, int par1) {
        return false;
    }

    public void updateContainingBlockInfo() {
        this.blockType = null;
        this.blockMetadata = -1;
    }

    public void addInfoToCrashReport(CrashReportCategory par0) {
        par0.addCrashSectionCallable(
            "Name", () -> classToNameMap.get(this.getClass()) + " // " + this.getClass().getCanonicalName()
        );
        if (this.worldObj != null) {
            CrashReportCategory.addBlockInfo(par0, this.pos, this.getBlockType(), this.getBlockMetadata());
            par0.addCrashSectionCallable(
                "Actual block type",
                () -> {
                    int var1 = Block.getIdFromBlock(this.worldObj.getBlockState(this.pos).getBlock());

                    try {
                        return String.format(
                            "ID #%d (%s // %s)",
                            var1,
                            Block.getBlockById(var1).getUnlocalizedName(),
                            Block.getBlockById(var1).getClass().getCanonicalName()
                        );
                    } catch (Throwable var3) {
                        return "ID #" + var1;
                    }
                }
            );
            par0.addCrashSectionCallable("Actual block data value", () -> {
                IBlockState var1 = this.worldObj.getBlockState(this.pos);
                int var2 = var1.getBlock().getMetaFromState(var1);
                if (var2 < 0) {
                    return "Unknown? (Got " + var2 + ")";
                }

                String var3 = String.format("%4s", Integer.toBinaryString(var2)).replace(" ", "0");
                return String.format("%1$d / 0x%1$X / 0b%2$s", var2, var3);
            });
        }
    }

    public void setPos(BlockPos par0) {
        this.pos = par0;
    }

    public boolean func_183000_F() {
        return false;
    }

    static {
        addMapping(TileEntityFurnace.class, "Furnace");
        addMapping(TileEntityChest.class, "Chest");
        addMapping(TileEntityEnderChest.class, "EnderChest");
        addMapping(BlockJukebox.TileEntityJukebox.class, "RecordPlayer");
        addMapping(TileEntityDispenser.class, "Trap");
        addMapping(TileEntityDropper.class, "Dropper");
        addMapping(TileEntitySign.class, "Sign");
        addMapping(TileEntityMobSpawner.class, "MobSpawner");
        addMapping(TileEntityNote.class, "Music");
        addMapping(TileEntityPiston.class, "Piston");
        addMapping(TileEntityBrewingStand.class, "Cauldron");
        addMapping(TileEntityEnchantmentTable.class, "EnchantTable");
        addMapping(TileEntityEndPortal.class, "Airportal");
        addMapping(TileEntityCommandBlock.class, "Control");
        addMapping(TileEntityBeacon.class, "Beacon");
        addMapping(TileEntitySkull.class, "Skull");
        addMapping(TileEntityDaylightDetector.class, "DLDetector");
        addMapping(TileEntityHopper.class, "Hopper");
        addMapping(TileEntityComparator.class, "Comparator");
        addMapping(TileEntityFlowerPot.class, "FlowerPot");
        addMapping(TileEntityBanner.class, "Banner");
    }
}
