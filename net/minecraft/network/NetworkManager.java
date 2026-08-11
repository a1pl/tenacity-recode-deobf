package net.minecraft.network;

import dev.tenacity.utils.client.ViaDecoder;
import dev.tenacity.utils.player.SlotSelector;
import dev.tenacity.utils.client.TenacityViaManager;
import dev.tenacity.utils.player.SlotSelector;
import dev.tenacity.utils.client.ViaEncoder;
import dev.tenacity.utils.client.addons.rise.RotationUtils;
import dev.tenacity.Client;
import dev.tenacity.event.impl.network.ReceivePacketEvent;
import dev.tenacity.event.impl.network.SendPacketEvent;
import dev.tenacity.utils.player.SlotSelector;
import dev.tenacity.utils.client.ViaPipelineUtil;
import com.google.common.collect.Queues;
import com.google.common.util.concurrent.ThreadFactoryBuilder;
import com.viaversion.viaversion.connection.UserConnectionImpl;
import com.viaversion.viaversion.protocol.ProtocolPipelineImpl;
import io.netty.bootstrap.Bootstrap;
import io.netty.channel.Channel;
import io.netty.channel.ChannelException;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelFutureListener;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelInitializer;
import io.netty.channel.ChannelOption;
import io.netty.channel.EventLoopGroup;
import io.netty.channel.SimpleChannelInboundHandler;
import io.netty.channel.epoll.Epoll;
import io.netty.channel.epoll.EpollEventLoopGroup;
import io.netty.channel.epoll.EpollSocketChannel;
import io.netty.channel.local.LocalChannel;
import io.netty.channel.local.LocalEventLoopGroup;
import io.netty.channel.local.LocalServerChannel;
import io.netty.channel.nio.NioEventLoopGroup;
import io.netty.channel.socket.SocketChannel;
import io.netty.channel.socket.nio.NioSocketChannel;
import io.netty.handler.timeout.ReadTimeoutHandler;
import io.netty.handler.timeout.TimeoutException;
import io.netty.util.AttributeKey;
import io.netty.util.concurrent.Future;
import io.netty.util.concurrent.GenericFutureListener;
import java.net.InetAddress;
import java.net.SocketAddress;
import java.util.Queue;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import javax.crypto.SecretKey;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.ChatComponentTranslation;
import net.minecraft.util.CryptManager;
import net.minecraft.util.IChatComponent;
import net.minecraft.util.ITickable;
import net.minecraft.util.LazyLoadBase;
import net.minecraft.util.MessageDeserializer;
import net.minecraft.util.MessageDeserializer2;
import net.minecraft.util.MessageSerializer;
import net.minecraft.util.MessageSerializer2;
import org.apache.commons.lang3.ArrayUtils;
import org.apache.commons.lang3.Validate;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.Marker;
import org.apache.logging.log4j.MarkerManager;

public class NetworkManager extends SimpleChannelInboundHandler<Packet> {
    private static final Logger logger = LogManager.getLogger();
    public static final Marker logMarkerNetwork = MarkerManager.getMarker("NETWORK");
    public static final Marker logMarkerPackets = MarkerManager.getMarker("NETWORK_PACKETS", logMarkerNetwork);
    public static final AttributeKey<EnumConnectionState> attrKeyConnectionState = AttributeKey.valueOf("protocol");
    public static final LazyLoadBase<NioEventLoopGroup> CLIENT_NIO_EVENTLOOP = new LazyLoadBase<NioEventLoopGroup>() {
        protected NioEventLoopGroup load() {
            return new NioEventLoopGroup(
                0, new ThreadFactoryBuilder().setNameFormat("Netty Client IO #%d").setDaemon(true).build()
            );
        }
    };
    public static final LazyLoadBase<EpollEventLoopGroup> CLIENT_EPOLL_EVENTLOOP = new LazyLoadBase<EpollEventLoopGroup>() {
        protected EpollEventLoopGroup load() {
            return new EpollEventLoopGroup(
                0, new ThreadFactoryBuilder().setNameFormat("Netty Epoll Client IO #%d").setDaemon(true).build()
            );
        }
    };
    public static final LazyLoadBase<LocalEventLoopGroup> CLIENT_LOCAL_EVENTLOOP = new LazyLoadBase<LocalEventLoopGroup>() {
        protected LocalEventLoopGroup load() {
            return new LocalEventLoopGroup(
                0, new ThreadFactoryBuilder().setNameFormat("Netty Local Client IO #%d").setDaemon(true).build()
            );
        }
    };
    private final EnumPacketDirection direction;
    private final Queue<NetworkManager.InboundHandlerTuplePacketListener> outboundPacketsQueue = Queues.newConcurrentLinkedQueue();
    private final ReentrantReadWriteLock readWriteLock = new ReentrantReadWriteLock();
    private Channel channel;
    private SocketAddress socketAddress;
    private INetHandler packetListener;
    private IChatComponent terminationReason;
    private boolean isEncrypted;
    private boolean disconnected;

