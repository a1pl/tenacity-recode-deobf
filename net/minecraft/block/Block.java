package net.minecraft.block;

import dev.tenacity.module.impl.render.XRay;
import dev.tenacity.event.impl.player.BoundingBoxEvent;
import dev.tenacity.Client;
import dev.tenacity.utils.player.PlayerUtils;
import dev.tenacity.module.impl.movement.Flight;
import com.google.common.collect.UnmodifiableIterator;
import java.util.List;
import java.util.Random;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.item.EntityXPOrb;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;
import net.minecraft.stats.StatList;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumWorldBlockLayer;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.ObjectIntIdentityMap;
import net.minecraft.util.RegistryNamespacedDefaultedByKey;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.StatCollector;
import net.minecraft.util.Vec3;
import net.minecraft.world.Explosion;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;

public class Block {
    private static final ResourceLocation AIR_ID = new ResourceLocation("air");
    public static final RegistryNamespacedDefaultedByKey<ResourceLocation, Block> blockRegistry = new RegistryNamespacedDefaultedByKey<>(
        AIR_ID
    );
    public static final ObjectIntIdentityMap<IBlockState> BLOCK_STATE_IDS = new ObjectIntIdentityMap<>();
    private CreativeTabs displayOnCreativeTab;
    public static final Block.SoundType soundTypeStone = new Block.SoundType("stone", 1.0F, 1.0F);
    public static final Block.SoundType soundTypeWood = new Block.SoundType("wood", 1.0F, 1.0F);
    public static final Block.SoundType soundTypeGravel = new Block.SoundType("gravel", 1.0F, 1.0F);
    public static final Block.SoundType soundTypeGrass = new Block.SoundType("grass", 1.0F, 1.0F);
    public static final Block.SoundType soundTypePiston = new Block.SoundType("stone", 1.0F, 1.0F);
    public static final Block.SoundType soundTypeMetal = new Block.SoundType("stone", 1.0F, 1.5F);
    public static final Block.SoundType soundTypeGlass = new Block.SoundType("stone", 1.0F, 1.0F) {
        @Override
        public String getBreakSound() {
            return "dig.glass";
        }

        @Override
        public String getPlaceSound() {
            return "step.stone";
        }
    };
    public static final Block.SoundType soundTypeCloth = new Block.SoundType("cloth", 1.0F, 1.0F);
    public static final Block.SoundType soundTypeSand = new Block.SoundType("sand", 1.0F, 1.0F);
    public static final Block.SoundType soundTypeSnow = new Block.SoundType("snow", 1.0F, 1.0F);
    public static final Block.SoundType soundTypeLadder = new Block.SoundType("ladder", 1.0F, 1.0F) {
        @Override
        public String getBreakSound() {
            return "dig.wood";
        }
    };
    public static final Block.SoundType soundTypeAnvil = new Block.SoundType("anvil", 0.3F, 1.0F) {
        @Override
        public String getBreakSound() {
            return "dig.stone";
        }

        @Override
        public String getPlaceSound() {
            return "random.anvil_land";
        }
    };
    public static final Block.SoundType SLIME_SOUND = new Block.SoundType("slime", 1.0F, 1.0F) {
        @Override
        public String getBreakSound() {
            return "mob.slime.big";
        }

        @Override
        public String getPlaceSound() {
            return "mob.slime.big";
        }

        @Override
        public String getStepSound() {
            return "mob.slime.small";
        }
    };
    protected boolean fullBlock;
    protected int lightOpacity;
    protected boolean translucent;
    protected int lightValue;
    protected boolean useNeighborBrightness;
    protected float blockHardness;
    protected float blockResistance;
    protected boolean enableStats = true;
    protected boolean needsRandomTick;
    protected boolean isBlockContainer;
    protected double minX;
    protected double minY;
    protected double minZ;
    protected double maxX;
    protected double maxY;
    protected double maxZ;
    public Block.SoundType stepSound = soundTypeStone;
    public float blockParticleGravity = 1.0F;
    protected final Material blockMaterial;
    protected final MapColor blockMapColor;
    public float slipperiness = 0.6F;
    protected final BlockState blockState;
    private IBlockState defaultBlockState;
    private String unlocalizedName;

    public static int getIdFromBlock(Block par0) {
        return blockRegistry.getIDForObject(par0);
    }

    public static int getStateId(IBlockState par0) {
        Block var1 = par0.getBlock();
        return getIdFromBlock(var1) + (var1.getMetaFromState(par0) << 12);
    }

    public static Block getBlockById(int par0) {
        return blockRegistry.getObjectById(par0);
    }

    public static IBlockState getStateById(int par0) {
        int var1 = par0 & 4095;
        int var2 = par0 >> 12 & 15;
        return getBlockById(var1).getStateFromMeta(var2);
    }

    public static Block getBlockFromItem(Item par0) {
        return par0 instanceof ItemBlock ? ((ItemBlock)par0).getBlock() : null;
    }

    public static Block getBlockFromName(String par0) {
        ResourceLocation var1 = new ResourceLocation(par0);
        if (blockRegistry.containsKey(var1)) {
            return blockRegistry.getObject(var1);
        }

        try {
            return blockRegistry.getObjectById(Integer.parseInt(par0));
        } catch (NumberFormatException var3) {
            return null;
        }
    }

    public boolean isFullBlock() {
        return this.fullBlock;
    }

    public int getLightOpacity() {
        return this.lightOpacity;
    }

    public boolean isTranslucent() {
        return this.translucent;
    }

    public int getLightValue() {
        return this.lightValue;
    }

    public boolean getUseNeighborBrightness() {
        return this.useNeighborBrightness;
    }

    public Material getMaterial() {
        return this.blockMaterial;
    }

    public MapColor getMapColor(IBlockState par0) {
        return this.blockMapColor;
    }

    public IBlockState getStateFromMeta(int par0) {
        return this.getDefaultState();
    }

    public int getMetaFromState(IBlockState par0) {
        if (par0 != null && !par0.getPropertyNames().isEmpty()) {
            throw new IllegalArgumentException("Don't know how to convert " + par0 + " back into data...");
        } else {
            return 0;
        }
    }

    public IBlockState getActualState(IBlockState par0, IBlockAccess par1, BlockPos par2) {
        return par0;
    }

    public Block(Material par0, MapColor par1) {
        this.blockMaterial = par0;
        this.blockMapColor = par1;
        this.setBlockBounds(0.0F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F);
        this.fullBlock = this.isOpaqueCube();
        this.lightOpacity = this.isOpaqueCube() ? 255 : 0;
        this.translucent = !par0.blocksLight();
        this.blockState = this.createBlockState();
        this.setDefaultState(this.blockState.getBaseState());
    }

    protected Block(Material par0) {
        this(par0, par0.getMaterialMapColor());
    }

    protected Block setStepSound(Block.SoundType par0) {
        this.stepSound = par0;
        return this;
    }

    protected Block setLightOpacity(int par0) {
        this.lightOpacity = par0;
        return this;
    }

    protected Block setLightLevel(float par0) {
        this.lightValue = (int)(15.0F * par0);
        return this;
    }

    protected Block setResistance(float par0) {
        this.blockResistance = par0 * 3.0F;
        return this;
    }

    public boolean isBlockNormalCube() {
        return this.blockMaterial.blocksMovement() && this.isFullCube();
    }

    public boolean isNormalCube() {
        return this.blockMaterial.isOpaque() && this.isFullCube() && !this.canProvidePower();
    }

    public boolean isVisuallyOpaque() {
        return this.blockMaterial.blocksMovement() && this.isFullCube();
    }

    public boolean isFullCube() {
        return true;
    }

    public boolean isPassable(IBlockAccess par0, BlockPos par1) {
        return !this.blockMaterial.blocksMovement();
    }

    public int getRenderType() {
        return 3;
    }

    public boolean isReplaceable(World par0, BlockPos par1) {
        return false;
    }

    protected Block setHardness(float par0) {
        this.blockHardness = par0;
        if (this.blockResistance < par0 * 5.0F) {
            this.blockResistance = par0 * 5.0F;
        }

        return this;
    }

    protected Block setBlockUnbreakable() {
        this.setHardness(-1.0F);
        return this;
    }

    public float getBlockHardness() {
        return this.blockHardness;
    }

    protected Block setTickRandomly(boolean par0) {
        this.needsRandomTick = par0;
        return this;
    }

    public boolean getTickRandomly() {
        return this.needsRandomTick;
    }

    public boolean hasTileEntity() {
        return this.isBlockContainer;
    }

    protected final void setBlockBounds(float par0, float par1, float par2, float par3, float par4, float par5) {
        this.minX = par0;
        this.minY = par1;
        this.minZ = par2;
        this.maxX = par3;
        this.maxY = par4;
        this.maxZ = par5;
    }

    public int getMixedBrightnessForBlock(IBlockAccess par0, BlockPos par1) {
        Block var3 = par0.getBlockState(par1).getBlock();
        int var4 = par0.getCombinedLight(par1, var3.getLightValue());
        if (var4 == 0 && var3 instanceof BlockSlab) {
            par1 = par1.down();
            var3 = par0.getBlockState(par1).getBlock();
            return par0.getCombinedLight(par1, var3.getLightValue());
        } else {
            return var4;
        }
    }

