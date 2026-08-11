package net.minecraft.network.play.server;

import java.io.IOException;
import java.util.EnumSet;
import java.util.Set;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayClient;

public class S08PacketPlayerPosLook implements Packet<INetHandlerPlayClient> {
    private double x;
    private double y;
    private double z;
    private float yaw;
    private float pitch;
    private Set<S08PacketPlayerPosLook.EnumFlags> field_179835_f;

    public S08PacketPlayerPosLook() {
    }

    public S08PacketPlayerPosLook(
        double par0, double par1, double par2, float par3, float par4, Set<S08PacketPlayerPosLook.EnumFlags> par5
    ) {
        this.x = par0;
        this.y = par2;
        this.z = (double)par4;
        this.yaw = par3;
        this.pitch = par4;
        this.field_179835_f = par5;
    }

    @Override
    public void readPacketData(PacketBuffer par0) throws IOException {
        this.x = par0.readDouble();
        this.y = par0.readDouble();
        this.z = par0.readDouble();
        this.yaw = par0.readFloat();
        this.pitch = par0.readFloat();
        this.field_179835_f = S08PacketPlayerPosLook.EnumFlags.func_180053_a(par0.readUnsignedByte());
    }

    @Override
    public void writePacketData(PacketBuffer par0) throws IOException {
        par0.writeDouble(this.x);
        par0.writeDouble(this.y);
        par0.writeDouble(this.z);
        par0.writeFloat(this.yaw);
        par0.writeFloat(this.pitch);
        par0.writeByte(S08PacketPlayerPosLook.EnumFlags.func_180056_a(this.field_179835_f));
    }

    public void processPacket(INetHandlerPlayClient par0) {
        par0.handlePlayerPosLook(this);
    }

    public void processPacketHypixel(INetHandlerPlayClient par0) {
        par0.handlePlayerPosLookHypixel(this);
    }

    public double getX() {
        return this.x;
    }

    public double getY() {
        return this.y;
    }

    public double getZ() {
        return this.z;
    }

    public float getYaw() {
        return this.yaw;
    }

    public float getPitch() {
        return this.pitch;
    }

    public void setY(double par0) {
        this.y = par0;
    }

    public void setX(double par0) {
        this.x = par0;
    }

    public void setZ(double par0) {
        this.z = par0;
    }

    public void setYaw(float par0) {
        this.yaw = par0;
    }

    public void setPitch(float par0) {
        this.pitch = par0;
    }

    public Set<S08PacketPlayerPosLook.EnumFlags> func_179834_f() {
        return this.field_179835_f;
    }

    @Override
    public int getID() {
        return 31;
    }

    public enum EnumFlags {
        X(0),
        Y(1),
        Z(2),
        Y_ROT(3),
        X_ROT(4);

        private int field_180058_f;

        EnumFlags(int par2) {
            this.field_180058_f = par2;
        }

        private int func_180055_a() {
            return 1 << this.field_180058_f;
        }

        private boolean func_180054_b(int par0) {
            return (par0 & this.func_180055_a()) == this.func_180055_a();
        }

        public static Set<S08PacketPlayerPosLook.EnumFlags> func_180053_a(int par0) {
            EnumSet var1 = EnumSet.noneOf(S08PacketPlayerPosLook.EnumFlags.class);

            for (S08PacketPlayerPosLook.EnumFlags var5 : values()) {
                if (var5.func_180054_b(par0)) {
                    var1.add(var5);
                }
            }

            return var1;
        }

        public static int func_180056_a(Set<S08PacketPlayerPosLook.EnumFlags> par0) {
            int var1 = 0;

            for (S08PacketPlayerPosLook.EnumFlags var3 : par0) {
                var1 |= var3.func_180055_a();
            }

            return var1;
        }
    }
}
