package net.minecraft.network;

import a.core.util.C152;
import a.core.util.C240;
import a.core.util.C28;
import a.core.enum.C327;
import a.core.util.C343;
import a.modules.impl.render.C359;
import a.core.enum.C36;
import a.core.util.C39;
import a.core.util.C56;
import a.core.util.C73;
import a.core.util.C76;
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
         return new NioEventLoopGroup(0, new ThreadFactoryBuilder().setNameFormat("Netty Client IO #%d").setDaemon(true).build());
      }
   };
   public static final LazyLoadBase<EpollEventLoopGroup> CLIENT_EPOLL_EVENTLOOP = new LazyLoadBase<EpollEventLoopGroup>() {
      protected EpollEventLoopGroup load() {
         return new EpollEventLoopGroup(0, new ThreadFactoryBuilder().setNameFormat("Netty Epoll Client IO #%d").setDaemon(true).build());
      }
   };
   public static final LazyLoadBase<LocalEventLoopGroup> CLIENT_LOCAL_EVENTLOOP = new LazyLoadBase<LocalEventLoopGroup>() {
      protected LocalEventLoopGroup load() {
         return new LocalEventLoopGroup(0, new ThreadFactoryBuilder().setNameFormat("Netty Local Client IO #%d").setDaemon(true).build());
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

   public NetworkManager(EnumPacketDirection var1) {
      this.direction = var1;
   }

   public void channelActive(ChannelHandlerContext var1) throws Exception {
      super.channelActive(var1);
      this.channel = var1.channel();
      this.socketAddress = this.channel.remoteAddress();

      try {
         this.setConnectionState(EnumConnectionState.HANDSHAKING);
      } catch (Throwable var3) {
         logger.fatal(var3);
      }
   }

   public void setConnectionState(EnumConnectionState var1) {
      this.channel.attr(attrKeyConnectionState).set(var1);
      this.channel.config().setAutoRead(true);
      logger.debug("Enabled auto read");
   }

   public void channelInactive(ChannelHandlerContext var1) throws Exception {
      C73.reset();
      C240.reset();
      C36.reset();
      C327.reset();
      this.closeChannel(new ChatComponentTranslation("disconnect.endOfStream"));
   }

   public void exceptionCaught(ChannelHandlerContext var1, Throwable var2) {
      ChatComponentTranslation var3;
      if (var2 instanceof TimeoutException) {
         var3 = new ChatComponentTranslation("disconnect.timeout");
      } else {
         var3 = new ChatComponentTranslation("disconnect.genericReason", "Internal Exception: " + var2);
      }

      this.closeChannel(var3);
   }

   // CFNOTE: Duplicated exception handlers to handle obfuscated exceptions
   protected void channelRead0(ChannelHandlerContext var1, Packet var2) throws Exception {
      if (this.channel.isOpen()) {
         Packet var4;
         try {
            C39 var3 = new C39(var2);
            C359.INSTANCE.getEventProtocol().handleEvent(var3);
            var4 = var3.getPacket();
            if (var3.isCancelled()) {
               return;
            }
         } catch (ThreadQuickExitException var6) {
            return;
         }

         if (var4 == null) {
            return;
         }

         try {
            if (!C73.offerInbound(var4)) {
               var4.processPacket(this.packetListener);
            }
         } catch (ThreadQuickExitException var5) {
         }
      }
   }

   public void setNetHandler(INetHandler var1) {
      Validate.notNull(var1, "packetListener", new Object[0]);
      logger.debug("Set listener of {} to {}", new Object[]{this, var1});
      this.packetListener = var1;
   }

   public void sendPacket(Packet var1) {
      this.sendPacketInternal(var1, NetworkManager.PacketPolicy.NORMAL, null);
   }

   public void sendPacket(Packet var1, boolean var2) {
      this.sendPacketInternal(var1, var2 ? NetworkManager.PacketPolicy.WITHOUT_EVENT : NetworkManager.PacketPolicy.NORMAL, null);
   }

   public void sendPacketWithoutEvent(Packet var1) {
      this.sendPacketInternal(var1, NetworkManager.PacketPolicy.WITHOUT_EVENT, null);
   }

   public void sendPacketDirect(Packet var1) {
      this.sendPacketInternal(var1, NetworkManager.PacketPolicy.DIRECT, null);
   }

   private void sendPacketInternal(Packet var1, NetworkManager.PacketPolicy var2, GenericFutureListener<? extends Future<? super Void>>[] var3) {
      if (var1 != null) {
         if (this.isChannelOpen()) {
            if (var2 == NetworkManager.PacketPolicy.NORMAL) {
               C56 var4 = new C56(var1);
               C359.INSTANCE.getEventProtocol().handleEvent(var4);
               if (var4.isCancelled()) {
                  return;
               }

               var1 = var4.getPacket();
               if (var1 == null) {
                  return;
               }
            }

            if (var2 != NetworkManager.PacketPolicy.DIRECT && C73.offerOutbound(var1)) {
               return;
            }

            C327.onPacket(var1);
            C359.INSTANCE.getPlayerStateManager().handlePacket(var1);
            this.flushOutboundQueue();
            this.dispatchPacket(var1, var3);
         } else {
            this.readWriteLock.writeLock().lock();

            try {
               this.outboundPacketsQueue.add(new NetworkManager.InboundHandlerTuplePacketListener(var1, var3));
            } finally {
               this.readWriteLock.writeLock().unlock();
            }
         }
      }
   }

   public void sendPacket(
      Packet var1, GenericFutureListener<? extends Future<? super Void>> var2, GenericFutureListener<? extends Future<? super Void>>... var3
   ) {
      this.sendPacketInternal(
         var1, NetworkManager.PacketPolicy.WITHOUT_EVENT, (GenericFutureListener<? extends Future<? super Void>>[])ArrayUtils.add(var3, 0, var2)
      );
   }

   public void processPacketDirect(Packet var1) {
      if (var1 != null && this.isChannelOpen()) {
         try {
            var1.processPacket(this.packetListener);
         } catch (ThreadQuickExitException var2) {
         }
      }
   }

   private void dispatchPacket(Packet var1, GenericFutureListener<? extends Future<? super Void>>[] var2) {
      EnumConnectionState var3 = EnumConnectionState.getFromPacket(var1);
      EnumConnectionState var4 = (EnumConnectionState)this.channel.attr(attrKeyConnectionState).get();
      if (var4 != var3) {
         logger.debug("Disabled auto read");
         this.channel.config().setAutoRead(false);
      }

      if (this.channel.eventLoop().inEventLoop()) {
         if (var3 != var4) {
            this.setConnectionState(var3);
         }

         ChannelFuture var5 = this.channel.writeAndFlush(var1);
         if (var2 != null) {
            var5.addListeners(var2);
         }

         var5.addListener(ChannelFutureListener.FIRE_EXCEPTION_ON_FAILURE);
      } else {
         this.channel.eventLoop().execute(() -> {
            if (var3 != var4) {
               this.setConnectionState(var3);
            }

            ChannelFuture var5x = this.channel.writeAndFlush(var1);
            if (var2 != null) {
               var5x.addListeners(var2);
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

   public void closeChannel(IChatComponent var1) {
      if (this.channel.isOpen()) {
         C73.reset();
         C240.reset();
         C36.reset();
         C327.reset();
         this.channel.close().awaitUninterruptibly();
         this.terminationReason = var1;
      }
   }

   public boolean isLocalChannel() {
      return this.channel instanceof LocalChannel || this.channel instanceof LocalServerChannel;
   }

   public static NetworkManager createNetworkManagerAndConnect(InetAddress var0, int var1, boolean var2) {
      final NetworkManager var3 = new NetworkManager(EnumPacketDirection.CLIENTBOUND);
      Class<EpollSocketChannel> var4;
      LazyLoadBase var5;
      if (Epoll.isAvailable() && var2) {
         var4 = EpollSocketChannel.class;
         var5 = CLIENT_EPOLL_EVENTLOOP;
      } else {
         var4 = NioSocketChannel.class;
         var5 = CLIENT_NIO_EVENTLOOP;
      }

      ((Bootstrap)((Bootstrap)((Bootstrap)new Bootstrap().group((EventLoopGroup)var5.getValue()))
               .handler(
                  new ChannelInitializer<Channel>() {
                     protected void initChannel(Channel var1) {
                        try {
                           var1.config().setOption(ChannelOption.TCP_NODELAY, true);
                        } catch (ChannelException var3x) {
                        }

                        var1.pipeline()
                           .addLast("timeout", new ReadTimeoutHandler(30))
                           .addLast("splitter", new MessageDeserializer2())
                           .addLast("decoder", new MessageDeserializer(EnumPacketDirection.CLIENTBOUND))
                           .addLast("prepender", new MessageSerializer2())
                           .addLast("encoder", new MessageSerializer(EnumPacketDirection.SERVERBOUND))
                           .addLast("packet_handler", var3);
                        if (var1 instanceof SocketChannel && C28.getInstance().getVersion() != 47) {
                           UserConnectionImpl var2x = new UserConnectionImpl(var1, true);
                           new ProtocolPipelineImpl(var2x);
                           var1.pipeline().addBefore("encoder", "via-encoder", new C343(var2x)).addBefore("decoder", "via-decoder", new C152(var2x));
                        }
                     }
                  }
               ))
            .channel(var4))
         .connect(var0, var1)
         .syncUninterruptibly();
      return var3;
   }

   public static NetworkManager provideLocalClient(SocketAddress var0) {
      final NetworkManager var1 = new NetworkManager(EnumPacketDirection.CLIENTBOUND);
      ((Bootstrap)((Bootstrap)((Bootstrap)new Bootstrap().group((EventLoopGroup)CLIENT_LOCAL_EVENTLOOP.getValue())).handler(new ChannelInitializer<Channel>() {
         protected void initChannel(Channel var1x) throws Exception {
            var1x.pipeline().addLast("packet_handler", var1);
         }
      })).channel(LocalChannel.class)).connect(var0).syncUninterruptibly();
      return var1;
   }

   public void enableEncryption(SecretKey var1) {
      this.isEncrypted = true;
      this.channel.pipeline().addBefore("splitter", "decrypt", new NettyEncryptingDecoder(CryptManager.createNetCipherInstance(2, var1)));
      this.channel.pipeline().addBefore("prepender", "encrypt", new NettyEncryptingEncoder(CryptManager.createNetCipherInstance(1, var1)));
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

   public void setCompressionTreshold(int var1) {
      if (var1 >= 0) {
         if (this.channel.pipeline().get("decompress") instanceof NettyCompressionDecoder) {
            ((NettyCompressionDecoder)this.channel.pipeline().get("decompress")).setCompressionTreshold(var1);
         } else {
            C76.decodeEncodePlacement(this.channel.pipeline(), "decoder", "decompress", new NettyCompressionDecoder(var1));
         }

         if (this.channel.pipeline().get("compress") instanceof NettyCompressionEncoder) {
            ((NettyCompressionEncoder)this.channel.pipeline().get("decompress")).setCompressionTreshold(var1);
         } else {
            C76.decodeEncodePlacement(this.channel.pipeline(), "encoder", "compress", new NettyCompressionEncoder(var1));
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

      public InboundHandlerTuplePacketListener(Packet var1, GenericFutureListener<? extends Future<? super Void>>... var2) {
         this.packet = var1;
         this.futureListeners = var2;
      }
   }

   private static enum PacketPolicy {
      NORMAL,
      WITHOUT_EVENT,
      DIRECT;
   }
}
