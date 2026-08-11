package dev.tenacity.event.impl.player;


import dev.tenacity.event.impl.CancellableEvent;
import net.minecraft.util.IChatComponent;

public class ChatReceivedEvent extends CancellableEvent {
    public final byte type;
    public IChatComponent message;
    private final String f1412;

    public ChatReceivedEvent(byte par0, IChatComponent par1) {
        this.type = par0;
        this.message = par1;
        this.f1412 = par1.getUnformattedText();
    }

    public String getRawMessage() {
        return this.f1412;
    }
}
