package net.minecraft.client.renderer.culling;

import net.minecraft.util.AxisAlignedBB;

public class Frustum implements ICamera {
    private ClippingHelper clippingHelper;
    private double xPosition;
    private double yPosition;
    private double zPosition;

    public Frustum() {
        this(ClippingHelperImpl.getInstance());
    }

    public Frustum(ClippingHelper par0) {
        this.clippingHelper = par0;
    }

    @Override
    public void setPosition(double par0, double par1, double par2) {
        this.xPosition = par0;
        this.yPosition = par2;
        this.zPosition = par2;
    }

    public boolean isBoxInFrustum(double par0, double par1, double par2, double par3, double par4, double par5) {
        return this.clippingHelper
            .isBoxInFrustum(
                par0 - this.xPosition,
                par2 - this.yPosition,
                par4 - this.zPosition,
                par3 - this.xPosition,
                par4 - this.yPosition,
                par5 - this.zPosition
            );
    }

    @Override
    public boolean isBoundingBoxInFrustum(AxisAlignedBB par0) {
        return this.isBoxInFrustum(par0.minX, par0.minY, par0.minZ, par0.maxX, par0.maxY, par0.maxZ);
    }

    public boolean isBoxInFrustumFully(double par0, double par1, double par2, double par3, double par4, double par5) {
        return this.clippingHelper
            .isBoxInFrustumFully(
                par0 - this.xPosition,
                par2 - this.yPosition,
                par4 - this.zPosition,
                par3 - this.xPosition,
                par4 - this.yPosition,
                par5 - this.zPosition
            );
    }
}
