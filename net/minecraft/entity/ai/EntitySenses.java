package net.minecraft.entity.ai;

import com.google.common.collect.Lists;
import java.util.List;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;

public class EntitySenses {
    EntityLiving entityObj;
    List<Entity> seenEntities = Lists.newArrayList();
    List<Entity> unseenEntities = Lists.newArrayList();

    public EntitySenses(EntityLiving par0) {
        this.entityObj = par0;
    }

    public void clearSensingCache() {
        this.seenEntities.clear();
        this.unseenEntities.clear();
    }

    public boolean canSee(Entity par0) {
        if (this.seenEntities.contains(par0)) {
            return true;
        }

        if (this.unseenEntities.contains(par0)) {
            return false;
        }

        this.entityObj.worldObj.theProfiler.startSection("canSee");
        boolean var2 = this.entityObj.canEntityBeSeen(par0);
        this.entityObj.worldObj.theProfiler.endSection();
        if (var2) {
            this.seenEntities.add(par0);
        } else {
            this.unseenEntities.add(par0);
        }

        return var2;
    }
}