    public boolean shouldSideBeRendered(IBlockAccess par0, BlockPos par1, EnumFacing par2) {
        if (Flight.hiddenBlocks.contains(par1)) {
            return true;
        }

        if (XRay.enabled && XRay.isWhitelisted(PlayerUtils.getBlockAtPos(par1))) {
            if (!XRay.bypass.isEnabled()) {
                return true;
            }

            if (Minecraft.getMinecraft().isSingleplayer()
                || !Minecraft.getMinecraft().isSingleplayer() && XRay.checkedOres.contains(par1)) {
                return true;
            }

            for (EnumFacing var7 : EnumFacing.VALUES) {
                if (XRay.isExposed(
                    par0, par1.offset(var7), var7, this.minY, this.maxY, this.minZ, this.maxZ, this.minX, this.maxX
                )) {
                    return true;
                }
            }
        }

        return par2 == EnumFacing.DOWN && this.minY > 0.0
            || par2 == EnumFacing.UP && this.maxY < 1.0
            || par2 == EnumFacing.NORTH && this.minZ > 0.0
            || par2 == EnumFacing.SOUTH && this.maxZ < 1.0
            || par2 == EnumFacing.WEST && this.minX > 0.0
            || par2 == EnumFacing.EAST && this.maxX < 1.0
            || !par0.getBlockState(par1).getBlock().isOpaqueCube();
    }

    public boolean isBlockSolid(IBlockAccess par0, BlockPos par1, EnumFacing par2) {
        return par0.getBlockState(par1).getBlock().getMaterial().isSolid();
    }

    public AxisAlignedBB getSelectedBoundingBox(World par0, BlockPos par1) {
        return new AxisAlignedBB(
            par1.getX() + this.minX,
            par1.getY() + this.minY,
            par1.getZ() + this.minZ,
            par1.getX() + this.maxX,
            par1.getY() + this.maxY,
            par1.getZ() + this.maxZ
        );
    }

    public void addCollisionBoxesToList(
        World par0, BlockPos par1, IBlockState par2, AxisAlignedBB par3, List<AxisAlignedBB> par4, Entity par5
    ) {
        AxisAlignedBB var7 = this.getCollisionBoundingBox(par0, par1, par2);
        if (par5 == Minecraft.getMinecraft().thePlayer) {
            BoundingBoxEvent var8 = new BoundingBoxEvent(this, par1, var7);
            Client.INSTANCE.getEventProtocol().handleEvent(var8);
            var7 = var8.getBoundingBox();
        }

        if (var7 != null && par3.intersectsWith(var7)) {
            par4.add(var7);
        }
    }

    public AxisAlignedBB getCollisionBoundingBox(World par0, BlockPos par1, IBlockState par2) {
        return new AxisAlignedBB(
            par1.getX() + this.minX,
            par1.getY() + this.minY,
            par1.getZ() + this.minZ,
            par1.getX() + this.maxX,
            par1.getY() + this.maxY,
            par1.getZ() + this.maxZ
        );
    }

    public boolean isOpaqueCube() {
        return true;
    }

    public boolean canCollideCheck(IBlockState par0, boolean par1) {
        return this.isCollidable();
    }

    public boolean isCollidable() {
        return true;
    }

    public void randomTick(World par0, BlockPos par1, IBlockState par2, Random par3) {
        this.updateTick(par0, par1, par2, par3);
    }

    public void updateTick(World par0, BlockPos par1, IBlockState par2, Random par3) {
    }

    public void randomDisplayTick(World par0, BlockPos par1, IBlockState par2, Random par3) {
    }

    public void onBlockDestroyedByPlayer(World par0, BlockPos par1, IBlockState par2) {
    }

    public void onNeighborBlockChange(World par0, BlockPos par1, IBlockState par2, Block par3) {
    }

    public int tickRate(World par0) {
        return 10;
    }

    public void onBlockAdded(World par0, BlockPos par1, IBlockState par2) {
    }

    public void breakBlock(World par0, BlockPos par1, IBlockState par2) {
    }

    public int quantityDropped(Random par0) {
        return 1;
    }

    public Item getItemDropped(IBlockState par0, Random par1, int par2) {
        return Item.getItemFromBlock(this);
    }

    public float getPlayerRelativeBlockHardness(EntityPlayer par0) {
        float var2 = this.getBlockHardness();
        return var2 < 0.0F
            ? 0.0F
            : (
                !par0.canHarvestBlock(this)
                    ? par0.getToolDigEfficiency(this) / var2 / 100.0F
                    : par0.getToolDigEfficiency(this) / var2 / 30.0F
            );
    }

    public final void dropBlockAsItem(World par0, BlockPos par1, IBlockState par2, int par3) {
        this.dropBlockAsItemWithChance(par0, par1, par2, 1.0F, par3);
    }

    public void dropBlockAsItemWithChance(World par0, BlockPos par1, IBlockState par2, float par3, int par4) {
        if (!par0.isRemote) {
            int var6 = this.quantityDroppedWithBonus(par4, par0.rand);

            for (int var7 = 0; var7 < var6; var7++) {
                if (par0.rand.nextFloat() <= par3) {
                    Item var8 = this.getItemDropped(par2, par0.rand, par4);
                    if (var8 != null) {
                        spawnAsEntity(par0, par1, new ItemStack(var8, 1, this.damageDropped(par2)));
                    }
                }
            }
        }
    }

    public static void spawnAsEntity(World par0, BlockPos par1, ItemStack par2) {
        if (!par0.isRemote && par0.getGameRules().getBoolean("doTileDrops")) {
            float var3 = 0.5F;
            double var4 = par0.rand.nextFloat() * var3 + (1.0F - var3) * 0.5;
            double var6 = par0.rand.nextFloat() * var3 + (1.0F - var3) * 0.5;
            double var8 = par0.rand.nextFloat() * var3 + (1.0F - var3) * 0.5;
            EntityItem var10 = new EntityItem(par0, par1.getX() + var4, par1.getY() + var6, par1.getZ() + var8, par2);
            var10.setDefaultPickupDelay();
            par0.spawnEntityInWorld(var10);
        }
    }

    protected void dropXpOnBlockBreak(World par0, BlockPos par1, int par2) {
        if (!par0.isRemote) {
            while (par2 > 0) {
                int var4 = EntityXPOrb.getXPSplit(par2);
                par2 -= var4;
                par0.spawnEntityInWorld(
                    new EntityXPOrb(par0, par1.getX() + 0.5, par1.getY() + 0.5, par1.getZ() + 0.5, var4)
                );
            }
        }
    }

    public int damageDropped(IBlockState par0) {
        return 0;
    }

    public float getExplosionResistance(Entity par0) {
        return this.blockResistance / 5.0F;
    }

    public MovingObjectPosition collisionRayTrace(World par0, BlockPos par1, Vec3 par2, Vec3 par3) {
        this.setBlockBoundsBasedOnState(par0, par1);
        par2 = par2.addVector(-par1.getX(), -par1.getY(), -par1.getZ());
        par3 = par3.addVector(-par1.getX(), -par1.getY(), -par1.getZ());
        Vec3 var5 = par2.getIntermediateWithXValue(par3, this.minX);
        Vec3 var6 = par2.getIntermediateWithXValue(par3, this.maxX);
        Vec3 var7 = par2.getIntermediateWithYValue(par3, this.minY);
        Vec3 var8 = par2.getIntermediateWithYValue(par3, this.maxY);
        Vec3 var9 = par2.getIntermediateWithZValue(par3, this.minZ);
        Vec3 var10 = par2.getIntermediateWithZValue(par3, this.maxZ);
        if (!this.isVecInsideYZBounds(var5)) {
            var5 = null;
        }

        if (!this.isVecInsideYZBounds(var6)) {
            var6 = null;
        }

        if (!this.isVecInsideXZBounds(var7)) {
            var7 = null;
        }

        if (!this.isVecInsideXZBounds(var8)) {
            var8 = null;
        }

        if (!this.isVecInsideXYBounds(var9)) {
            var9 = null;
        }

        if (!this.isVecInsideXYBounds(var10)) {
            var10 = null;
        }

        Vec3 var11 = null;
        if (var5 != null) {
            var11 = var5;
        }

        if (var6 != null && (var11 == null || par2.squareDistanceTo(var6) < par2.squareDistanceTo(var11))) {
            var11 = var6;
        }

        if (var7 != null && (var11 == null || par2.squareDistanceTo(var7) < par2.squareDistanceTo(var11))) {
            var11 = var7;
        }

        if (var8 != null && (var11 == null || par2.squareDistanceTo(var8) < par2.squareDistanceTo(var11))) {
            var11 = var8;
        }

        if (var9 != null && (var11 == null || par2.squareDistanceTo(var9) < par2.squareDistanceTo(var11))) {
            var11 = var9;
        }

        if (var10 != null && (var11 == null || par2.squareDistanceTo(var10) < par2.squareDistanceTo(var11))) {
            var11 = var10;
        }

        if (var11 == null) {
            return null;
        }

        EnumFacing var12 = null;
        if (var11 == var5) {
            var12 = EnumFacing.WEST;
        }

        if (var11 == var6) {
            var12 = EnumFacing.EAST;
        }

        if (var11 == var7) {
            var12 = EnumFacing.DOWN;
        }

        if (var11 == var8) {
            var12 = EnumFacing.UP;
        }

        if (var11 == var9) {
            var12 = EnumFacing.NORTH;
        }

        if (var11 == var10) {
            var12 = EnumFacing.SOUTH;
        }

        return new MovingObjectPosition(var11.addVector(par1.getX(), par1.getY(), par1.getZ()), var12, par1);
    }

