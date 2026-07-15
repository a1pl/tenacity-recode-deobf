package net.minecraft.client.renderer;

import net.minecraft.block.BlockLiquid;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.util.BlockPos;
import net.minecraft.world.IBlockAccess;

public class BlockFluidRenderer {
   private TextureAtlasSprite[] atlasSpritesLava = new TextureAtlasSprite[2];
   private TextureAtlasSprite[] atlasSpritesWater = new TextureAtlasSprite[2];

   public BlockFluidRenderer() {
      this.initAtlasSprites();
   }

   protected void initAtlasSprites() {
      TextureMap var1 = Minecraft.getMinecraft().getTextureMapBlocks();
      this.atlasSpritesLava[0] = var1.getAtlasSprite("minecraft:blocks/lava_still");
      this.atlasSpritesLava[1] = var1.getAtlasSprite("minecraft:blocks/lava_flow");
      this.atlasSpritesWater[0] = var1.getAtlasSprite("minecraft:blocks/water_still");
      this.atlasSpritesWater[1] = var1.getAtlasSprite("minecraft:blocks/water_flow");
   }

   public boolean renderFluid(IBlockAccess param1, IBlockState param2, BlockPos param3, WorldRenderer param4) {
      // Corpseflower: linearized CFG fallback; structured decompilation failed
      // Corpseflower: original error: java.lang.IndexOutOfBoundsException: Index -1 out of bounds for length 0
      // Corpseflower: block_1 (entry):
         // Corpseflower: 0: invokestatic net/minecraft/src/Config.isShaders ()Z
         // Corpseflower: 3: ifeq e
         // Corpseflower: targets: block_3, block_2, exception -> block_57
      // Corpseflower: block_2:
         // Corpseflower: 6: aload 2
         // Corpseflower: 7: aload 3
         // Corpseflower: 8: aload 1
         // Corpseflower: 9: aload 4
         // Corpseflower: b: invokestatic net/optifine/shaders/SVertexBuilder.pushEntity (Lnet/minecraft/block/state/IBlockState;Lnet/minecraft/util/BlockPos;Lnet/minecraft/world/IBlockAccess;Lnet/minecraft/client/renderer/WorldRenderer;)V
         // Corpseflower: targets: block_3, exception -> block_57
      // Corpseflower: block_3:
         // Corpseflower: 0e: aload 2
         // Corpseflower: 0f: invokeinterface net/minecraft/block/state/IBlockState.getBlock ()Lnet/minecraft/block/Block; 1
         // Corpseflower: 14: checkcast net/minecraft/block/BlockLiquid
         // Corpseflower: 17: astore 6
         // Corpseflower: 19: aload 6
         // Corpseflower: 1b: aload 1
         // Corpseflower: 1c: aload 3
         // Corpseflower: 1d: invokevirtual net/minecraft/block/BlockLiquid.setBlockBoundsBasedOnState (Lnet/minecraft/world/IBlockAccess;Lnet/minecraft/util/BlockPos;)V
         // Corpseflower: 20: aload 6
         // Corpseflower: 22: invokevirtual net/minecraft/block/BlockLiquid.getMaterial ()Lnet/minecraft/block/material/Material;
         // Corpseflower: 25: getstatic net/minecraft/block/material/Material.lava Lnet/minecraft/block/material/Material;
         // Corpseflower: 28: if_acmpne 32
         // Corpseflower: targets: block_5, block_4, exception -> block_57
      // Corpseflower: block_4:
         // Corpseflower: 2b: aload 0
         // Corpseflower: 2c: getfield net/minecraft/client/renderer/BlockFluidRenderer.atlasSpritesLava [Lnet/minecraft/client/renderer/texture/TextureAtlasSprite;
         // Corpseflower: targets: block_6, exception -> block_57
      // Corpseflower: block_5:
         // Corpseflower: 32: aload 0
         // Corpseflower: 33: getfield net/minecraft/client/renderer/BlockFluidRenderer.atlasSpritesWater [Lnet/minecraft/client/renderer/texture/TextureAtlasSprite;
         // Corpseflower: targets: block_6, exception -> block_57
      // Corpseflower: block_6:
         // Corpseflower: 36: astore 7
         // Corpseflower: 38: aload 4
         // Corpseflower: 3a: aload 2
         // Corpseflower: 3b: aload 3
         // Corpseflower: 3c: invokevirtual net/minecraft/client/renderer/WorldRenderer.getRenderEnv (Lnet/minecraft/block/state/IBlockState;Lnet/minecraft/util/BlockPos;)Lnet/optifine/render/RenderEnv;
         // Corpseflower: 3f: astore 8
         // Corpseflower: 41: aload 1
         // Corpseflower: 42: aload 2
         // Corpseflower: 43: aload 3
         // Corpseflower: 44: aload 8
         // Corpseflower: 46: invokestatic net/optifine/CustomColors.getFluidColor (Lnet/minecraft/world/IBlockAccess;Lnet/minecraft/block/state/IBlockState;Lnet/minecraft/util/BlockPos;Lnet/optifine/render/RenderEnv;)I
         // Corpseflower: 49: istore 9
         // Corpseflower: 4b: iload 9
         // Corpseflower: 4d: bipush 16
         // Corpseflower: 4f: ishr
         // Corpseflower: 50: sipush 255
         // Corpseflower: 53: iand
         // Corpseflower: 54: i2f
         // Corpseflower: 55: ldc 255.0
         // Corpseflower: 57: fdiv
         // Corpseflower: 58: fstore 10
         // Corpseflower: 5a: iload 9
         // Corpseflower: 5c: bipush 8
         // Corpseflower: 5e: ishr
         // Corpseflower: 5f: sipush 255
         // Corpseflower: 62: iand
         // Corpseflower: 63: i2f
         // Corpseflower: 64: ldc 255.0
         // Corpseflower: 66: fdiv
         // Corpseflower: 67: fstore 11
         // Corpseflower: 69: iload 9
         // Corpseflower: 6b: sipush 255
         // Corpseflower: 6e: iand
         // Corpseflower: 6f: i2f
         // Corpseflower: 70: ldc 255.0
         // Corpseflower: 72: fdiv
         // Corpseflower: 73: fstore 12
         // Corpseflower: 75: aload 6
         // Corpseflower: 77: aload 1
         // Corpseflower: 78: aload 3
         // Corpseflower: 79: invokevirtual net/minecraft/util/BlockPos.up ()Lnet/minecraft/util/BlockPos;
         // Corpseflower: 7c: getstatic net/minecraft/util/EnumFacing.UP Lnet/minecraft/util/EnumFacing;
         // Corpseflower: 7f: invokevirtual net/minecraft/block/BlockLiquid.shouldSideBeRendered (Lnet/minecraft/world/IBlockAccess;Lnet/minecraft/util/BlockPos;Lnet/minecraft/util/EnumFacing;)Z
         // Corpseflower: 82: istore 13
         // Corpseflower: 84: aload 6
         // Corpseflower: 86: aload 1
         // Corpseflower: 87: aload 3
         // Corpseflower: 88: invokevirtual net/minecraft/util/BlockPos.down ()Lnet/minecraft/util/BlockPos;
         // Corpseflower: 8b: getstatic net/minecraft/util/EnumFacing.DOWN Lnet/minecraft/util/EnumFacing;
         // Corpseflower: 8e: invokevirtual net/minecraft/block/BlockLiquid.shouldSideBeRendered (Lnet/minecraft/world/IBlockAccess;Lnet/minecraft/util/BlockPos;Lnet/minecraft/util/EnumFacing;)Z
         // Corpseflower: 91: istore 14
         // Corpseflower: 93: aload 8
         // Corpseflower: 95: invokevirtual net/optifine/render/RenderEnv.getBorderFlags ()[Z
         // Corpseflower: 98: astore 15
         // Corpseflower: 9a: aload 15
         // Corpseflower: 9c: bipush 0
         // Corpseflower: 9d: aload 6
         // Corpseflower: 9f: aload 1
         // Corpseflower: a0: aload 3
         // Corpseflower: a1: invokevirtual net/minecraft/util/BlockPos.north ()Lnet/minecraft/util/BlockPos;
         // Corpseflower: a4: getstatic net/minecraft/util/EnumFacing.NORTH Lnet/minecraft/util/EnumFacing;
         // Corpseflower: a7: invokevirtual net/minecraft/block/BlockLiquid.shouldSideBeRendered (Lnet/minecraft/world/IBlockAccess;Lnet/minecraft/util/BlockPos;Lnet/minecraft/util/EnumFacing;)Z
         // Corpseflower: aa: bastore
         // Corpseflower: ab: aload 15
         // Corpseflower: ad: bipush 1
         // Corpseflower: ae: aload 6
         // Corpseflower: b0: aload 1
         // Corpseflower: b1: aload 3
         // Corpseflower: b2: invokevirtual net/minecraft/util/BlockPos.south ()Lnet/minecraft/util/BlockPos;
         // Corpseflower: b5: getstatic net/minecraft/util/EnumFacing.SOUTH Lnet/minecraft/util/EnumFacing;
         // Corpseflower: b8: invokevirtual net/minecraft/block/BlockLiquid.shouldSideBeRendered (Lnet/minecraft/world/IBlockAccess;Lnet/minecraft/util/BlockPos;Lnet/minecraft/util/EnumFacing;)Z
         // Corpseflower: bb: bastore
         // Corpseflower: bc: aload 15
         // Corpseflower: be: bipush 2
         // Corpseflower: bf: aload 6
         // Corpseflower: c1: aload 1
         // Corpseflower: c2: aload 3
         // Corpseflower: c3: invokevirtual net/minecraft/util/BlockPos.west ()Lnet/minecraft/util/BlockPos;
         // Corpseflower: c6: getstatic net/minecraft/util/EnumFacing.WEST Lnet/minecraft/util/EnumFacing;
         // Corpseflower: c9: invokevirtual net/minecraft/block/BlockLiquid.shouldSideBeRendered (Lnet/minecraft/world/IBlockAccess;Lnet/minecraft/util/BlockPos;Lnet/minecraft/util/EnumFacing;)Z
         // Corpseflower: cc: bastore
         // Corpseflower: cd: aload 15
         // Corpseflower: cf: bipush 3
         // Corpseflower: d0: aload 6
         // Corpseflower: d2: aload 1
         // Corpseflower: d3: aload 3
         // Corpseflower: d4: invokevirtual net/minecraft/util/BlockPos.east ()Lnet/minecraft/util/BlockPos;
         // Corpseflower: d7: getstatic net/minecraft/util/EnumFacing.EAST Lnet/minecraft/util/EnumFacing;
         // Corpseflower: da: invokevirtual net/minecraft/block/BlockLiquid.shouldSideBeRendered (Lnet/minecraft/world/IBlockAccess;Lnet/minecraft/util/BlockPos;Lnet/minecraft/util/EnumFacing;)Z
         // Corpseflower: dd: bastore
         // Corpseflower: de: iload 13
         // Corpseflower: e0: ifne 104
         // Corpseflower: targets: block_12, block_7, exception -> block_57
      // Corpseflower: block_7:
         // Corpseflower: e3: iload 14
         // Corpseflower: e5: ifne 104
         // Corpseflower: targets: block_12, block_8
      // Corpseflower: block_8:
         // Corpseflower: e8: aload 15
         // Corpseflower: ea: bipush 0
         // Corpseflower: eb: baload
         // Corpseflower: ec: ifne 104
         // Corpseflower: targets: block_12, block_9, exception -> block_58
      // Corpseflower: block_9:
         // Corpseflower: ef: aload 15
         // Corpseflower: f1: bipush 1
         // Corpseflower: f2: baload
         // Corpseflower: f3: ifne 104
         // Corpseflower: targets: block_12, block_10, exception -> block_58
      // Corpseflower: block_10:
         // Corpseflower: f6: aload 15
         // Corpseflower: f8: bipush 2
         // Corpseflower: f9: baload
         // Corpseflower: fa: ifne 104
         // Corpseflower: targets: block_12, block_11, exception -> block_58
      // Corpseflower: block_11:
         // Corpseflower: 0fd: aload 15
         // Corpseflower: 0ff: bipush 3
         // Corpseflower: 100: baload
         // Corpseflower: 101: ifeq 877
         // Corpseflower: targets: block_49, block_12, exception -> block_58
      // Corpseflower: block_12:
         // Corpseflower: 104: bipush 0
         // Corpseflower: 105: istore 5
         // Corpseflower: 107: aload 6
         // Corpseflower: 109: invokevirtual net/minecraft/block/BlockLiquid.getMaterial ()Lnet/minecraft/block/material/Material;
         // Corpseflower: 10c: astore 20
         // Corpseflower: 10e: aload 0
         // Corpseflower: 10f: aload 1
         // Corpseflower: 110: aload 3
         // Corpseflower: 111: aload 20
         // Corpseflower: 113: invokespecial net/minecraft/client/renderer/BlockFluidRenderer.getFluidHeight (Lnet/minecraft/world/IBlockAccess;Lnet/minecraft/util/BlockPos;Lnet/minecraft/block/material/Material;)F
         // Corpseflower: 116: fstore 21
         // Corpseflower: 118: aload 0
         // Corpseflower: 119: aload 1
         // Corpseflower: 11a: aload 3
         // Corpseflower: 11b: invokevirtual net/minecraft/util/BlockPos.south ()Lnet/minecraft/util/BlockPos;
         // Corpseflower: 11e: aload 20
         // Corpseflower: 120: invokespecial net/minecraft/client/renderer/BlockFluidRenderer.getFluidHeight (Lnet/minecraft/world/IBlockAccess;Lnet/minecraft/util/BlockPos;Lnet/minecraft/block/material/Material;)F
         // Corpseflower: 123: fstore 22
         // Corpseflower: 125: aload 0
         // Corpseflower: 126: aload 1
         // Corpseflower: 127: aload 3
         // Corpseflower: 128: invokevirtual net/minecraft/util/BlockPos.east ()Lnet/minecraft/util/BlockPos;
         // Corpseflower: 12b: invokevirtual net/minecraft/util/BlockPos.south ()Lnet/minecraft/util/BlockPos;
         // Corpseflower: 12e: aload 20
         // Corpseflower: 130: invokespecial net/minecraft/client/renderer/BlockFluidRenderer.getFluidHeight (Lnet/minecraft/world/IBlockAccess;Lnet/minecraft/util/BlockPos;Lnet/minecraft/block/material/Material;)F
         // Corpseflower: 133: fstore 23
         // Corpseflower: 135: aload 0
         // Corpseflower: 136: aload 1
         // Corpseflower: 137: aload 3
         // Corpseflower: 138: invokevirtual net/minecraft/util/BlockPos.east ()Lnet/minecraft/util/BlockPos;
         // Corpseflower: 13b: aload 20
         // Corpseflower: 13d: invokespecial net/minecraft/client/renderer/BlockFluidRenderer.getFluidHeight (Lnet/minecraft/world/IBlockAccess;Lnet/minecraft/util/BlockPos;Lnet/minecraft/block/material/Material;)F
         // Corpseflower: 140: fstore 24
         // Corpseflower: 142: aload 3
         // Corpseflower: 143: invokevirtual net/minecraft/util/BlockPos.getX ()I
         // Corpseflower: 146: i2d
         // Corpseflower: 147: dstore 25
         // Corpseflower: 149: aload 3
         // Corpseflower: 14a: invokevirtual net/minecraft/util/BlockPos.getY ()I
         // Corpseflower: 14d: i2d
         // Corpseflower: 14e: dstore 27
         // Corpseflower: 150: aload 3
         // Corpseflower: 151: invokevirtual net/minecraft/util/BlockPos.getZ ()I
         // Corpseflower: 154: i2d
         // Corpseflower: 155: dstore 29
         // Corpseflower: 157: iload 13
         // Corpseflower: 159: ifeq 448
         // Corpseflower: targets: block_20, block_13, exception -> block_60
      // Corpseflower: block_13:
         // Corpseflower: 15c: bipush 1
         // Corpseflower: 15d: istore 5
         // Corpseflower: 15f: aload 7
         // Corpseflower: 161: bipush 0
         // Corpseflower: 162: aaload
         // Corpseflower: 163: astore 32
         // Corpseflower: 165: aload 1
         // Corpseflower: 166: aload 3
         // Corpseflower: 167: aload 20
         // Corpseflower: 169: invokestatic net/minecraft/block/BlockLiquid.getFlowDirection (Lnet/minecraft/world/IBlockAccess;Lnet/minecraft/util/BlockPos;Lnet/minecraft/block/material/Material;)D
         // Corpseflower: 16c: d2f
         // Corpseflower: 16d: fstore 33
         // Corpseflower: 16f: fload 33
         // Corpseflower: 171: ldc -999.0
         // Corpseflower: 173: fcmpl
         // Corpseflower: 174: ifle 17d
         // Corpseflower: targets: block_15, block_14, exception -> block_60
      // Corpseflower: block_14:
         // Corpseflower: 177: aload 7
         // Corpseflower: 179: bipush 1
         // Corpseflower: 17a: aaload
         // Corpseflower: 17b: astore 32
         // Corpseflower: targets: block_15, exception -> block_60
      // Corpseflower: block_15:
         // Corpseflower: 17d: aload 4
         // Corpseflower: 17f: aload 32
         // Corpseflower: 181: invokevirtual net/minecraft/client/renderer/WorldRenderer.setSprite (Lnet/minecraft/client/renderer/texture/TextureAtlasSprite;)V
         // Corpseflower: 184: fload 21
         // Corpseflower: 186: ldc 0.001
         // Corpseflower: 188: fsub
         // Corpseflower: 189: fstore 21
         // Corpseflower: 18b: fload 22
         // Corpseflower: 18d: ldc 0.001
         // Corpseflower: 18f: fsub
         // Corpseflower: 190: fstore 22
         // Corpseflower: 192: fload 23
         // Corpseflower: 194: ldc 0.001
         // Corpseflower: 196: fsub
         // Corpseflower: 197: fstore 23
         // Corpseflower: 199: fload 24
         // Corpseflower: 19b: ldc 0.001
         // Corpseflower: 19d: fsub
         // Corpseflower: 19e: fstore 24
         // Corpseflower: 1a0: fload 33
         // Corpseflower: 1a2: ldc -999.0
         // Corpseflower: 1a4: fcmpg
         // Corpseflower: 1a5: ifge 1df
         // Corpseflower: targets: block_17, block_16, exception -> block_60
      // Corpseflower: block_16:
         // Corpseflower: 1a8: aload 32
         // Corpseflower: 1aa: dconst_0
         // Corpseflower: 1ab: invokevirtual net/minecraft/client/renderer/texture/TextureAtlasSprite.getInterpolatedU (D)F
         // Corpseflower: 1ae: fstore 34
         // Corpseflower: 1b0: aload 32
         // Corpseflower: 1b2: dconst_0
         // Corpseflower: 1b3: invokevirtual net/minecraft/client/renderer/texture/TextureAtlasSprite.getInterpolatedV (D)F
         // Corpseflower: 1b6: fstore 38
         // Corpseflower: 1b8: fload 34
         // Corpseflower: 1ba: fstore 35
         // Corpseflower: 1bc: aload 32
         // Corpseflower: 1be: ldc2_w 16.0
         // Corpseflower: 1c1: invokevirtual net/minecraft/client/renderer/texture/TextureAtlasSprite.getInterpolatedV (D)F
         // Corpseflower: 1c4: fstore 39
         // Corpseflower: 1c6: aload 32
         // Corpseflower: 1c8: ldc2_w 16.0
         // Corpseflower: 1cb: invokevirtual net/minecraft/client/renderer/texture/TextureAtlasSprite.getInterpolatedU (D)F
         // Corpseflower: 1ce: fstore 36
         // Corpseflower: 1d0: fload 39
         // Corpseflower: 1d2: fstore 40
         // Corpseflower: 1d4: fload 36
         // Corpseflower: 1d6: fstore 37
         // Corpseflower: 1d8: fload 38
         // Corpseflower: 1da: fstore 41
         // Corpseflower: targets: block_18, exception -> block_60
      // Corpseflower: block_17:
         // Corpseflower: 1df: fload 33
         // Corpseflower: 1e1: invokestatic net/minecraft/util/MathHelper.sin (F)F
         // Corpseflower: 1e4: ldc 0.25
         // Corpseflower: 1e6: fmul
         // Corpseflower: 1e7: fstore 42
         // Corpseflower: 1e9: fload 33
         // Corpseflower: 1eb: invokestatic net/minecraft/util/MathHelper.cos (F)F
         // Corpseflower: 1ee: ldc 0.25
         // Corpseflower: 1f0: fmul
         // Corpseflower: 1f1: fstore 43
         // Corpseflower: 1f3: aload 32
         // Corpseflower: 1f5: ldc 8.0
         // Corpseflower: 1f7: fload 43
         // Corpseflower: 1f9: fneg
         // Corpseflower: 1fa: fload 42
         // Corpseflower: 1fc: fsub
         // Corpseflower: 1fd: ldc 16.0
         // Corpseflower: 1ff: fmul
         // Corpseflower: 200: fadd
         // Corpseflower: 201: f2d
         // Corpseflower: 202: invokevirtual net/minecraft/client/renderer/texture/TextureAtlasSprite.getInterpolatedU (D)F
         // Corpseflower: 205: fstore 34
         // Corpseflower: 207: aload 32
         // Corpseflower: 209: ldc 8.0
         // Corpseflower: 20b: fload 43
         // Corpseflower: 20d: fneg
         // Corpseflower: 20e: fload 42
         // Corpseflower: 210: fadd
         // Corpseflower: 211: ldc 16.0
         // Corpseflower: 213: fmul
         // Corpseflower: 214: fadd
         // Corpseflower: 215: f2d
         // Corpseflower: 216: invokevirtual net/minecraft/client/renderer/texture/TextureAtlasSprite.getInterpolatedV (D)F
         // Corpseflower: 219: fstore 38
         // Corpseflower: 21b: aload 32
         // Corpseflower: 21d: ldc 8.0
         // Corpseflower: 21f: fload 43
         // Corpseflower: 221: fneg
         // Corpseflower: 222: fload 42
         // Corpseflower: 224: fadd
         // Corpseflower: 225: ldc 16.0
         // Corpseflower: 227: fmul
         // Corpseflower: 228: fadd
         // Corpseflower: 229: f2d
         // Corpseflower: 22a: invokevirtual net/minecraft/client/renderer/texture/TextureAtlasSprite.getInterpolatedU (D)F
         // Corpseflower: 22d: fstore 35
         // Corpseflower: 22f: aload 32
         // Corpseflower: 231: ldc 8.0
         // Corpseflower: 233: fload 43
         // Corpseflower: 235: fload 42
         // Corpseflower: 237: fadd
         // Corpseflower: 238: ldc 16.0
         // Corpseflower: 23a: fmul
         // Corpseflower: 23b: fadd
         // Corpseflower: 23c: f2d
         // Corpseflower: 23d: invokevirtual net/minecraft/client/renderer/texture/TextureAtlasSprite.getInterpolatedV (D)F
         // Corpseflower: 240: fstore 39
         // Corpseflower: 242: aload 32
         // Corpseflower: 244: ldc 8.0
         // Corpseflower: 246: fload 43
         // Corpseflower: 248: fload 42
         // Corpseflower: 24a: fadd
         // Corpseflower: 24b: ldc 16.0
         // Corpseflower: 24d: fmul
         // Corpseflower: 24e: fadd
         // Corpseflower: 24f: f2d
         // Corpseflower: 250: invokevirtual net/minecraft/client/renderer/texture/TextureAtlasSprite.getInterpolatedU (D)F
         // Corpseflower: 253: fstore 36
         // Corpseflower: 255: aload 32
         // Corpseflower: 257: ldc 8.0
         // Corpseflower: 259: fload 43
         // Corpseflower: 25b: fload 42
         // Corpseflower: 25d: fsub
         // Corpseflower: 25e: ldc 16.0
         // Corpseflower: 260: fmul
         // Corpseflower: 261: fadd
         // Corpseflower: 262: f2d
         // Corpseflower: 263: invokevirtual net/minecraft/client/renderer/texture/TextureAtlasSprite.getInterpolatedV (D)F
         // Corpseflower: 266: fstore 40
         // Corpseflower: 268: aload 32
         // Corpseflower: 26a: ldc 8.0
         // Corpseflower: 26c: fload 43
         // Corpseflower: 26e: fload 42
         // Corpseflower: 270: fsub
         // Corpseflower: 271: ldc 16.0
         // Corpseflower: 273: fmul
         // Corpseflower: 274: fadd
         // Corpseflower: 275: f2d
         // Corpseflower: 276: invokevirtual net/minecraft/client/renderer/texture/TextureAtlasSprite.getInterpolatedU (D)F
         // Corpseflower: 279: fstore 37
         // Corpseflower: 27b: aload 32
         // Corpseflower: 27d: ldc 8.0
         // Corpseflower: 27f: fload 43
         // Corpseflower: 281: fneg
         // Corpseflower: 282: fload 42
         // Corpseflower: 284: fsub
         // Corpseflower: 285: ldc 16.0
         // Corpseflower: 287: fmul
         // Corpseflower: 288: fadd
         // Corpseflower: 289: f2d
         // Corpseflower: 28a: invokevirtual net/minecraft/client/renderer/texture/TextureAtlasSprite.getInterpolatedV (D)F
         // Corpseflower: 28d: fstore 41
         // Corpseflower: targets: block_18, exception -> block_60
      // Corpseflower: block_18:
         // Corpseflower: 28f: aload 6
         // Corpseflower: 291: aload 1
         // Corpseflower: 292: aload 3
         // Corpseflower: 293: invokevirtual net/minecraft/block/BlockLiquid.getMixedBrightnessForBlock (Lnet/minecraft/world/IBlockAccess;Lnet/minecraft/util/BlockPos;)I
         // Corpseflower: 296: istore 42
         // Corpseflower: 298: iload 42
         // Corpseflower: 29a: bipush 16
         // Corpseflower: 29c: ishr
         // Corpseflower: 29d: ldc 65535
         // Corpseflower: 29f: iand
         // Corpseflower: 2a0: istore 43
         // Corpseflower: 2a2: iload 42
         // Corpseflower: 2a4: ldc 65535
         // Corpseflower: 2a6: iand
         // Corpseflower: 2a7: istore 44
         // Corpseflower: 2a9: fconst_1
         // Corpseflower: 2aa: fload 10
         // Corpseflower: 2ac: fmul
         // Corpseflower: 2ad: fstore 45
         // Corpseflower: 2af: fconst_1
         // Corpseflower: 2b0: fload 11
         // Corpseflower: 2b2: fmul
         // Corpseflower: 2b3: fstore 46
         // Corpseflower: 2b5: fconst_1
         // Corpseflower: 2b6: fload 12
         // Corpseflower: 2b8: fmul
         // Corpseflower: 2b9: fstore 47
         // Corpseflower: 2bb: aload 4
         // Corpseflower: 2bd: dload 25
         // Corpseflower: 2bf: dconst_0
         // Corpseflower: 2c0: dadd
         // Corpseflower: 2c1: dload 27
         // Corpseflower: 2c3: fload 21
         // Corpseflower: 2c5: f2d
         // Corpseflower: 2c6: dadd
         // Corpseflower: 2c7: dload 29
         // Corpseflower: 2c9: dconst_0
         // Corpseflower: 2ca: dadd
         // Corpseflower: 2cb: invokevirtual net/minecraft/client/renderer/WorldRenderer.pos (DDD)Lnet/minecraft/client/renderer/WorldRenderer;
         // Corpseflower: 2ce: fload 45
         // Corpseflower: 2d0: fload 46
         // Corpseflower: 2d2: fload 47
         // Corpseflower: 2d4: fconst_1
         // Corpseflower: 2d5: invokevirtual net/minecraft/client/renderer/WorldRenderer.color (FFFF)Lnet/minecraft/client/renderer/WorldRenderer;
         // Corpseflower: 2d8: fload 34
         // Corpseflower: 2da: f2d
         // Corpseflower: 2db: fload 38
         // Corpseflower: 2dd: f2d
         // Corpseflower: 2de: invokevirtual net/minecraft/client/renderer/WorldRenderer.tex (DD)Lnet/minecraft/client/renderer/WorldRenderer;
         // Corpseflower: 2e1: iload 43
         // Corpseflower: 2e3: iload 44
         // Corpseflower: 2e5: invokevirtual net/minecraft/client/renderer/WorldRenderer.lightmap (II)Lnet/minecraft/client/renderer/WorldRenderer;
         // Corpseflower: 2e8: invokevirtual net/minecraft/client/renderer/WorldRenderer.endVertex ()V
         // Corpseflower: 2eb: aload 4
         // Corpseflower: 2ed: dload 25
         // Corpseflower: 2ef: dconst_0
         // Corpseflower: 2f0: dadd
         // Corpseflower: 2f1: dload 27
         // Corpseflower: 2f3: fload 22
         // Corpseflower: 2f5: f2d
         // Corpseflower: 2f6: dadd
         // Corpseflower: 2f7: dload 29
         // Corpseflower: 2f9: dconst_1
         // Corpseflower: 2fa: dadd
         // Corpseflower: 2fb: invokevirtual net/minecraft/client/renderer/WorldRenderer.pos (DDD)Lnet/minecraft/client/renderer/WorldRenderer;
         // Corpseflower: 2fe: fload 45
         // Corpseflower: 300: fload 46
         // Corpseflower: 302: fload 47
         // Corpseflower: 304: fconst_1
         // Corpseflower: 305: invokevirtual net/minecraft/client/renderer/WorldRenderer.color (FFFF)Lnet/minecraft/client/renderer/WorldRenderer;
         // Corpseflower: 308: fload 35
         // Corpseflower: 30a: f2d
         // Corpseflower: 30b: fload 39
         // Corpseflower: 30d: f2d
         // Corpseflower: 30e: invokevirtual net/minecraft/client/renderer/WorldRenderer.tex (DD)Lnet/minecraft/client/renderer/WorldRenderer;
         // Corpseflower: 311: iload 43
         // Corpseflower: 313: iload 44
         // Corpseflower: 315: invokevirtual net/minecraft/client/renderer/WorldRenderer.lightmap (II)Lnet/minecraft/client/renderer/WorldRenderer;
         // Corpseflower: 318: invokevirtual net/minecraft/client/renderer/WorldRenderer.endVertex ()V
         // Corpseflower: 31b: aload 4
         // Corpseflower: 31d: dload 25
         // Corpseflower: 31f: dconst_1
         // Corpseflower: 320: dadd
         // Corpseflower: 321: dload 27
         // Corpseflower: 323: fload 23
         // Corpseflower: 325: f2d
         // Corpseflower: 326: dadd
         // Corpseflower: 327: dload 29
         // Corpseflower: 329: dconst_1
         // Corpseflower: 32a: dadd
         // Corpseflower: 32b: invokevirtual net/minecraft/client/renderer/WorldRenderer.pos (DDD)Lnet/minecraft/client/renderer/WorldRenderer;
         // Corpseflower: 32e: fload 45
         // Corpseflower: 330: fload 46
         // Corpseflower: 332: fload 47
         // Corpseflower: 334: fconst_1
         // Corpseflower: 335: invokevirtual net/minecraft/client/renderer/WorldRenderer.color (FFFF)Lnet/minecraft/client/renderer/WorldRenderer;
         // Corpseflower: 338: fload 36
         // Corpseflower: 33a: f2d
         // Corpseflower: 33b: fload 40
         // Corpseflower: 33d: f2d
         // Corpseflower: 33e: invokevirtual net/minecraft/client/renderer/WorldRenderer.tex (DD)Lnet/minecraft/client/renderer/WorldRenderer;
         // Corpseflower: 341: iload 43
         // Corpseflower: 343: iload 44
         // Corpseflower: 345: invokevirtual net/minecraft/client/renderer/WorldRenderer.lightmap (II)Lnet/minecraft/client/renderer/WorldRenderer;
         // Corpseflower: 348: invokevirtual net/minecraft/client/renderer/WorldRenderer.endVertex ()V
         // Corpseflower: 34b: aload 4
         // Corpseflower: 34d: dload 25
         // Corpseflower: 34f: dconst_1
         // Corpseflower: 350: dadd
         // Corpseflower: 351: dload 27
         // Corpseflower: 353: fload 24
         // Corpseflower: 355: f2d
         // Corpseflower: 356: dadd
         // Corpseflower: 357: dload 29
         // Corpseflower: 359: dconst_0
         // Corpseflower: 35a: dadd
         // Corpseflower: 35b: invokevirtual net/minecraft/client/renderer/WorldRenderer.pos (DDD)Lnet/minecraft/client/renderer/WorldRenderer;
         // Corpseflower: 35e: fload 45
         // Corpseflower: 360: fload 46
         // Corpseflower: 362: fload 47
         // Corpseflower: 364: fconst_1
         // Corpseflower: 365: invokevirtual net/minecraft/client/renderer/WorldRenderer.color (FFFF)Lnet/minecraft/client/renderer/WorldRenderer;
         // Corpseflower: 368: fload 37
         // Corpseflower: 36a: f2d
         // Corpseflower: 36b: fload 41
         // Corpseflower: 36d: f2d
         // Corpseflower: 36e: invokevirtual net/minecraft/client/renderer/WorldRenderer.tex (DD)Lnet/minecraft/client/renderer/WorldRenderer;
         // Corpseflower: 371: iload 43
         // Corpseflower: 373: iload 44
         // Corpseflower: 375: invokevirtual net/minecraft/client/renderer/WorldRenderer.lightmap (II)Lnet/minecraft/client/renderer/WorldRenderer;
         // Corpseflower: 378: invokevirtual net/minecraft/client/renderer/WorldRenderer.endVertex ()V
         // Corpseflower: 37b: aload 6
         // Corpseflower: 37d: aload 1
         // Corpseflower: 37e: aload 3
         // Corpseflower: 37f: invokevirtual net/minecraft/util/BlockPos.up ()Lnet/minecraft/util/BlockPos;
         // Corpseflower: 382: invokevirtual net/minecraft/block/BlockLiquid.shouldRenderSides (Lnet/minecraft/world/IBlockAccess;Lnet/minecraft/util/BlockPos;)Z
         // Corpseflower: 385: ifeq 448
         // Corpseflower: targets: block_20, block_19, exception -> block_60
      // Corpseflower: block_19:
         // Corpseflower: 388: aload 4
         // Corpseflower: 38a: dload 25
         // Corpseflower: 38c: dconst_0
         // Corpseflower: 38d: dadd
         // Corpseflower: 38e: dload 27
         // Corpseflower: 390: fload 21
         // Corpseflower: 392: f2d
         // Corpseflower: 393: dadd
         // Corpseflower: 394: dload 29
         // Corpseflower: 396: dconst_0
         // Corpseflower: 397: dadd
         // Corpseflower: 398: invokevirtual net/minecraft/client/renderer/WorldRenderer.pos (DDD)Lnet/minecraft/client/renderer/WorldRenderer;
         // Corpseflower: 39b: fload 45
         // Corpseflower: 39d: fload 46
         // Corpseflower: 39f: fload 47
         // Corpseflower: 3a1: fconst_1
         // Corpseflower: 3a2: invokevirtual net/minecraft/client/renderer/WorldRenderer.color (FFFF)Lnet/minecraft/client/renderer/WorldRenderer;
         // Corpseflower: 3a5: fload 34
         // Corpseflower: 3a7: f2d
         // Corpseflower: 3a8: fload 38
         // Corpseflower: 3aa: f2d
         // Corpseflower: 3ab: invokevirtual net/minecraft/client/renderer/WorldRenderer.tex (DD)Lnet/minecraft/client/renderer/WorldRenderer;
         // Corpseflower: 3ae: iload 43
         // Corpseflower: 3b0: iload 44
         // Corpseflower: 3b2: invokevirtual net/minecraft/client/renderer/WorldRenderer.lightmap (II)Lnet/minecraft/client/renderer/WorldRenderer;
         // Corpseflower: 3b5: invokevirtual net/minecraft/client/renderer/WorldRenderer.endVertex ()V
         // Corpseflower: 3b8: aload 4
         // Corpseflower: 3ba: dload 25
         // Corpseflower: 3bc: dconst_1
         // Corpseflower: 3bd: dadd
         // Corpseflower: 3be: dload 27
         // Corpseflower: 3c0: fload 24
         // Corpseflower: 3c2: f2d
         // Corpseflower: 3c3: dadd
         // Corpseflower: 3c4: dload 29
         // Corpseflower: 3c6: dconst_0
         // Corpseflower: 3c7: dadd
         // Corpseflower: 3c8: invokevirtual net/minecraft/client/renderer/WorldRenderer.pos (DDD)Lnet/minecraft/client/renderer/WorldRenderer;
         // Corpseflower: 3cb: fload 45
         // Corpseflower: 3cd: fload 46
         // Corpseflower: 3cf: fload 47
         // Corpseflower: 3d1: fconst_1
         // Corpseflower: 3d2: invokevirtual net/minecraft/client/renderer/WorldRenderer.color (FFFF)Lnet/minecraft/client/renderer/WorldRenderer;
         // Corpseflower: 3d5: fload 37
         // Corpseflower: 3d7: f2d
         // Corpseflower: 3d8: fload 41
         // Corpseflower: 3da: f2d
         // Corpseflower: 3db: invokevirtual net/minecraft/client/renderer/WorldRenderer.tex (DD)Lnet/minecraft/client/renderer/WorldRenderer;
         // Corpseflower: 3de: iload 43
         // Corpseflower: 3e0: iload 44
         // Corpseflower: 3e2: invokevirtual net/minecraft/client/renderer/WorldRenderer.lightmap (II)Lnet/minecraft/client/renderer/WorldRenderer;
         // Corpseflower: 3e5: invokevirtual net/minecraft/client/renderer/WorldRenderer.endVertex ()V
         // Corpseflower: 3e8: aload 4
         // Corpseflower: 3ea: dload 25
         // Corpseflower: 3ec: dconst_1
         // Corpseflower: 3ed: dadd
         // Corpseflower: 3ee: dload 27
         // Corpseflower: 3f0: fload 23
         // Corpseflower: 3f2: f2d
         // Corpseflower: 3f3: dadd
         // Corpseflower: 3f4: dload 29
         // Corpseflower: 3f6: dconst_1
         // Corpseflower: 3f7: dadd
         // Corpseflower: 3f8: invokevirtual net/minecraft/client/renderer/WorldRenderer.pos (DDD)Lnet/minecraft/client/renderer/WorldRenderer;
         // Corpseflower: 3fb: fload 45
         // Corpseflower: 3fd: fload 46
         // Corpseflower: 3ff: fload 47
         // Corpseflower: 401: fconst_1
         // Corpseflower: 402: invokevirtual net/minecraft/client/renderer/WorldRenderer.color (FFFF)Lnet/minecraft/client/renderer/WorldRenderer;
         // Corpseflower: 405: fload 36
         // Corpseflower: 407: f2d
         // Corpseflower: 408: fload 40
         // Corpseflower: 40a: f2d
         // Corpseflower: 40b: invokevirtual net/minecraft/client/renderer/WorldRenderer.tex (DD)Lnet/minecraft/client/renderer/WorldRenderer;
         // Corpseflower: 40e: iload 43
         // Corpseflower: 410: iload 44
         // Corpseflower: 412: invokevirtual net/minecraft/client/renderer/WorldRenderer.lightmap (II)Lnet/minecraft/client/renderer/WorldRenderer;
         // Corpseflower: 415: invokevirtual net/minecraft/client/renderer/WorldRenderer.endVertex ()V
         // Corpseflower: 418: aload 4
         // Corpseflower: 41a: dload 25
         // Corpseflower: 41c: dconst_0
         // Corpseflower: 41d: dadd
         // Corpseflower: 41e: dload 27
         // Corpseflower: 420: fload 22
         // Corpseflower: 422: f2d
         // Corpseflower: 423: dadd
         // Corpseflower: 424: dload 29
         // Corpseflower: 426: dconst_1
         // Corpseflower: 427: dadd
         // Corpseflower: 428: invokevirtual net/minecraft/client/renderer/WorldRenderer.pos (DDD)Lnet/minecraft/client/renderer/WorldRenderer;
         // Corpseflower: 42b: fload 45
         // Corpseflower: 42d: fload 46
         // Corpseflower: 42f: fload 47
         // Corpseflower: 431: fconst_1
         // Corpseflower: 432: invokevirtual net/minecraft/client/renderer/WorldRenderer.color (FFFF)Lnet/minecraft/client/renderer/WorldRenderer;
         // Corpseflower: 435: fload 35
         // Corpseflower: 437: f2d
         // Corpseflower: 438: fload 39
         // Corpseflower: 43a: f2d
         // Corpseflower: 43b: invokevirtual net/minecraft/client/renderer/WorldRenderer.tex (DD)Lnet/minecraft/client/renderer/WorldRenderer;
         // Corpseflower: 43e: iload 43
         // Corpseflower: 440: iload 44
         // Corpseflower: 442: invokevirtual net/minecraft/client/renderer/WorldRenderer.lightmap (II)Lnet/minecraft/client/renderer/WorldRenderer;
         // Corpseflower: 445: invokevirtual net/minecraft/client/renderer/WorldRenderer.endVertex ()V
         // Corpseflower: targets: block_20, exception -> block_60
      // Corpseflower: block_20:
         // Corpseflower: 448: iload 14
         // Corpseflower: 44a: ifeq 56e
         // Corpseflower: targets: block_22, block_21
      // Corpseflower: block_21:
         // Corpseflower: 44d: aload 4
         // Corpseflower: 44f: aload 7
         // Corpseflower: 451: bipush 0
         // Corpseflower: 452: aaload
         // Corpseflower: 453: invokevirtual net/minecraft/client/renderer/WorldRenderer.setSprite (Lnet/minecraft/client/renderer/texture/TextureAtlasSprite;)V
         // Corpseflower: 456: aload 7
         // Corpseflower: 458: bipush 0
         // Corpseflower: 459: aaload
         // Corpseflower: 45a: invokevirtual net/minecraft/client/renderer/texture/TextureAtlasSprite.getMinU ()F
         // Corpseflower: 45d: fstore 32
         // Corpseflower: 45f: aload 7
         // Corpseflower: 461: bipush 0
         // Corpseflower: 462: aaload
         // Corpseflower: 463: invokevirtual net/minecraft/client/renderer/texture/TextureAtlasSprite.getMaxU ()F
         // Corpseflower: 466: fstore 33
         // Corpseflower: 468: aload 7
         // Corpseflower: 46a: bipush 0
         // Corpseflower: 46b: aaload
         // Corpseflower: 46c: invokevirtual net/minecraft/client/renderer/texture/TextureAtlasSprite.getMinV ()F
         // Corpseflower: 46f: fstore 34
         // Corpseflower: 471: aload 7
         // Corpseflower: 473: bipush 0
         // Corpseflower: 474: aaload
         // Corpseflower: 475: invokevirtual net/minecraft/client/renderer/texture/TextureAtlasSprite.getMaxV ()F
         // Corpseflower: 478: fstore 35
         // Corpseflower: 47a: aload 6
         // Corpseflower: 47c: aload 1
         // Corpseflower: 47d: aload 3
         // Corpseflower: 47e: invokevirtual net/minecraft/util/BlockPos.down ()Lnet/minecraft/util/BlockPos;
         // Corpseflower: 481: invokevirtual net/minecraft/block/BlockLiquid.getMixedBrightnessForBlock (Lnet/minecraft/world/IBlockAccess;Lnet/minecraft/util/BlockPos;)I
         // Corpseflower: 484: istore 36
         // Corpseflower: 486: iload 36
         // Corpseflower: 488: bipush 16
         // Corpseflower: 48a: ishr
         // Corpseflower: 48b: ldc 65535
         // Corpseflower: 48d: iand
         // Corpseflower: 48e: istore 37
         // Corpseflower: 490: iload 36
         // Corpseflower: 492: ldc 65535
         // Corpseflower: 494: iand
         // Corpseflower: 495: istore 38
         // Corpseflower: 497: getstatic net/minecraft/util/EnumFacing.DOWN Lnet/minecraft/util/EnumFacing;
         // Corpseflower: 49a: invokestatic net/minecraft/client/renderer/block/model/FaceBakery.getFaceBrightness (Lnet/minecraft/util/EnumFacing;)F
         // Corpseflower: 49d: fstore 39
         // Corpseflower: 49f: aload 4
         // Corpseflower: 4a1: dload 25
         // Corpseflower: 4a3: dload 27
         // Corpseflower: 4a5: dload 29
         // Corpseflower: 4a7: dconst_1
         // Corpseflower: 4a8: dadd
         // Corpseflower: 4a9: invokevirtual net/minecraft/client/renderer/WorldRenderer.pos (DDD)Lnet/minecraft/client/renderer/WorldRenderer;
         // Corpseflower: 4ac: fload 10
         // Corpseflower: 4ae: fload 39
         // Corpseflower: 4b0: fmul
         // Corpseflower: 4b1: fload 11
         // Corpseflower: 4b3: fload 39
         // Corpseflower: 4b5: fmul
         // Corpseflower: 4b6: fload 12
         // Corpseflower: 4b8: fload 39
         // Corpseflower: 4ba: fmul
         // Corpseflower: 4bb: fconst_1
         // Corpseflower: 4bc: invokevirtual net/minecraft/client/renderer/WorldRenderer.color (FFFF)Lnet/minecraft/client/renderer/WorldRenderer;
         // Corpseflower: 4bf: fload 32
         // Corpseflower: 4c1: f2d
         // Corpseflower: 4c2: fload 35
         // Corpseflower: 4c4: f2d
         // Corpseflower: 4c5: invokevirtual net/minecraft/client/renderer/WorldRenderer.tex (DD)Lnet/minecraft/client/renderer/WorldRenderer;
         // Corpseflower: 4c8: iload 37
         // Corpseflower: 4ca: iload 38
         // Corpseflower: 4cc: invokevirtual net/minecraft/client/renderer/WorldRenderer.lightmap (II)Lnet/minecraft/client/renderer/WorldRenderer;
         // Corpseflower: 4cf: invokevirtual net/minecraft/client/renderer/WorldRenderer.endVertex ()V
         // Corpseflower: 4d2: aload 4
         // Corpseflower: 4d4: dload 25
         // Corpseflower: 4d6: dload 27
         // Corpseflower: 4d8: dload 29
         // Corpseflower: 4da: invokevirtual net/minecraft/client/renderer/WorldRenderer.pos (DDD)Lnet/minecraft/client/renderer/WorldRenderer;
         // Corpseflower: 4dd: fload 10
         // Corpseflower: 4df: fload 39
         // Corpseflower: 4e1: fmul
         // Corpseflower: 4e2: fload 11
         // Corpseflower: 4e4: fload 39
         // Corpseflower: 4e6: fmul
         // Corpseflower: 4e7: fload 12
         // Corpseflower: 4e9: fload 39
         // Corpseflower: 4eb: fmul
         // Corpseflower: 4ec: fconst_1
         // Corpseflower: 4ed: invokevirtual net/minecraft/client/renderer/WorldRenderer.color (FFFF)Lnet/minecraft/client/renderer/WorldRenderer;
         // Corpseflower: 4f0: fload 32
         // Corpseflower: 4f2: f2d
         // Corpseflower: 4f3: fload 34
         // Corpseflower: 4f5: f2d
         // Corpseflower: 4f6: invokevirtual net/minecraft/client/renderer/WorldRenderer.tex (DD)Lnet/minecraft/client/renderer/WorldRenderer;
         // Corpseflower: 4f9: iload 37
         // Corpseflower: 4fb: iload 38
         // Corpseflower: 4fd: invokevirtual net/minecraft/client/renderer/WorldRenderer.lightmap (II)Lnet/minecraft/client/renderer/WorldRenderer;
         // Corpseflower: 500: invokevirtual net/minecraft/client/renderer/WorldRenderer.endVertex ()V
         // Corpseflower: 503: aload 4
         // Corpseflower: 505: dload 25
         // Corpseflower: 507: dconst_1
         // Corpseflower: 508: dadd
         // Corpseflower: 509: dload 27
         // Corpseflower: 50b: dload 29
         // Corpseflower: 50d: invokevirtual net/minecraft/client/renderer/WorldRenderer.pos (DDD)Lnet/minecraft/client/renderer/WorldRenderer;
         // Corpseflower: 510: fload 10
         // Corpseflower: 512: fload 39
         // Corpseflower: 514: fmul
         // Corpseflower: 515: fload 11
         // Corpseflower: 517: fload 39
         // Corpseflower: 519: fmul
         // Corpseflower: 51a: fload 12
         // Corpseflower: 51c: fload 39
         // Corpseflower: 51e: fmul
         // Corpseflower: 51f: fconst_1
         // Corpseflower: 520: invokevirtual net/minecraft/client/renderer/WorldRenderer.color (FFFF)Lnet/minecraft/client/renderer/WorldRenderer;
         // Corpseflower: 523: fload 33
         // Corpseflower: 525: f2d
         // Corpseflower: 526: fload 34
         // Corpseflower: 528: f2d
         // Corpseflower: 529: invokevirtual net/minecraft/client/renderer/WorldRenderer.tex (DD)Lnet/minecraft/client/renderer/WorldRenderer;
         // Corpseflower: 52c: iload 37
         // Corpseflower: 52e: iload 38
         // Corpseflower: 530: invokevirtual net/minecraft/client/renderer/WorldRenderer.lightmap (II)Lnet/minecraft/client/renderer/WorldRenderer;
         // Corpseflower: 533: invokevirtual net/minecraft/client/renderer/WorldRenderer.endVertex ()V
         // Corpseflower: 536: aload 4
         // Corpseflower: 538: dload 25
         // Corpseflower: 53a: dconst_1
         // Corpseflower: 53b: dadd
         // Corpseflower: 53c: dload 27
         // Corpseflower: 53e: dload 29
         // Corpseflower: 540: dconst_1
         // Corpseflower: 541: dadd
         // Corpseflower: 542: invokevirtual net/minecraft/client/renderer/WorldRenderer.pos (DDD)Lnet/minecraft/client/renderer/WorldRenderer;
         // Corpseflower: 545: fload 10
         // Corpseflower: 547: fload 39
         // Corpseflower: 549: fmul
         // Corpseflower: 54a: fload 11
         // Corpseflower: 54c: fload 39
         // Corpseflower: 54e: fmul
         // Corpseflower: 54f: fload 12
         // Corpseflower: 551: fload 39
         // Corpseflower: 553: fmul
         // Corpseflower: 554: fconst_1
         // Corpseflower: 555: invokevirtual net/minecraft/client/renderer/WorldRenderer.color (FFFF)Lnet/minecraft/client/renderer/WorldRenderer;
         // Corpseflower: 558: fload 33
         // Corpseflower: 55a: f2d
         // Corpseflower: 55b: fload 35
         // Corpseflower: 55d: f2d
         // Corpseflower: 55e: invokevirtual net/minecraft/client/renderer/WorldRenderer.tex (DD)Lnet/minecraft/client/renderer/WorldRenderer;
         // Corpseflower: 561: iload 37
         // Corpseflower: 563: iload 38
         // Corpseflower: 565: invokevirtual net/minecraft/client/renderer/WorldRenderer.lightmap (II)Lnet/minecraft/client/renderer/WorldRenderer;
         // Corpseflower: 568: invokevirtual net/minecraft/client/renderer/WorldRenderer.endVertex ()V
         // Corpseflower: 56b: bipush 1
         // Corpseflower: 56c: istore 5
         // Corpseflower: targets: block_22, exception -> block_61
      // Corpseflower: block_22:
         // Corpseflower: 56e: bipush 0
         // Corpseflower: 56f: istore 32
         // Corpseflower: targets: block_23
      // Corpseflower: block_23:
         // Corpseflower: 571: iload 32
         // Corpseflower: 573: bipush 4
         // Corpseflower: 574: if_icmpge 858
         // Corpseflower: targets: block_45, block_24
      // Corpseflower: block_24:
         // Corpseflower: 577: bipush 0
         // Corpseflower: 578: istore 33
         // Corpseflower: 57a: bipush 0
         // Corpseflower: 57b: istore 34
         // Corpseflower: 57d: iload 32
         // Corpseflower: 57f: ifne 585
         // Corpseflower: targets: block_26, block_25
      // Corpseflower: block_25:
         // Corpseflower: 582: iinc 34 -1
         // Corpseflower: targets: block_26
      // Corpseflower: block_26:
         // Corpseflower: 585: iload 32
         // Corpseflower: 587: bipush 1
         // Corpseflower: 588: if_icmpne 58e
         // Corpseflower: targets: block_28, block_27
      // Corpseflower: block_27:
         // Corpseflower: 58b: iinc 34 1
         // Corpseflower: targets: block_28
      // Corpseflower: block_28:
         // Corpseflower: 58e: iload 32
         // Corpseflower: 590: bipush 2
         // Corpseflower: 591: if_icmpne 597
         // Corpseflower: targets: block_30, block_29
      // Corpseflower: block_29:
         // Corpseflower: 594: iinc 33 -1
         // Corpseflower: targets: block_30
      // Corpseflower: block_30:
         // Corpseflower: 597: iload 32
         // Corpseflower: 599: bipush 3
         // Corpseflower: 59a: if_icmpne 5a0
         // Corpseflower: targets: block_32, block_31
      // Corpseflower: block_31:
         // Corpseflower: 59d: iinc 33 1
         // Corpseflower: targets: block_32
      // Corpseflower: block_32:
         // Corpseflower: 5a0: aload 3
         // Corpseflower: 5a1: iload 33
         // Corpseflower: 5a3: bipush 0
         // Corpseflower: 5a4: iload 34
         // Corpseflower: 5a6: invokevirtual net/minecraft/util/BlockPos.add (III)Lnet/minecraft/util/BlockPos;
         // Corpseflower: 5a9: astore 35
         // Corpseflower: 5ab: aload 7
         // Corpseflower: 5ad: bipush 1
         // Corpseflower: 5ae: aaload
         // Corpseflower: 5af: astore 36
         // Corpseflower: 5b1: aload 4
         // Corpseflower: 5b3: aload 36
         // Corpseflower: 5b5: invokevirtual net/minecraft/client/renderer/WorldRenderer.setSprite (Lnet/minecraft/client/renderer/texture/TextureAtlasSprite;)V
         // Corpseflower: 5b8: aload 15
         // Corpseflower: 5ba: iload 32
         // Corpseflower: 5bc: baload
         // Corpseflower: 5bd: ifeq 852
         // Corpseflower: targets: block_44, block_33, exception -> block_59
      // Corpseflower: block_33:
         // Corpseflower: 5c0: iload 32
         // Corpseflower: 5c2: ifne 5ea
         // Corpseflower: targets: block_35, block_34
      // Corpseflower: block_34:
         // Corpseflower: 5c5: fload 21
         // Corpseflower: 5c7: fstore 37
         // Corpseflower: 5c9: fload 24
         // Corpseflower: 5cb: fstore 38
         // Corpseflower: 5cd: dload 25
         // Corpseflower: 5cf: dstore 39
         // Corpseflower: 5d1: dload 25
         // Corpseflower: 5d3: dconst_1
         // Corpseflower: 5d4: dadd
         // Corpseflower: 5d5: dstore 43
         // Corpseflower: 5d7: dload 29
         // Corpseflower: 5d9: ldc2_w 0.0010000000474974513
         // Corpseflower: 5dc: dadd
         // Corpseflower: 5dd: dstore 41
         // Corpseflower: 5df: dload 29
         // Corpseflower: 5e1: ldc2_w 0.0010000000474974513
         // Corpseflower: 5e4: dadd
         // Corpseflower: 5e5: dstore 45
         // Corpseflower: targets: block_40
      // Corpseflower: block_35:
         // Corpseflower: 5ea: iload 32
         // Corpseflower: 5ec: bipush 1
         // Corpseflower: 5ed: if_icmpne 619
         // Corpseflower: targets: block_37, block_36
      // Corpseflower: block_36:
         // Corpseflower: 5f0: fload 23
         // Corpseflower: 5f2: fstore 37
         // Corpseflower: 5f4: fload 22
         // Corpseflower: 5f6: fstore 38
         // Corpseflower: 5f8: dload 25
         // Corpseflower: 5fa: dconst_1
         // Corpseflower: 5fb: dadd
         // Corpseflower: 5fc: dstore 39
         // Corpseflower: 5fe: dload 25
         // Corpseflower: 600: dstore 43
         // Corpseflower: 602: dload 29
         // Corpseflower: 604: dconst_1
         // Corpseflower: 605: dadd
         // Corpseflower: 606: ldc2_w 0.0010000000474974513
         // Corpseflower: 609: dsub
         // Corpseflower: 60a: dstore 41
         // Corpseflower: 60c: dload 29
         // Corpseflower: 60e: dconst_1
         // Corpseflower: 60f: dadd
         // Corpseflower: 610: ldc2_w 0.0010000000474974513
         // Corpseflower: 613: dsub
         // Corpseflower: 614: dstore 45
         // Corpseflower: targets: block_40
      // Corpseflower: block_37:
         // Corpseflower: 619: iload 32
         // Corpseflower: 61b: bipush 2
         // Corpseflower: 61c: if_icmpne 644
         // Corpseflower: targets: block_39, block_38
      // Corpseflower: block_38:
         // Corpseflower: 61f: fload 22
         // Corpseflower: 621: fstore 37
         // Corpseflower: 623: fload 21
         // Corpseflower: 625: fstore 38
         // Corpseflower: 627: dload 25
         // Corpseflower: 629: ldc2_w 0.0010000000474974513
         // Corpseflower: 62c: dadd
         // Corpseflower: 62d: dstore 39
         // Corpseflower: 62f: dload 25
         // Corpseflower: 631: ldc2_w 0.0010000000474974513
         // Corpseflower: 634: dadd
         // Corpseflower: 635: dstore 43
         // Corpseflower: 637: dload 29
         // Corpseflower: 639: dconst_1
         // Corpseflower: 63a: dadd
         // Corpseflower: 63b: dstore 41
         // Corpseflower: 63d: dload 29
         // Corpseflower: 63f: dstore 45
         // Corpseflower: targets: block_40
      // Corpseflower: block_39:
         // Corpseflower: 644: fload 24
         // Corpseflower: 646: fstore 37
         // Corpseflower: 648: fload 23
         // Corpseflower: 64a: fstore 38
         // Corpseflower: 64c: dload 25
         // Corpseflower: 64e: dconst_1
         // Corpseflower: 64f: dadd
         // Corpseflower: 650: ldc2_w 0.0010000000474974513
         // Corpseflower: 653: dsub
         // Corpseflower: 654: dstore 39
         // Corpseflower: 656: dload 25
         // Corpseflower: 658: dconst_1
         // Corpseflower: 659: dadd
         // Corpseflower: 65a: ldc2_w 0.0010000000474974513
         // Corpseflower: 65d: dsub
         // Corpseflower: 65e: dstore 43
         // Corpseflower: 660: dload 29
         // Corpseflower: 662: dstore 41
         // Corpseflower: 664: dload 29
         // Corpseflower: 666: dconst_1
         // Corpseflower: 667: dadd
         // Corpseflower: 668: dstore 45
         // Corpseflower: targets: block_40
      // Corpseflower: block_40:
         // Corpseflower: 66a: bipush 1
         // Corpseflower: 66b: istore 5
         // Corpseflower: 66d: aload 36
         // Corpseflower: 66f: dconst_0
         // Corpseflower: 670: invokevirtual net/minecraft/client/renderer/texture/TextureAtlasSprite.getInterpolatedU (D)F
         // Corpseflower: 673: fstore 47
         // Corpseflower: 675: aload 36
         // Corpseflower: 677: ldc2_w 8.0
         // Corpseflower: 67a: invokevirtual net/minecraft/client/renderer/texture/TextureAtlasSprite.getInterpolatedU (D)F
         // Corpseflower: 67d: fstore 48
         // Corpseflower: 67f: aload 36
         // Corpseflower: 681: fconst_1
         // Corpseflower: 682: fload 37
         // Corpseflower: 684: fsub
         // Corpseflower: 685: ldc 16.0
         // Corpseflower: 687: fmul
         // Corpseflower: 688: ldc 0.5
         // Corpseflower: 68a: fmul
         // Corpseflower: 68b: f2d
         // Corpseflower: 68c: invokevirtual net/minecraft/client/renderer/texture/TextureAtlasSprite.getInterpolatedV (D)F
         // Corpseflower: 68f: fstore 49
         // Corpseflower: 691: aload 36
         // Corpseflower: 693: fconst_1
         // Corpseflower: 694: fload 38
         // Corpseflower: 696: fsub
         // Corpseflower: 697: ldc 16.0
         // Corpseflower: 699: fmul
         // Corpseflower: 69a: ldc 0.5
         // Corpseflower: 69c: fmul
         // Corpseflower: 69d: f2d
         // Corpseflower: 69e: invokevirtual net/minecraft/client/renderer/texture/TextureAtlasSprite.getInterpolatedV (D)F
         // Corpseflower: 6a1: fstore 50
         // Corpseflower: 6a3: aload 36
         // Corpseflower: 6a5: ldc2_w 8.0
         // Corpseflower: 6a8: invokevirtual net/minecraft/client/renderer/texture/TextureAtlasSprite.getInterpolatedV (D)F
         // Corpseflower: 6ab: fstore 51
         // Corpseflower: 6ad: aload 6
         // Corpseflower: 6af: aload 1
         // Corpseflower: 6b0: aload 35
         // Corpseflower: 6b2: invokevirtual net/minecraft/block/BlockLiquid.getMixedBrightnessForBlock (Lnet/minecraft/world/IBlockAccess;Lnet/minecraft/util/BlockPos;)I
         // Corpseflower: 6b5: istore 52
         // Corpseflower: 6b7: iload 52
         // Corpseflower: 6b9: bipush 16
         // Corpseflower: 6bb: ishr
         // Corpseflower: 6bc: ldc 65535
         // Corpseflower: 6be: iand
         // Corpseflower: 6bf: istore 53
         // Corpseflower: 6c1: iload 52
         // Corpseflower: 6c3: ldc 65535
         // Corpseflower: 6c5: iand
         // Corpseflower: 6c6: istore 54
         // Corpseflower: 6c8: iload 32
         // Corpseflower: 6ca: bipush 2
         // Corpseflower: 6cb: if_icmpge 6d7
         // Corpseflower: targets: block_42, block_41, exception -> block_62
      // Corpseflower: block_41:
         // Corpseflower: 6ce: getstatic net/minecraft/util/EnumFacing.NORTH Lnet/minecraft/util/EnumFacing;
         // Corpseflower: 6d1: invokestatic net/minecraft/client/renderer/block/model/FaceBakery.getFaceBrightness (Lnet/minecraft/util/EnumFacing;)F
         // Corpseflower: targets: block_43, exception -> block_62
      // Corpseflower: block_42:
         // Corpseflower: 6d7: getstatic net/minecraft/util/EnumFacing.WEST Lnet/minecraft/util/EnumFacing;
         // Corpseflower: 6da: invokestatic net/minecraft/client/renderer/block/model/FaceBakery.getFaceBrightness (Lnet/minecraft/util/EnumFacing;)F
         // Corpseflower: targets: block_43, exception -> block_62
      // Corpseflower: block_43:
         // Corpseflower: 6dd: fstore 55
         // Corpseflower: 6df: fconst_1
         // Corpseflower: 6e0: fload 55
         // Corpseflower: 6e2: fmul
         // Corpseflower: 6e3: fload 10
         // Corpseflower: 6e5: fmul
         // Corpseflower: 6e6: fstore 56
         // Corpseflower: 6e8: fconst_1
         // Corpseflower: 6e9: fload 55
         // Corpseflower: 6eb: fmul
         // Corpseflower: 6ec: fload 11
         // Corpseflower: 6ee: fmul
         // Corpseflower: 6ef: fstore 57
         // Corpseflower: 6f1: fconst_1
         // Corpseflower: 6f2: fload 55
         // Corpseflower: 6f4: fmul
         // Corpseflower: 6f5: fload 12
         // Corpseflower: 6f7: fmul
         // Corpseflower: 6f8: fstore 58
         // Corpseflower: 6fa: aload 4
         // Corpseflower: 6fc: dload 39
         // Corpseflower: 6fe: dload 27
         // Corpseflower: 700: fload 37
         // Corpseflower: 702: f2d
         // Corpseflower: 703: dadd
         // Corpseflower: 704: dload 41
         // Corpseflower: 706: invokevirtual net/minecraft/client/renderer/WorldRenderer.pos (DDD)Lnet/minecraft/client/renderer/WorldRenderer;
         // Corpseflower: 709: fload 56
         // Corpseflower: 70b: fload 57
         // Corpseflower: 70d: fload 58
         // Corpseflower: 70f: fconst_1
         // Corpseflower: 710: invokevirtual net/minecraft/client/renderer/WorldRenderer.color (FFFF)Lnet/minecraft/client/renderer/WorldRenderer;
         // Corpseflower: 713: fload 47
         // Corpseflower: 715: f2d
         // Corpseflower: 716: fload 49
         // Corpseflower: 718: f2d
         // Corpseflower: 719: invokevirtual net/minecraft/client/renderer/WorldRenderer.tex (DD)Lnet/minecraft/client/renderer/WorldRenderer;
         // Corpseflower: 71c: iload 53
         // Corpseflower: 71e: iload 54
         // Corpseflower: 720: invokevirtual net/minecraft/client/renderer/WorldRenderer.lightmap (II)Lnet/minecraft/client/renderer/WorldRenderer;
         // Corpseflower: 723: invokevirtual net/minecraft/client/renderer/WorldRenderer.endVertex ()V
         // Corpseflower: 726: aload 4
         // Corpseflower: 728: dload 43
         // Corpseflower: 72a: dload 27
         // Corpseflower: 72c: fload 38
         // Corpseflower: 72e: f2d
         // Corpseflower: 72f: dadd
         // Corpseflower: 730: dload 45
         // Corpseflower: 732: invokevirtual net/minecraft/client/renderer/WorldRenderer.pos (DDD)Lnet/minecraft/client/renderer/WorldRenderer;
         // Corpseflower: 735: fload 56
         // Corpseflower: 737: fload 57
         // Corpseflower: 739: fload 58
         // Corpseflower: 73b: fconst_1
         // Corpseflower: 73c: invokevirtual net/minecraft/client/renderer/WorldRenderer.color (FFFF)Lnet/minecraft/client/renderer/WorldRenderer;
         // Corpseflower: 73f: fload 48
         // Corpseflower: 741: f2d
         // Corpseflower: 742: fload 50
         // Corpseflower: 744: f2d
         // Corpseflower: 745: invokevirtual net/minecraft/client/renderer/WorldRenderer.tex (DD)Lnet/minecraft/client/renderer/WorldRenderer;
         // Corpseflower: 748: iload 53
         // Corpseflower: 74a: iload 54
         // Corpseflower: 74c: invokevirtual net/minecraft/client/renderer/WorldRenderer.lightmap (II)Lnet/minecraft/client/renderer/WorldRenderer;
         // Corpseflower: 74f: invokevirtual net/minecraft/client/renderer/WorldRenderer.endVertex ()V
         // Corpseflower: 752: aload 4
         // Corpseflower: 754: dload 43
         // Corpseflower: 756: dload 27
         // Corpseflower: 758: dconst_0
         // Corpseflower: 759: dadd
         // Corpseflower: 75a: dload 45
         // Corpseflower: 75c: invokevirtual net/minecraft/client/renderer/WorldRenderer.pos (DDD)Lnet/minecraft/client/renderer/WorldRenderer;
         // Corpseflower: 75f: fload 56
         // Corpseflower: 761: fload 57
         // Corpseflower: 763: fload 58
         // Corpseflower: 765: fconst_1
         // Corpseflower: 766: invokevirtual net/minecraft/client/renderer/WorldRenderer.color (FFFF)Lnet/minecraft/client/renderer/WorldRenderer;
         // Corpseflower: 769: fload 48
         // Corpseflower: 76b: f2d
         // Corpseflower: 76c: fload 51
         // Corpseflower: 76e: f2d
         // Corpseflower: 76f: invokevirtual net/minecraft/client/renderer/WorldRenderer.tex (DD)Lnet/minecraft/client/renderer/WorldRenderer;
         // Corpseflower: 772: iload 53
         // Corpseflower: 774: iload 54
         // Corpseflower: 776: invokevirtual net/minecraft/client/renderer/WorldRenderer.lightmap (II)Lnet/minecraft/client/renderer/WorldRenderer;
         // Corpseflower: 779: invokevirtual net/minecraft/client/renderer/WorldRenderer.endVertex ()V
         // Corpseflower: 77c: aload 4
         // Corpseflower: 77e: dload 39
         // Corpseflower: 780: dload 27
         // Corpseflower: 782: dconst_0
         // Corpseflower: 783: dadd
         // Corpseflower: 784: dload 41
         // Corpseflower: 786: invokevirtual net/minecraft/client/renderer/WorldRenderer.pos (DDD)Lnet/minecraft/client/renderer/WorldRenderer;
         // Corpseflower: 789: fload 56
         // Corpseflower: 78b: fload 57
         // Corpseflower: 78d: fload 58
         // Corpseflower: 78f: fconst_1
         // Corpseflower: 790: invokevirtual net/minecraft/client/renderer/WorldRenderer.color (FFFF)Lnet/minecraft/client/renderer/WorldRenderer;
         // Corpseflower: 793: fload 47
         // Corpseflower: 795: f2d
         // Corpseflower: 796: fload 51
         // Corpseflower: 798: f2d
         // Corpseflower: 799: invokevirtual net/minecraft/client/renderer/WorldRenderer.tex (DD)Lnet/minecraft/client/renderer/WorldRenderer;
         // Corpseflower: 79c: iload 53
         // Corpseflower: 79e: iload 54
         // Corpseflower: 7a0: invokevirtual net/minecraft/client/renderer/WorldRenderer.lightmap (II)Lnet/minecraft/client/renderer/WorldRenderer;
         // Corpseflower: 7a3: invokevirtual net/minecraft/client/renderer/WorldRenderer.endVertex ()V
         // Corpseflower: 7a6: aload 4
         // Corpseflower: 7a8: dload 39
         // Corpseflower: 7aa: dload 27
         // Corpseflower: 7ac: dconst_0
         // Corpseflower: 7ad: dadd
         // Corpseflower: 7ae: dload 41
         // Corpseflower: 7b0: invokevirtual net/minecraft/client/renderer/WorldRenderer.pos (DDD)Lnet/minecraft/client/renderer/WorldRenderer;
         // Corpseflower: 7b3: fload 56
         // Corpseflower: 7b5: fload 57
         // Corpseflower: 7b7: fload 58
         // Corpseflower: 7b9: fconst_1
         // Corpseflower: 7ba: invokevirtual net/minecraft/client/renderer/WorldRenderer.color (FFFF)Lnet/minecraft/client/renderer/WorldRenderer;
         // Corpseflower: 7bd: fload 47
         // Corpseflower: 7bf: f2d
         // Corpseflower: 7c0: fload 51
         // Corpseflower: 7c2: f2d
         // Corpseflower: 7c3: invokevirtual net/minecraft/client/renderer/WorldRenderer.tex (DD)Lnet/minecraft/client/renderer/WorldRenderer;
         // Corpseflower: 7c6: iload 53
         // Corpseflower: 7c8: iload 54
         // Corpseflower: 7ca: invokevirtual net/minecraft/client/renderer/WorldRenderer.lightmap (II)Lnet/minecraft/client/renderer/WorldRenderer;
         // Corpseflower: 7cd: invokevirtual net/minecraft/client/renderer/WorldRenderer.endVertex ()V
         // Corpseflower: 7d0: aload 4
         // Corpseflower: 7d2: dload 43
         // Corpseflower: 7d4: dload 27
         // Corpseflower: 7d6: dconst_0
         // Corpseflower: 7d7: dadd
         // Corpseflower: 7d8: dload 45
         // Corpseflower: 7da: invokevirtual net/minecraft/client/renderer/WorldRenderer.pos (DDD)Lnet/minecraft/client/renderer/WorldRenderer;
         // Corpseflower: 7dd: fload 56
         // Corpseflower: 7df: fload 57
         // Corpseflower: 7e1: fload 58
         // Corpseflower: 7e3: fconst_1
         // Corpseflower: 7e4: invokevirtual net/minecraft/client/renderer/WorldRenderer.color (FFFF)Lnet/minecraft/client/renderer/WorldRenderer;
         // Corpseflower: 7e7: fload 48
         // Corpseflower: 7e9: f2d
         // Corpseflower: 7ea: fload 51
         // Corpseflower: 7ec: f2d
         // Corpseflower: 7ed: invokevirtual net/minecraft/client/renderer/WorldRenderer.tex (DD)Lnet/minecraft/client/renderer/WorldRenderer;
         // Corpseflower: 7f0: iload 53
         // Corpseflower: 7f2: iload 54
         // Corpseflower: 7f4: invokevirtual net/minecraft/client/renderer/WorldRenderer.lightmap (II)Lnet/minecraft/client/renderer/WorldRenderer;
         // Corpseflower: 7f7: invokevirtual net/minecraft/client/renderer/WorldRenderer.endVertex ()V
         // Corpseflower: 7fa: aload 4
         // Corpseflower: 7fc: dload 43
         // Corpseflower: 7fe: dload 27
         // Corpseflower: 800: fload 38
         // Corpseflower: 802: f2d
         // Corpseflower: 803: dadd
         // Corpseflower: 804: dload 45
         // Corpseflower: 806: invokevirtual net/minecraft/client/renderer/WorldRenderer.pos (DDD)Lnet/minecraft/client/renderer/WorldRenderer;
         // Corpseflower: 809: fload 56
         // Corpseflower: 80b: fload 57
         // Corpseflower: 80d: fload 58
         // Corpseflower: 80f: fconst_1
         // Corpseflower: 810: invokevirtual net/minecraft/client/renderer/WorldRenderer.color (FFFF)Lnet/minecraft/client/renderer/WorldRenderer;
         // Corpseflower: 813: fload 48
         // Corpseflower: 815: f2d
         // Corpseflower: 816: fload 50
         // Corpseflower: 818: f2d
         // Corpseflower: 819: invokevirtual net/minecraft/client/renderer/WorldRenderer.tex (DD)Lnet/minecraft/client/renderer/WorldRenderer;
         // Corpseflower: 81c: iload 53
         // Corpseflower: 81e: iload 54
         // Corpseflower: 820: invokevirtual net/minecraft/client/renderer/WorldRenderer.lightmap (II)Lnet/minecraft/client/renderer/WorldRenderer;
         // Corpseflower: 823: invokevirtual net/minecraft/client/renderer/WorldRenderer.endVertex ()V
         // Corpseflower: 826: aload 4
         // Corpseflower: 828: dload 39
         // Corpseflower: 82a: dload 27
         // Corpseflower: 82c: fload 37
         // Corpseflower: 82e: f2d
         // Corpseflower: 82f: dadd
         // Corpseflower: 830: dload 41
         // Corpseflower: 832: invokevirtual net/minecraft/client/renderer/WorldRenderer.pos (DDD)Lnet/minecraft/client/renderer/WorldRenderer;
         // Corpseflower: 835: fload 56
         // Corpseflower: 837: fload 57
         // Corpseflower: 839: fload 58
         // Corpseflower: 83b: fconst_1
         // Corpseflower: 83c: invokevirtual net/minecraft/client/renderer/WorldRenderer.color (FFFF)Lnet/minecraft/client/renderer/WorldRenderer;
         // Corpseflower: 83f: fload 47
         // Corpseflower: 841: f2d
         // Corpseflower: 842: fload 49
         // Corpseflower: 844: f2d
         // Corpseflower: 845: invokevirtual net/minecraft/client/renderer/WorldRenderer.tex (DD)Lnet/minecraft/client/renderer/WorldRenderer;
         // Corpseflower: 848: iload 53
         // Corpseflower: 84a: iload 54
         // Corpseflower: 84c: invokevirtual net/minecraft/client/renderer/WorldRenderer.lightmap (II)Lnet/minecraft/client/renderer/WorldRenderer;
         // Corpseflower: 84f: invokevirtual net/minecraft/client/renderer/WorldRenderer.endVertex ()V
         // Corpseflower: targets: block_44, exception -> block_62
      // Corpseflower: block_44:
         // Corpseflower: 852: iinc 32 1
         // Corpseflower: targets: block_23
      // Corpseflower: block_45:
         // Corpseflower: 858: aload 4
         // Corpseflower: 85a: aconst_null
         // Corpseflower: 85b: checkcast net/minecraft/client/renderer/texture/TextureAtlasSprite
         // Corpseflower: 85e: invokevirtual net/minecraft/client/renderer/WorldRenderer.setSprite (Lnet/minecraft/client/renderer/texture/TextureAtlasSprite;)V
         // Corpseflower: 861: iload 5
         // Corpseflower: 863: istore 32
         // Corpseflower: 865: iload 32
         // Corpseflower: 867: istore 33
         // Corpseflower: targets: block_46, exception -> block_57
      // Corpseflower: block_46:
         // Corpseflower: 869: invokestatic net/minecraft/src/Config.isShaders ()Z
         // Corpseflower: 86c: ifeq 874
         // Corpseflower: targets: block_48, block_47
      // Corpseflower: block_47:
         // Corpseflower: 86f: aload 4
         // Corpseflower: 871: invokestatic net/optifine/shaders/SVertexBuilder.popEntity (Lnet/minecraft/client/renderer/WorldRenderer;)V
         // Corpseflower: targets: block_48
      // Corpseflower: block_48:
         // Corpseflower: 874: iload 33
         // Corpseflower: 876: ireturn
         // Corpseflower: targets: exit
      // Corpseflower: block_49:
         // Corpseflower: 877: invokestatic net/minecraft/src/Config.isShaders ()Z
         // Corpseflower: 87a: ifeq 895
         // Corpseflower: targets: block_67, block_50
      // Corpseflower: block_50:
         // Corpseflower: 87d: aload 4
         // Corpseflower: 87f: invokestatic net/optifine/shaders/SVertexBuilder.popEntity (Lnet/minecraft/client/renderer/WorldRenderer;)V
         // Corpseflower: targets: block_67
      // Corpseflower: block_53:
         // Corpseflower: 88d: aload 4
         // Corpseflower: 88f: invokestatic net/optifine/shaders/SVertexBuilder.popEntity (Lnet/minecraft/client/renderer/WorldRenderer;)V
         // Corpseflower: targets: block_66
      // Corpseflower: block_54:
         // Corpseflower: 892: aload 59
         // Corpseflower: 894: athrow
         // Corpseflower: targets: exit
      // Corpseflower: block_55:
         // Corpseflower: 895: bipush 0
         // Corpseflower: 896: ireturn
         // Corpseflower: targets: exit
      // Corpseflower: block_57:
         // Corpseflower: 885: astore 59
         // Corpseflower: 887: invokestatic net/minecraft/src/Config.isShaders ()Z
         // Corpseflower: 88a: ifeq 892
         // Corpseflower: targets: block_66, block_65
      // Corpseflower: block_58:
         // Corpseflower: 0: astore 59
         // Corpseflower: 0: invokestatic net/minecraft/src/Config.isShaders ()Z
         // Corpseflower: 0: ifeq 8
         // Corpseflower: targets: block_66, block_65
      // Corpseflower: block_59:
         // Corpseflower: 0: astore 59
         // Corpseflower: 0: invokestatic net/minecraft/src/Config.isShaders ()Z
         // Corpseflower: 0: ifeq 8
         // Corpseflower: targets: block_66, block_65
      // Corpseflower: block_60:
         // Corpseflower: 0: astore 59
         // Corpseflower: 0: invokestatic net/minecraft/src/Config.isShaders ()Z
         // Corpseflower: 0: ifeq 8
         // Corpseflower: targets: block_66, block_65
      // Corpseflower: block_61:
         // Corpseflower: 0: astore 59
         // Corpseflower: 0: invokestatic net/minecraft/src/Config.isShaders ()Z
         // Corpseflower: 0: ifeq 8
         // Corpseflower: targets: block_66, block_65
      // Corpseflower: block_62:
         // Corpseflower: 0: astore 59
         // Corpseflower: 0: invokestatic net/minecraft/src/Config.isShaders ()Z
         // Corpseflower: 0: ifeq 8
         // Corpseflower: targets: block_66, block_65
      // Corpseflower: block_63:
         // Corpseflower: 0: nop
         // Corpseflower: 0: nop
         // Corpseflower: 0: nop
         // Corpseflower: 0: nop
         // Corpseflower: 0: iload 66
         // Corpseflower: 0: lookupswitch -5 3 0 -4 1 -3 2 -2
         // Corpseflower: targets: block_64, block_53, block_54, block_55
      // Corpseflower: block_64:
         // Corpseflower: 0: nop
         // Corpseflower: targets: block_65
      // Corpseflower: block_65:
         // Corpseflower: 0: iconst_0
         // Corpseflower: 0: istore 66
         // Corpseflower: targets: block_63
      // Corpseflower: block_66:
         // Corpseflower: 0: iconst_1
         // Corpseflower: 0: istore 66
         // Corpseflower: targets: block_63
      // Corpseflower: block_67:
         // Corpseflower: 0: iconst_2
         // Corpseflower: 0: istore 66
         // Corpseflower: targets: block_63
      throw new IllegalStateException("Corpseflower linearized fallback");
   }

   private float getFluidHeight(IBlockAccess var1, BlockPos var2, Material var3) {
      int var4 = 0;
      float var5 = 0.0F;

      for (int var6 = 0; var6 < 4; var6++) {
         BlockPos var7 = var2.add(-(var6 & 1), 0, -(var6 >> 1 & 1));
         if (var1.getBlockState(var7.up()).getBlock().getMaterial() == var3) {
            return 1.0F;
         }

         IBlockState var8 = var1.getBlockState(var7);
         Material var9 = var8.getBlock().getMaterial();
         if (var9 != var3) {
            if (!var9.isSolid()) {
               var5++;
               var4++;
            }
         } else {
            int var10 = var8.getValue(BlockLiquid.LEVEL);
            if (var10 >= 8 || var10 == 0) {
               var5 += BlockLiquid.getLiquidHeightPercent(var10) * 10.0F;
               var4 += 10;
            }

            var5 += BlockLiquid.getLiquidHeightPercent(var10);
            var4++;
         }
      }

      return 1.0F - var5 / var4;
   }
}
