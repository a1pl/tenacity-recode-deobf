package dev.tenacity.utils.client.addons.api.packets.clientbound;

import dev.tenacity.utils.client.addons.api.objects.Block;
import dev.tenacity.utils.client.addons.api.objects.Vec3;
import net.minecraft.client.Minecraft;
import net.minecraft.network.play.server.S23PacketBlockChange;

public class S23 extends SPacket {

    private static final Minecraft mc = Minecraft.getMinecraft();

    public Vec3 position;
    public Block block;

    public S23(S23PacketBlockChange packet) {
        super(packet);
        this.position = Vec3.convert(packet.getBlockPosition());
        this.block = new Block(packet.getBlockState(), packet.getBlockPosition());
    }

    public S23(Vec3 position) {
        super(new S23PacketBlockChange(mc.theWorld, Vec3.getBlockPos(position)));
        this.position = position;
        this.block = new Block(position);
    }
}