    private boolean isVecInsideYZBounds(Vec3 par0) {
        return par0 != null
            && par0.yCoord >= this.minY
            && par0.yCoord <= this.maxY
            && par0.zCoord >= this.minZ
            && par0.zCoord <= this.maxZ;
    }

    private boolean isVecInsideXZBounds(Vec3 par0) {
        return par0 != null
            && par0.xCoord >= this.minX
            && par0.xCoord <= this.maxX
            && par0.zCoord >= this.minZ
            && par0.zCoord <= this.maxZ;
    }

    private boolean isVecInsideXYBounds(Vec3 par0) {
        return par0 != null
            && par0.xCoord >= this.minX
            && par0.xCoord <= this.maxX
            && par0.yCoord >= this.minY
            && par0.yCoord <= this.maxY;
    }

    public void onBlockDestroyedByExplosion(World par0, BlockPos par1, Explosion par2) {
    }

    public EnumWorldBlockLayer getBlockLayer() {
        return XRay.enabled
            ? (
                XRay.isWhitelisted(this.blockState.getBlock())
                    ? EnumWorldBlockLayer.SOLID
                    : EnumWorldBlockLayer.TRANSLUCENT
            )
            : EnumWorldBlockLayer.SOLID;
    }

    public boolean canReplace(World par0, BlockPos par1, EnumFacing par2, ItemStack par3) {
        return this.canPlaceBlockOnSide(par0, par1, par2);
    }

    public boolean canPlaceBlockOnSide(World par0, BlockPos par1, EnumFacing par2) {
        return this.canPlaceBlockAt(par0, par1);
    }

