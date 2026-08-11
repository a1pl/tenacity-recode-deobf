package dev.tenacity.ui.mainmenu.particles;

import dev.tenacity.utils.Utils;
import dev.tenacity.utils.tuples.Pair;
import dev.tenacity.ui.mainmenu.particles.Particle;
import dev.tenacity.utils.tuples.mutable.MutablePair;
import dev.tenacity.ui.mainmenu.particles.ParticleImage;
import dev.tenacity.ui.mainmenu.particles.ParticleType;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;
import net.minecraft.client.gui.ScaledResolution;

public class ParticleRenderer implements Utils {
    private final List<ParticleImage> f2461 = new ArrayList<>();
    private MutablePair<Integer, Integer> f2462 = MutablePair.of(0, 0);
    private final List<Particle> f2463 = new ArrayList<>();
    private final List<Particle> f2464 = new ArrayList<>();
    private static final int f2465 = 2;
    private static final int f2466 = 4;

    public ParticleRenderer() {
        this.f2461.add(new ParticleImage(1, Pair.of(297, 301)));
        this.f2461.add(new ParticleImage(2, Pair.of(303, 310)));
        this.f2461.add(new ParticleImage(3, Pair.of(748, 781)));
        this.f2461.add(new ParticleImage(4, Pair.of(227, 283)));
        this.f2461.add(new ParticleImage(5, Pair.of(251, 302)));
        this.f2461.add(new ParticleImage(6, Pair.of(253, 228)));
        this.f2461.add(new ParticleImage(7, Pair.of(419, 476)));
        this.f2461.add(new ParticleImage(8, Pair.of(564, 626)));
    }

    public void render() {
        ScaledResolution var1 = new ScaledResolution(mc);
        if (this.f2463.size() < 6) {
            this.f2463.add(new Particle(var1, this.m2473()));
        }

        this.f2463.sort(Comparator.<Particle>comparingDouble(par0 -> {
            ParticleImage var1x = par0.getParticleImage();
            return var1x.getDimensions().getFirst() + var1x.getDimensions().getSecond();
        }).reversed());

        for (Particle var3 : this.f2463) {
            var3.setX(var3.getInitialX() - var3.getTicks() * 20.0F);
            var3.setY(var3.getInitialY() + var3.getTicks() * (var3.getTicks() * var3.getSpeed() / 7.0F));
            var3.draw();
            float var4 = var3.getParticleImage().getDimensions().getSecond().intValue() / 2.0F;
            float var5 = var3.getParticleImage().getDimensions().getFirst().intValue() / 2.0F;
            if (var3.getX() + var5 < 0.0F
                || var3.getY() > var1.getScaledHeight()
                || var3.getX() > var1.getScaledWidth()) {
                this.f2464.add(var3);
                if (var3.getParticleImage().getParticleType().equals(ParticleType.BIG)) {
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

    private ParticleImage m2473() {
        ParticleType var1 = this.m2474();
        List var2 = this.f2461
            .stream()
            .filter(par1 -> par1.getParticleType().equals(var1))
            .collect(Collectors.toList());
        return (ParticleImage)var2.get((int)(new Random().nextFloat() * (var2.size() - 1)));
    }

    private ParticleType m2474() {
        if (this.f2462.getFirst() == 0 && this.f2462.getSecond() == 0) {
            this.f2462.computeSecond(par0 -> par0 + 1);
            return ParticleType.BIG;
        } else if (this.f2462.getFirst() < 4) {
            this.f2462.computeFirst(par0 -> par0 + 1);
            return ParticleType.SMALL;
        } else if (this.f2462.getSecond() < 2) {
            this.f2462.computeSecond(par0 -> par0 + 1);
            return ParticleType.BIG;
        } else {
            System.out.println(this.f2462);
            throw new RuntimeException("pranked gg.");
        }
    }
}
