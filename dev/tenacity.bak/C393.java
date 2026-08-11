package dev.tenacity;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;
import net.minecraft.client.gui.ScaledResolution;

public class C393 implements C389 {
    private final List<C353> f2461 = new ArrayList<>();
    private C359<Integer, Integer> f2462 = C359.of(0, 0);
    private final List<C177> f2463 = new ArrayList<>();
    private final List<C177> f2464 = new ArrayList<>();
    private static final int f2465 = 2;
    private static final int f2466 = 4;

    public C393() {
        this.f2461.add(new C353(1, C179.of(297, 301)));
        this.f2461.add(new C353(2, C179.of(303, 310)));
        this.f2461.add(new C353(3, C179.of(748, 781)));
        this.f2461.add(new C353(4, C179.of(227, 283)));
        this.f2461.add(new C353(5, C179.of(251, 302)));
        this.f2461.add(new C353(6, C179.of(253, 228)));
        this.f2461.add(new C353(7, C179.of(419, 476)));
        this.f2461.add(new C353(8, C179.of(564, 626)));
    }

    public void render() {
        ScaledResolution var1 = new ScaledResolution(mc);
        if (this.f2463.size() < 6) {
            this.f2463.add(new C177(var1, this.m2473()));
        }

        this.f2463.sort(Comparator.<C177>comparingDouble(par0 -> {
            C353 var1x = par0.getParticleImage();
            return var1x.getDimensions().getFirst() + var1x.getDimensions().getSecond();
        }).reversed());

        for (C177 var3 : this.f2463) {
            var3.setX(var3.getInitialX() - var3.getTicks() * 20.0F);
            var3.setY(var3.getInitialY() + var3.getTicks() * (var3.getTicks() * var3.getSpeed() / 7.0F));
            var3.draw();
            float var4 = var3.getParticleImage().getDimensions().getSecond().intValue() / 2.0F;
            float var5 = var3.getParticleImage().getDimensions().getFirst().intValue() / 2.0F;
            if (var3.getX() + var5 < 0.0F
                || var3.getY() > var1.getScaledHeight()
                || var3.getX() > var1.getScaledWidth()) {
                this.f2464.add(var3);
                if (var3.getParticleImage().getParticleType().equals(C221.BIG)) {
                    this.f2462.computeSecond(par0 -> Math.max(0, par0 - 1));
                } else {
                    this.f2462.computeFirst(par0 -> Math.max(0, par0 - 1));
                }
            }

            var3.setTicks(var3.getTicks() + 0.03F);
        }

        if (this.f2464.size() > 0) {
            this.f2463.removeAll(this.f2464);
            this.f2464.clear();
        }
    }

    private C353 m2473() {
        C221 var1 = this.m2474();
        List var2 = this.f2461
            .stream()
            .filter(par1 -> par1.getParticleType().equals(var1))
            .collect(Collectors.toList());
        return (C353)var2.get((int)(new Random().nextFloat() * (var2.size() - 1)));
    }

    private C221 m2474() {
        if (this.f2462.getFirst() == 0 && this.f2462.getSecond() == 0) {
            this.f2462.computeSecond(par0 -> par0 + 1);
            return C221.BIG;
        } else if (this.f2462.getFirst() < 4) {
            this.f2462.computeFirst(par0 -> par0 + 1);
            return C221.SMALL;
        } else if (this.f2462.getSecond() < 2) {
            this.f2462.computeSecond(par0 -> par0 + 1);
            return C221.BIG;
        } else {
            System.out.println(this.f2462);
            throw new RuntimeException("pranked gg.");
        }
    }
}
