package net.optifine;

import java.util.HashSet;
import java.util.Set;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.client.renderer.RenderGlobal;
import net.minecraft.client.renderer.chunk.CompiledChunk;
import net.minecraft.client.renderer.chunk.RenderChunk;
import net.minecraft.client.renderer.nothirium.NothiriumRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.init.Blocks;
import net.minecraft.src.Config;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.MathHelper;

public class DynamicLight {
    private Entity entity = null;
    private double offsetY = 0.0;
    private double lastPosX = -2.1474836E9F;
    private double lastPosY = -2.1474836E9F;
    private double lastPosZ = -2.1474836E9F;
    private int lastLightLevel = 0;
    private boolean underwater = false;
    private long timeCheckMs = 0L;
    private Set<BlockPos> setLitChunkPos = new HashSet<>();
    private BlockPos.MutableBlockPos blockPosMutable = new BlockPos.MutableBlockPos();

    public DynamicLight(Entity par0) {
        this.entity = par0;
        this.offsetY = par0.getEyeHeight();
    }

    public void update(RenderGlobal par0) {
        if (Config.isDynamicLightsFast()) {
            long var2 = System.currentTimeMillis();
            if (var2 < this.timeCheckMs + 500L) {
                return;
            }

            this.timeCheckMs = var2;
        }

        double var38 = this.entity.posX - 0.5;
        double var4 = this.entity.posY - 0.5 + this.offsetY;
        double var6 = this.entity.posZ - 0.5;
        int var8 = DynamicLights.getLightLevel(this.entity);
        double var9 = var38 - this.lastPosX;
        double var11 = var4 - this.lastPosY;
        double var13 = var6 - this.lastPosZ;
        double var15 = 0.1;
        if (Math.abs(var9) > var15 || Math.abs(var11) > var15 || Math.abs(var13) > var15 || this.lastLightLevel != var8
            )
         {
            this.lastPosX = var38;
            this.lastPosY = var4;
            this.lastPosZ = var6;
            this.lastLightLevel = var8;
            this.underwater = false;
            WorldClient var17 = par0.getWorld();
            if (var17 != null) {
                this.blockPosMutable
                    .set(MathHelper.floor_double(var38), MathHelper.floor_double(var4), MathHelper.floor_double(var6));
                IBlockState var18 = var17.getBlockState(this.blockPosMutable);
                Block var19 = var18.getBlock();
                this.underwater = var19 == Blocks.water;
            }

            if (NothiriumRenderer.isEnabled(Minecraft.getMinecraft().gameSettings)) {
                this.updateNothiriumLight(var38, var4, var6, var8);
                return;
            }

            HashSet var39 = new HashSet();
            if (var8 > 0) {
                EnumFacing var40 = (MathHelper.floor_double(var38) & 15) >= 8 ? EnumFacing.EAST : EnumFacing.WEST;
                EnumFacing var20 = (MathHelper.floor_double(var4) & 15) >= 8 ? EnumFacing.UP : EnumFacing.DOWN;
                EnumFacing var21 = (MathHelper.floor_double(var6) & 15) >= 8 ? EnumFacing.SOUTH : EnumFacing.NORTH;
                BlockPos var22 = new BlockPos(var38, var4, var6);
                RenderChunk var23 = par0.getRenderChunk(var22);
                BlockPos var24 = this.getChunkPos(var23, var22, var40);
                RenderChunk var25 = par0.getRenderChunk(var24);
                BlockPos var26 = this.getChunkPos(var23, var22, var21);
                RenderChunk var27 = par0.getRenderChunk(var26);
                BlockPos var28 = this.getChunkPos(var25, var24, var21);
                RenderChunk var29 = par0.getRenderChunk(var28);
                BlockPos var30 = this.getChunkPos(var23, var22, var20);
                RenderChunk var31 = par0.getRenderChunk(var30);
                BlockPos var32 = this.getChunkPos(var31, var30, var40);
                RenderChunk var33 = par0.getRenderChunk(var32);
                BlockPos var34 = this.getChunkPos(var31, var30, var21);
                RenderChunk var35 = par0.getRenderChunk(var34);
                BlockPos var36 = this.getChunkPos(var33, var32, var21);
                RenderChunk var37 = par0.getRenderChunk(var36);
                this.updateChunkLight(var23, this.setLitChunkPos, var39);
                this.updateChunkLight(var25, this.setLitChunkPos, var39);
                this.updateChunkLight(var27, this.setLitChunkPos, var39);
                this.updateChunkLight(var29, this.setLitChunkPos, var39);
                this.updateChunkLight(var31, this.setLitChunkPos, var39);
                this.updateChunkLight(var33, this.setLitChunkPos, var39);
                this.updateChunkLight(var35, this.setLitChunkPos, var39);
                this.updateChunkLight(var37, this.setLitChunkPos, var39);
            }

            this.updateLitChunks(par0);
            this.setLitChunkPos = var39;
        }
    }

