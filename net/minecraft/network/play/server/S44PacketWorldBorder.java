package net.minecraft.network.play.server;

import java.io.IOException;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayClient;
import net.minecraft.world.border.WorldBorder;

public class S44PacketWorldBorder implements Packet<INetHandlerPlayClient> {
    private S44PacketWorldBorder.Action action;
    private int size;
    private double centerX;
    private double centerZ;
    private double targetSize;
    private double diameter;
    private long timeUntilTarget;
    private int warningTime;
    private int warningDistance;

    public S44PacketWorldBorder() {
    }

    public S44PacketWorldBorder(WorldBorder par0, S44PacketWorldBorder.Action par1) {
        this.action = par1;
        this.centerX = par0.getCenterX();
        this.centerZ = par0.getCenterZ();
        this.diameter = par0.getDiameter();
        this.targetSize = par0.getTargetSize();
        this.timeUntilTarget = par0.getTimeUntilTarget();
        this.size = par0.getSize();
        this.warningDistance = par0.getWarningDistance();
        this.warningTime = par0.getWarningTime();
    }

    @Override
    public void readPacketData(PacketBuffer par0) throws IOException {
        this.action = par0.readEnumValue(S44PacketWorldBorder.Action.class);
        switch (this.action) {
            case SET_SIZE:
                this.targetSize = par0.readDouble();
                break;
            case LERP_SIZE:
                this.diameter = par0.readDouble();
                this.targetSize = par0.readDouble();
                this.timeUntilTarget = par0.readVarLong();
                break;
            case SET_CENTER:
                this.centerX = par0.readDouble();
                this.centerZ = par0.readDouble();
                break;
            case SET_WARNING_BLOCKS:
                this.warningDistance = par0.readVarIntFromBuffer();
                break;
            case SET_WARNING_TIME:
                this.warningTime = par0.readVarIntFromBuffer();
                break;
            case INITIALIZE:
                this.centerX = par0.readDouble();
                this.centerZ = par0.readDouble();
                this.diameter = par0.readDouble();
                this.targetSize = par0.readDouble();
                this.timeUntilTarget = par0.readVarLong();
                this.size = par0.readVarIntFromBuffer();
                this.warningDistance = par0.readVarIntFromBuffer();
                this.warningTime = par0.readVarIntFromBuffer();
        }
    }

    @Override
    public void writePacketData(PacketBuffer par0) throws IOException {
        par0.writeEnumValue(this.action);
        switch (this.action) {
            case SET_SIZE:
                par0.writeDouble(this.targetSize);
                break;
            case LERP_SIZE:
                par0.writeDouble(this.diameter);
                par0.writeDouble(this.targetSize);
                par0.writeVarLong(this.timeUntilTarget);
                break;
            case SET_CENTER:
                par0.writeDouble(this.centerX);
                par0.writeDouble(this.centerZ);
                break;
            case SET_WARNING_BLOCKS:
                par0.writeVarIntToBuffer(this.warningDistance);
                break;
            case SET_WARNING_TIME:
                par0.writeVarIntToBuffer(this.warningTime);
                break;
            case INITIALIZE:
                par0.writeDouble(this.centerX);
                par0.writeDouble(this.centerZ);
                par0.writeDouble(this.diameter);
                par0.writeDouble(this.targetSize);
                par0.writeVarLong(this.timeUntilTarget);
                par0.writeVarIntToBuffer(this.size);
                par0.writeVarIntToBuffer(this.warningDistance);
                par0.writeVarIntToBuffer(this.warningTime);
        }
    }

    public void processPacket(INetHandlerPlayClient par0) {
        par0.handleWorldBorder(this);
    }

    public void func_179788_a(WorldBorder par0) {
        switch (this.action) {
            case SET_SIZE:
                par0.setTransition(this.targetSize);
                break;
            case LERP_SIZE:
                par0.setTransition(this.diameter, this.targetSize, this.timeUntilTarget);
                break;
            case SET_CENTER:
                par0.setCenter(this.centerX, this.centerZ);
                break;
            case SET_WARNING_BLOCKS:
                par0.setWarningDistance(this.warningDistance);
                break;
            case SET_WARNING_TIME:
                par0.setWarningTime(this.warningTime);
                break;
            case INITIALIZE:
                par0.setCenter(this.centerX, this.centerZ);
                if (this.timeUntilTarget > 0L) {
                    par0.setTransition(this.diameter, this.targetSize, this.timeUntilTarget);
                } else {
                    par0.setTransition(this.targetSize);
                }

                par0.setSize(this.size);
                par0.setWarningDistance(this.warningDistance);
                par0.setWarningTime(this.warningTime);
        }
    }

    public enum Action {
        SET_SIZE,
        LERP_SIZE,
        SET_CENTER,
        INITIALIZE,
        SET_WARNING_TIME,
        SET_WARNING_BLOCKS;
    }
}
