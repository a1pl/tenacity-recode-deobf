package net.minecraft.client.resources.data;

import com.google.common.collect.Sets;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class AnimationMetadataSection implements IMetadataSection {
    private final List<AnimationFrame> animationFrames;
    private final int frameWidth;
    private final int frameHeight;
    private final int frameTime;
    private final boolean interpolate;

    public AnimationMetadataSection(List<AnimationFrame> par0, int par1, int par2, int par3, boolean par4) {
        this.animationFrames = par0;
        this.frameWidth = par1;
        this.frameHeight = par2;
        this.frameTime = par3;
        this.interpolate = par4;
    }

    public int getFrameHeight() {
        return this.frameHeight;
    }

    public int getFrameWidth() {
        return this.frameWidth;
    }

    public int getFrameCount() {
        return this.animationFrames.size();
    }

    public int getFrameTime() {
        return this.frameTime;
    }

    public boolean isInterpolate() {
        return this.interpolate;
    }

    private AnimationFrame getAnimationFrame(int par0) {
        return this.animationFrames.get(par0);
    }

    public int getFrameTimeSingle(int par0) {
        AnimationFrame var2 = this.getAnimationFrame(par0);
        return var2.hasNoTime() ? this.frameTime : var2.getFrameTime();
    }

    public boolean frameHasTime(int par0) {
        return !this.animationFrames.get(par0).hasNoTime();
    }

    public int getFrameIndex(int par0) {
        return this.animationFrames.get(par0).getFrameIndex();
    }

    public Set<Integer> getFrameIndexSet() {
        HashSet var1 = Sets.newHashSet();

        for (AnimationFrame var3 : this.animationFrames) {
            var1.add(var3.getFrameIndex());
        }

        return var1;
    }
}
