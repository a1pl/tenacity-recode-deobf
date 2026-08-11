package net.optifine.shaders;

import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import net.minecraft.block.Block;
import net.minecraft.block.state.BlockStateBase;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.vertex.VertexFormat;
import net.minecraft.util.BlockPos;
import net.minecraft.world.IBlockAccess;
import org.lwjgl.opengl.GL20;

public class SVertexBuilder {
    int vertexSize;
    int offsetNormal;
    int offsetUV;
    int offsetUVCenter;
    boolean hasNormal;
    boolean hasTangent;
    boolean hasUV;
    boolean hasUVCenter;
    long[] entityData = new long[10];
    int entityDataIndex = 0;

    public SVertexBuilder() {
        this.entityData[this.entityDataIndex] = 0L;
    }

    public static void initVertexBuilder(WorldRenderer par0) {
        par0.sVertexBuilder = new SVertexBuilder();
    }

    public void pushEntity(long par0) {
        this.entityDataIndex++;
        this.entityData[this.entityDataIndex] = par0;
    }

    public void popEntity() {
        this.entityData[this.entityDataIndex] = 0L;
        this.entityDataIndex--;
    }

    public static void pushEntity(IBlockState par0, BlockPos par1, IBlockAccess par2, WorldRenderer par3) {
        Block var4 = par0.getBlock();
        int var5;
        int var6;
        if (par0 instanceof BlockStateBase) {
            BlockStateBase var7 = (BlockStateBase)par0;
            var5 = var7.getBlockId();
            var6 = var7.getMetadata();
        } else {
            var5 = Block.getIdFromBlock(var4);
            var6 = var4.getMetaFromState(par0);
        }

        int var11 = BlockAliases.getBlockAliasId(var5, var6);
        if (var11 >= 0) {
            var5 = var11;
        }

        int var8 = var4.getRenderType();
        int var9 = ((var8 & 65535) << 16) + (var5 & 65535);
        int var10 = var6 & 65535;
        par3.sVertexBuilder.pushEntity(((long)var10 << 32) + var9);
    }

    public static void popEntity(WorldRenderer par0) {
        par0.sVertexBuilder.popEntity();
    }

    public static boolean popEntity(boolean par0, WorldRenderer par1) {
        par1.sVertexBuilder.popEntity();
        return par0;
    }

    public static void endSetVertexFormat(WorldRenderer par0) {
        SVertexBuilder var1 = par0.sVertexBuilder;
        VertexFormat var2 = par0.getVertexFormat();
        var1.vertexSize = var2.getNextOffset() / 4;
        var1.hasNormal = var2.hasNormal();
        var1.hasTangent = var1.hasNormal;
        var1.hasUV = var2.hasUvOffset(0);
        var1.offsetNormal = var1.hasNormal ? var2.getNormalOffset() / 4 : 0;
        var1.offsetUV = var1.hasUV ? var2.getUvOffsetById(0) / 4 : 0;
        var1.offsetUVCenter = 8;
    }

    public static void beginAddVertex(WorldRenderer par0) {
        if (par0.vertexCount == 0) {
            endSetVertexFormat(par0);
        }
    }

    public static void endAddVertex(WorldRenderer par0) {
        SVertexBuilder var1 = par0.sVertexBuilder;
        if (var1.vertexSize == 14) {
            if (par0.drawMode == 7 && par0.vertexCount % 4 == 0) {
                var1.calcNormal(par0, par0.getBufferSize() - 4 * var1.vertexSize);
            }

            long var2 = var1.entityData[var1.entityDataIndex];
            int var4 = par0.getBufferSize() - 14 + 12;
            par0.rawIntBuffer.put(var4, (int)var2);
            par0.rawIntBuffer.put(var4 + 1, (int)(var2 >> 32));
        }
    }

    public static void beginAddVertexData(WorldRenderer par0, int[] par1) {
        if (par0.vertexCount == 0) {
            endSetVertexFormat(par0);
        }

        SVertexBuilder var2 = par0.sVertexBuilder;
        if (var2.vertexSize == 14) {
            long var3 = var2.entityData[var2.entityDataIndex];

            for (byte var5 = 12; var5 + 1 < par1.length; var5 += 14) {
                par1[var5] = (int)var3;
                par1[var5 + 1] = (int)(var3 >> 32);
            }
        }
    }

