package net.minecraft.entity.ai;

import com.google.common.base.Predicate;
import com.google.common.base.Predicates;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.EntitySelectors;

public class EntityAINearestAttackableTarget<T extends EntityLivingBase> extends EntityAITarget {
   protected final Class<T> targetClass;
   private final int targetChance;
   protected final EntityAINearestAttackableTarget.Sorter theNearestAttackableTargetSorter;
   protected Predicate<? super T> targetEntitySelector;
   protected EntityLivingBase targetEntity;

   public EntityAINearestAttackableTarget(EntityCreature var1, Class<T> var2, boolean var3) {
      this(var1, var2, var3, false);
   }

   public EntityAINearestAttackableTarget(EntityCreature var1, Class<T> var2, boolean var3, boolean var4) {
      this(var1, var2, 10, var3, var4, (Predicate<? super T>)null);
   }

   public EntityAINearestAttackableTarget(EntityCreature var1, Class<T> var2, int var3, boolean var4, boolean var5, final Predicate<? super T> var6) {
      super(var1, var4, var5);
      this.targetClass = var2;
      this.targetChance = var3;
      this.theNearestAttackableTargetSorter = new EntityAINearestAttackableTarget.Sorter(var1);
      this.setMutexBits(1);
      this.targetEntitySelector = new Predicate<T>() {
         public boolean apply(T var1) {
            if (var6 != null && !var6.apply(var1)) {
               return false;
            } else {
               if (var1 instanceof EntityPlayer) {
                  double var2x = EntityAINearestAttackableTarget.this.getTargetDistance();
                  if (var1.isSneaking()) {
                     var2x *= 0.8F;
                  }

                  if (var1.isInvisible()) {
                     float var4x = ((EntityPlayer)var1).getArmorVisibility();
                     if (var4x < 0.1F) {
                        var4x = 0.1F;
                     }

                     var2x *= 0.7F * var4x;
                  }

                  if (var1.getDistanceToEntity(EntityAINearestAttackableTarget.this.taskOwner) > var2x) {
                     return false;
                  }
               }

               return EntityAINearestAttackableTarget.this.isSuitableTarget(var1, false);
            }
         }
      };
   }

   @Override
   public boolean shouldExecute() {
      if (this.targetChance > 0 && this.taskOwner.getRNG().nextInt(this.targetChance) != 0) {
         return false;
      } else {
         double var1 = this.getTargetDistance();
         List var3 = this.taskOwner
            .worldObj
            .getEntitiesWithinAABB(
               this.targetClass,
               this.taskOwner.getEntityBoundingBox().expand(var1, 4.0, var1),
               Predicates.and(this.targetEntitySelector, EntitySelectors.NOT_SPECTATING)
            );
         Collections.sort(var3, this.theNearestAttackableTargetSorter);
         if (var3.isEmpty()) {
            return false;
         } else {
            this.targetEntity = (EntityLivingBase)var3.get(0);
            return true;
         }
      }
   }

   @Override
   public void startExecuting() {
      this.taskOwner.setAttackTarget(this.targetEntity);
      super.startExecuting();
   }

   public static class Sorter implements Comparator<Entity> {
      private final Entity theEntity;

      public Sorter(Entity var1) {
         this.theEntity = var1;
      }

      public int compare(Entity var1, Entity var2) {
         double var3 = this.theEntity.getDistanceSqToEntity(var1);
         double var5 = this.theEntity.getDistanceSqToEntity(var2);
         return var3 < var5 ? -1 : (var3 > var5 ? 1 : 0);
      }
   }
}
