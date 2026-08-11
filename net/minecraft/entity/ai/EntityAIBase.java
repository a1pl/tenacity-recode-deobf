package net.minecraft.entity.ai;

public abstract class EntityAIBase {
    private int mutexBits;

    public abstract boolean shouldExecute();

    public boolean continueExecuting() {
        return this.shouldExecute();
    }

    public boolean isInterruptible() {
        return true;
    }

    public void startExecuting() {
    }

    public void resetTask() {
    }

    public void updateTask() {
    }

    public void setMutexBits(int par0) {
        this.mutexBits = par0;
    }

    public int getMutexBits() {
        return this.mutexBits;
    }
}
