package dev.tenacity.utils.client.addons.api.objects;

// TODO(port): import cc.novoline.utils.item.BlockUtil;  -- not yet ported from novoline/
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.util.BlockPos;
import net.minecraft.util.ResourceLocation;

public class Block {

    private static final Minecraft mc = Minecraft.getMinecraft();

    public String type;
    public String name;
    public boolean interactable;
    public int variant;
    public double height;
    public double width;
    public double length;
    public double x;
    public double y;
    public double z;

    public Block(net.minecraft.block.Block block, BlockPos blockPos) {
        this.type = block.getClass().getSimpleName();

        ResourceLocation registryName = net.minecraft.block.Block.blockRegistry.getNameForObject(block);
        this.name = registryName == null ? "air" : registryName.getResourcePath();

        this.interactable = BlockUtil.isInteractable(blockPos);
        this.variant = block.getMetaFromState(mc.theWorld.getBlockState(blockPos));
        this.height = block.getBlockBoundsMaxY() - block.getBlockBoundsMinY();
        this.width = block.getBlockBoundsMaxX() - block.getBlockBoundsMinX();
        this.length = block.getBlockBoundsMaxZ() - block.getBlockBoundsMinZ();
        this.x = blockPos.getX();
        this.y = blockPos.getY();
        this.z = blockPos.getZ();
    }

    public Block(IBlockState state, BlockPos blockPos) {
        this(state.getBlock(), blockPos);
    }

    public Block(int x, int y, int z) {
        this(mc.theWorld.getBlockState(new BlockPos(x, y, z)), new BlockPos(x, y, z));
    }

    public Block(Vec3 position) {
        this((int) position.x, (int) position.y, (int) position.z);
    }
}
