package net.minecraft.network;

import com.google.common.base.Charsets;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import io.netty.channel.ChannelFutureListener;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelInboundHandlerAdapter;
import java.net.InetSocketAddress;
import net.minecraft.server.MinecraftServer;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class PingResponseHandler extends ChannelInboundHandlerAdapter {
   private static final Logger logger = LogManager.getLogger();
   private NetworkSystem networkSystem;

   public PingResponseHandler(NetworkSystem var1) {
      this.networkSystem = var1;
   }

   // CFNOTE: Handled exception range with multiple entry points by splitting it
   // CFNOTE: Duplicated exception handlers to handle obfuscated exceptions
   // CFNOTE: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // CFNOTE: One or more variable merging failures!
   // CFNOTE: Could not properly define all variable types!
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void channelRead(ChannelHandlerContext var1, Object var2) throws Exception {
      label1415: {
         ByteBuf var3 = (ByteBuf)var2;
         var3.markReaderIndex();
         boolean var4 = true;
         boolean var255 = false /* VF: Semaphore variable */;

         label1405: {
            label1426: {
               <unknown> var15;
               label1402: {
                  label1410: {
                     InetSocketAddress var5;
                     MinecraftServer var6;
                     label1411: {
                        try {
                           var255 = true;
                           if (var3.readUnsignedByte() != 254) {
                              var255 = false;
                              break label1426;
                           }

                           var5 = (InetSocketAddress)var1.channel().remoteAddress();
                           var6 = this.networkSystem.getServer();
                           int var7 = var3.readableBytes();
                           switch (var7) {
                              case 0:
                                 logger.debug("Ping: (<1.3.x) from {}:{}", new Object[]{var5.getAddress(), var5.getPort()});
                                 String var8 = String.format("%s§%d§%d", var6.getMOTD(), var6.getCurrentPlayerCount(), var6.getMaxPlayers());
                                 this.writeAndFlush(var1, this.getStringBuffer(var8));
                                 var255 = false;
                                 break label1410;
                              case 1:
                                 if (var3.readUnsignedByte() != 1) {
                                    var255 = false;
                                    break label1405;
                                 }

                                 var255 = false;
                                 break label1411;
                           }

                           var255 = false;
                        } catch (RuntimeException var275) {
                        } finally {
                           if (var255) {
                              if (!var4) {
                                 throw var15_1;
                              }
                              break label1402;
                           }
                        }

                        boolean var233 = false /* VF: Semaphore variable */;

                        boolean var10000;
                        label1387: {
                           label1386: {
                              try {
                                 var233 = true;
                                 if (var3.readUnsignedByte() == 1) {
                                    var233 = false;
                                    break label1386;
                                 }

                                 var233 = false;
                              } catch (RuntimeException var273) {
                              } finally {
                                 if (var233) {
                                    if (!var4) {
                                       throw var15_2;
                                    }
                                    break label1402;
                                 }
                              }

                              var10000 = false;
                              break label1387;
                           }

                           var10000 = true;
                        }

                        boolean var211 = false /* VF: Semaphore variable */;

                        boolean var10001;
                        label1376: {
                           label1375: {
                              try {
                                 var211 = true;
                                 boolean var10 = var10000;
                                 var10000 = var10;
                                 if (var3.readUnsignedByte() == 250) {
                                    var211 = false;
                                    break label1375;
                                 }

                                 var211 = false;
                              } catch (RuntimeException var271) {
                              } finally {
                                 if (var211) {
                                    if (!var4) {
                                       throw var15_3;
                                    }
                                    break label1402;
                                 }
                              }

                              var10001 = false;
                              break label1376;
                           }

                           var10001 = true;
                        }

                        boolean var189 = false /* VF: Semaphore variable */;

                        int var11;
                        label1365: {
                           label1364: {
                              try {
                                 var189 = true;
                                 boolean var277 = var10000 & var10001;
                                 var277 &= "MC|PingHost".equals(new String(var3.readBytes(var3.readShort() * 2).array(), Charsets.UTF_16BE));
                                 var11 = var3.readUnsignedShort();
                                 var10000 = var277;
                                 if (var3.readUnsignedByte() >= 73) {
                                    var189 = false;
                                    break label1364;
                                 }

                                 var189 = false;
                              } catch (RuntimeException var269) {
                              } finally {
                                 if (var189) {
                                    if (!var4) {
                                       throw var15_4;
                                    }
                                    break label1402;
                                 }
                              }

                              var10001 = false;
                              break label1365;
                           }

                           var10001 = true;
                        }

                        boolean var167 = false /* VF: Semaphore variable */;

                        label1354: {
                           label1353: {
                              try {
                                 var167 = true;
                                 boolean var279 = var10000 & var10001;
                                 var10000 = var279;
                                 if (3 + var3.readBytes(var3.readShort() * 2).array().length + 4 == var11) {
                                    var167 = false;
                                    break label1353;
                                 }

                                 var167 = false;
                              } catch (RuntimeException var267) {
                              } finally {
                                 if (var167) {
                                    if (!var4) {
                                       throw var15_5;
                                    }
                                    break label1402;
                                 }
                              }

                              var10001 = false;
                              break label1354;
                           }

                           var10001 = true;
                        }

                        boolean var145 = false /* VF: Semaphore variable */;

                        label1343: {
                           label1342: {
                              try {
                                 var145 = true;
                                 boolean var280 = var10000 & var10001;
                                 var10000 = var280;
                                 if (var3.readInt() <= 65535) {
                                    var145 = false;
                                    break label1342;
                                 }

                                 var145 = false;
                              } catch (RuntimeException var265) {
                              } finally {
                                 if (var145) {
                                    if (!var4) {
                                       throw var15_6;
                                    }
                                    break label1402;
                                 }
                              }

                              var10001 = false;
                              break label1343;
                           }

                           var10001 = true;
                        }

                        boolean var123 = false /* VF: Semaphore variable */;

                        label1332: {
                           label1331: {
                              try {
                                 var123 = true;
                                 boolean var281 = var10000 & var10001;
                                 var10000 = var281;
                                 if (var3.readableBytes() == 0) {
                                    var123 = false;
                                    break label1331;
                                 }

                                 var123 = false;
                              } catch (RuntimeException var263) {
                              } finally {
                                 if (var123) {
                                    if (!var4) {
                                       throw var15_7;
                                    }
                                    break label1402;
                                 }
                              }

                              var10001 = false;
                              break label1332;
                           }

                           var10001 = true;
                        }

                        boolean var282 = var10000 & var10001;
                        if (!var282) {
                           var3.resetReaderIndex();
                           var1.channel().pipeline().remove("legacy_query");
                           var1.fireChannelRead(var2);
                           return;
                        }

                        boolean var80 = false /* VF: Semaphore variable */;

                        try {
                           var80 = true;
                           logger.debug("Ping: (1.6) from {}:{}", new Object[]{var5.getAddress(), var5.getPort()});
                           String var12 = String.format(
                              "§1\u0000%d\u0000%s\u0000%s\u0000%d\u0000%d",
                              127,
                              var6.getMinecraftVersion(),
                              var6.getMOTD(),
                              var6.getCurrentPlayerCount(),
                              var6.getMaxPlayers()
                           );
                           ByteBuf var13 = this.getStringBuffer(var12);

                           try {
                              this.writeAndFlush(var1, var13);
                           } finally {
                              var13.release();
                           }

                           var80 = false;
                           break label1410;
                        } catch (RuntimeException var258) {
                        } finally {
                           if (var80) {
                              if (!var4) {
                                 throw var15_8;
                              }
                              break label1402;
                           }
                        }
                     }

                     boolean var58 = false /* VF: Semaphore variable */;

                     try {
                        var58 = true;
                        logger.debug("Ping: (1.4-1.5.x) from {}:{}", new Object[]{var5.getAddress(), var5.getPort()});
                        String var9 = String.format(
                           "§1\u0000%d\u0000%s\u0000%s\u0000%d\u0000%d",
                           127,
                           var6.getMinecraftVersion(),
                           var6.getMOTD(),
                           var6.getCurrentPlayerCount(),
                           var6.getMaxPlayers()
                        );
                        this.writeAndFlush(var1, this.getStringBuffer(var9));
                        var58 = false;
                     } catch (RuntimeException var259) {
                     } finally {
                        if (var58) {
                           if (!var4) {
                              throw var15_9;
                           }
                           break label1402;
                        }
                     }
                  }

                  label1316:
                  try {
                     try {
                        var3.release();
                        var4 = false;
                        return;
                     } catch (RuntimeException var257) {
                     }
                  } finally {
                     if (!var4) {
                        throw var15_11;
                     }
                     break label1316;
                  }
               }

               var3.resetReaderIndex();
               var1.channel().pipeline().remove("legacy_query");
               var1.fireChannelRead(var2);
               throw var15_10;
            }

            var3.resetReaderIndex();
            var1.channel().pipeline().remove("legacy_query");
            var1.fireChannelRead(var2);
            return;
         }

         var3.resetReaderIndex();
         var1.channel().pipeline().remove("legacy_query");
         var1.fireChannelRead(var2);
      }
   }

   private void writeAndFlush(ChannelHandlerContext var1, ByteBuf var2) {
      var1.pipeline().firstContext().writeAndFlush(var2).addListener(ChannelFutureListener.CLOSE);
   }

   private ByteBuf getStringBuffer(String var1) {
      ByteBuf var2 = Unpooled.buffer();
      var2.writeByte(255);
      char[] var3 = var1.toCharArray();
      var2.writeShort(var3.length);

      for (char var7 : var3) {
         var2.writeChar(var7);
      }

      return var2;
   }
}
