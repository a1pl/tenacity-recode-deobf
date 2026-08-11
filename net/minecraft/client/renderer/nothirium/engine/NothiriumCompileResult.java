package net.minecraft.client.renderer.nothirium.engine;

import java.nio.ByteBuffer;
import java.util.BitSet;
import java.util.EnumMap;
import java.util.List;
import java.util.Set;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.EnumWorldBlockLayer;

final class NothiriumCompileResult {
    final long epoch;
    final int generation;
    final int sectionX;
    final int sectionY;
    final int sectionZ;
    final long visibilityBits;
    final EnumMap<EnumWorldBlockLayer, ByteBuffer> layerData;
    final EnumMap<EnumWorldBlockLayer, BitSet> animatedSprites;
    final WorldRenderer.State translucentState;
    final List<TileEntity> tileEntities;
    final Set<TileEntity> forcedTileEntities;

    NothiriumCompileResult(
        long par0,
        int par1,
        int par2,
        int par3,
        int par4,
        long par5,
        EnumMap<EnumWorldBlockLayer, ByteBuffer> par6,
        EnumMap<EnumWorldBlockLayer, BitSet> par7,
        WorldRenderer.State par8,
        List<TileEntity> par9,
        Set<TileEntity> par10
    ) {
        this.epoch = par0;
        this.generation = par2;
        this.sectionX = par3;
        this.sectionY = par4;
        this.sectionZ = (int)par5;
        this.visibilityBits = (long)par6;
        this.layerData = par8;
        this.animatedSprites = par9;
        this.translucentState = par10;
        this.tileEntities = par91;
        this.forcedTileEntities = par101;
    }
}
