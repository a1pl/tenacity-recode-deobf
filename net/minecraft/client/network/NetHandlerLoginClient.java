package net.minecraft.client.network;

import com.mojang.authlib.GameProfile;
import com.mojang.authlib.exceptions.AuthenticationException;
import com.mojang.authlib.exceptions.AuthenticationUnavailableException;
import com.mojang.authlib.exceptions.InvalidCredentialsException;
import com.mojang.authlib.minecraft.MinecraftSessionService;
import io.netty.util.concurrent.Future;
import io.netty.util.concurrent.GenericFutureListener;
import java.math.BigInteger;
import java.security.PublicKey;
import javax.crypto.SecretKey;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiDisconnected;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.network.EnumConnectionState;
import net.minecraft.network.NetworkManager;
import net.minecraft.network.login.INetHandlerLoginClient;
import net.minecraft.network.login.client.C01PacketEncryptionResponse;
import net.minecraft.network.login.server.S00PacketDisconnect;
import net.minecraft.network.login.server.S01PacketEncryptionRequest;
import net.minecraft.network.login.server.S02PacketLoginSuccess;
import net.minecraft.network.login.server.S03PacketEnableCompression;
import net.minecraft.util.ChatComponentTranslation;
import net.minecraft.util.CryptManager;
import net.minecraft.util.IChatComponent;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class NetHandlerLoginClient implements INetHandlerLoginClient {
    private static final Logger logger = LogManager.getLogger();
    private final Minecraft mc;
    private final GuiScreen previousGuiScreen;
    private final NetworkManager networkManager;
    private GameProfile gameProfile;

    public NetHandlerLoginClient(NetworkManager par0, Minecraft par1, GuiScreen par2) {
        this.networkManager = par0;
        this.mc = par1;
        this.previousGuiScreen = par2;
    }

    @Override
    public void handleEncryptionRequest(S01PacketEncryptionRequest par0) {
        final SecretKey var2 = CryptManager.createNewSharedKey();
        String var3 = par0.getServerId();
        PublicKey var4 = par0.getPublicKey();
        String var5 = new BigInteger(CryptManager.getServerIdHash(var3, var4, var2)).toString(16);
        if (this.mc.getCurrentServerData() != null && this.mc.getCurrentServerData().isOnLAN()) {
            try {
                this.getSessionService()
                    .joinServer(this.mc.getSession().getProfile(), this.mc.getSession().getToken(), var5);
            } catch (AuthenticationException var10) {
                logger.warn("Couldn't connect to auth servers but will continue to join LAN");
            }
        } else {
            try {
                this.getSessionService()
                    .joinServer(this.mc.getSession().getProfile(), this.mc.getSession().getToken(), var5);
            } catch (AuthenticationUnavailableException var7) {
                this.networkManager
                    .closeChannel(
                        new ChatComponentTranslation(
                            "disconnect.loginFailedInfo",
                            new ChatComponentTranslation("disconnect.loginFailedInfo.serversUnavailable")
                        )
                    );
                return;
            } catch (InvalidCredentialsException var8) {
                this.networkManager
                    .closeChannel(
                        new ChatComponentTranslation(
                            "disconnect.loginFailedInfo",
                            new ChatComponentTranslation("disconnect.loginFailedInfo.invalidSession")
                        )
                    );
                return;
            } catch (AuthenticationException var9) {
                this.networkManager
                    .closeChannel(new ChatComponentTranslation("disconnect.loginFailedInfo", var9.getMessage()));
                return;
            }
        }

        this.networkManager
            .sendPacket(
                new C01PacketEncryptionResponse(var2, var4, par0.getVerifyToken()),
                new GenericFutureListener<Future<? super Void>>() {
                    public void operationComplete(Future<? super Void> par0) throws Exception {
                        NetHandlerLoginClient.this.networkManager.enableEncryption(var2);
                    }
                }
            );
    }

    private MinecraftSessionService getSessionService() {
        return this.mc.getSessionService();
    }

    @Override
    public void handleLoginSuccess(S02PacketLoginSuccess par0) {
        this.gameProfile = par0.getProfile();
        this.networkManager.setConnectionState(EnumConnectionState.PLAY);
        this.networkManager
            .setNetHandler(
                new NetHandlerPlayClient(this.mc, this.previousGuiScreen, this.networkManager, this.gameProfile)
            );
    }

    @Override
    public void onDisconnect(IChatComponent par0) {
        this.mc.displayGuiScreen(new GuiDisconnected(this.previousGuiScreen, "connect.failed", par0));
    }

    @Override
    public void handleDisconnect(S00PacketDisconnect par0) {
        this.networkManager.closeChannel(par0.func_149603_c());
    }

    @Override
    public void handleEnableCompression(S03PacketEnableCompression par0) {
        if (!this.networkManager.isLocalChannel()) {
            this.networkManager.setCompressionTreshold(par0.getCompressionTreshold());
        }
    }
}
