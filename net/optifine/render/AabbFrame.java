package net.optifine.render;

import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.client.renderer.culling.ICamera;
import net.minecraft.util.AxisAlignedBB;

public class AabbFrame extends AxisAlignedBB {
    private int frameCount = -1;
    private boolean inFrustumFully = false;

    public AabbFrame(double par0, double par1, double par2, double par3, double par4, double par5) {
        super(par0, par2, par4, par3, par4, par5);
    }

    public boolean isBoundingBoxInFrustumFully(ICamera par0, int par1) {
        if (this.frameCount != par1) {
            this.inFrustumFully = par0 instanceof Frustum
                ? ((Frustum)par0).isBoxInFrustumFully(this.minX, this.minY, this.minZ, this.maxX, this.maxY, this.maxZ)
                : false;
            this.frameCount = par1;
        }

        return this.inFrustumFully;
    }
}
