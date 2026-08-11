package net.minecraft.entity.passive;

import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;

public abstract class EntityAmbientCreature extends EntityLiving implements IAnimals {
    public EntityAmbientCreature(World par0) {
        super(par0);
    }

    @Override
    public boolean allowLeashing() {
        return false;
    }

    @Override
    protected boolean interact(EntityPlayer par0) {
        return false;
    }
}
