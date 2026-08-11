package net.minecraft.tileentity;

import io.netty.buffer.ByteBuf;
import net.minecraft.command.CommandResultStats;
import net.minecraft.command.server.CommandBlockLogic;
import net.minecraft.entity.Entity;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.S35PacketUpdateTileEntity;
import net.minecraft.util.BlockPos;
import net.minecraft.util.Vec3;
import net.minecraft.world.World;

public class TileEntityCommandBlock extends TileEntity {
    private final CommandBlockLogic commandBlockLogic = new CommandBlockLogic() {
        @Override
        public BlockPos getPosition() {
            return TileEntityCommandBlock.this.pos;
        }

        @Override
        public Vec3 getPositionVector() {
            return new Vec3(
                TileEntityCommandBlock.this.pos.getX() + 0.5,
                TileEntityCommandBlock.this.pos.getY() + 0.5,
                TileEntityCommandBlock.this.pos.getZ() + 0.5
            );
        }

        @Override
        public World getEntityWorld() {
            return TileEntityCommandBlock.this.getWorld();
        }

        @Override
        public void setCommand(String par0) {
            super.setCommand(par0);
            TileEntityCommandBlock.this.markDirty();
        }

        @Override
        public void updateCommand() {
            TileEntityCommandBlock.this.getWorld().markBlockForUpdate(TileEntityCommandBlock.this.pos);
        }

        @Override
        public int func_145751_f() {
            return 0;
        }

        @Override
        public void func_145757_a(ByteBuf par0) {
            par0.writeInt(TileEntityCommandBlock.this.pos.getX());
            par0.writeInt(TileEntityCommandBlock.this.pos.getY());
            par0.writeInt(TileEntityCommandBlock.this.pos.getZ());
        }

        @Override
        public Entity getCommandSenderEntity() {
            return null;
        }
    };

    @Override
    public void writeToNBT(NBTTagCompound par0) {
        super.writeToNBT(par0);
        this.commandBlockLogic.writeDataToNBT(par0);
    }

    @Override
    public void readFromNBT(NBTTagCompound par0) {
        super.readFromNBT(par0);
        this.commandBlockLogic.readDataFromNBT(par0);
    }

    @Override
    public Packet getDescriptionPacket() {
        NBTTagCompound var1 = new NBTTagCompound();
        this.writeToNBT(var1);
        return new S35PacketUpdateTileEntity(this.pos, 2, var1);
    }

    @Override
    public boolean func_183000_F() {
        return true;
    }

    public CommandBlockLogic getCommandBlockLogic() {
        return this.commandBlockLogic;
    }

    public CommandResultStats getCommandResultStats() {
        return this.commandBlockLogic.getCommandResultStats();
    }
}
