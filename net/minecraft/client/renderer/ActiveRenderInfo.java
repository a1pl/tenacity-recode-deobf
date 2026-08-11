package net.minecraft.client.renderer;

import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import net.minecraft.block.Block;
import net.minecraft.block.BlockLiquid;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MathHelper;
import net.minecraft.util.Vec3;
import net.minecraft.world.World;
import org.lwjgl.opengl.GL11;
import org.lwjglx.util.glu.GLU;

public class ActiveRenderInfo {
    private static final IntBuffer VIEWPORT = GLAllocation.createDirectIntBuffer(16);
    private static final FloatBuffer MODELVIEW = GLAllocation.createDirectFloatBuffer(16);
    private static final FloatBuffer PROJECTION = GLAllocation.createDirectFloatBuffer(16);
    private static final FloatBuffer OBJECTCOORDS = GLAllocation.createDirectFloatBuffer(3);
    private static Vec3 position = new Vec3(0.0, 0.0, 0.0);
    private static float rotationX;
    private static float rotationXZ;
    private static float rotationZ;
    private static float rotationYZ;
    private static float rotationXY;

    public static void updateRenderInfo(EntityPlayer par0, boolean par1) {
        GlStateManager.getFloat(2982, MODELVIEW);
        GlStateManager.getFloat(2983, PROJECTION);
        GL11.glGetInteger(2978, VIEWPORT);
        float var2 = (VIEWPORT.get(0) + VIEWPORT.get(2)) / 2;
        float var3 = (VIEWPORT.get(1) + VIEWPORT.get(3)) / 2;
        GLU.gluUnProject(var2, var3, 0.0F, MODELVIEW, PROJECTION, VIEWPORT, OBJECTCOORDS);
        position = new Vec3(OBJECTCOORDS.get(0), OBJECTCOORDS.get(1), OBJECTCOORDS.get(2));
        int var4 = par1 ? 1 : 0;
        float var5 = par0.rotationPitch;
        float var6 = par0.rotationYaw;
        rotationX = MathHelper.cos(var6 * (float) Math.PI / 180.0F) * (1 - var4 * 2);
        rotationZ = MathHelper.sin(var6 * (float) Math.PI / 180.0F) * (1 - var4 * 2);
        rotationYZ = -rotationZ * MathHelper.sin(var5 * (float) Math.PI / 180.0F) * (1 - var4 * 2);
        rotationXY = rotationX * MathHelper.sin(var5 * (float) Math.PI / 180.0F) * (1 - var4 * 2);
        rotationXZ = MathHelper.cos(var5 * (float) Math.PI / 180.0F);
    }

    public static Vec3 projectViewFromEntity(Entity par0, double par1) {
        double var3 = par0.prevPosX + (par0.posX - par0.prevPosX) * par1;
        double var5 = par0.prevPosY + (par0.posY - par0.prevPosY) * par1;
        double var7 = par0.prevPosZ + (par0.posZ - par0.prevPosZ) * par1;
        double var9 = var3 + position.xCoord;
        double var11 = var5 + position.yCoord;
        double var13 = var7 + position.zCoord;
        return new Vec3(var9, var11, var13);
    }

    public static Block getBlockAtEntityViewpoint(World par0, Entity par1, float par2) {
        Vec3 var3 = projectViewFromEntity(par1, par2);
        BlockPos var4 = new BlockPos(var3);
        IBlockState var5 = par0.getBlockState(var4);
        Block var6 = var5.getBlock();
        if (var6.getMaterial().isLiquid()) {
            float var7 = 0.0F;
            if (var5.getBlock() instanceof BlockLiquid) {
                var7 = BlockLiquid.getLiquidHeightPercent(var5.getValue(BlockLiquid.LEVEL)) - 0.11111111F;
            }

            float var8 = var4.getY() + 1 - var7;
            if (var3.yCoord >= var8) {
                var6 = par0.getBlockState(var4.up()).getBlock();
            }
        }

        return var6;
    }

    public static Vec3 getPosition() {
        return position;
    }

    public static float getRotationX() {
        return rotationX;
    }

    public static float getRotationXZ() {
        return rotationXZ;
    }

    public static float getRotationZ() {
        return rotationZ;
    }

    public static float getRotationYZ() {
        return rotationYZ;
    }

    public static float getRotationXY() {
        return rotationXY;
    }
}
