package net.minecraft.client.renderer.texture;

import com.google.common.collect.Lists;
import com.google.common.collect.Sets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import net.minecraft.client.renderer.StitcherException;
import net.minecraft.util.MathHelper;

public class Stitcher {
    private final int mipmapLevelStitcher;
    private final Set<Stitcher.Holder> setStitchHolders = Sets.newHashSetWithExpectedSize(256);
    private final List<Stitcher.Slot> stitchSlots = Lists.newArrayListWithCapacity(256);
    private int currentWidth;
    private int currentHeight;
    private final int maxWidth;
    private final int maxHeight;
    private final boolean forcePowerOf2;
    private final int maxTileDimension;

    public Stitcher(int par0, int par1, boolean par2, int par3, int par4) {
        this.mipmapLevelStitcher = par4;
        this.maxWidth = par0;
        this.maxHeight = par1;
        this.forcePowerOf2 = par2;
        this.maxTileDimension = par3;
    }

    public int getCurrentWidth() {
        return this.currentWidth;
    }

    public int getCurrentHeight() {
        return this.currentHeight;
    }

    public void addSprite(TextureAtlasSprite par0) {
        Stitcher.Holder var2 = new Stitcher.Holder(par0, this.mipmapLevelStitcher);
        if (this.maxTileDimension > 0) {
            var2.setNewDimension(this.maxTileDimension);
        }

        this.setStitchHolders.add(var2);
    }

    public void doStitch() {
        Stitcher.Holder[] var1 = this.setStitchHolders.toArray(new Stitcher.Holder[this.setStitchHolders.size()]);
        Arrays.sort(var1);

        for (Stitcher.Holder var5 : var1) {
            if (!this.allocateSlot(var5)) {
                String var6 = String.format(
                    "Unable to fit: %s, size: %dx%d, atlas: %dx%d, atlasMax: %dx%d - Maybe try a lower resolution resourcepack?",
                    var5.getAtlasSprite().getIconName(),
                    var5.getAtlasSprite().getIconWidth(),
                    var5.getAtlasSprite().getIconHeight(),
                    this.currentWidth,
                    this.currentHeight,
                    this.maxWidth,
                    this.maxHeight
                );
                throw new StitcherException(var5, var6);
            }
        }

        if (this.forcePowerOf2) {
            this.currentWidth = MathHelper.roundUpToPowerOfTwo(this.currentWidth);
            this.currentHeight = MathHelper.roundUpToPowerOfTwo(this.currentHeight);
        }
    }

    public List<TextureAtlasSprite> getStichSlots() {
        ArrayList var1 = Lists.newArrayList();

        for (Stitcher.Slot var3 : this.stitchSlots) {
            var3.getAllStitchSlots(var1);
        }

        ArrayList var7 = Lists.newArrayList();

        for (Stitcher.Slot var4 : var1) {
            Stitcher.Holder var5 = var4.getStitchHolder();
            TextureAtlasSprite var6 = var5.getAtlasSprite();
            var6.initSprite(
                this.currentWidth, this.currentHeight, var4.getOriginX(), var4.getOriginY(), var5.isRotated()
            );
            var7.add(var6);
        }

        return var7;
    }

    private static int getMipmapDimension(int par0, int par1) {
        return (par0 >> par1) + ((par0 & (1 << par1) - 1) == 0 ? 0 : 1) << par1;
    }

    private boolean allocateSlot(Stitcher.Holder par0) {
        for (int var2 = 0; var2 < this.stitchSlots.size(); var2++) {
            if (this.stitchSlots.get(var2).addSlot(par0)) {
                return true;
            }

            par0.rotate();
            if (this.stitchSlots.get(var2).addSlot(par0)) {
                return true;
            }

            par0.rotate();
        }

        return this.expandAndAllocateSlot(par0);
    }

    private boolean expandAndAllocateSlot(Stitcher.Holder par0) {
        int var2 = Math.min(par0.getWidth(), par0.getHeight());
        boolean var3 = this.currentWidth == 0 && this.currentHeight == 0;
        boolean var4;
        if (this.forcePowerOf2) {
            int var5 = MathHelper.roundUpToPowerOfTwo(this.currentWidth);
            int var6 = MathHelper.roundUpToPowerOfTwo(this.currentHeight);
            int var7 = MathHelper.roundUpToPowerOfTwo(this.currentWidth + var2);
            int var8 = MathHelper.roundUpToPowerOfTwo(this.currentHeight + var2);
            boolean var9 = var7 <= this.maxWidth;
            boolean var10 = var8 <= this.maxHeight;
            if (!var9 && !var10) {
                return false;
            }

            boolean var11 = var5 != var7;
            boolean var12 = var6 != var8;
            if (var11 ^ var12) {
                var4 = !var11;
            } else {
                var4 = var9 && var5 <= var6;
            }
        } else {
            boolean var13 = this.currentWidth + var2 <= this.maxWidth;
            boolean var15 = this.currentHeight + var2 <= this.maxHeight;
            if (!var13 && !var15) {
                return false;
            }

            var4 = var13 && (var3 || this.currentWidth <= this.currentHeight);
        }

        int var14 = Math.max(par0.getWidth(), par0.getHeight());
        if (MathHelper.roundUpToPowerOfTwo((!var4 ? this.currentHeight : this.currentWidth) + var14)
            > (!var4 ? this.maxHeight : this.maxWidth)) {
            return false;
        }

        Stitcher.Slot var16;
        if (var4) {
            if (par0.getWidth() > par0.getHeight()) {
                par0.rotate();
            }

            if (this.currentHeight == 0) {
                this.currentHeight = par0.getHeight();
            }

            var16 = new Stitcher.Slot(this.currentWidth, 0, par0.getWidth(), this.currentHeight);
            this.currentWidth = this.currentWidth + par0.getWidth();
        } else {
            var16 = new Stitcher.Slot(0, this.currentHeight, this.currentWidth, par0.getHeight());
            this.currentHeight = this.currentHeight + par0.getHeight();
        }

        var16.addSlot(par0);
        this.stitchSlots.add(var16);
        return true;
    }

