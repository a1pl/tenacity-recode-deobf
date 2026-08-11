package net.minecraft.client.multiplayer;

import java.io.IOException;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.concurrent.atomic.AtomicInteger;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiDisconnected;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.network.NetHandlerLoginClient;
import net.minecraft.client.resources.I18n;
import net.minecraft.network.EnumConnectionState;
import net.minecraft.network.NetworkManager;
import net.minecraft.network.handshake.client.C00Handshake;
import net.minecraft.network.login.client.C00PacketLoginStart;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.ChatComponentTranslation;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class GuiConnecting extends GuiScreen {
    private static final AtomicInteger CONNECTION_ID = new AtomicInteger(0);
    private static final Logger logger = LogManager.getLogger();
    private NetworkManager networkManager;
    private boolean cancel;
    private final GuiScreen previousGuiScreen;

    public GuiConnecting(GuiScreen par0, Minecraft par1, ServerData par2) {
        this.mc2 = par1;
        this.previousGuiScreen = par0;
        ServerAddress var4 = ServerAddress.fromString(par2.serverIP);
        par1.loadWorld(null);
        par1.setServerData(par2);
        this.connect(var4.getIP(), var4.getPort());
    }

    public GuiConnecting(GuiScreen par0, Minecraft par1, String par2, int par3) {
        this.mc2 = par1;
        this.previousGuiScreen = par0;
        par1.loadWorld(null);
        this.connect(par2, par3);
    }

    private void connect(String par0, int par1) {
        logger.info("Connecting to " + par0 + ", " + par1);
        (new Thread("Server Connector #" + CONNECTION_ID.incrementAndGet()) {
                @Override
                public void run() {
                    InetAddress var1 = null;

                    try {
                        if (GuiConnecting.this.cancel) {
                            return;
                        }

                        var1 = InetAddress.getByName(par0);
                        GuiConnecting.this.networkManager = NetworkManager.createNetworkManagerAndConnect(
                            var1, par1, GuiConnecting.this.mc2.gameSettings.isUsingNativeTransport()
                        );
                        GuiConnecting.this.networkManager
                            .setNetHandler(
                                new NetHandlerLoginClient(
                                    GuiConnecting.this.networkManager,
                                    GuiConnecting.this.mc2,
                                    GuiConnecting.this.previousGuiScreen
                                )
                            );
                        GuiConnecting.this.networkManager
                            .sendPacket(new C00Handshake(47, par0, par1, EnumConnectionState.LOGIN));
                        if (GuiConnecting.this.mc2.getSession() != null
                            && GuiConnecting.this.mc2.getSession().getProfile() != null
                            && GuiConnecting.this.mc2.getSession().getProfile().getId() != null) {
                            GuiConnecting.this.networkManager
                                .sendPacket(new C00PacketLoginStart(GuiConnecting.this.mc2.getSession().getProfile()));
                        } else {
                            GuiConnecting.this.mc2
                                .displayGuiScreen(
                                    new GuiDisconnected(
                                        GuiConnecting.this.previousGuiScreen,
                                        "connect.failed",
                                        new ChatComponentTranslation(
                                            "disconnect.genericReason", "Tenacity: Null session (Not logged in?)"
                                        )
                                    )
                                );
                        }
                    } catch (UnknownHostException var5) {
                        if (GuiConnecting.this.cancel) {
                            return;
                        }

                        GuiConnecting.logger.error("Couldn't connect to server", var5);
                        GuiConnecting.this.mc2
                            .displayGuiScreen(
                                new GuiDisconnected(
                                    GuiConnecting.this.previousGuiScreen,
                                    "connect.failed",
                                    new ChatComponentTranslation("disconnect.genericReason", "Unknown host")
                                )
                            );
                    } catch (Exception var6) {
                        if (GuiConnecting.this.cancel) {
                            return;
                        }

                        GuiConnecting.logger.error("Couldn't connect to server", var6);
                        String var3 = var6.toString();
                        if (var1 != null) {
                            String var4 = var1 + ":" + par1;
                            var3 = var3.replaceAll(var4, "");
                        }

                        GuiConnecting.this.mc2
                            .displayGuiScreen(
                                new GuiDisconnected(
                                    GuiConnecting.this.previousGuiScreen,
                                    "connect.failed",
                                    new ChatComponentTranslation("disconnect.genericReason", var3)
                                )
                            );
                    }
                }
            })
            .start();
    }

    @Override
    public void updateScreen() {
        if (this.networkManager != null) {
            if (this.networkManager.isChannelOpen()) {
                this.networkManager.processReceivedPackets();
            } else {
                this.networkManager.checkDisconnected();
            }
        }
    }

    @Override
    protected void keyTyped(char par0, int par1) throws IOException {
    }

    @Override
    public void initGui() {
        this.buttonList.clear();
        this.buttonList
            .add(new GuiButton(0, this.width / 2 - 100, this.height / 4 + 120 + 12, I18n.format("gui.cancel")));
    }

    @Override
    protected void actionPerformed(GuiButton par0) throws IOException {
        if (par0.id == 0) {
            this.cancel = true;
            if (this.networkManager != null) {
                this.networkManager.closeChannel(new ChatComponentText("Aborted"));
            }

            this.mc2.displayGuiScreen(this.previousGuiScreen);
        }
    }

    @Override
    public void drawScreen(int par0, int par1, float par2) {
        this.drawDefaultBackground();
        if (this.networkManager == null) {
            this.drawCenteredString(
                this.fontRendererObj, I18n.format("connect.connecting"), this.width / 2, this.height / 2 - 50, 16777215
            );
        } else {
            this.drawCenteredString(
                this.fontRendererObj,
                I18n.format("connect.authorizing"),
                this.width / 2,
                this.height / 2 - 50,
                16777215
            );
        }

        super.drawScreen(par0, par1, par2);
    }
}
