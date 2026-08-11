package net.minecraft.network.play.server;

import com.google.common.collect.Lists;
import java.io.IOException;
import java.util.List;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayClient;
import net.minecraft.util.BlockPos;
import net.minecraft.util.Vec3;

public class S27PacketExplosion implements Packet<INetHandlerPlayClient> {
    private double posX;
    private double posY;
    private double posZ;
    private float strength;
    private List<BlockPos> affectedBlockPositions;
    public float motionX;
    public float motionY;
    public float motionZ;

    public S27PacketExplosion() {
    }

    public S27PacketExplosion(double par0, double par1, double par2, float par3, List<BlockPos> par4, Vec3 par5) {
        this.posX = par0;
        this.posY = par2;
        this.posZ = (double)par4;
        this.strength = par3;
        this.affectedBlockPositions = Lists.newArrayList(par4);
        if (par5 != null) {
            this.motionX = (float)par5.xCoord;
            this.motionY = (float)par5.yCoord;
            this.motionZ = (float)par5.zCoord;
        }
    }

    @Override
    public void readPacketData(PacketBuffer par0) throws IOException {
        this.posX = par0.readFloat();
        this.posY = par0.readFloat();
        this.posZ = par0.readFloat();
        this.strength = par0.readFloat();
        int var2 = par0.readInt();
        this.affectedBlockPositions = Lists.newArrayListWithCapacity(var2);
        int var3 = (int)this.posX;
        int var4 = (int)this.posY;
        int var5 = (int)this.posZ;

        for (int var6 = 0; var6 < var2; var6++) {
            int var7 = par0.readByte() + var3;
            int var8 = par0.readByte() + var4;
            int var9 = par0.readByte() + var5;
            this.affectedBlockPositions.add(new BlockPos(var7, var8, var9));
        }

        this.motionX = par0.readFloat();
        this.motionY = par0.readFloat();
        this.motionZ = par0.readFloat();
    }

    @Override
    public void writePacketData(PacketBuffer par0) throws IOException {
        par0.writeFloat((float)this.posX);
        par0.writeFloat((float)this.posY);
        par0.writeFloat((float)this.posZ);
        par0.writeFloat(this.strength);
        par0.writeInt(this.affectedBlockPositions.size());
        int var2 = (int)this.posX;
        int var3 = (int)this.posY;
        int var4 = (int)this.posZ;

        for (BlockPos var6 : this.affectedBlockPositions) {
            int var7 = var6.getX() - var2;
            int var8 = var6.getY() - var3;
            int var9 = var6.getZ() - var4;
            par0.writeByte(var7);
            par0.writeByte(var8);
            par0.writeByte(var9);
        }

        par0.writeFloat(this.motionX);
        par0.writeFloat(this.motionY);
        par0.writeFloat(this.motionZ);
    }

    public void processPacket(INetHandlerPlayClient par0) {
        par0.handleExplosion(this);
    }

    public float getMotionX() {
        return this.motionX;
    }

    public float getMotionY() {
        return this.motionY;
    }

    public float getMotionZ() {
        return this.motionZ;
    }

    public double getX() {
        return this.posX;
    }

    public double getY() {
        return this.posY;
    }

    public double getZ() {
        return this.posZ;
    }

    public float getStrength() {
        return this.strength;
    }

    public List<BlockPos> getAffectedBlockPositions() {
        return this.affectedBlockPositions;
    }

    @Override
    public int getID() {
        return 34;
    }
}
