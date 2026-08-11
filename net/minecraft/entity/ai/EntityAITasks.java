package net.minecraft.entity.ai;

import com.google.common.collect.Lists;
import java.util.Iterator;
import java.util.List;
import net.minecraft.profiler.Profiler;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class EntityAITasks {
    private static final Logger logger = LogManager.getLogger();
    private List<EntityAITasks.EntityAITaskEntry> taskEntries = Lists.newArrayList();
    private List<EntityAITasks.EntityAITaskEntry> executingTaskEntries = Lists.newArrayList();
    private final Profiler theProfiler;
    private int tickCount;
    private int tickRate = 3;

    public EntityAITasks(Profiler par0) {
        this.theProfiler = par0;
    }

    public void addTask(int par0, EntityAIBase par1) {
        this.taskEntries.add(new EntityAITasks.EntityAITaskEntry(par0, par1));
    }

    public void removeTask(EntityAIBase par0) {
        Iterator var2 = this.taskEntries.iterator();

        while (var2.hasNext()) {
            EntityAITasks.EntityAITaskEntry var3 = (EntityAITasks.EntityAITaskEntry)var2.next();
            EntityAIBase var4 = var3.action;
            if (var4 == par0) {
                if (this.executingTaskEntries.contains(var3)) {
                    var4.resetTask();
                    this.executingTaskEntries.remove(var3);
                }

                var2.remove();
            }
        }
    }

    public void onUpdateTasks() {
        this.theProfiler.startSection("goalSetup");
        if (this.tickCount++ % this.tickRate == 0) {
            for (EntityAITasks.EntityAITaskEntry var2 : this.taskEntries) {
                boolean var3 = this.executingTaskEntries.contains(var2);
                if (var3) {
                    if (this.canUse(var2) && this.canContinue(var2)) {
                        continue;
                    }

                    var2.action.resetTask();
                    this.executingTaskEntries.remove(var2);
                }

                if (this.canUse(var2) && var2.action.shouldExecute()) {
                    var2.action.startExecuting();
                    this.executingTaskEntries.add(var2);
                }
            }
        } else {
            Iterator var4 = this.executingTaskEntries.iterator();

            while (var4.hasNext()) {
                EntityAITasks.EntityAITaskEntry var6 = (EntityAITasks.EntityAITaskEntry)var4.next();
                if (!this.canContinue(var6)) {
                    var6.action.resetTask();
                    var4.remove();
                }
            }
        }

        this.theProfiler.endSection();
        this.theProfiler.startSection("goalTick");

        for (EntityAITasks.EntityAITaskEntry var7 : this.executingTaskEntries) {
            var7.action.updateTask();
        }

        this.theProfiler.endSection();
    }

    private boolean canContinue(EntityAITasks.EntityAITaskEntry par0) {
        return par0.action.continueExecuting();
    }

    private boolean canUse(EntityAITasks.EntityAITaskEntry par0) {
        for (EntityAITasks.EntityAITaskEntry var3 : this.taskEntries) {
            if (var3 != par0) {
                if (par0.priority >= var3.priority) {
                    if (!this.areTasksCompatible(par0, var3) && this.executingTaskEntries.contains(var3)) {
                        return false;
                    }
                } else if (!var3.action.isInterruptible() && this.executingTaskEntries.contains(var3)) {
                    return false;
                }
            }
        }

        return true;
    }

    private boolean areTasksCompatible(EntityAITasks.EntityAITaskEntry par0, EntityAITasks.EntityAITaskEntry par1) {
        return (par0.action.getMutexBits() & par1.action.getMutexBits()) == 0;
    }

    class EntityAITaskEntry {
        public EntityAIBase action;
        public int priority;

        public EntityAITaskEntry(int par1, EntityAIBase par2) {
            this.priority = par1;
            this.action = par2;
        }
    }
}