    public static void beginAddVertexData(WorldRenderer par0, ByteBuffer par1) {
        if (par0.vertexCount == 0) {
            endSetVertexFormat(par0);
        }

        SVertexBuilder var2 = par0.sVertexBuilder;
        if (var2.vertexSize == 14) {
            long var3 = var2.entityData[var2.entityDataIndex];
            int var5 = par1.limit() / 4;

            for (byte var6 = 12; var6 + 1 < var5; var6 += 14) {
                int var7 = (int)var3;
                int var8 = (int)(var3 >> 32);
                par1.putInt(var6 * 4, var7);
                par1.putInt((var6 + 1) * 4, var8);
            }
        }
    }

    public static void endAddVertexData(WorldRenderer par0) {
        SVertexBuilder var1 = par0.sVertexBuilder;
        if (var1.vertexSize == 14 && par0.drawMode == 7 && par0.vertexCount % 4 == 0) {
            var1.calcNormal(par0, par0.getBufferSize() - 4 * var1.vertexSize);
        }
    }

    public void calcNormal(WorldRenderer par0, int par1) {
        FloatBuffer var3 = par0.rawFloatBuffer;
        IntBuffer var4 = par0.rawIntBuffer;
        int var5 = par0.getBufferSize();
        float var6 = var3.get(par1 + 0 * this.vertexSize);
        float var7 = var3.get(par1 + 0 * this.vertexSize + 1);
        float var8 = var3.get(par1 + 0 * this.vertexSize + 2);
        float var9 = var3.get(par1 + 0 * this.vertexSize + this.offsetUV);
        float var10 = var3.get(par1 + 0 * this.vertexSize + this.offsetUV + 1);
        float var11 = var3.get(par1 + 1 * this.vertexSize);
        float var12 = var3.get(par1 + 1 * this.vertexSize + 1);
        float var13 = var3.get(par1 + 1 * this.vertexSize + 2);
        float var14 = var3.get(par1 + 1 * this.vertexSize + this.offsetUV);
        float var15 = var3.get(par1 + 1 * this.vertexSize + this.offsetUV + 1);
        float var16 = var3.get(par1 + 2 * this.vertexSize);
        float var17 = var3.get(par1 + 2 * this.vertexSize + 1);
        float var18 = var3.get(par1 + 2 * this.vertexSize + 2);
        float var19 = var3.get(par1 + 2 * this.vertexSize + this.offsetUV);
        float var20 = var3.get(par1 + 2 * this.vertexSize + this.offsetUV + 1);
        float var21 = var3.get(par1 + 3 * this.vertexSize);
        float var22 = var3.get(par1 + 3 * this.vertexSize + 1);
        float var23 = var3.get(par1 + 3 * this.vertexSize + 2);
        float var24 = var3.get(par1 + 3 * this.vertexSize + this.offsetUV);
        float var25 = var3.get(par1 + 3 * this.vertexSize + this.offsetUV + 1);
        float var26 = var16 - var6;
        float var27 = var17 - var7;
        float var28 = var18 - var8;
        float var29 = var21 - var11;
        float var30 = var22 - var12;
        float var31 = var23 - var13;
        float var32 = var27 * var31 - var30 * var28;
        float var33 = var28 * var29 - var31 * var26;
        float var34 = var26 * var30 - var29 * var27;
        float var35 = var32 * var32 + var33 * var33 + var34 * var34;
        float var36 = var35 != 0.0 ? (float)(1.0 / Math.sqrt(var35)) : 1.0F;
        var32 *= var36;
        var33 *= var36;
        var34 *= var36;
        var26 = var11 - var6;
        var27 = var12 - var7;
        var28 = var13 - var8;
        float var37 = var14 - var9;
        float var38 = var15 - var10;
        var29 = var16 - var6;
        var30 = var17 - var7;
        var31 = var18 - var8;
        float var39 = var19 - var9;
        float var40 = var20 - var10;
        float var41 = var37 * var40 - var39 * var38;
        float var42 = var41 != 0.0F ? 1.0F / var41 : 1.0F;
        float var43 = (var40 * var26 - var38 * var29) * var42;
        float var44 = (var40 * var27 - var38 * var30) * var42;
        float var45 = (var40 * var28 - var38 * var31) * var42;
        float var46 = (var37 * var29 - var39 * var26) * var42;
        float var47 = (var37 * var30 - var39 * var27) * var42;
        float var48 = (var37 * var31 - var39 * var28) * var42;
        var35 = var43 * var43 + var44 * var44 + var45 * var45;
        var36 = var35 != 0.0 ? (float)(1.0 / Math.sqrt(var35)) : 1.0F;
        var43 *= var36;
        var44 *= var36;
        var45 *= var36;
        var35 = var46 * var46 + var47 * var47 + var48 * var48;
        var36 = var35 != 0.0 ? (float)(1.0 / Math.sqrt(var35)) : 1.0F;
        var46 *= var36;
        var47 *= var36;
        var48 *= var36;
        float var49 = var34 * var44 - var33 * var45;
        float var50 = var32 * var45 - var34 * var43;
        float var51 = var33 * var43 - var32 * var44;
        float var52 = var46 * var49 + var47 * var50 + var48 * var51 < 0.0F ? -1.0F : 1.0F;
        int var53 = (int)(var32 * 127.0F) & 0xFF;
        int var54 = (int)(var33 * 127.0F) & 0xFF;
        int var55 = (int)(var34 * 127.0F) & 0xFF;
        int var56 = (var55 << 16) + (var54 << 8) + var53;
        var4.put(par1 + 0 * this.vertexSize + this.offsetNormal, var56);
        var4.put(par1 + 1 * this.vertexSize + this.offsetNormal, var56);
        var4.put(par1 + 2 * this.vertexSize + this.offsetNormal, var56);
        var4.put(par1 + 3 * this.vertexSize + this.offsetNormal, var56);
        int var57 = ((int)(var43 * 32767.0F) & 65535) + (((int)(var44 * 32767.0F) & 65535) << 16);
        int var58 = ((int)(var45 * 32767.0F) & 65535) + (((int)(var52 * 32767.0F) & 65535) << 16);
        var4.put(par1 + 0 * this.vertexSize + 10, var57);
        var4.put(par1 + 0 * this.vertexSize + 10 + 1, var58);
        var4.put(par1 + 1 * this.vertexSize + 10, var57);
        var4.put(par1 + 1 * this.vertexSize + 10 + 1, var58);
        var4.put(par1 + 2 * this.vertexSize + 10, var57);
        var4.put(par1 + 2 * this.vertexSize + 10 + 1, var58);
        var4.put(par1 + 3 * this.vertexSize + 10, var57);
        var4.put(par1 + 3 * this.vertexSize + 10 + 1, var58);
        float var59 = (var9 + var14 + var19 + var24) / 4.0F;
        float var60 = (var10 + var15 + var20 + var25) / 4.0F;
        var3.put(par1 + 0 * this.vertexSize + 8, var59);
        var3.put(par1 + 0 * this.vertexSize + 8 + 1, var60);
        var3.put(par1 + 1 * this.vertexSize + 8, var59);
        var3.put(par1 + 1 * this.vertexSize + 8 + 1, var60);
        var3.put(par1 + 2 * this.vertexSize + 8, var59);
        var3.put(par1 + 2 * this.vertexSize + 8 + 1, var60);
        var3.put(par1 + 3 * this.vertexSize + 8, var59);
        var3.put(par1 + 3 * this.vertexSize + 8 + 1, var60);
    }

