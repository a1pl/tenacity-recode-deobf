package net.minecraft.tileentity;

import com.google.gson.JsonParseException;
import net.minecraft.command.CommandException;
import net.minecraft.command.CommandResultStats;
import net.minecraft.command.ICommandSender;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.event.ClickEvent;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.S33PacketUpdateSign;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.BlockPos;
import net.minecraft.util.ChatComponentProcessor;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.ChatStyle;
import net.minecraft.util.IChatComponent;
import net.minecraft.util.Vec3;
import net.minecraft.world.World;

public class TileEntitySign extends TileEntity {
    public final IChatComponent[] signText = new IChatComponent[]{
        new ChatComponentText(""), new ChatComponentText(""), new ChatComponentText(""), new ChatComponentText("")
    };
    public int lineBeingEdited = -1;
    private boolean isEditable = true;
    private EntityPlayer player;
    private final CommandResultStats stats = new CommandResultStats();

    @Override
    public void writeToNBT(NBTTagCompound par0) {
        super.writeToNBT(par0);

        for (int var2 = 0; var2 < 4; var2++) {
            String var3 = IChatComponent.Serializer.componentToJson(this.signText[var2]);
            par0.setString("Text" + (var2 + 1), var3);
        }

        this.stats.writeStatsToNBT(par0);
    }

    @Override
    public void readFromNBT(NBTTagCompound par0) {
        this.isEditable = false;
        super.readFromNBT(par0);
        ICommandSender var2 = new ICommandSender() {
            @Override
            public String getName() {
                return "Sign";
            }

            @Override
            public IChatComponent getDisplayName() {
                return new ChatComponentText(this.getName());
            }

            @Override
            public void addChatMessage(IChatComponent par0) {
            }

            @Override
            public boolean canCommandSenderUseCommand(int par0, String par1) {
                return true;
            }

            @Override
            public BlockPos getPosition() {
                return TileEntitySign.this.pos;
            }

            @Override
            public Vec3 getPositionVector() {
                return new Vec3(
                    TileEntitySign.this.pos.getX() + 0.5,
                    TileEntitySign.this.pos.getY() + 0.5,
                    TileEntitySign.this.pos.getZ() + 0.5
                );
            }

            @Override
            public World getEntityWorld() {
                return TileEntitySign.this.worldObj;
            }

            @Override
            public Entity getCommandSenderEntity() {
                return null;
            }

            @Override
            public boolean sendCommandFeedback() {
                return false;
            }

            @Override
            public void setCommandStat(CommandResultStats.Type par0, int par1) {
            }
        };

        for (int var3 = 0; var3 < 4; var3++) {
            String var4 = par0.getString("Text" + (var3 + 1));

            try {
                IChatComponent var5 = IChatComponent.Serializer.jsonToComponent(var4);

                try {
                    this.signText[var3] = ChatComponentProcessor.processComponent(var2, var5, (Entity)null);
                } catch (CommandException var7) {
                    this.signText[var3] = var5;
                }
            } catch (JsonParseException var8) {
                this.signText[var3] = new ChatComponentText(var4);
            }
        }

        this.stats.readStatsFromNBT(par0);
    }

    @Override
    public Packet getDescriptionPacket() {
        IChatComponent[] var1 = new IChatComponent[4];
        System.arraycopy(this.signText, 0, var1, 0, 4);
        return new S33PacketUpdateSign(this.worldObj, this.pos, var1);
    }

    @Override
    public boolean func_183000_F() {
        return true;
    }

    public boolean getIsEditable() {
        return this.isEditable;
    }

    public void setEditable(boolean par0) {
        this.isEditable = par0;
        if (!par0) {
            this.player = null;
        }
    }

    public void setPlayer(EntityPlayer par0) {
        this.player = par0;
    }

    public EntityPlayer getPlayer() {
        return this.player;
    }

    public boolean executeCommand(EntityPlayer par0) {
        ICommandSender var2 = new ICommandSender() {
            @Override
            public String getName() {
                return par0.getName();
            }

            @Override
            public IChatComponent getDisplayName() {
                return par0.getDisplayName();
            }

            @Override
            public void addChatMessage(IChatComponent par0) {
            }

            @Override
            public boolean canCommandSenderUseCommand(int par0, String par1) {
                return par0 <= 2;
            }

            @Override
            public BlockPos getPosition() {
                return TileEntitySign.this.pos;
            }

            @Override
            public Vec3 getPositionVector() {
                return new Vec3(
                    TileEntitySign.this.pos.getX() + 0.5,
                    TileEntitySign.this.pos.getY() + 0.5,
                    TileEntitySign.this.pos.getZ() + 0.5
                );
            }

            @Override
            public World getEntityWorld() {
                return par0.getEntityWorld();
            }

            @Override
            public Entity getCommandSenderEntity() {
                return par0;
            }

            @Override
            public boolean sendCommandFeedback() {
                return false;
            }

            @Override
            public void setCommandStat(CommandResultStats.Type par0, int par1) {
                TileEntitySign.this.stats.setCommandStatScore(this, par0, par1);
            }
        };

        for (int var3 = 0; var3 < this.signText.length; var3++) {
            ChatStyle var4 = this.signText[var3] == null ? null : this.signText[var3].getChatStyle();
            if (var4 != null && var4.getChatClickEvent() != null) {
                ClickEvent var5 = var4.getChatClickEvent();
                if (var5.getAction() == ClickEvent.Action.RUN_COMMAND) {
                    MinecraftServer.getServer().getCommandManager().executeCommand(var2, var5.getValue());
                }
            }
        }

        return true;
    }

    public CommandResultStats getStats() {
        return this.stats;
    }
}
