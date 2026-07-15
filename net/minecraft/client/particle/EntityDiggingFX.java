package net.minecraft.client.particle;

import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.init.Blocks;
import net.minecraft.util.BlockPos;
import net.minecraft.world.World;

public class EntityDiggingFX extends EntityFX {
   private IBlockState sourceState;
   private BlockPos sourcePos;

   protected EntityDiggingFX(World var1, double var2, double var4, double var6, double var8, double var10, double var12, IBlockState var14) {
      super(var1, var2, var4, var6, var8, var10, var12);
      this.sourceState = var14;
      this.setParticleIcon(Minecraft.getMinecraft().getBlockRendererDispatcher().getBlockModelShapes().getTexture(var14));
      this.particleGravity = var14.getBlock().blockParticleGravity;
      this.particleRed = this.particleGreen = this.particleBlue = 0.6F;
      this.particleScale /= 2.0F;
   }

   public EntityDiggingFX setBlockPos(BlockPos var1) {
      this.sourcePos = var1;
      if (this.sourceState.getBlock() == Blocks.grass) {
         return this;
      } else {
         int var2 = this.sourceState.getBlock().colorMultiplier(this.worldObj, var1);
         this.particleRed *= (var2 >> 16 & 0xFF) / 255.0F;
         this.particleGreen *= (var2 >> 8 & 0xFF) / 255.0F;
         this.particleBlue *= (var2 & 0xFF) / 255.0F;
         return this;
      }
   }

   public EntityDiggingFX func_174845_l() {
      this.sourcePos = new BlockPos(this.posX, this.posY, this.posZ);
      Block var1 = this.sourceState.getBlock();
      if (var1 == Blocks.grass) {
         return this;
      } else {
         int var2 = var1.getRenderColor(this.sourceState);
         this.particleRed *= (var2 >> 16 & 0xFF) / 255.0F;
         this.particleGreen *= (var2 >> 8 & 0xFF) / 255.0F;
         this.particleBlue *= (var2 & 0xFF) / 255.0F;
         return this;
      }
   }

   @Override
   public int getFXLayer() {
      return 1;
   }

   @Override
   public void renderParticle(WorldRenderer var1, Entity var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      float var9 = (this.particleTextureIndexX + this.particleTextureJitterX / 4.0F) / 16.0F;
      float var10 = var9 + 0.015609375F;
      float var11 = (this.particleTextureIndexY + this.particleTextureJitterY / 4.0F) / 16.0F;
      float var12 = var11 + 0.015609375F;
      float var13 = 0.1F * this.particleScale;
      if (this.particleIcon != null) {
         var9 = this.particleIcon.getInterpolatedU(this.particleTextureJitterX / 4.0F * 16.0F);
         var10 = this.particleIcon.getInterpolatedU((this.particleTextureJitterX + 1.0F) / 4.0F * 16.0F);
         var11 = this.particleIcon.getInterpolatedV(this.particleTextureJitterY / 4.0F * 16.0F);
         var12 = this.particleIcon.getInterpolatedV((this.particleTextureJitterY + 1.0F) / 4.0F * 16.0F);
      }

      float var14 = (float)(this.prevPosX + (this.posX - this.prevPosX) * var3 - interpPosX);
      float var15 = (float)(this.prevPosY + (this.posY - this.prevPosY) * var3 - interpPosY);
      float var16 = (float)(this.prevPosZ + (this.posZ - this.prevPosZ) * var3 - interpPosZ);
      int var17 = this.getBrightnessForRender(var3);
      int var18 = var17 >> 16 & 65535;
      int var19 = var17 & 65535;
      var1.pos(var14 - var4 * var13 - var7 * var13, var15 - var5 * var13, var16 - var6 * var13 - var8 * var13)
         .tex(var9, var12)
         .color(this.particleRed, this.particleGreen, this.particleBlue, 1.0F)
         .lightmap(var18, var19)
         .endVertex();
      var1.pos(var14 - var4 * var13 + var7 * var13, var15 + var5 * var13, var16 - var6 * var13 + var8 * var13)
         .tex(var9, var11)
         .color(this.particleRed, this.particleGreen, this.particleBlue, 1.0F)
         .lightmap(var18, var19)
         .endVertex();
      var1.pos(var14 + var4 * var13 + var7 * var13, var15 + var5 * var13, var16 + var6 * var13 + var8 * var13)
         .tex(var10, var11)
         .color(this.particleRed, this.particleGreen, this.particleBlue, 1.0F)
         .lightmap(var18, var19)
         .endVertex();
      var1.pos(var14 + var4 * var13 - var7 * var13, var15 - var5 * var13, var16 + var6 * var13 - var8 * var13)
         .tex(var10, var12)
         .color(this.particleRed, this.particleGreen, this.particleBlue, 1.0F)
         .lightmap(var18, var19)
         .endVertex();
   }

   @Override
   public int getBrightnessForRender(float var1) {
      int var2 = super.getBrightnessForRender(var1);
      int var3 = 0;
      if (this.worldObj.isBlockLoaded(this.sourcePos)) {
         var3 = this.worldObj.getCombinedLight(this.sourcePos, 0);
      }

      return var2 == 0 ? var3 : var2;
   }

   public static class Factory implements IParticleFactory {
      @Override
      public EntityFX getEntityFX(int var1, World var2, double var3, double var5, double var7, double var9, double var11, double var13, int... var15) {
         return new EntityDiggingFX(var2, var3, var5, var7, var9, var11, var13, Block.getStateById(var15[0])).func_174845_l();
      }
   }
}
