package dev.tenacity.utils.animations.impl;

import dev.tenacity.utils.animations.Animation;
import dev.tenacity.utils.animations.Direction;
public class EaseOutQuadAnimation extends Animation {
    public EaseOutQuadAnimation(int par0, double par1) {
        super(par0, par1);
    }

    public EaseOutQuadAnimation(int par0, double par1, Direction par2) {
        super(par0, par1, par2);
    }

    @Override
    protected double getEquation(double par0) {
        return 1.0 - (par0 - 1.0) * (par0 - 1.0);
    }
}
