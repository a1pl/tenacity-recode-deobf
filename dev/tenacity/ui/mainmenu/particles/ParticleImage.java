package dev.tenacity.ui.mainmenu.particles;

import dev.tenacity.utils.tuples.Pair;
import lombok.Getter;
import net.minecraft.util.ResourceLocation;

/**
 * @author cedo
 * @since 05/23/2022
 */
@Getter
public class ParticleImage {
    private final Pair<Integer, Integer> dimensions;
    private final ResourceLocation location;
    private final ParticleType particleType;

    public ParticleImage(int particleNumber, Pair<Integer, Integer> dimensions) {
        this.dimensions = dimensions;
        particleType = dimensions.getFirst() > 350 ? ParticleType.BIG : ParticleType.SMALL;
        location = new ResourceLocation("Tenacity/MainMenu/particles" + particleNumber + ".png");
    }


    // Explicit accessors added because Lombok's class-level @Getter/@Setter proved
    // unreliable in this project's full compilation (see Client.java for the first case).
    public ResourceLocation getLocation() { return location; }
    public ParticleType getParticleType() { return particleType; }
}