    public NetworkManager(EnumPacketDirection par0) {
        this.direction = par0;
    }

    public void channelActive(ChannelHandlerContext par0) throws Exception {
        super.channelActive(par0);
        this.channel = par0.channel();
        this.socketAddress = this.channel.remoteAddress();

        try {
            this.setConnectionState(EnumConnectionState.HANDSHAKING);
        } catch (Throwable var3) {
            logger.fatal(var3);
        }
    }

    public void setConnectionState(EnumConnectionState par0) {
        this.channel.attr(attrKeyConnectionState).set(par0);
        this.channel.config().setAutoRead(true);
        logger.debug("Enabled auto read");
    }

    public void channelInactive(ChannelHandlerContext par0) throws Exception {
        SlotSelector.reset();
        SlotSelector.reset();
        RotationUtils.reset();
        SlotSelector.reset();
        this.closeChannel(new ChatComponentTranslation("disconnect.endOfStream"));
    }

    public void exceptionCaught(ChannelHandlerContext par0, Throwable par1) {
        ChatComponentTranslation var3;
        if (par1 instanceof TimeoutException) {
            var3 = new ChatComponentTranslation("disconnect.timeout");
        } else {
            var3 = new ChatComponentTranslation("disconnect.genericReason", "Internal Exception: " + par1);
        }

        this.closeChannel(var3);
    }

    protected void channelRead0(ChannelHandlerContext par0, Packet par1) throws Exception {
        if (this.channel.isOpen()) {
            try {
                ReceivePacketEvent var3 = new ReceivePacketEvent(par1);
                Client.INSTANCE.getEventProtocol().handleEvent(var3);
                Packet var4 = var3.getPacket();
                if (var3.isCancelled() || var4 == null) {
                    return;
                }

                if (!SlotSelector.offerInbound(var4)) {
                    var4.processPacket(this.packetListener);
                }
            } catch (ThreadQuickExitException var5) {
            }
        }
    }

    public void setNetHandler(INetHandler par0) {
        Validate.notNull(par0, "packetListener", new Object[0]);
        logger.debug("Set listener of {} to {}", new Object[]{this, par0});
        this.packetListener = par0;
    }

    public void sendPacket(Packet par0) {
        this.sendPacketInternal(par0, NetworkManager.PacketPolicy.NORMAL, null);
    }

    public void sendPacket(Packet par0, boolean par1) {
        this.sendPacketInternal(
            par0, par1 ? NetworkManager.PacketPolicy.WITHOUT_EVENT : NetworkManager.PacketPolicy.NORMAL, null
        );
    }

    public void sendPacketWithoutEvent(Packet par0) {
        this.sendPacketInternal(par0, NetworkManager.PacketPolicy.WITHOUT_EVENT, null);
    }

    public void sendPacketDirect(Packet par0) {
        this.sendPacketInternal(par0, NetworkManager.PacketPolicy.DIRECT, null);
    }

    private void sendPacketInternal(
        Packet par0, NetworkManager.PacketPolicy par1, GenericFutureListener<? extends Future<? super Void>>[] par2
    ) {
        if (par0 != null) {
            if (this.isChannelOpen()) {
                if (par1 == NetworkManager.PacketPolicy.NORMAL) {
                    SendPacketEvent var4 = new SendPacketEvent(par0);
                    Client.INSTANCE.getEventProtocol().handleEvent(var4);
                    if (var4.isCancelled()) {
                        return;
                    }

                    par0 = var4.getPacket();
                    if (par0 == null) {
                        return;
                    }
                }

                if (par1 != NetworkManager.PacketPolicy.DIRECT && SlotSelector.offerOutbound(par0)) {
                    return;
                }

                SlotSelector.onPacket(par0);
                Client.INSTANCE.getPlayerStateManager().handlePacket(par0);
                this.flushOutboundQueue();
                this.dispatchPacket(par0, par2);
            } else {
                this.readWriteLock.writeLock().lock();

                try {
                    this.outboundPacketsQueue.add(new NetworkManager.InboundHandlerTuplePacketListener(par0, par2));
                } finally {
                    this.readWriteLock.writeLock().unlock();
                }
            }
        }
    }

