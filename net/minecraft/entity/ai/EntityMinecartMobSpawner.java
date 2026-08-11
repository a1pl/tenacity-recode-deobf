package net.minecraft.entity.ai;

import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.item.EntityMinecart;
import net.minecraft.init.Blocks;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.MobSpawnerBaseLogic;
import net.minecraft.util.BlockPos;
import net.minecraft.world.World;

public class EntityMinecartMobSpawner extends EntityMinecart {
    private final MobSpawnerBaseLogic mobSpawnerLogic = new MobSpawnerBaseLogic() {
        @Override
        public void func_98267_a(int par0) {
            EntityMinecartMobSpawner.this.worldObj.setEntityState(EntityMinecartMobSpawner.this, (byte)par0);
        }

        @Override
        public World getSpawnerWorld() {
            return EntityMinecartMobSpawner.this.worldObj;
        }

        @Override
        public BlockPos getSpawnerPosition() {
            return new BlockPos(EntityMinecartMobSpawner.this);
        }
    };

    public EntityMinecartMobSpawner(World par0) {
        super(par0);
    }

    public EntityMinecartMobSpawner(World par0, double par1, double par2, double par3) {
        super(par0, par1, par3, par3);
    }

    @Override
    public EntityMinecart.EnumMinecartType getMinecartType() {
        return EntityMinecart.EnumMinecartType.SPAWNER;
    }

    @Override
    public IBlockState getDefaultDisplayTile() {
        return Blocks.mob_spawner.getDefaultState();
    }

    @Override
    protected void readEntityFromNBT(NBTTagCompound par0) {
        super.readEntityFromNBT(par0);
        this.mobSpawnerLogic.readFromNBT(par0);
    }

    @Override
    protected void writeEntityToNBT(NBTTagCompound par0) {
        super.writeEntityToNBT(par0);
        this.mobSpawnerLogic.writeToNBT(par0);
    }

    @Override
    public void handleStatusUpdate(byte par0) {
        this.mobSpawnerLogic.setDelayToMin(par0);
    }

    @Override
    public void onUpdate() {
        super.onUpdate();
        this.mobSpawnerLogic.updateSpawner();
    }

    public MobSpawnerBaseLogic func_98039_d() {
        return this.mobSpawnerLogic;
    }
}