    private BlockPos getChunkPos(RenderChunk par0, BlockPos par1, EnumFacing par2) {
        return par0 != null ? par0.getBlockPosOffset16(par2) : par1.offset(par2, 16);
    }

    private void updateChunkLight(RenderChunk par0, Set<BlockPos> par1, Set<BlockPos> par2) {
        if (par0 != null) {
            CompiledChunk var4 = par0.getCompiledChunk();
            if (var4 != null && !var4.isEmpty()) {
                par0.setNeedsUpdate(true);
            }

            BlockPos var5 = par0.getPosition();
            if (par1 != null) {
                par1.remove(var5);
            }

            if (par2 != null) {
                par2.add(var5);
            }
        }
    }

    public void updateLitChunks(RenderGlobal par0) {
        if (NothiriumRenderer.isEnabled(Minecraft.getMinecraft().gameSettings)) {
            for (BlockPos var6 : this.setLitChunkPos) {
                NothiriumRenderer.markBlocksForUpdate(
                    var6.getX(), var6.getY(), var6.getZ(), var6.getX() + 15, var6.getY() + 15, var6.getZ() + 15
                );
            }
        } else {
            for (BlockPos var3 : this.setLitChunkPos) {
                RenderChunk var4 = par0.getRenderChunk(var3);
                this.updateChunkLight(var4, (Set<BlockPos>)null, (Set<BlockPos>)null);
            }
        }
    }

    private void updateNothiriumLight(double par0, double par1, double par2, int par3) {
        HashSet var8 = new HashSet();
        if (par3 > 0) {
            int var9 = MathHelper.floor_double(par0);
            int var10 = MathHelper.floor_double(par2);
            int var11 = MathHelper.floor_double(par2);
            int var12 = var9 >> 4;
            int var13 = var10 >> 4;
            int var14 = var11 >> 4;
            int var15 = var12 + ((var9 & 15) >= 8 ? 1 : -1);
            int var16 = var13 + ((var10 & 15) >= 8 ? 1 : -1);
            int var17 = var14 + ((var11 & 15) >= 8 ? 1 : -1);
            int[] var18 = new int[]{var12, var15};
            int[] var19 = new int[]{var13, var16};
            int[] var20 = new int[]{var14, var17};

            for (int var24 : var18) {
                for (int var28 : var19) {
                    for (int var32 : var20) {
                        if (var28 >= 0 && var28 < 16) {
                            var8.add(new BlockPos(var24 << 4, var28 << 4, var32 << 4));
                        }
                    }
                }
            }
        }

        HashSet var33 = new HashSet<>(this.setLitChunkPos);
        var33.addAll(var8);

        for (BlockPos var35 : var33) {
            NothiriumRenderer.markBlocksForUpdate(
                var35.getX(), var35.getY(), var35.getZ(), var35.getX() + 15, var35.getY() + 15, var35.getZ() + 15
            );
        }

        this.setLitChunkPos = var8;
    }

    public Entity getEntity() {
        return this.entity;
    }

    public double getLastPosX() {
        return this.lastPosX;
    }

    public double getLastPosY() {
        return this.lastPosY;
    }

    public double getLastPosZ() {
        return this.lastPosZ;
    }

    public int getLastLightLevel() {
        return this.lastLightLevel;
    }

    public boolean isUnderwater() {
        return this.underwater;
    }

    public double getOffsetY() {
        return this.offsetY;
    }

    @Override
    public String toString() {
        return "Entity: " + this.entity + ", offsetY: " + this.offsetY;
    }
}