    public void sendPacket(
        Packet par0,
        GenericFutureListener<? extends Future<? super Void>> par1,
        GenericFutureListener<? extends Future<? super Void>>... par2
    ) {
        this.sendPacketInternal(
            par0,
            NetworkManager.PacketPolicy.WITHOUT_EVENT,
            (GenericFutureListener<? extends Future<? super Void>>[])ArrayUtils.add(par2, 0, par1)
        );
    }

    public void processPacketDirect(Packet par0) {
        if (par0 != null && this.isChannelOpen()) {
            try {
                par0.processPacket(this.packetListener);
            } catch (ThreadQuickExitException var3) {
            }
        }
    }

    private void dispatchPacket(Packet par0, GenericFutureListener<? extends Future<? super Void>>[] par1) {
        EnumConnectionState var3 = EnumConnectionState.getFromPacket(par0);
        EnumConnectionState var4 = (EnumConnectionState)this.channel.attr(attrKeyConnectionState).get();
        if (var4 != var3) {
            logger.debug("Disabled auto read");
            this.channel.config().setAutoRead(false);
        }

        if (this.channel.eventLoop().inEventLoop()) {
            if (var3 != var4) {
                this.setConnectionState(var3);
            }

            ChannelFuture var5 = this.channel.writeAndFlush(par0);
            if (par1 != null) {
                var5.addListeners(par1);
            }

            var5.addListener(ChannelFutureListener.FIRE_EXCEPTION_ON_FAILURE);
        } else {
            this.channel.eventLoop().execute(() -> {
                if (var3 != var4) {
                    this.setConnectionState(var3);
                }

                ChannelFuture var5x = this.channel.writeAndFlush(par0);
                if (par1 != null) {
                    var5x.addListeners(par1);
                }

                var5x.addListener(ChannelFutureListener.FIRE_EXCEPTION_ON_FAILURE);
            });
        }
    }

    private void flushOutboundQueue() {
        if (this.channel != null && this.channel.isOpen()) {
            this.readWriteLock.readLock().lock();

            try {
                while (!this.outboundPacketsQueue.isEmpty()) {
                    NetworkManager.InboundHandlerTuplePacketListener var1 = this.outboundPacketsQueue.poll();
                    this.dispatchPacket(var1.packet, var1.futureListeners);
                }
            } finally {
                this.readWriteLock.readLock().unlock();
            }
        }
    }

    public void processReceivedPackets() {
        this.flushOutboundQueue();
        if (this.packetListener instanceof ITickable) {
            ((ITickable)this.packetListener).update();
        }

        this.channel.flush();
    }

    public SocketAddress getRemoteAddress() {
        return this.socketAddress;
    }

    public void closeChannel(IChatComponent par0) {
        if (this.channel.isOpen()) {
            SlotSelector.reset();
            SlotSelector.reset();
            RotationUtils.reset();
            SlotSelector.reset();
            this.channel.close().awaitUninterruptibly();
            this.terminationReason = par0;
        }
    }

    public boolean isLocalChannel() {
        return this.channel instanceof LocalChannel || this.channel instanceof LocalServerChannel;
    }

    public static NetworkManager createNetworkManagerAndConnect(InetAddress par0, int par1, boolean par2) {
        final NetworkManager var3 = new NetworkManager(EnumPacketDirection.CLIENTBOUND);
        Class<EpollSocketChannel> var4;
        LazyLoadBase var5;
        if (Epoll.isAvailable() && par2) {
            var4 = EpollSocketChannel.class;
            var5 = CLIENT_EPOLL_EVENTLOOP;
        } else {
            var4 = NioSocketChannel.class;
            var5 = CLIENT_NIO_EVENTLOOP;
        }

        ((Bootstrap)((Bootstrap)((Bootstrap)new Bootstrap().group((EventLoopGroup)var5.getValue()))
                    .handler(
                        new ChannelInitializer<Channel>() {
                            protected void initChannel(Channel par0) {
                                try {
                                    par0.config().setOption(ChannelOption.TCP_NODELAY, true);
                                } catch (ChannelException var3x) {
                                }

                                par0.pipeline()
                                    .addLast("timeout", new ReadTimeoutHandler(30))
                                    .addLast("splitter", new MessageDeserializer2())
                                    .addLast("decoder", new MessageDeserializer(EnumPacketDirection.CLIENTBOUND))
                                    .addLast("prepender", new MessageSerializer2())
                                    .addLast("encoder", new MessageSerializer(EnumPacketDirection.SERVERBOUND))
                                    .addLast("packet_handler", var3);
                                if (par0 instanceof SocketChannel && TenacityViaManager.getInstance().getVersion() != 47) {
                                    UserConnectionImpl var2 = new UserConnectionImpl(par0, true);
                                    new ProtocolPipelineImpl(var2);
                                    par0.pipeline()
                                        .addBefore("encoder", "via-encoder", new ViaEncoder(var2))
                                        .addBefore("decoder", "via-decoder", new ViaDecoder(var2));
                                }
                            }
                        }
                    ))
                .channel(var4))
            .connect(par0, par1)
            .syncUninterruptibly();
        return var3;
    }