    public static class Holder implements Comparable<Stitcher.Holder> {
        private final TextureAtlasSprite theTexture;
        private final int width;
        private final int height;
        private final int mipmapLevelHolder;
        private boolean rotated;
        private float scaleFactor = 1.0F;

        public Holder(TextureAtlasSprite par0, int par1) {
            this.theTexture = par0;
            this.width = par0.getIconWidth();
            this.height = par0.getIconHeight();
            this.mipmapLevelHolder = par1;
            this.rotated = Stitcher.getMipmapDimension(this.height, par1)
                > Stitcher.getMipmapDimension(this.width, par1);
        }

        public TextureAtlasSprite getAtlasSprite() {
            return this.theTexture;
        }

        public int getWidth() {
            return this.rotated
                ? Stitcher.getMipmapDimension((int)(this.height * this.scaleFactor), this.mipmapLevelHolder)
                : Stitcher.getMipmapDimension((int)(this.width * this.scaleFactor), this.mipmapLevelHolder);
        }

        public int getHeight() {
            return this.rotated
                ? Stitcher.getMipmapDimension((int)(this.width * this.scaleFactor), this.mipmapLevelHolder)
                : Stitcher.getMipmapDimension((int)(this.height * this.scaleFactor), this.mipmapLevelHolder);
        }

        public void rotate() {
            this.rotated = !this.rotated;
        }

        public boolean isRotated() {
            return this.rotated;
        }

        public void setNewDimension(int par0) {
            if (this.width > par0 && this.height > par0) {
                this.scaleFactor = (float)par0 / Math.min(this.width, this.height);
            }
        }

        @Override
        public String toString() {
            return "Holder{width=" + this.width + ", height=" + this.height + '}';
        }

        public int compareTo(Stitcher.Holder par0) {
            int var2;
            if (this.getHeight() == par0.getHeight()) {
                if (this.getWidth() == par0.getWidth()) {
                    if (this.theTexture.getIconName() == null) {
                        return par0.theTexture.getIconName() == null ? 0 : -1;
                    }

                    return this.theTexture.getIconName().compareTo(par0.theTexture.getIconName());
                }

                var2 = this.getWidth() < par0.getWidth() ? 1 : -1;
            } else {
                var2 = this.getHeight() < par0.getHeight() ? 1 : -1;
            }

            return var2;
        }
    }

    public static class Slot {
        private final int originX;
        private final int originY;
        private final int width;
        private final int height;
        private List<Stitcher.Slot> subSlots;
        private Stitcher.Holder holder;

        public Slot(int par0, int par1, int par2, int par3) {
            this.originX = par0;
            this.originY = par1;
            this.width = par2;
            this.height = par3;
        }

        public Stitcher.Holder getStitchHolder() {
            return this.holder;
        }

        public int getOriginX() {
            return this.originX;
        }

        public int getOriginY() {
            return this.originY;
        }

        public boolean addSlot(Stitcher.Holder par0) {
            if (this.holder != null) {
                return false;
            }

            int var2 = par0.getWidth();
            int var3 = par0.getHeight();
            if (var2 <= this.width && var3 <= this.height) {
                if (var2 == this.width && var3 == this.height) {
                    this.holder = par0;
                    return true;
                }

                if (this.subSlots == null) {
                    this.subSlots = Lists.newArrayListWithCapacity(1);
                    this.subSlots.add(new Stitcher.Slot(this.originX, this.originY, var2, var3));
                    int var4 = this.width - var2;
                    int var5 = this.height - var3;
                    if (var5 > 0 && var4 > 0) {
                        int var6 = Math.max(this.height, var4);
                        int var7 = Math.max(this.width, var5);
                        if (var6 >= var7) {
                            this.subSlots.add(new Stitcher.Slot(this.originX, this.originY + var3, var2, var5));
                            this.subSlots.add(new Stitcher.Slot(this.originX + var2, this.originY, var4, this.height));
                        } else {
                            this.subSlots.add(new Stitcher.Slot(this.originX + var2, this.originY, var4, var3));
                            this.subSlots.add(new Stitcher.Slot(this.originX, this.originY + var3, this.width, var5));
                        }
                    } else if (var4 == 0) {
                        this.subSlots.add(new Stitcher.Slot(this.originX, this.originY + var3, var2, var5));
                    } else if (var5 == 0) {
                        this.subSlots.add(new Stitcher.Slot(this.originX + var2, this.originY, var4, var3));
                    }
                }

                for (Stitcher.Slot var9 : this.subSlots) {
                    if (var9.addSlot(par0)) {
                        return true;
                    }
                }

                return false;
            } else {
                return false;
            }
        }

        public void getAllStitchSlots(List<Stitcher.Slot> par0) {
            if (this.holder != null) {
                par0.add(this);
            } else if (this.subSlots != null) {
                for (Stitcher.Slot var3 : this.subSlots) {
                    var3.getAllStitchSlots(par0);
                }
            }
        }

        @Override
        public String toString() {
            return "Slot{originX="
                + this.originX
                + ", originY="
                + this.originY
                + ", width="
                + this.width
                + ", height="
                + this.height
                + ", texture="
                + this.holder
                + ", subSlots="
                + this.subSlots
                + '}';
        }
    }
}
