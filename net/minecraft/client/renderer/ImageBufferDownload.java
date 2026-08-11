package net.minecraft.client.renderer;

import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.awt.image.DataBufferInt;
import java.awt.image.ImageObserver;

public class ImageBufferDownload implements IImageBuffer {
    private int[] imageData;
    private int imageWidth;
    private int imageHeight;

    @Override
    public BufferedImage parseUserSkin(BufferedImage par0) {
        if (par0 == null) {
            return null;
        }

        this.imageWidth = 64;
        this.imageHeight = 64;
        int var2 = par0.getWidth();
        int var3 = par0.getHeight();

        byte var4;
        for (var4 = 1; this.imageWidth < var2 || this.imageHeight < var3; var4 *= 2) {
            this.imageWidth *= 2;
            this.imageHeight *= 2;
        }

        BufferedImage var5 = new BufferedImage(this.imageWidth, this.imageHeight, 2);
        Graphics var6 = var5.getGraphics();
        var6.drawImage(par0, 0, 0, (ImageObserver)null);
        if (par0.getHeight() == 32 * var4) {
            var6.drawImage(
                var5,
                24 * var4,
                48 * var4,
                20 * var4,
                52 * var4,
                4 * var4,
                16 * var4,
                8 * var4,
                20 * var4,
                (ImageObserver)null
            );
            var6.drawImage(
                var5,
                28 * var4,
                48 * var4,
                24 * var4,
                52 * var4,
                8 * var4,
                16 * var4,
                12 * var4,
                20 * var4,
                (ImageObserver)null
            );
            var6.drawImage(
                var5,
                20 * var4,
                52 * var4,
                16 * var4,
                64 * var4,
                8 * var4,
                20 * var4,
                12 * var4,
                32 * var4,
                (ImageObserver)null
            );
            var6.drawImage(
                var5,
                24 * var4,
                52 * var4,
                20 * var4,
                64 * var4,
                4 * var4,
                20 * var4,
                8 * var4,
                32 * var4,
                (ImageObserver)null
            );
            var6.drawImage(
                var5,
                28 * var4,
                52 * var4,
                24 * var4,
                64 * var4,
                0 * var4,
                20 * var4,
                4 * var4,
                32 * var4,
                (ImageObserver)null
            );
            var6.drawImage(
                var5,
                32 * var4,
                52 * var4,
                28 * var4,
                64 * var4,
                12 * var4,
                20 * var4,
                16 * var4,
                32 * var4,
                (ImageObserver)null
            );
            var6.drawImage(
                var5,
                40 * var4,
                48 * var4,
                36 * var4,
                52 * var4,
                44 * var4,
                16 * var4,
                48 * var4,
                20 * var4,
                (ImageObserver)null
            );
            var6.drawImage(
                var5,
                44 * var4,
                48 * var4,
                40 * var4,
                52 * var4,
                48 * var4,
                16 * var4,
                52 * var4,
                20 * var4,
                (ImageObserver)null
            );
            var6.drawImage(
                var5,
                36 * var4,
                52 * var4,
                32 * var4,
                64 * var4,
                48 * var4,
                20 * var4,
                52 * var4,
                32 * var4,
                (ImageObserver)null
            );
            var6.drawImage(
                var5,
                40 * var4,
                52 * var4,
                36 * var4,
                64 * var4,
                44 * var4,
                20 * var4,
                48 * var4,
                32 * var4,
                (ImageObserver)null
            );
            var6.drawImage(
                var5,
                44 * var4,
                52 * var4,
                40 * var4,
                64 * var4,
                40 * var4,
                20 * var4,
                44 * var4,
                32 * var4,
                (ImageObserver)null
            );
            var6.drawImage(
                var5,
                48 * var4,
                52 * var4,
                44 * var4,
                64 * var4,
                52 * var4,
                20 * var4,
                56 * var4,
                32 * var4,
                (ImageObserver)null
            );
        }

        var6.dispose();
        this.imageData = ((DataBufferInt)var5.getRaster().getDataBuffer()).getData();
        this.setAreaOpaque(0 * var4, 0 * var4, 32 * var4, 16 * var4);
        this.setAreaTransparent(32 * var4, 0 * var4, 64 * var4, 32 * var4);
        this.setAreaOpaque(0 * var4, 16 * var4, 64 * var4, 32 * var4);
        this.setAreaTransparent(0 * var4, 32 * var4, 16 * var4, 48 * var4);
        this.setAreaTransparent(16 * var4, 32 * var4, 40 * var4, 48 * var4);
        this.setAreaTransparent(40 * var4, 32 * var4, 56 * var4, 48 * var4);
        this.setAreaTransparent(0 * var4, 48 * var4, 16 * var4, 64 * var4);
        this.setAreaOpaque(16 * var4, 48 * var4, 48 * var4, 64 * var4);
        this.setAreaTransparent(48 * var4, 48 * var4, 64 * var4, 64 * var4);
        return var5;
    }

    @Override
    public void skinAvailable() {
    }

    private void setAreaTransparent(int par0, int par1, int par2, int par3) {
        if (!this.hasTransparency(par0, par1, par2, par3)) {
            for (int var5 = par0; var5 < par2; var5++) {
                for (int var6 = par1; var6 < par3; var6++) {
                    this.imageData[var5 + var6 * this.imageWidth] = this.imageData[var5 + var6 * this.imageWidth]
                        & 16777215;
                }
            }
        }
    }

    private void setAreaOpaque(int par0, int par1, int par2, int par3) {
        for (int var5 = par0; var5 < par2; var5++) {
            for (int var6 = par1; var6 < par3; var6++) {
                this.imageData[var5 + var6 * this.imageWidth] = this.imageData[var5 + var6 * this.imageWidth]
                    | 0xFF000000;
            }
        }
    }

    private boolean hasTransparency(int par0, int par1, int par2, int par3) {
        for (int var5 = par0; var5 < par2; var5++) {
            for (int var6 = par1; var6 < par3; var6++) {
                int var7 = this.imageData[var5 + var6 * this.imageWidth];
                if ((var7 >> 24 & 0xFF) < 128) {
                    return true;
                }
            }
        }

        return false;
    }
}
