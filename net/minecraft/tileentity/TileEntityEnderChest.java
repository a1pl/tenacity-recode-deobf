package net.minecraft.tileentity;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.util.ITickable;

public class TileEntityEnderChest extends TileEntity implements ITickable {
    public float lidAngle;
    public float prevLidAngle;
    public int numPlayersUsing;
    private int ticksSinceSync;

    @Override
    public void update() {
        if (++this.ticksSinceSync % 20 * 4 == 0) {
            this.worldObj.addBlockEvent(this.pos, Blocks.ender_chest, 1, this.numPlayersUsing);
        }

        this.prevLidAngle = this.lidAngle;
        int var1 = this.pos.getX();
        int var2 = this.pos.getY();
        int var3 = this.pos.getZ();
        float var4 = 0.1F;
        if (this.numPlayersUsing > 0 && this.lidAngle == 0.0F) {
            double var5 = var1 + 0.5;
            double var7 = var3 + 0.5;
            this.worldObj
                .playSoundEffect(
                    var5, var2 + 0.5, var7, "random.chestopen", 0.5F, this.worldObj.rand.nextFloat() * 0.1F + 0.9F
                );
        }

        if (this.numPlayersUsing == 0 && this.lidAngle > 0.0F || this.numPlayersUsing > 0 && this.lidAngle < 1.0F) {
            float var11 = this.lidAngle;
            if (this.numPlayersUsing > 0) {
                this.lidAngle += var4;
            } else {
                this.lidAngle -= var4;
            }

            if (this.lidAngle > 1.0F) {
                this.lidAngle = 1.0F;
            }

            float var6 = 0.5F;
            if (this.lidAngle < var6 && var11 >= var6) {
                double var12 = var1 + 0.5;
                double var9 = var3 + 0.5;
                this.worldObj
                    .playSoundEffect(
                        var12,
                        var2 + 0.5,
                        var9,
                        "random.chestclosed",
                        0.5F,
                        this.worldObj.rand.nextFloat() * 0.1F + 0.9F
                    );
            }

            if (this.lidAngle < 0.0F) {
                this.lidAngle = 0.0F;
            }
        }
    }

    @Override
    public boolean receiveClientEvent(int par0, int par1) {
        if (par0 == 1) {
            this.numPlayersUsing = par1;
            return true;
        } else {
            return super.receiveClientEvent(par0, par1);
        }
    }

    @Override
    public void invalidate() {
        this.updateContainingBlockInfo();
        super.invalidate();
    }

    public void openChest() {
        this.numPlayersUsing++;
        this.worldObj.addBlockEvent(this.pos, Blocks.ender_chest, 1, this.numPlayersUsing);
    }

    public void closeChest() {
        this.numPlayersUsing--;
        this.worldObj.addBlockEvent(this.pos, Blocks.ender_chest, 1, this.numPlayersUsing);
    }

    public boolean canBeUsed(EntityPlayer par0) {
        return this.worldObj.getTileEntity(this.pos) != this
            ? false
            : par0.getDistanceSq(this.pos.getX() + 0.5, this.pos.getY() + 0.5, this.pos.getZ() + 0.5) <= 64.0;
    }
}
