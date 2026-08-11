package net.minecraft.client.renderer.block.model;

import net.minecraft.util.EnumFacing;
import org.lwjglx.util.vector.Vector3f;

public class BlockPartRotation {
    public final Vector3f origin;
    public final EnumFacing.Axis axis;
    public final float angle;
    public final boolean rescale;

    public BlockPartRotation(Vector3f par0, EnumFacing.Axis par1, float par2, boolean par3) {
        this.origin = par0;
        this.axis = par1;
        this.angle = par2;
        this.rescale = par3;
    }
}
