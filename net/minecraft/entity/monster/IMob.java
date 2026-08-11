package net.minecraft.entity.monster;

import com.google.common.base.Predicate;
import net.minecraft.entity.Entity;
import net.minecraft.entity.passive.IAnimals;

public interface IMob extends IAnimals {
    Predicate<Entity> mobSelector = new Predicate<Entity>() {
        public boolean apply(Entity par0) {
            return par0 instanceof IMob;
        }
    };
    Predicate<Entity> VISIBLE_MOB_SELECTOR = new Predicate<Entity>() {
        public boolean apply(Entity par0) {
            return par0 instanceof IMob && !par0.isInvisible();
        }
    };
}