    public static NetworkManager provideLocalClient(SocketAddress par0) {
        final NetworkManager var1 = new NetworkManager(EnumPacketDirection.CLIENTBOUND);
        ((Bootstrap)((Bootstrap)((Bootstrap)new Bootstrap().group((EventLoopGroup)CLIENT_LOCAL_EVENTLOOP.getValue()))
                    .handler(new ChannelInitializer<Channel>() {
                        protected void initChannel(Channel par0) throws Exception {
                            par0.pipeline().addLast("packet_handler", var1);
                        }
                    }))
                .channel(LocalChannel.class))
            .connect(par0)
            .syncUninterruptibly();
        return var1;
    }

    public void enableEncryption(SecretKey par0) {
        this.isEncrypted = true;
        this.channel
            .pipeline()
            .addBefore("splitter", "decrypt", new NettyEncryptingDecoder(CryptManager.createNetCipherInstance(2, par0)));
        this.channel
            .pipeline()
            .addBefore(
                "prepender", "encrypt", new NettyEncryptingEncoder(CryptManager.createNetCipherInstance(1, par0))
            );
    }

    public boolean getIsencrypted() {
        return this.isEncrypted;
    }

    public boolean isChannelOpen() {
        return this.channel != null && this.channel.isOpen();
    }

    public boolean hasNoChannel() {
        return this.channel == null;
    }

    public INetHandler getNetHandler() {
        return this.packetListener;
    }

    public IChatComponent getExitMessage() {
        return this.terminationReason;
    }

    public void disableAutoRead() {
        this.channel.config().setAutoRead(false);
    }

    public void setCompressionTreshold(int par0) {
        if (par0 >= 0) {
            if (this.channel.pipeline().get("decompress") instanceof NettyCompressionDecoder) {
                ((NettyCompressionDecoder)this.channel.pipeline().get("decompress")).setCompressionTreshold(par0);
            } else {
                ViaPipelineUtil.decodeEncodePlacement(
                    this.channel.pipeline(), "decoder", "decompress", new NettyCompressionDecoder(par0)
                );
            }

            if (this.channel.pipeline().get("compress") instanceof NettyCompressionEncoder) {
                ((NettyCompressionEncoder)this.channel.pipeline().get("decompress")).setCompressionTreshold(par0);
            } else {
                ViaPipelineUtil.decodeEncodePlacement(
                    this.channel.pipeline(), "encoder", "compress", new NettyCompressionEncoder(par0)
                );
            }
        } else {
            if (this.channel.pipeline().get("decompress") instanceof NettyCompressionDecoder) {
                this.channel.pipeline().remove("decompress");
            }

            if (this.channel.pipeline().get("compress") instanceof NettyCompressionEncoder) {
                this.channel.pipeline().remove("compress");
            }
        }
    }

    public void checkDisconnected() {
        if (this.channel != null && !this.channel.isOpen()) {
            if (!this.disconnected) {
                this.disconnected = true;
                if (this.getExitMessage() != null) {
                    this.getNetHandler().onDisconnect(this.getExitMessage());
                } else if (this.getNetHandler() != null) {
                    this.getNetHandler().onDisconnect(new ChatComponentText("Disconnected"));
                }
            } else {
                logger.warn("handleDisconnection() called twice");
            }
        }
    }

    static class InboundHandlerTuplePacketListener {
        private final Packet packet;
        private final GenericFutureListener<? extends Future<? super Void>>[] futureListeners;

        public InboundHandlerTuplePacketListener(
            Packet par0, GenericFutureListener<? extends Future<? super Void>>... par1
        ) {
            this.packet = par0;
            this.futureListeners = par1;
        }
    }

    private enum PacketPolicy {
        NORMAL,
        WITHOUT_EVENT,
        DIRECT;
    }
}