    public boolean canPlaceBlockAt(World par0, BlockPos par1) {
        return par0.getBlockState(par1).getBlock().blockMaterial.isReplaceable();
    }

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
        return false;
    }

    public void onEntityCollidedWithBlock(World par0, BlockPos par1, Entity par2) {
    }

    public IBlockState onBlockPlaced(
        World par0, BlockPos par1, EnumFacing par2, float par3, float par4, float par5, int par6, EntityLivingBase par7
    ) {
        return this.getStateFromMeta(par6);
    }

    public void onBlockClicked(World par0, BlockPos par1, EntityPlayer par2) {
    }

    public Vec3 modifyAcceleration(World par0, BlockPos par1, Entity par2, Vec3 par3) {
        return par3;
    }

    public void setBlockBoundsBasedOnState(IBlockAccess par0, BlockPos par1) {
    }

    public final double getBlockBoundsMinX() {
        return this.minX;
    }

    public final double getBlockBoundsMaxX() {
        return this.maxX;
    }

    public final double getBlockBoundsMinY() {
        return this.minY;
    }

    public final double getBlockBoundsMaxY() {
        return this.maxY;
    }

    public final double getBlockBoundsMinZ() {
        return this.minZ;
    }

    public final double getBlockBoundsMaxZ() {
        return this.maxZ;
    }

    public int getBlockColor() {
        return 16777215;
    }

    public int getRenderColor(IBlockState par0) {
        return 16777215;
    }

    public int colorMultiplier(IBlockAccess par0, BlockPos par1, int par2) {
        return 16777215;
    }

    public final int colorMultiplier(IBlockAccess par0, BlockPos par1) {
        return this.colorMultiplier(par0, par1, 0);
    }

    public int getWeakPower(IBlockAccess par0, BlockPos par1, IBlockState par2, EnumFacing par3) {
        return 0;
    }

    public boolean canProvidePower() {
        return false;
    }

    public void onEntityCollidedWithBlock(World par0, BlockPos par1, IBlockState par2, Entity par3) {
    }

    public int getStrongPower(IBlockAccess par0, BlockPos par1, IBlockState par2, EnumFacing par3) {
        return 0;
    }

    public void setBlockBoundsForItemRender() {
    }

    public void harvestBlock(World par0, EntityPlayer par1, BlockPos par2, IBlockState par3, TileEntity par4) {
        par1.triggerAchievement(StatList.mineBlockStatArray[getIdFromBlock(this)]);
        par1.addExhaustion(0.025F);
        if (this.canSilkHarvest() && EnchantmentHelper.getSilkTouchModifier(par1)) {
            ItemStack var7 = this.createStackedBlock(par3);
            if (var7 != null) {
                spawnAsEntity(par0, par2, var7);
            }
        } else {
            int var6 = EnchantmentHelper.getFortuneModifier(par1);
            this.dropBlockAsItem(par0, par2, par3, var6);
        }
    }

    protected boolean canSilkHarvest() {
        return this.isFullCube() && !this.isBlockContainer;
    }

    protected ItemStack createStackedBlock(IBlockState par0) {
        int var2 = 0;
        Item var3 = Item.getItemFromBlock(this);
        if (var3 != null && var3.getHasSubtypes()) {
            var2 = this.getMetaFromState(par0);
        }

        return new ItemStack(var3, 1, var2);
    }

    public int quantityDroppedWithBonus(int par0, Random par1) {
        return this.quantityDropped(par1);
    }

    public void onBlockPlacedBy(World par0, BlockPos par1, IBlockState par2, EntityLivingBase par3, ItemStack par4) {
    }

    public boolean canSpawnInBlock() {
        return !this.blockMaterial.isSolid() && !this.blockMaterial.isLiquid();
    }

    public Block setUnlocalizedName(String par0) {
        this.unlocalizedName = par0;
        return this;
    }

    public String getLocalizedName() {
        return StatCollector.translateToLocal(this.getUnlocalizedName() + ".name");
    }

    public String getUnlocalizedName() {
        return "tile." + this.unlocalizedName;
    }

    public boolean onBlockEventReceived(World par0, BlockPos par1, IBlockState par2, int par3, int par4) {
        return false;
    }

    public boolean getEnableStats() {
        return this.enableStats;
    }

    protected Block disableStats() {
        this.enableStats = false;
        return this;
    }

    public int getMobilityFlag() {
        return this.blockMaterial.getMaterialMobility();
    }

    public float getAmbientOcclusionLightValue() {
        return XRay.enabled ? 1.0F : (this.isBlockNormalCube() ? 0.2F : 1.0F);
    }

    public void onFallenUpon(World par0, BlockPos par1, Entity par2, float par3) {
        par2.fall(par3, 1.0F);
    }

    public void onLanded(World par0, Entity par1) {
        par1.motionY = 0.0;
    }

    public Item getItem(World par0, BlockPos par1) {
        return Item.getItemFromBlock(this);
    }

    public int getDamageValue(World par0, BlockPos par1) {
        return this.damageDropped(par0.getBlockState(par1));
    }

    public void getSubBlocks(Item par0, CreativeTabs par1, List<ItemStack> par2) {
        par2.add(new ItemStack(par0, 1, 0));
    }

    public CreativeTabs getCreativeTabToDisplayOn() {
        return this.displayOnCreativeTab;
    }

    public Block setCreativeTab(CreativeTabs par0) {
        this.displayOnCreativeTab = par0;
        return this;
    }

    public void onBlockHarvested(World par0, BlockPos par1, IBlockState par2, EntityPlayer par3) {
    }

    public void fillWithRain(World par0, BlockPos par1) {
    }

    public boolean isFlowerPot() {
        return false;
    }

    public boolean requiresUpdates() {
        return true;
    }

    public boolean canDropFromExplosion(Explosion par0) {
        return true;
    }

    public boolean isAssociatedBlock(Block par0) {
        return this == par0;
    }

    public static boolean isEqualTo(Block par0, Block par1) {
        return par0 != null && par1 != null && (par0 == par1 || par0.isAssociatedBlock(par1));
    }

    public boolean hasComparatorInputOverride() {
        return false;
    }

    public int getComparatorInputOverride(World par0, BlockPos par1) {
        return 0;
    }

    public IBlockState getStateForEntityRender(IBlockState par0) {
        return par0;
    }

    protected BlockState createBlockState() {
        return new BlockState(this);
    }

    public BlockState getBlockState() {
        return this.blockState;
    }

    protected final void setDefaultState(IBlockState par0) {
        this.defaultBlockState = par0;
    }

    public final IBlockState getDefaultState() {
        return this.defaultBlockState;
    }

    public Block.EnumOffsetType getOffsetType() {
        return Block.EnumOffsetType.NONE;
    }

    @Override
    public String toString() {
        return "Block{" + blockRegistry.getNameForObject(this) + "}";
    }

    public static void registerBlocks() {
        registerBlock(0, AIR_ID, new BlockAir().setUnlocalizedName("air"));
        registerBlock(
            1,
            "stone",
            new BlockStone()
                .setHardness(1.5F)
                .setResistance(10.0F)
                .setStepSound(soundTypePiston)
                .setUnlocalizedName("stone")
        );
        registerBlock(
            2, "grass", new BlockGrass().setHardness(0.6F).setStepSound(soundTypeGrass).setUnlocalizedName("grass")
        );
        registerBlock(
            3, "dirt", new BlockDirt().setHardness(0.5F).setStepSound(soundTypeGravel).setUnlocalizedName("dirt")
        );
        Block var0 = new Block(Material.rock)
            .setHardness(2.0F)
            .setResistance(10.0F)
            .setStepSound(soundTypePiston)
            .setUnlocalizedName("stonebrick")
            .setCreativeTab(CreativeTabs.tabBlock);
        registerBlock(4, "cobblestone", var0);
        Block var1 = new BlockPlanks()
            .setHardness(2.0F)
            .setResistance(5.0F)
            .setStepSound(soundTypeWood)
            .setUnlocalizedName("wood");
        registerBlock(5, "planks", var1);
        registerBlock(
            6,
            "sapling",
            new BlockSapling().setHardness(0.0F).setStepSound(soundTypeGrass).setUnlocalizedName("sapling")
        );
        registerBlock(
            7,
            "bedrock",
            new Block(Material.rock)
                .setBlockUnbreakable()
                .setResistance(6000000.0F)
                .setStepSound(soundTypePiston)
                .setUnlocalizedName("bedrock")
                .disableStats()
                .setCreativeTab(CreativeTabs.tabBlock)
        );
        registerBlock(
            8,
            "flowing_water",
            new BlockDynamicLiquid(Material.water)
                .setHardness(100.0F)
                .setLightOpacity(3)
                .setUnlocalizedName("water")
                .disableStats()
        );
        registerBlock(
            9,
            "water",
            new BlockStaticLiquid(Material.water)
                .setHardness(100.0F)
                .setLightOpacity(3)
                .setUnlocalizedName("water")
                .disableStats()
        );
        registerBlock(
            10,
            "flowing_lava",
            new BlockDynamicLiquid(Material.lava)
                .setHardness(100.0F)
                .setLightLevel(1.0F)
                .setUnlocalizedName("lava")
                .disableStats()
        );
        registerBlock(
            11,
            "lava",
            new BlockStaticLiquid(Material.lava)
                .setHardness(100.0F)
                .setLightLevel(1.0F)
                .setUnlocalizedName("lava")
                .disableStats()
        );
        registerBlock(
            12, "sand", new BlockSand().setHardness(0.5F).setStepSound(soundTypeSand).setUnlocalizedName("sand")
        );
        registerBlock(
            13,
            "gravel",
            new BlockGravel().setHardness(0.6F).setStepSound(soundTypeGravel).setUnlocalizedName("gravel")
        );
        registerBlock(
            14,
            "gold_ore",
            new BlockOre()
                .setHardness(3.0F)
                .setResistance(5.0F)
                .setStepSound(soundTypePiston)
                .setUnlocalizedName("oreGold")
        );
        registerBlock(
            15,
            "iron_ore",
            new BlockOre()
                .setHardness(3.0F)
                .setResistance(5.0F)
                .setStepSound(soundTypePiston)
                .setUnlocalizedName("oreIron")
        );
        registerBlock(
            16,
            "coal_ore",
            new BlockOre()
                .setHardness(3.0F)
                .setResistance(5.0F)
                .setStepSound(soundTypePiston)
                .setUnlocalizedName("oreCoal")
        );
        registerBlock(17, "log", new BlockOldLog().setUnlocalizedName("log"));
        registerBlock(18, "leaves", new BlockOldLeaf().setUnlocalizedName("leaves"));
        registerBlock(
            19, "sponge", new BlockSponge().setHardness(0.6F).setStepSound(soundTypeGrass).setUnlocalizedName("sponge")
        );
        registerBlock(
            20,
            "glass",
            new BlockGlass(Material.glass, false)
                .setHardness(0.3F)
                .setStepSound(soundTypeGlass)
                .setUnlocalizedName("glass")
        );
        registerBlock(
            21,
            "lapis_ore",
            new BlockOre()
                .setHardness(3.0F)
                .setResistance(5.0F)
                .setStepSound(soundTypePiston)
                .setUnlocalizedName("oreLapis")
        );
        registerBlock(
            22,
            "lapis_block",
            new Block(Material.iron, MapColor.lapisColor)
                .setHardness(3.0F)
                .setResistance(5.0F)
                .setStepSound(soundTypePiston)
                .setUnlocalizedName("blockLapis")
                .setCreativeTab(CreativeTabs.tabBlock)
        );
        registerBlock(
            23,
            "dispenser",
            new BlockDispenser().setHardness(3.5F).setStepSound(soundTypePiston).setUnlocalizedName("dispenser")
        );
        Block var2 = new BlockSandStone()
            .setStepSound(soundTypePiston)
            .setHardness(0.8F)
            .setUnlocalizedName("sandStone");
        registerBlock(24, "sandstone", var2);
        registerBlock(25, "noteblock", new BlockNote().setHardness(0.8F).setUnlocalizedName("musicBlock"));
        registerBlock(
            26,
            "bed",
            new BlockBed().setStepSound(soundTypeWood).setHardness(0.2F).setUnlocalizedName("bed").disableStats()
        );
        registerBlock(
            27,
            "golden_rail",
            new BlockRailPowered().setHardness(0.7F).setStepSound(soundTypeMetal).setUnlocalizedName("goldenRail")
        );
        registerBlock(
            28,
            "detector_rail",
            new BlockRailDetector().setHardness(0.7F).setStepSound(soundTypeMetal).setUnlocalizedName("detectorRail")
        );
        registerBlock(29, "sticky_piston", new BlockPistonBase(true).setUnlocalizedName("pistonStickyBase"));
        registerBlock(30, "web", new BlockWeb().setLightOpacity(1).setHardness(4.0F).setUnlocalizedName("web"));
        registerBlock(
            31,
            "tallgrass",
            new BlockTallGrass().setHardness(0.0F).setStepSound(soundTypeGrass).setUnlocalizedName("tallgrass")
        );
        registerBlock(
            32,
            "deadbush",
            new BlockDeadBush().setHardness(0.0F).setStepSound(soundTypeGrass).setUnlocalizedName("deadbush")
        );
        registerBlock(33, "piston", new BlockPistonBase(false).setUnlocalizedName("pistonBase"));
        registerBlock(34, "piston_head", new BlockPistonExtension().setUnlocalizedName("pistonBase"));
        registerBlock(
            35,
            "wool",
            new BlockColored(Material.cloth).setHardness(0.8F).setStepSound(soundTypeCloth).setUnlocalizedName("cloth")
        );
        registerBlock(36, "piston_extension", new BlockPistonMoving());
        registerBlock(
            37,
            "yellow_flower",
            new BlockYellowFlower().setHardness(0.0F).setStepSound(soundTypeGrass).setUnlocalizedName("flower1")
        );
        registerBlock(
            38,
            "red_flower",
            new BlockRedFlower().setHardness(0.0F).setStepSound(soundTypeGrass).setUnlocalizedName("flower2")
        );
        Block var3 = new BlockMushroom()
            .setHardness(0.0F)
            .setStepSound(soundTypeGrass)
            .setLightLevel(0.125F)
            .setUnlocalizedName("mushroom");
        registerBlock(39, "brown_mushroom", var3);
        Block var4 = new BlockMushroom().setHardness(0.0F).setStepSound(soundTypeGrass).setUnlocalizedName("mushroom");
        registerBlock(40, "red_mushroom", var4);
        registerBlock(
            41,
            "gold_block",
            new Block(Material.iron, MapColor.goldColor)
                .setHardness(3.0F)
                .setResistance(10.0F)
                .setStepSound(soundTypeMetal)
                .setUnlocalizedName("blockGold")
                .setCreativeTab(CreativeTabs.tabBlock)
        );
        registerBlock(
            42,
            "iron_block",
            new Block(Material.iron, MapColor.ironColor)
                .setHardness(5.0F)
                .setResistance(10.0F)
                .setStepSound(soundTypeMetal)
                .setUnlocalizedName("blockIron")
                .setCreativeTab(CreativeTabs.tabBlock)
        );
        registerBlock(
            43,
            "double_stone_slab",
            new BlockDoubleStoneSlab()
                .setHardness(2.0F)
                .setResistance(10.0F)
                .setStepSound(soundTypePiston)
                .setUnlocalizedName("stoneSlab")
        );
        registerBlock(
            44,
            "stone_slab",
            new BlockHalfStoneSlab()
                .setHardness(2.0F)
                .setResistance(10.0F)
                .setStepSound(soundTypePiston)
                .setUnlocalizedName("stoneSlab")
        );
        Block var5 = new Block(Material.rock, MapColor.redColor)
            .setHardness(2.0F)
            .setResistance(10.0F)
            .setStepSound(soundTypePiston)
            .setUnlocalizedName("brick")
            .setCreativeTab(CreativeTabs.tabBlock);
        registerBlock(45, "brick_block", var5);
        registerBlock(
            46, "tnt", new BlockTNT().setHardness(0.0F).setStepSound(soundTypeGrass).setUnlocalizedName("tnt")
        );
        registerBlock(
            47,
            "bookshelf",
            new BlockBookshelf().setHardness(1.5F).setStepSound(soundTypeWood).setUnlocalizedName("bookshelf")
        );
        registerBlock(
            48,
            "mossy_cobblestone",
            new Block(Material.rock)
                .setHardness(2.0F)
                .setResistance(10.0F)
                .setStepSound(soundTypePiston)
                .setUnlocalizedName("stoneMoss")
                .setCreativeTab(CreativeTabs.tabBlock)
        );
        registerBlock(
            49,
            "obsidian",
            new BlockObsidian()
                .setHardness(50.0F)
                .setResistance(2000.0F)
                .setStepSound(soundTypePiston)
                .setUnlocalizedName("obsidian")
        );
        registerBlock(
            50,
            "torch",
            new BlockTorch()
                .setHardness(0.0F)
                .setLightLevel(0.9375F)
                .setStepSound(soundTypeWood)
                .setUnlocalizedName("torch")
        );
        registerBlock(
            51,
            "fire",
            new BlockFire()
                .setHardness(0.0F)
                .setLightLevel(1.0F)
                .setStepSound(soundTypeCloth)
                .setUnlocalizedName("fire")
                .disableStats()
        );
        registerBlock(
            52,
            "mob_spawner",
            new BlockMobSpawner()
                .setHardness(5.0F)
                .setStepSound(soundTypeMetal)
                .setUnlocalizedName("mobSpawner")
                .disableStats()
        );
        registerBlock(
            53,
            "oak_stairs",
            new BlockStairs(var1.getDefaultState().withProperty(BlockPlanks.VARIANT, BlockPlanks.EnumType.OAK))
                .setUnlocalizedName("stairsWood")
        );
        registerBlock(
            54, "chest", new BlockChest(0).setHardness(2.5F).setStepSound(soundTypeWood).setUnlocalizedName("chest")
        );
        registerBlock(
            55,
            "redstone_wire",
            new BlockRedstoneWire()
                .setHardness(0.0F)
                .setStepSound(soundTypeStone)
                .setUnlocalizedName("redstoneDust")
                .disableStats()
        );
        registerBlock(
            56,
            "diamond_ore",
            new BlockOre()
                .setHardness(3.0F)
                .setResistance(5.0F)
                .setStepSound(soundTypePiston)
                .setUnlocalizedName("oreDiamond")
        );
        registerBlock(
            57,
            "diamond_block",
            new Block(Material.iron, MapColor.diamondColor)
                .setHardness(5.0F)
                .setResistance(10.0F)
                .setStepSound(soundTypeMetal)
                .setUnlocalizedName("blockDiamond")
                .setCreativeTab(CreativeTabs.tabBlock)
        );
        registerBlock(
            58,
            "crafting_table",
            new BlockWorkbench().setHardness(2.5F).setStepSound(soundTypeWood).setUnlocalizedName("workbench")
        );
        registerBlock(59, "wheat", new BlockCrops().setUnlocalizedName("crops"));
        Block var6 = new BlockFarmland().setHardness(0.6F).setStepSound(soundTypeGravel).setUnlocalizedName("farmland");
        registerBlock(60, "farmland", var6);
        registerBlock(
            61,
            "furnace",
            new BlockFurnace(false)
                .setHardness(3.5F)
                .setStepSound(soundTypePiston)
                .setUnlocalizedName("furnace")
                .setCreativeTab(CreativeTabs.tabDecorations)
        );
        registerBlock(
            62,
            "lit_furnace",
            new BlockFurnace(true)
                .setHardness(3.5F)
                .setStepSound(soundTypePiston)
                .setLightLevel(0.875F)
                .setUnlocalizedName("furnace")
        );
        registerBlock(
            63,
            "standing_sign",
            new BlockStandingSign()
                .setHardness(1.0F)
                .setStepSound(soundTypeWood)
                .setUnlocalizedName("sign")
                .disableStats()
        );
        registerBlock(
            64,
            "wooden_door",
            new BlockDoor(Material.wood)
                .setHardness(3.0F)
                .setStepSound(soundTypeWood)
                .setUnlocalizedName("doorOak")
                .disableStats()
        );
        registerBlock(
            65,
            "ladder",
            new BlockLadder().setHardness(0.4F).setStepSound(soundTypeLadder).setUnlocalizedName("ladder")
        );
        registerBlock(
            66, "rail", new BlockRail().setHardness(0.7F).setStepSound(soundTypeMetal).setUnlocalizedName("rail")
        );
        registerBlock(67, "stone_stairs", new BlockStairs(var0.getDefaultState()).setUnlocalizedName("stairsStone"));
        registerBlock(
            68,
            "wall_sign",
            new BlockWallSign().setHardness(1.0F).setStepSound(soundTypeWood).setUnlocalizedName("sign").disableStats()
        );
        registerBlock(
            69, "lever", new BlockLever().setHardness(0.5F).setStepSound(soundTypeWood).setUnlocalizedName("lever")
        );
        registerBlock(
            70,
            "stone_pressure_plate",
            new BlockPressurePlate(Material.rock, BlockPressurePlate.Sensitivity.MOBS)
                .setHardness(0.5F)
                .setStepSound(soundTypePiston)
                .setUnlocalizedName("pressurePlateStone")
        );
        registerBlock(
            71,
            "iron_door",
            new BlockDoor(Material.iron)
                .setHardness(5.0F)
                .setStepSound(soundTypeMetal)
                .setUnlocalizedName("doorIron")
                .disableStats()
        );
        registerBlock(
            72,
            "wooden_pressure_plate",
            new BlockPressurePlate(Material.wood, BlockPressurePlate.Sensitivity.EVERYTHING)
                .setHardness(0.5F)
                .setStepSound(soundTypeWood)
                .setUnlocalizedName("pressurePlateWood")
        );
        registerBlock(
            73,
            "redstone_ore",
            new BlockRedstoneOre(false)
                .setHardness(3.0F)
                .setResistance(5.0F)
                .setStepSound(soundTypePiston)
                .setUnlocalizedName("oreRedstone")
                .setCreativeTab(CreativeTabs.tabBlock)
        );
        registerBlock(
            74,
            "lit_redstone_ore",
            new BlockRedstoneOre(true)
                .setLightLevel(0.625F)
                .setHardness(3.0F)
                .setResistance(5.0F)
                .setStepSound(soundTypePiston)
                .setUnlocalizedName("oreRedstone")
        );
        registerBlock(
            75,
            "unlit_redstone_torch",
            new BlockRedstoneTorch(false).setHardness(0.0F).setStepSound(soundTypeWood).setUnlocalizedName("notGate")
        );
        registerBlock(
            76,
            "redstone_torch",
            new BlockRedstoneTorch(true)
                .setHardness(0.0F)
                .setLightLevel(0.5F)
                .setStepSound(soundTypeWood)
                .setUnlocalizedName("notGate")
                .setCreativeTab(CreativeTabs.tabRedstone)
        );
        registerBlock(
            77,
            "stone_button",
            new BlockButtonStone().setHardness(0.5F).setStepSound(soundTypePiston).setUnlocalizedName("button")
        );
        registerBlock(
            78,
            "snow_layer",
            new BlockSnow().setHardness(0.1F).setStepSound(soundTypeSnow).setUnlocalizedName("snow").setLightOpacity(0)
        );
        registerBlock(
            79,
            "ice",
            new BlockIce().setHardness(0.5F).setLightOpacity(3).setStepSound(soundTypeGlass).setUnlocalizedName("ice")
        );
        registerBlock(
            80, "snow", new BlockSnowBlock().setHardness(0.2F).setStepSound(soundTypeSnow).setUnlocalizedName("snow")
        );
        registerBlock(
            81, "cactus", new BlockCactus().setHardness(0.4F).setStepSound(soundTypeCloth).setUnlocalizedName("cactus")
        );
        registerBlock(
            82, "clay", new BlockClay().setHardness(0.6F).setStepSound(soundTypeGravel).setUnlocalizedName("clay")
        );
        registerBlock(
            83,
            "reeds",
            new BlockReed().setHardness(0.0F).setStepSound(soundTypeGrass).setUnlocalizedName("reeds").disableStats()
        );
        registerBlock(
            84,
            "jukebox",
            new BlockJukebox()
                .setHardness(2.0F)
                .setResistance(10.0F)
                .setStepSound(soundTypePiston)
                .setUnlocalizedName("jukebox")
        );
        registerBlock(
            85,
            "fence",
            new BlockFence(Material.wood, BlockPlanks.EnumType.OAK.getMapColor())
                .setHardness(2.0F)
                .setResistance(5.0F)
                .setStepSound(soundTypeWood)
                .setUnlocalizedName("fence")
        );
        Block var7 = new BlockPumpkin().setHardness(1.0F).setStepSound(soundTypeWood).setUnlocalizedName("pumpkin");
        registerBlock(86, "pumpkin", var7);
        registerBlock(
            87,
            "netherrack",
            new BlockNetherrack().setHardness(0.4F).setStepSound(soundTypePiston).setUnlocalizedName("hellrock")
        );
        registerBlock(
            88,
            "soul_sand",
            new BlockSoulSand().setHardness(0.5F).setStepSound(soundTypeSand).setUnlocalizedName("hellsand")
        );
        registerBlock(
            89,
            "glowstone",
            new BlockGlowstone(Material.glass)
                .setHardness(0.3F)
                .setStepSound(soundTypeGlass)
                .setLightLevel(1.0F)
                .setUnlocalizedName("lightgem")
        );
        registerBlock(
            90,
            "portal",
            new BlockPortal()
                .setHardness(-1.0F)
                .setStepSound(soundTypeGlass)
                .setLightLevel(0.75F)
                .setUnlocalizedName("portal")
        );
        registerBlock(
            91,
            "lit_pumpkin",
            new BlockPumpkin()
                .setHardness(1.0F)
                .setStepSound(soundTypeWood)
                .setLightLevel(1.0F)
                .setUnlocalizedName("litpumpkin")
        );
        registerBlock(
            92,
            "cake",
            new BlockCake().setHardness(0.5F).setStepSound(soundTypeCloth).setUnlocalizedName("cake").disableStats()
        );
        registerBlock(
            93,
            "unpowered_repeater",
            new BlockRedstoneRepeater(false)
                .setHardness(0.0F)
                .setStepSound(soundTypeWood)
                .setUnlocalizedName("diode")
                .disableStats()
        );
        registerBlock(
            94,
            "powered_repeater",
            new BlockRedstoneRepeater(true)
                .setHardness(0.0F)
                .setStepSound(soundTypeWood)
                .setUnlocalizedName("diode")
                .disableStats()
        );
        registerBlock(
            95,
            "stained_glass",
            new BlockStainedGlass(Material.glass)
                .setHardness(0.3F)
                .setStepSound(soundTypeGlass)
                .setUnlocalizedName("stainedGlass")
        );
        registerBlock(
            96,
            "trapdoor",
            new BlockTrapDoor(Material.wood)
                .setHardness(3.0F)
                .setStepSound(soundTypeWood)
                .setUnlocalizedName("trapdoor")
                .disableStats()
        );
        registerBlock(97, "monster_egg", new BlockSilverfish().setHardness(0.75F).setUnlocalizedName("monsterStoneEgg"));
        Block var8 = new BlockStoneBrick()
            .setHardness(1.5F)
            .setResistance(10.0F)
            .setStepSound(soundTypePiston)
            .setUnlocalizedName("stonebricksmooth");
        registerBlock(98, "stonebrick", var8);
        registerBlock(
            99,
            "brown_mushroom_block",
            new BlockHugeMushroom(Material.wood, MapColor.dirtColor, var3)
                .setHardness(0.2F)
                .setStepSound(soundTypeWood)
                .setUnlocalizedName("mushroom")
        );
        registerBlock(
            100,
            "red_mushroom_block",
            new BlockHugeMushroom(Material.wood, MapColor.redColor, var4)
                .setHardness(0.2F)
                .setStepSound(soundTypeWood)
                .setUnlocalizedName("mushroom")
        );
        registerBlock(
            101,
            "iron_bars",
            new BlockPane(Material.iron, true)
                .setHardness(5.0F)
                .setResistance(10.0F)
                .setStepSound(soundTypeMetal)
                .setUnlocalizedName("fenceIron")
        );
        registerBlock(
            102,
            "glass_pane",
            new BlockPane(Material.glass, false)
                .setHardness(0.3F)
                .setStepSound(soundTypeGlass)
                .setUnlocalizedName("thinGlass")
        );
        Block var9 = new BlockMelon().setHardness(1.0F).setStepSound(soundTypeWood).setUnlocalizedName("melon");
        registerBlock(103, "melon_block", var9);
        registerBlock(
            104,
            "pumpkin_stem",
            new BlockStem(var7).setHardness(0.0F).setStepSound(soundTypeWood).setUnlocalizedName("pumpkinStem")
        );
        registerBlock(
            105,
            "melon_stem",
            new BlockStem(var9).setHardness(0.0F).setStepSound(soundTypeWood).setUnlocalizedName("pumpkinStem")
        );
        registerBlock(
            106, "vine", new BlockVine().setHardness(0.2F).setStepSound(soundTypeGrass).setUnlocalizedName("vine")
        );
        registerBlock(
            107,
            "fence_gate",
            new BlockFenceGate(BlockPlanks.EnumType.OAK)
                .setHardness(2.0F)
                .setResistance(5.0F)
                .setStepSound(soundTypeWood)
                .setUnlocalizedName("fenceGate")
        );
        registerBlock(108, "brick_stairs", new BlockStairs(var5.getDefaultState()).setUnlocalizedName("stairsBrick"));
        registerBlock(
            109,
            "stone_brick_stairs",
            new BlockStairs(
                    var8.getDefaultState().withProperty(BlockStoneBrick.VARIANT, BlockStoneBrick.EnumType.DEFAULT)
                )
                .setUnlocalizedName("stairsStoneBrickSmooth")
        );
        registerBlock(
            110,
            "mycelium",
            new BlockMycelium().setHardness(0.6F).setStepSound(soundTypeGrass).setUnlocalizedName("mycel")
        );
        registerBlock(
            111,
            "waterlily",
            new BlockLilyPad().setHardness(0.0F).setStepSound(soundTypeGrass).setUnlocalizedName("waterlily")
        );
        Block var10 = new BlockNetherBrick()
            .setHardness(2.0F)
            .setResistance(10.0F)
            .setStepSound(soundTypePiston)
            .setUnlocalizedName("netherBrick")
            .setCreativeTab(CreativeTabs.tabBlock);
        registerBlock(112, "nether_brick", var10);
        registerBlock(
            113,
            "nether_brick_fence",
            new BlockFence(Material.rock, MapColor.netherrackColor)
                .setHardness(2.0F)
                .setResistance(10.0F)
                .setStepSound(soundTypePiston)
                .setUnlocalizedName("netherFence")
        );
        registerBlock(
            114,
            "nether_brick_stairs",
            new BlockStairs(var10.getDefaultState()).setUnlocalizedName("stairsNetherBrick")
        );
        registerBlock(115, "nether_wart", new BlockNetherWart().setUnlocalizedName("netherStalk"));
        registerBlock(
            116,
            "enchanting_table",
            new BlockEnchantmentTable().setHardness(5.0F).setResistance(2000.0F).setUnlocalizedName("enchantmentTable")
        );
        registerBlock(
            117,
            "brewing_stand",
            new BlockBrewingStand().setHardness(0.5F).setLightLevel(0.125F).setUnlocalizedName("brewingStand")
        );
        registerBlock(118, "cauldron", new BlockCauldron().setHardness(2.0F).setUnlocalizedName("cauldron"));
        registerBlock(
            119, "end_portal", new BlockEndPortal(Material.portal).setHardness(-1.0F).setResistance(6000000.0F)
        );
        registerBlock(
            120,
            "end_portal_frame",
            new BlockEndPortalFrame()
                .setStepSound(soundTypeGlass)
                .setLightLevel(0.125F)
                .setHardness(-1.0F)
                .setUnlocalizedName("endPortalFrame")
                .setResistance(6000000.0F)
                .setCreativeTab(CreativeTabs.tabDecorations)
        );
        registerBlock(
            121,
            "end_stone",
            new Block(Material.rock, MapColor.sandColor)
                .setHardness(3.0F)
                .setResistance(15.0F)
                .setStepSound(soundTypePiston)
                .setUnlocalizedName("whiteStone")
                .setCreativeTab(CreativeTabs.tabBlock)
        );
        registerBlock(
            122,
            "dragon_egg",
            new BlockDragonEgg()
                .setHardness(3.0F)
                .setResistance(15.0F)
                .setStepSound(soundTypePiston)
                .setLightLevel(0.125F)
                .setUnlocalizedName("dragonEgg")
        );
        registerBlock(
            123,
            "redstone_lamp",
            new BlockRedstoneLight(false)
                .setHardness(0.3F)
                .setStepSound(soundTypeGlass)
                .setUnlocalizedName("redstoneLight")
                .setCreativeTab(CreativeTabs.tabRedstone)
        );
        registerBlock(
            124,
            "lit_redstone_lamp",
            new BlockRedstoneLight(true)
                .setHardness(0.3F)
                .setStepSound(soundTypeGlass)
                .setUnlocalizedName("redstoneLight")
        );
        registerBlock(
            125,
            "double_wooden_slab",
            new BlockDoubleWoodSlab()
                .setHardness(2.0F)
                .setResistance(5.0F)
                .setStepSound(soundTypeWood)
                .setUnlocalizedName("woodSlab")
        );
        registerBlock(
            126,
            "wooden_slab",
            new BlockHalfWoodSlab()
                .setHardness(2.0F)
                .setResistance(5.0F)
                .setStepSound(soundTypeWood)
                .setUnlocalizedName("woodSlab")
        );
        registerBlock(
            127,
            "cocoa",
            new BlockCocoa()
                .setHardness(0.2F)
                .setResistance(5.0F)
                .setStepSound(soundTypeWood)
                .setUnlocalizedName("cocoa")
        );
        registerBlock(
            128,
            "sandstone_stairs",
            new BlockStairs(var2.getDefaultState().withProperty(BlockSandStone.TYPE, BlockSandStone.EnumType.SMOOTH))
                .setUnlocalizedName("stairsSandStone")
        );
        registerBlock(
            129,
            "emerald_ore",
            new BlockOre()
                .setHardness(3.0F)
                .setResistance(5.0F)
                .setStepSound(soundTypePiston)
                .setUnlocalizedName("oreEmerald")
        );
        registerBlock(
            130,
            "ender_chest",
            new BlockEnderChest()
                .setHardness(22.5F)
                .setResistance(1000.0F)
                .setStepSound(soundTypePiston)
                .setUnlocalizedName("enderChest")
                .setLightLevel(0.5F)
        );
        registerBlock(131, "tripwire_hook", new BlockTripWireHook().setUnlocalizedName("tripWireSource"));
        registerBlock(132, "tripwire", new BlockTripWire().setUnlocalizedName("tripWire"));
        registerBlock(
            133,
            "emerald_block",
            new Block(Material.iron, MapColor.emeraldColor)
                .setHardness(5.0F)
                .setResistance(10.0F)
                .setStepSound(soundTypeMetal)
                .setUnlocalizedName("blockEmerald")
                .setCreativeTab(CreativeTabs.tabBlock)
        );
        registerBlock(
            134,
            "spruce_stairs",
            new BlockStairs(var1.getDefaultState().withProperty(BlockPlanks.VARIANT, BlockPlanks.EnumType.SPRUCE))
                .setUnlocalizedName("stairsWoodSpruce")
        );
        registerBlock(
            135,
            "birch_stairs",
            new BlockStairs(var1.getDefaultState().withProperty(BlockPlanks.VARIANT, BlockPlanks.EnumType.BIRCH))
                .setUnlocalizedName("stairsWoodBirch")
        );
        registerBlock(
            136,
            "jungle_stairs",
            new BlockStairs(var1.getDefaultState().withProperty(BlockPlanks.VARIANT, BlockPlanks.EnumType.JUNGLE))
                .setUnlocalizedName("stairsWoodJungle")
        );
        registerBlock(
            137,
            "command_block",
            new BlockCommandBlock().setBlockUnbreakable().setResistance(6000000.0F).setUnlocalizedName("commandBlock")
        );
        registerBlock(138, "beacon", new BlockBeacon().setUnlocalizedName("beacon").setLightLevel(1.0F));
        registerBlock(139, "cobblestone_wall", new BlockWall(var0).setUnlocalizedName("cobbleWall"));
        registerBlock(
            140,
            "flower_pot",
            new BlockFlowerPot().setHardness(0.0F).setStepSound(soundTypeStone).setUnlocalizedName("flowerPot")
        );
        registerBlock(141, "carrots", new BlockCarrot().setUnlocalizedName("carrots"));
        registerBlock(142, "potatoes", new BlockPotato().setUnlocalizedName("potatoes"));
        registerBlock(
            143,
            "wooden_button",
            new BlockButtonWood().setHardness(0.5F).setStepSound(soundTypeWood).setUnlocalizedName("button")
        );
        registerBlock(
            144, "skull", new BlockSkull().setHardness(1.0F).setStepSound(soundTypePiston).setUnlocalizedName("skull")
        );
        registerBlock(
            145,
            "anvil",
            new BlockAnvil()
                .setHardness(5.0F)
                .setStepSound(soundTypeAnvil)
                .setResistance(2000.0F)
                .setUnlocalizedName("anvil")
        );
        registerBlock(
            146,
            "trapped_chest",
            new BlockChest(1).setHardness(2.5F).setStepSound(soundTypeWood).setUnlocalizedName("chestTrap")
        );
        registerBlock(
            147,
            "light_weighted_pressure_plate",
            new BlockPressurePlateWeighted(Material.iron, 15, MapColor.goldColor)
                .setHardness(0.5F)
                .setStepSound(soundTypeWood)
                .setUnlocalizedName("weightedPlate_light")
        );
        registerBlock(
            148,
            "heavy_weighted_pressure_plate",
            new BlockPressurePlateWeighted(Material.iron, 150)
                .setHardness(0.5F)
                .setStepSound(soundTypeWood)
                .setUnlocalizedName("weightedPlate_heavy")
        );
        registerBlock(
            149,
            "unpowered_comparator",
            new BlockRedstoneComparator(false)
                .setHardness(0.0F)
                .setStepSound(soundTypeWood)
                .setUnlocalizedName("comparator")
                .disableStats()
        );
        registerBlock(
            150,
            "powered_comparator",
            new BlockRedstoneComparator(true)
                .setHardness(0.0F)
                .setLightLevel(0.625F)
                .setStepSound(soundTypeWood)
                .setUnlocalizedName("comparator")
                .disableStats()
        );
        registerBlock(151, "daylight_detector", new BlockDaylightDetector(false));
        registerBlock(
            152,
            "redstone_block",
            new BlockCompressedPowered(Material.iron, MapColor.tntColor)
                .setHardness(5.0F)
                .setResistance(10.0F)
                .setStepSound(soundTypeMetal)
                .setUnlocalizedName("blockRedstone")
                .setCreativeTab(CreativeTabs.tabRedstone)
        );
        registerBlock(
            153,
            "quartz_ore",
            new BlockOre(MapColor.netherrackColor)
                .setHardness(3.0F)
                .setResistance(5.0F)
                .setStepSound(soundTypePiston)
                .setUnlocalizedName("netherquartz")
        );
        registerBlock(
            154,
            "hopper",
            new BlockHopper()
                .setHardness(3.0F)
                .setResistance(8.0F)
                .setStepSound(soundTypeMetal)
                .setUnlocalizedName("hopper")
        );
        Block var11 = new BlockQuartz()
            .setStepSound(soundTypePiston)
            .setHardness(0.8F)
            .setUnlocalizedName("quartzBlock");
        registerBlock(155, "quartz_block", var11);
        registerBlock(
            156,
            "quartz_stairs",
            new BlockStairs(var11.getDefaultState().withProperty(BlockQuartz.VARIANT, BlockQuartz.EnumType.DEFAULT))
                .setUnlocalizedName("stairsQuartz")
        );
        registerBlock(
            157,
            "activator_rail",
            new BlockRailPowered().setHardness(0.7F).setStepSound(soundTypeMetal).setUnlocalizedName("activatorRail")
        );
        registerBlock(
            158,
            "dropper",
            new BlockDropper().setHardness(3.5F).setStepSound(soundTypePiston).setUnlocalizedName("dropper")
        );
        registerBlock(
            159,
            "stained_hardened_clay",
            new BlockColored(Material.rock)
                .setHardness(1.25F)
                .setResistance(7.0F)
                .setStepSound(soundTypePiston)
                .setUnlocalizedName("clayHardenedStained")
        );
        registerBlock(
            160,
            "stained_glass_pane",
            new BlockStainedGlassPane()
                .setHardness(0.3F)
                .setStepSound(soundTypeGlass)
                .setUnlocalizedName("thinStainedGlass")
        );
        registerBlock(161, "leaves2", new BlockNewLeaf().setUnlocalizedName("leaves"));
        registerBlock(162, "log2", new BlockNewLog().setUnlocalizedName("log"));
        registerBlock(
            163,
            "acacia_stairs",
            new BlockStairs(var1.getDefaultState().withProperty(BlockPlanks.VARIANT, BlockPlanks.EnumType.ACACIA))
                .setUnlocalizedName("stairsWoodAcacia")
        );
        registerBlock(
            164,
            "dark_oak_stairs",
            new BlockStairs(var1.getDefaultState().withProperty(BlockPlanks.VARIANT, BlockPlanks.EnumType.DARK_OAK))
                .setUnlocalizedName("stairsWoodDarkOak")
        );
        registerBlock(165, "slime", new BlockSlime().setUnlocalizedName("slime").setStepSound(SLIME_SOUND));
        registerBlock(166, "barrier", new BlockBarrier().setUnlocalizedName("barrier"));
        registerBlock(
            167,
            "iron_trapdoor",
            new BlockTrapDoor(Material.iron)
                .setHardness(5.0F)
                .setStepSound(soundTypeMetal)
                .setUnlocalizedName("ironTrapdoor")
                .disableStats()
        );
        registerBlock(
            168,
            "prismarine",
            new BlockPrismarine()
                .setHardness(1.5F)
                .setResistance(10.0F)
                .setStepSound(soundTypePiston)
                .setUnlocalizedName("prismarine")
        );
        registerBlock(
            169,
            "sea_lantern",
            new BlockSeaLantern(Material.glass)
                .setHardness(0.3F)
                .setStepSound(soundTypeGlass)
                .setLightLevel(1.0F)
                .setUnlocalizedName("seaLantern")
        );
        registerBlock(
            170,
            "hay_block",
            new BlockHay()
                .setHardness(0.5F)
                .setStepSound(soundTypeGrass)
                .setUnlocalizedName("hayBlock")
                .setCreativeTab(CreativeTabs.tabBlock)
        );
        registerBlock(
            171,
            "carpet",
            new BlockCarpet()
                .setHardness(0.1F)
                .setStepSound(soundTypeCloth)
                .setUnlocalizedName("woolCarpet")
                .setLightOpacity(0)
        );
        registerBlock(
            172,
            "hardened_clay",
            new BlockHardenedClay()
                .setHardness(1.25F)
                .setResistance(7.0F)
                .setStepSound(soundTypePiston)
                .setUnlocalizedName("clayHardened")
        );
        registerBlock(
            173,
            "coal_block",
            new Block(Material.rock, MapColor.blackColor)
                .setHardness(5.0F)
                .setResistance(10.0F)
                .setStepSound(soundTypePiston)
                .setUnlocalizedName("blockCoal")
                .setCreativeTab(CreativeTabs.tabBlock)
        );
        registerBlock(
            174,
            "packed_ice",
            new BlockPackedIce().setHardness(0.5F).setStepSound(soundTypeGlass).setUnlocalizedName("icePacked")
        );
        registerBlock(175, "double_plant", new BlockDoublePlant());
        registerBlock(
            176,
            "standing_banner",
            new BlockBanner.BlockBannerStanding()
                .setHardness(1.0F)
                .setStepSound(soundTypeWood)
                .setUnlocalizedName("banner")
                .disableStats()
        );
        registerBlock(
            177,
            "wall_banner",
            new BlockBanner.BlockBannerHanging()
                .setHardness(1.0F)
                .setStepSound(soundTypeWood)
                .setUnlocalizedName("banner")
                .disableStats()
        );
        registerBlock(178, "daylight_detector_inverted", new BlockDaylightDetector(true));
        Block var12 = new BlockRedSandstone()
            .setStepSound(soundTypePiston)
            .setHardness(0.8F)
            .setUnlocalizedName("redSandStone");
        registerBlock(179, "red_sandstone", var12);
        registerBlock(
            180,
            "red_sandstone_stairs",
            new BlockStairs(
                    var12.getDefaultState().withProperty(BlockRedSandstone.TYPE, BlockRedSandstone.EnumType.SMOOTH)
                )
                .setUnlocalizedName("stairsRedSandStone")
        );
        registerBlock(
            181,
            "double_stone_slab2",
            new BlockDoubleStoneSlabNew()
                .setHardness(2.0F)
                .setResistance(10.0F)
                .setStepSound(soundTypePiston)
                .setUnlocalizedName("stoneSlab2")
        );
        registerBlock(
            182,
            "stone_slab2",
            new BlockHalfStoneSlabNew()
                .setHardness(2.0F)
                .setResistance(10.0F)
                .setStepSound(soundTypePiston)
                .setUnlocalizedName("stoneSlab2")
        );
        registerBlock(
            183,
            "spruce_fence_gate",
            new BlockFenceGate(BlockPlanks.EnumType.SPRUCE)
                .setHardness(2.0F)
                .setResistance(5.0F)
                .setStepSound(soundTypeWood)
                .setUnlocalizedName("spruceFenceGate")
        );
        registerBlock(
            184,
            "birch_fence_gate",
            new BlockFenceGate(BlockPlanks.EnumType.BIRCH)
                .setHardness(2.0F)
                .setResistance(5.0F)
                .setStepSound(soundTypeWood)
                .setUnlocalizedName("birchFenceGate")
        );
        registerBlock(
            185,
            "jungle_fence_gate",
            new BlockFenceGate(BlockPlanks.EnumType.JUNGLE)
                .setHardness(2.0F)
                .setResistance(5.0F)
                .setStepSound(soundTypeWood)
                .setUnlocalizedName("jungleFenceGate")
        );
        registerBlock(
            186,
            "dark_oak_fence_gate",
            new BlockFenceGate(BlockPlanks.EnumType.DARK_OAK)
                .setHardness(2.0F)
                .setResistance(5.0F)
                .setStepSound(soundTypeWood)
                .setUnlocalizedName("darkOakFenceGate")
        );
        registerBlock(
            187,
            "acacia_fence_gate",
            new BlockFenceGate(BlockPlanks.EnumType.ACACIA)
                .setHardness(2.0F)
                .setResistance(5.0F)
                .setStepSound(soundTypeWood)
                .setUnlocalizedName("acaciaFenceGate")
        );
        registerBlock(
            188,
            "spruce_fence",
            new BlockFence(Material.wood, BlockPlanks.EnumType.SPRUCE.getMapColor())
                .setHardness(2.0F)
                .setResistance(5.0F)
                .setStepSound(soundTypeWood)
                .setUnlocalizedName("spruceFence")
        );
        registerBlock(
            189,
            "birch_fence",
            new BlockFence(Material.wood, BlockPlanks.EnumType.BIRCH.getMapColor())
                .setHardness(2.0F)
                .setResistance(5.0F)
                .setStepSound(soundTypeWood)
                .setUnlocalizedName("birchFence")
        );
        registerBlock(
            190,
            "jungle_fence",
            new BlockFence(Material.wood, BlockPlanks.EnumType.JUNGLE.getMapColor())
                .setHardness(2.0F)
                .setResistance(5.0F)
                .setStepSound(soundTypeWood)
                .setUnlocalizedName("jungleFence")
        );
        registerBlock(
            191,
            "dark_oak_fence",
            new BlockFence(Material.wood, BlockPlanks.EnumType.DARK_OAK.getMapColor())
                .setHardness(2.0F)
                .setResistance(5.0F)
                .setStepSound(soundTypeWood)
                .setUnlocalizedName("darkOakFence")
        );
        registerBlock(
            192,
            "acacia_fence",
            new BlockFence(Material.wood, BlockPlanks.EnumType.ACACIA.getMapColor())
                .setHardness(2.0F)
                .setResistance(5.0F)
                .setStepSound(soundTypeWood)
                .setUnlocalizedName("acaciaFence")
        );
        registerBlock(
            193,
            "spruce_door",
            new BlockDoor(Material.wood)
                .setHardness(3.0F)
                .setStepSound(soundTypeWood)
                .setUnlocalizedName("doorSpruce")
                .disableStats()
        );
        registerBlock(
            194,
            "birch_door",
            new BlockDoor(Material.wood)
                .setHardness(3.0F)
                .setStepSound(soundTypeWood)
                .setUnlocalizedName("doorBirch")
                .disableStats()
        );
        registerBlock(
            195,
            "jungle_door",
            new BlockDoor(Material.wood)
                .setHardness(3.0F)
                .setStepSound(soundTypeWood)
                .setUnlocalizedName("doorJungle")
                .disableStats()
        );
        registerBlock(
            196,
            "acacia_door",
            new BlockDoor(Material.wood)
                .setHardness(3.0F)
                .setStepSound(soundTypeWood)
                .setUnlocalizedName("doorAcacia")
                .disableStats()
        );
        registerBlock(
            197,
            "dark_oak_door",
            new BlockDoor(Material.wood)
                .setHardness(3.0F)
                .setStepSound(soundTypeWood)
                .setUnlocalizedName("doorDarkOak")
                .disableStats()
        );
        blockRegistry.validateKey();

        for (Block var14 : blockRegistry) {
            if (var14.blockMaterial == Material.air) {
                var14.useNeighborBrightness = false;
            } else {
                boolean var15 = false;
                boolean var16 = var14 instanceof BlockStairs;
                boolean var17 = var14 instanceof BlockSlab;
                boolean var18 = var14 == var6;
                boolean var19 = var14.translucent;
                boolean var20 = var14.lightOpacity == 0;
                if (var16 || var17 || var18 || var19 || var20) {
                    var15 = true;
                }

                var14.useNeighborBrightness = var15;
            }
        }

        for (Block var22 : blockRegistry) {
            UnmodifiableIterator var23 = var22.getBlockState().getValidStates().iterator();

            while (var23.hasNext()) {
                IBlockState var24 = (IBlockState)var23.next();
                int var25 = blockRegistry.getIDForObject(var22) << 4 | var22.getMetaFromState(var24);
                BLOCK_STATE_IDS.put(var24, var25);
            }
        }
    }

    private static void registerBlock(int par0, ResourceLocation par1, Block par2) {
        blockRegistry.register(par0, par1, par2);
    }

    private static void registerBlock(int par0, String par1, Block par2) {
        registerBlock(par0, new ResourceLocation(par1), par2);
    }

    public enum EnumOffsetType {
        NONE,
        XZ,
        XYZ;
    }

    public static class SoundType {
        public final String soundName;
        public final float volume;
        public final float frequency;

        public SoundType(String par0, float par1, float par2) {
            this.soundName = par0;
            this.volume = par1;
            this.frequency = par2;
        }

        public float getVolume() {
            return this.volume;
        }

        public float getFrequency() {
            return this.frequency;
        }

        public String getBreakSound() {
            return "dig." + this.soundName;
        }

        public String getStepSound() {
            return "step." + this.soundName;
        }

        public String getPlaceSound() {
            return this.getBreakSound();
        }
    }
}
