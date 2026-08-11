package dev.tenacity.event.impl.game;


import dev.tenacity.event.impl.CancellableEvent;
import net.minecraft.world.World;

public class WorldEvent extends CancellableEvent {
    public final World world;

    public WorldEvent(World par0) {
        this.world = par0;
    }

    public static class Load extends WorldEvent {
        public Load(World par0) {
            super(par0);
        }
    }

    public static class Unload extends WorldEvent {
        public Unload(World par0) {
            super(par0);
        }
    }
}
