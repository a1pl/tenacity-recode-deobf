package net.optifine;

import java.util.HashSet;
import java.util.Set;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.client.renderer.RenderGlobal;
import net.minecraft.client.renderer.chunk.CompiledChunk;
import net.minecraft.client.renderer.chunk.RenderChunk;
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

   public DynamicLight(Entity var1) {
      this.entity = var1;
      this.offsetY = var1.getEyeHeight();
   }

   public void update(RenderGlobal var1) {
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
      if (Math.abs(var9) > 0.1 || Math.abs(var11) > 0.1 || Math.abs(var13) > 0.1 || this.lastLightLevel != var8) {
         this.lastPosX = var38;
         this.lastPosY = var4;
         this.lastPosZ = var6;
         this.lastLightLevel = var8;
         this.underwater = false;
         WorldClient var17 = var1.getWorld();
         if (var17 != null) {
            this.blockPosMutable.set(MathHelper.floor_double(var38), MathHelper.floor_double(var4), MathHelper.floor_double(var6));
            IBlockState var18 = var17.getBlockState(this.blockPosMutable);
            Block var19 = var18.getBlock();
            this.underwater = var19 == Blocks.water;
         }

         HashSet var39 = new HashSet();
         if (var8 > 0) {
            EnumFacing var40 = (MathHelper.floor_double(var38) & 15) >= 8 ? EnumFacing.EAST : EnumFacing.WEST;
            EnumFacing var20 = (MathHelper.floor_double(var4) & 15) >= 8 ? EnumFacing.UP : EnumFacing.DOWN;
            EnumFacing var21 = (MathHelper.floor_double(var6) & 15) >= 8 ? EnumFacing.SOUTH : EnumFacing.NORTH;
            BlockPos var22 = new BlockPos(var38, var4, var6);
            RenderChunk var23 = var1.getRenderChunk(var22);
            BlockPos var24 = this.getChunkPos(var23, var22, var40);
            RenderChunk var25 = var1.getRenderChunk(var24);
            BlockPos var26 = this.getChunkPos(var23, var22, var21);
            RenderChunk var27 = var1.getRenderChunk(var26);
            BlockPos var28 = this.getChunkPos(var25, var24, var21);
            RenderChunk var29 = var1.getRenderChunk(var28);
            BlockPos var30 = this.getChunkPos(var23, var22, var20);
            RenderChunk var31 = var1.getRenderChunk(var30);
            BlockPos var32 = this.getChunkPos(var31, var30, var40);
            RenderChunk var33 = var1.getRenderChunk(var32);
            BlockPos var34 = this.getChunkPos(var31, var30, var21);
            RenderChunk var35 = var1.getRenderChunk(var34);
            BlockPos var36 = this.getChunkPos(var33, var32, var21);
            RenderChunk var37 = var1.getRenderChunk(var36);
            this.updateChunkLight(var23, this.setLitChunkPos, var39);
            this.updateChunkLight(var25, this.setLitChunkPos, var39);
            this.updateChunkLight(var27, this.setLitChunkPos, var39);
            this.updateChunkLight(var29, this.setLitChunkPos, var39);
            this.updateChunkLight(var31, this.setLitChunkPos, var39);
            this.updateChunkLight(var33, this.setLitChunkPos, var39);
            this.updateChunkLight(var35, this.setLitChunkPos, var39);
            this.updateChunkLight(var37, this.setLitChunkPos, var39);
         }

         this.updateLitChunks(var1);
         this.setLitChunkPos = var39;
      }
   }

   private BlockPos getChunkPos(RenderChunk var1, BlockPos var2, EnumFacing var3) {
      return var1 != null ? var1.getBlockPosOffset16(var3) : var2.offset(var3, 16);
   }

   private void updateChunkLight(RenderChunk var1, Set<BlockPos> var2, Set<BlockPos> var3) {
      if (var1 != null) {
         CompiledChunk var4 = var1.getCompiledChunk();
         if (var4 != null && !var4.isEmpty()) {
            var1.setNeedsUpdate(true);
         }

         BlockPos var5 = var1.getPosition();
         if (var2 != null) {
            var2.remove(var5);
         }

         if (var3 != null) {
            var3.add(var5);
         }
      }
   }

   public void updateLitChunks(RenderGlobal var1) {
      for (BlockPos var3 : this.setLitChunkPos) {
         RenderChunk var4 = var1.getRenderChunk(var3);
         this.updateChunkLight(var4, (Set<BlockPos>)null, (Set<BlockPos>)null);
      }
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