    public static void calcNormalChunkLayer(WorldRenderer par0) {
        if (par0.getVertexFormat().hasNormal() && par0.drawMode == 7 && par0.vertexCount % 4 == 0) {
            SVertexBuilder var1 = par0.sVertexBuilder;
            endSetVertexFormat(par0);
            int var2 = par0.vertexCount * var1.vertexSize;

            for (int var3 = 0; var3 < var2; var3 += var1.vertexSize * 4) {
                var1.calcNormal(par0, var3);
            }
        }
    }

    public static void drawArrays(int par0, int par1, int par2, WorldRenderer par3) {
        if (par2 != 0) {
            VertexFormat var4 = par3.getVertexFormat();
            int var5 = var4.getNextOffset();
            if (var5 == 56) {
                ByteBuffer var6 = par3.getByteBuffer();
                ((Buffer)var6).position(32);
                GL20.glVertexAttribPointer(Shaders.midTexCoordAttrib, 2, 5126, false, var5, var6);
                ((Buffer)var6).position(40);
                GL20.glVertexAttribPointer(Shaders.tangentAttrib, 4, 5122, false, var5, var6);
                ((Buffer)var6).position(48);
                GL20.glVertexAttribPointer(Shaders.entityAttrib, 3, 5122, false, var5, var6);
                ((Buffer)var6).position(0);
                GL20.glEnableVertexAttribArray(Shaders.midTexCoordAttrib);
                GL20.glEnableVertexAttribArray(Shaders.tangentAttrib);
                GL20.glEnableVertexAttribArray(Shaders.entityAttrib);
                GlStateManager.glDrawArrays(par0, par1, par2);
                GL20.glDisableVertexAttribArray(Shaders.midTexCoordAttrib);
                GL20.glDisableVertexAttribArray(Shaders.tangentAttrib);
                GL20.glDisableVertexAttribArray(Shaders.entityAttrib);
            } else {
                GlStateManager.glDrawArrays(par0, par1, par2);
            }
        }
    }
}
