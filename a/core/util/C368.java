package a.core.util;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpServer;
import com.wrapper.spotify.SpotifyApi;
import com.wrapper.spotify.SpotifyHttpManager;
import com.wrapper.spotify.SpotifyApi.Builder;
import com.wrapper.spotify.exceptions.detailed.UnauthorizedException;
import com.wrapper.spotify.model_objects.credentials.AuthorizationCodeCredentials;
import com.wrapper.spotify.model_objects.miscellaneous.CurrentlyPlayingContext;
import com.wrapper.spotify.model_objects.specification.Track;
import com.wrapper.spotify.requests.authorization.authorization_code.AuthorizationCodeUriRequest;
import com.wrapper.spotify.requests.authorization.authorization_code.pkce.AuthorizationCodePKCERequest;
import java.awt.Desktop;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.io.PrintStream;
import java.net.InetSocketAddress;
import java.net.URI;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import net.minecraft.util.EnumChatFormatting;
import wrynmzmfnvfsyokt.mpmpknulvboktiny;

public class C368 implements C387 {
   public static final String CODE_CHALLENGE = "W-zI5L1Wk-z15Jf-BCmH0Dv3Gdqll-z3fuGs8CZsDeo";
   private static final String f2247 = "247961bb916d48375b82420942e0363beab4227f74da68334ffd5b53";
   public static final Gson GSON;
   public static final File CLIENT_ID_DIR;
   private int f2248;
   private volatile boolean f2249;
   private final AtomicBoolean f2250;
   public SpotifyApi spotifyApi;
   public AuthorizationCodeUriRequest authCodeUriRequest;
   public Track currentTrack;
   public CurrentlyPlayingContext currentPlayingContext;
   public boolean authenticated;
   private HttpServer f2251;
   private final C384 f2252;
   private static int f2253;
   private transient int f2254;
   private static byte[] f2255 = m2247();
   private static String[] f2256 = new String[13];

   public C368() {
      int var14 = 1540133116;
      this.f2254 = 1584875930 ^ f2253;

      while (true) {
         switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var14)) {
            case 31195940:
               var14 = 476724853;
            case 1521050584:
               var14 = 1838920789 ^ var14;
               this.f2248 = 2;
               var14 = 1019825842 ^ var14;
               this.f2249 = false;
               var14 = 1426554948 ^ var14;
               AtomicBoolean var9 = new AtomicBoolean(false);
               this.f2250 = var9;
               int var10000 = 1482058296 ^ var14;
               C384 var11 = var1 -> {
                  int var44;
                  var44 = 1800294153;
                  label267:
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == 1517451339) {
                     var44 = 82670651;
                     String var2 = ewtjabctir(m2261(), var44);
                     EnumChatFormatting var3 = EnumChatFormatting.GREEN;
                     String var4 = ewtjabctir(m2262(), var44);
                     C129.print(var2, var3, var4);
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != 661365208) {
                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != 661365208) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != 1993384380);

                        throw new IOException("double");
                     }

                     label293: {
                        label261: {
                           label260: {
                              label259: {
                                 label294: {
                                    label257: {
                                       var44 = 961910199;
                                       SpotifyApi var8 = this.spotifyApi;
                                       String var36 = ewtjabctir(m2263(), var44);
                                       AuthorizationCodePKCERequest var5 = var8.authorizationCodePKCE(var1, var36).build();
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == -894652999) {
                                          var44 = 307342999;

                                          try {
                                             AuthorizationCodeCredentials var6 = var5.execute();
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != -1836223304) {
                                                break label257;
                                             }

                                             var44 = 1292683535;
                                             SpotifyApi var14x = this.spotifyApi;
                                             String var27 = var6.getAccessToken();
                                             var14x.setAccessToken(var27);
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != 1751533690) {
                                                break label294;
                                             }

                                             var44 = 229859030;
                                             SpotifyApi var16x = this.spotifyApi;
                                             String var29 = var6.getRefreshToken();
                                             var16x.setRefreshToken(var29);
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != 1838872240) {
                                                break label294;
                                             }

                                             var44 = 854467096;
                                             int var32 = var6.getExpiresIn();
                                             this.f2248 = var32;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != -1754197823) {
                                                break label259;
                                             }

                                             var44 = 1473114935;
                                             boolean var33 = true;
                                             this.f2249 = var33;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != -1099982406) {
                                                break label259;
                                             }

                                             var44 = 321564760;
                                             boolean var34 = true;
                                             this.authenticated = var34;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != -1722449216) {
                                                break label260;
                                             }

                                             var44 = 1632406730;
                                             Runnable var38 = () -> {
                                                int var65x;
                                                label613: {
                                                   label612: {
                                                      label611: {
                                                         label645: {
                                                            label609: {
                                                               label608: {
                                                                  label607: {
                                                                     label606: {
                                                                        label627: {
                                                                           var65x = 1663296700;
                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var65x) == 421471715) {
                                                                              var65x = 2057632141;

                                                                              while (true) {
                                                                                 if (Thread.currentThread().isInterrupted() != (2057632141 ^ var65x)) {
                                                                                    int var116 = 1010588719 ^ var65x;
                                                                                    return;
                                                                                 }

                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var65x) != -718812053) {
                                                                                    break label627;
                                                                                 }

                                                                                 var65x ^= 559076263;

                                                                                 label675: {
                                                                                    Exception var10000xx;
                                                                                    label578: {
                                                                                       label577: {
                                                                                          label576: {
                                                                                             label575: {
                                                                                                label574: {
                                                                                                   label573: {
                                                                                                      label572: {
                                                                                                         label571: {
                                                                                                            label570: {
                                                                                                               label569: {
                                                                                                                  label568: {
                                                                                                                     label567: {
                                                                                                                        label566: {
                                                                                                                           label565: {
                                                                                                                              label622: {
                                                                                                                                 label623: {
                                                                                                                                    try {
                                                                                                                                       TimeUnit var7 = TimeUnit.SECONDS;
                                                                                                                                       int var37 = this.f2248;
                                                                                                                                       byte var3x = (byte)(
                                                                                                                                          1542859286 ^ var65x
                                                                                                                                       );
                                                                                                                                       int var38x = var37
                                                                                                                                          - var3x;
                                                                                                                                       byte var59x = (byte)(
                                                                                                                                          1542859316 ^ var65x
                                                                                                                                       );
                                                                                                                                       long var40x = Math.max(
                                                                                                                                          var38x, var59x
                                                                                                                                       );
                                                                                                                                       var7.sleep(var40x);
                                                                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                             var65x
                                                                                                                                          )
                                                                                                                                          != -542027438) {
                                                                                                                                          break label606;
                                                                                                                                       }

                                                                                                                                       var65x ^= 1425362434;
                                                                                                                                       AtomicBoolean var9x = this.f2250;
                                                                                                                                       byte var42 = (byte)(
                                                                                                                                          251880488 ^ var65x
                                                                                                                                       );
                                                                                                                                       byte var60x = (byte)(
                                                                                                                                          251880489 ^ var65x
                                                                                                                                       );
                                                                                                                                       if (var9x.compareAndSet(
                                                                                                                                             (boolean)var42,
                                                                                                                                             (boolean)var60x
                                                                                                                                          )
                                                                                                                                          == (
                                                                                                                                             251880488 ^ var65x
                                                                                                                                          )) {
                                                                                                                                          break label623;
                                                                                                                                       }

                                                                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                             var65x
                                                                                                                                          )
                                                                                                                                          != 2015043904) {
                                                                                                                                          break label609;
                                                                                                                                       }
                                                                                                                                    } catch (Exception var74) {
                                                                                                                                       var10000xx = var74;
                                                                                                                                       switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(
                                                                                                                                          var65x
                                                                                                                                       )) {
                                                                                                                                          case -2009190814:
                                                                                                                                             break label565;
                                                                                                                                          case -2003127095:
                                                                                                                                             break label570;
                                                                                                                                          case -1960725509:
                                                                                                                                             break label574;
                                                                                                                                          case -1484926408:
                                                                                                                                             break label569;
                                                                                                                                          case -1248506621:
                                                                                                                                             break label572;
                                                                                                                                          case -542027438:
                                                                                                                                             break label568;
                                                                                                                                          case -541197294:
                                                                                                                                             break label575;
                                                                                                                                          case -285304584:
                                                                                                                                             break label622;
                                                                                                                                          case 615357049:
                                                                                                                                             break label573;
                                                                                                                                          case 861003408:
                                                                                                                                             break label571;
                                                                                                                                          case 1090770401:
                                                                                                                                             break label567;
                                                                                                                                          case 1137520544:
                                                                                                                                             break label566;
                                                                                                                                          case 1755513563:
                                                                                                                                             break label577;
                                                                                                                                          case 2015043904:
                                                                                                                                             break label576;
                                                                                                                                          default:
                                                                                                                                             throw new RuntimeException(
                                                                                                                                                "Error in hash"
                                                                                                                                             );
                                                                                                                                       }
                                                                                                                                    }

                                                                                                                                    var65x ^= 125485532;

                                                                                                                                    try {
                                                                                                                                       byte var43 = (byte)(
                                                                                                                                          142190068 ^ var65x
                                                                                                                                       );
                                                                                                                                       this.f2249 = (boolean)var43;
                                                                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                             var65x
                                                                                                                                          )
                                                                                                                                          != 1137520544) {
                                                                                                                                          break label645;
                                                                                                                                       }

                                                                                                                                       var65x ^= 1701692847;
                                                                                                                                       PrintStream var12 = System.out;
                                                                                                                                       String var44x = ewtjabctir(
                                                                                                                                          m2266(), var65x
                                                                                                                                       );
                                                                                                                                       var12.println(var44x);
                                                                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                             var65x
                                                                                                                                          )
                                                                                                                                          != 1755513563) {
                                                                                                                                          break label611;
                                                                                                                                       }

                                                                                                                                       var65x ^= 1543976642;
                                                                                                                                       SpotifyApi var14xx = this.spotifyApi;
                                                                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                             var65x
                                                                                                                                          )
                                                                                                                                          != -2003127095) {
                                                                                                                                          break label608;
                                                                                                                                       }

                                                                                                                                       var65x ^= 930704715;
                                                                                                                                       AuthorizationCodeCredentials var4x = var14xx.authorizationCodePKCERefresh()
                                                                                                                                          .build()
                                                                                                                                          .execute();
                                                                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                             var65x
                                                                                                                                          )
                                                                                                                                          != 861003408) {
                                                                                                                                          break label612;
                                                                                                                                       }

                                                                                                                                       var65x ^= 587171997;
                                                                                                                                       SpotifyApi var19 = this.spotifyApi;
                                                                                                                                       String var46x = var4x.getAccessToken();
                                                                                                                                       var19.setAccessToken(
                                                                                                                                          var46x
                                                                                                                                       );
                                                                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                             var65x
                                                                                                                                          )
                                                                                                                                          != 615357049) {
                                                                                                                                          break label606;
                                                                                                                                       }

                                                                                                                                       var65x ^= 2137132237;
                                                                                                                                       SpotifyApi var21x = this.spotifyApi;
                                                                                                                                       String var48x = var4x.getRefreshToken();
                                                                                                                                       var21x.setRefreshToken(
                                                                                                                                          var48x
                                                                                                                                       );
                                                                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                             var65x
                                                                                                                                          )
                                                                                                                                          != -541197294) {
                                                                                                                                          break label627;
                                                                                                                                       }

                                                                                                                                       var65x ^= 759502370;
                                                                                                                                       int var51x = var4x.getExpiresIn();
                                                                                                                                       this.f2248 = var51x;
                                                                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                             var65x
                                                                                                                                          )
                                                                                                                                          != -1248506621) {
                                                                                                                                          break label606;
                                                                                                                                       }

                                                                                                                                       var65x ^= 1586680604;
                                                                                                                                       byte var52x = (byte)(
                                                                                                                                          673217213 ^ var65x
                                                                                                                                       );
                                                                                                                                       this.f2249 = (boolean)var52x;
                                                                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                             var65x
                                                                                                                                          )
                                                                                                                                          != 1090770401) {
                                                                                                                                          break label606;
                                                                                                                                       }
                                                                                                                                    } catch (Throwable var72) {
                                                                                                                                       Throwable var81 = var72;
                                                                                                                                       switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(
                                                                                                                                          var65x
                                                                                                                                       )) {
                                                                                                                                          case -2003127095:
                                                                                                                                             var65x = m2276(
                                                                                                                                                var65x,
                                                                                                                                                1081565414
                                                                                                                                             );
                                                                                                                                             break;
                                                                                                                                          case -1248506621:
                                                                                                                                             var65x = m2276(
                                                                                                                                                var65x,
                                                                                                                                                131506143
                                                                                                                                             );
                                                                                                                                             break;
                                                                                                                                          case -541197294:
                                                                                                                                             var65x ^= 714312189;
                                                                                                                                             break;
                                                                                                                                          case 615357049:
                                                                                                                                             var65x ^= 1441891632;
                                                                                                                                             break;
                                                                                                                                          case 861003408:
                                                                                                                                             var65x = m2276(
                                                                                                                                                var65x,
                                                                                                                                                1997409709
                                                                                                                                             );
                                                                                                                                             break;
                                                                                                                                          case 1090770401:
                                                                                                                                             var65x ^= 1497648323;
                                                                                                                                             break;
                                                                                                                                          case 1137520544:
                                                                                                                                             var65x ^= 2031981451;
                                                                                                                                             break;
                                                                                                                                          case 1755513563:
                                                                                                                                             var65x ^= 477124132;
                                                                                                                                             break;
                                                                                                                                          default:
                                                                                                                                             throw new RuntimeException(
                                                                                                                                                "Error in hash"
                                                                                                                                             );
                                                                                                                                       }

                                                                                                                                       try {
                                                                                                                                          Throwable var5x = var81;
                                                                                                                                          AtomicBoolean var35x = this.f2250;
                                                                                                                                          byte var58x = (byte)(
                                                                                                                                             1902392959
                                                                                                                                                ^ var65x
                                                                                                                                          );
                                                                                                                                          var35x.set(
                                                                                                                                             (boolean)var58x
                                                                                                                                          );
                                                                                                                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                                var65x
                                                                                                                                             )
                                                                                                                                             == -1960725509) {
                                                                                                                                             var65x ^= 543421363;
                                                                                                                                             throw var5x;
                                                                                                                                          }
                                                                                                                                          break label607;
                                                                                                                                       } catch (Exception var70) {
                                                                                                                                          var10000xx = var70;
                                                                                                                                          switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(
                                                                                                                                             var65x
                                                                                                                                          )) {
                                                                                                                                             case -2009190814:
                                                                                                                                                break label565;
                                                                                                                                             case -2003127095:
                                                                                                                                                break label570;
                                                                                                                                             case -1960725509:
                                                                                                                                                break label574;
                                                                                                                                             case -1484926408:
                                                                                                                                                break label569;
                                                                                                                                             case -1248506621:
                                                                                                                                                break label572;
                                                                                                                                             case -542027438:
                                                                                                                                                break label568;
                                                                                                                                             case -541197294:
                                                                                                                                                break label575;
                                                                                                                                             case -285304584:
                                                                                                                                                break label622;
                                                                                                                                             case 615357049:
                                                                                                                                                break label573;
                                                                                                                                             case 861003408:
                                                                                                                                                break label571;
                                                                                                                                             case 1090770401:
                                                                                                                                                break label567;
                                                                                                                                             case 1137520544:
                                                                                                                                                break label566;
                                                                                                                                             case 1755513563:
                                                                                                                                                break label577;
                                                                                                                                             case 2015043904:
                                                                                                                                                break label576;
                                                                                                                                             default:
                                                                                                                                                throw new RuntimeException(
                                                                                                                                                   "Error in hash"
                                                                                                                                                );
                                                                                                                                          }
                                                                                                                                       }
                                                                                                                                    } catch (Exception var73) {
                                                                                                                                       var10000xx = var73;
                                                                                                                                       switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(
                                                                                                                                          var65x
                                                                                                                                       )) {
                                                                                                                                          case -2009190814:
                                                                                                                                             break label565;
                                                                                                                                          case -2003127095:
                                                                                                                                             break label570;
                                                                                                                                          case -1960725509:
                                                                                                                                             break label574;
                                                                                                                                          case -1484926408:
                                                                                                                                             break label569;
                                                                                                                                          case -1248506621:
                                                                                                                                             break label572;
                                                                                                                                          case -542027438:
                                                                                                                                             break label568;
                                                                                                                                          case -541197294:
                                                                                                                                             break label575;
                                                                                                                                          case -285304584:
                                                                                                                                             break label622;
                                                                                                                                          case 615357049:
                                                                                                                                             break label573;
                                                                                                                                          case 861003408:
                                                                                                                                             break label571;
                                                                                                                                          case 1090770401:
                                                                                                                                             break label567;
                                                                                                                                          case 1137520544:
                                                                                                                                             break label566;
                                                                                                                                          case 1755513563:
                                                                                                                                             break label577;
                                                                                                                                          case 2015043904:
                                                                                                                                             break label576;
                                                                                                                                          default:
                                                                                                                                             throw new RuntimeException(
                                                                                                                                                "Error in hash"
                                                                                                                                             );
                                                                                                                                       }
                                                                                                                                    }

                                                                                                                                    var65x ^= 1020248315;

                                                                                                                                    try {
                                                                                                                                       AtomicBoolean var25 = this.f2250;
                                                                                                                                       byte var53x = (byte)(
                                                                                                                                          351255111 ^ var65x
                                                                                                                                       );
                                                                                                                                       var25.set(
                                                                                                                                          (boolean)var53x
                                                                                                                                       );
                                                                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                             var65x
                                                                                                                                          )
                                                                                                                                          != -1484926408) {
                                                                                                                                          break label606;
                                                                                                                                       }

                                                                                                                                       var65x ^= 154167640;
                                                                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                             var65x
                                                                                                                                          )
                                                                                                                                          != -285304584) {
                                                                                                                                          break label608;
                                                                                                                                       }
                                                                                                                                    } catch (Exception var71) {
                                                                                                                                       var10000xx = var71;
                                                                                                                                       switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(
                                                                                                                                          var65x
                                                                                                                                       )) {
                                                                                                                                          case -2009190814:
                                                                                                                                             break label565;
                                                                                                                                          case -2003127095:
                                                                                                                                             break label570;
                                                                                                                                          case -1960725509:
                                                                                                                                             break label574;
                                                                                                                                          case -1484926408:
                                                                                                                                             break label569;
                                                                                                                                          case -1248506621:
                                                                                                                                             break label572;
                                                                                                                                          case -542027438:
                                                                                                                                             break label568;
                                                                                                                                          case -541197294:
                                                                                                                                             break label575;
                                                                                                                                          case -285304584:
                                                                                                                                             break label622;
                                                                                                                                          case 615357049:
                                                                                                                                             break label573;
                                                                                                                                          case 861003408:
                                                                                                                                             break label571;
                                                                                                                                          case 1090770401:
                                                                                                                                             break label567;
                                                                                                                                          case 1137520544:
                                                                                                                                             break label566;
                                                                                                                                          case 1755513563:
                                                                                                                                             break label577;
                                                                                                                                          case 2015043904:
                                                                                                                                             break label576;
                                                                                                                                          default:
                                                                                                                                             throw new RuntimeException(
                                                                                                                                                "Error in hash"
                                                                                                                                             );
                                                                                                                                       }
                                                                                                                                    }

                                                                                                                                    label458:
                                                                                                                                    while (true) {
                                                                                                                                       switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(
                                                                                                                                          var65x
                                                                                                                                       )) {
                                                                                                                                          case 165786835:
                                                                                                                                             var65x ^= 1613647590;
                                                                                                                                             break label458;
                                                                                                                                          case 1032823911:
                                                                                                                                          default:
                                                                                                                                             break label613;
                                                                                                                                          case 1277459559:
                                                                                                                                             break;
                                                                                                                                          case 1346486722:
                                                                                                                                             break label458;
                                                                                                                                       }
                                                                                                                                    }

                                                                                                                                    label367: {
                                                                                                                                       label366: {
                                                                                                                                          label676: {
                                                                                                                                             try {
                                                                                                                                                if (mpmpknulvboktiny.qfpvatzwgxgvduzz(
                                                                                                                                                      var65x
                                                                                                                                                   )
                                                                                                                                                   != 67395555) {
                                                                                                                                                   throw null;
                                                                                                                                                }
                                                                                                                                             } catch (RuntimeException var69) {
                                                                                                                                                switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(
                                                                                                                                                   var65x
                                                                                                                                                )) {
                                                                                                                                                   case -275976245:
                                                                                                                                                      break label676;
                                                                                                                                                   case 895271987:
                                                                                                                                                      break label366;
                                                                                                                                                   default:
                                                                                                                                                      throw new IOException(
                                                                                                                                                         "Error in hash"
                                                                                                                                                      );
                                                                                                                                                }
                                                                                                                                             }

                                                                                                                                             try {
                                                                                                                                                throw new RuntimeException();
                                                                                                                                             } catch (RuntimeException var68x) {
                                                                                                                                                switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(
                                                                                                                                                   var65x
                                                                                                                                                )) {
                                                                                                                                                   case -275976245:
                                                                                                                                                      break;
                                                                                                                                                   case 895271987:
                                                                                                                                                      break label366;
                                                                                                                                                   default:
                                                                                                                                                      throw new IOException(
                                                                                                                                                         "Error in hash"
                                                                                                                                                      );
                                                                                                                                                }
                                                                                                                                             }
                                                                                                                                          }

                                                                                                                                          var65x ^= 373247933;
                                                                                                                                          break label367;
                                                                                                                                       }

                                                                                                                                       var65x ^= 224742082;
                                                                                                                                    }

                                                                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                          var65x
                                                                                                                                       )
                                                                                                                                       != 1584828963) {
                                                                                                                                       break;
                                                                                                                                    }

                                                                                                                                    while (true) {
                                                                                                                                       switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(
                                                                                                                                          var65x
                                                                                                                                       )) {
                                                                                                                                          case 14736557:
                                                                                                                                             var65x ^= 1406355920;
                                                                                                                                             break label675;
                                                                                                                                          case 712435166:
                                                                                                                                          default:
                                                                                                                                             break label612;
                                                                                                                                          case 872633492:
                                                                                                                                             break;
                                                                                                                                          case 1778808176:
                                                                                                                                             break label675;
                                                                                                                                       }
                                                                                                                                    }
                                                                                                                                 }

                                                                                                                                 while (true) {
                                                                                                                                    switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(
                                                                                                                                       var65x
                                                                                                                                    )) {
                                                                                                                                       case 96040063:
                                                                                                                                          break;
                                                                                                                                       case 219585806:
                                                                                                                                          var65x ^= 924778428;
                                                                                                                                       case 261567236:
                                                                                                                                          break label675;
                                                                                                                                       case 1916248522:
                                                                                                                                       default:
                                                                                                                                          break label607;
                                                                                                                                    }
                                                                                                                                 }
                                                                                                                              }

                                                                                                                              var65x ^= 593519892;
                                                                                                                              break label578;
                                                                                                                           }

                                                                                                                           var65x = m2276(var65x, 1874359239);
                                                                                                                           break label578;
                                                                                                                        }

                                                                                                                        var65x = m2276(var65x, 918950911);
                                                                                                                        break label578;
                                                                                                                     }

                                                                                                                     var65x ^= 379571383;
                                                                                                                     break label578;
                                                                                                                  }

                                                                                                                  var65x = m2276(var65x, 1699322913);
                                                                                                                  break label578;
                                                                                                               }

                                                                                                               var65x ^= 709889100;
                                                                                                               break label578;
                                                                                                            }

                                                                                                            var65x ^= 262987922;
                                                                                                            break label578;
                                                                                                         }

                                                                                                         var65x ^= 953519577;
                                                                                                         break label578;
                                                                                                      }

                                                                                                      var65x = m2276(var65x, 1208819627);
                                                                                                      break label578;
                                                                                                   }

                                                                                                   var65x = m2276(var65x, 438961476);
                                                                                                   break label578;
                                                                                                }

                                                                                                var65x ^= 1339785332;
                                                                                                break label578;
                                                                                             }

                                                                                             var65x ^= 1699219849;
                                                                                             break label578;
                                                                                          }

                                                                                          var65x ^= 834458147;
                                                                                          break label578;
                                                                                       }

                                                                                       var65x ^= 1403770448;
                                                                                    }

                                                                                    Exception var62x = var10000xx;
                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var65x) != -167923623) {
                                                                                       break label606;
                                                                                    }

                                                                                    var65x ^= 1252914734;
                                                                                    AtomicBoolean var28 = this.f2250;
                                                                                    byte var54x = (byte)(1947353125 ^ var65x);
                                                                                    var28.set((boolean)var54x);
                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var65x) != -1601044181) {
                                                                                       break label607;
                                                                                    }

                                                                                    var65x = 1786401015 ^ var65x;
                                                                                    byte var55x = (byte)(510136530 ^ var65x);
                                                                                    this.f2249 = (boolean)var55x;
                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var65x) != -213875056) {
                                                                                       do {
                                                                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var65x) != -213875056) {
                                                                                          }
                                                                                       } while (
                                                                                          mpmpknulvboktiny.uzjqoqcmafkctsnf(var65x) != (1554022640 ^ var65x)
                                                                                       );

                                                                                       int var88 = 411469995 ^ var65x;
                                                                                       throw new RuntimeException("double");
                                                                                    }

                                                                                    var65x = 1355906712 ^ var65x;
                                                                                    byte var56x = (byte)(1320775242 ^ var65x);
                                                                                    this.authenticated = (boolean)var56x;
                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var65x) != 1976267346) {
                                                                                       break label613;
                                                                                    }

                                                                                    var65x = 1075609933 ^ var65x;
                                                                                    String var31 = ewtjabctir(m2264(), var65x);
                                                                                    EnumChatFormatting var57x = EnumChatFormatting.RED;
                                                                                    String var61x = ewtjabctir(m2265(), var65x);
                                                                                    C129.print(var31, var57x, var61x);
                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var65x) != 1966045240) {
                                                                                       while (true) {
                                                                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var65x) != -908819343) {
                                                                                          }

                                                                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var65x)
                                                                                             == (1159833923 ^ var65x)) {
                                                                                             int var86 = 1652003826 ^ var65x;
                                                                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var65x) == 1966045240
                                                                                                && mpmpknulvboktiny.uzjqoqcmafkctsnf(var65x)
                                                                                                   == (1844218700 ^ var65x)) {
                                                                                                int var87 = 582478966 ^ var65x;
                                                                                                throw new IOException("double");
                                                                                             }
                                                                                          }
                                                                                       }
                                                                                    }

                                                                                    var65x = 23658491 ^ var65x;
                                                                                    var62x.printStackTrace();
                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var65x) != 2120779744) {
                                                                                       break label611;
                                                                                    }

                                                                                    var65x ^= 1916133208;
                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var65x) != -272204509) {
                                                                                       break label606;
                                                                                    }

                                                                                    label440:
                                                                                    while (true) {
                                                                                       switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var65x)) {
                                                                                          case 68317109:
                                                                                             var65x ^= 1344956366;
                                                                                             break label440;
                                                                                          case 1451645803:
                                                                                          default:
                                                                                             break label627;
                                                                                          case 1551931370:
                                                                                             break label440;
                                                                                          case 2028123402:
                                                                                       }
                                                                                    }

                                                                                    label343: {
                                                                                       label342: {
                                                                                          label341: {
                                                                                             try {
                                                                                                if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var65x) != 147327903) {
                                                                                                   throw null;
                                                                                                }
                                                                                             } catch (IllegalAccessException var67x) {
                                                                                                switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var65x)) {
                                                                                                   case -908819343:
                                                                                                      break label342;
                                                                                                   case 1855275857:
                                                                                                      break label341;
                                                                                                   default:
                                                                                                      throw new IllegalAccessException("Error in hash");
                                                                                                }
                                                                                             }

                                                                                             try {
                                                                                                throw new IllegalAccessException();
                                                                                             } catch (IllegalAccessException var66x) {
                                                                                                switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var65x)) {
                                                                                                   case -908819343:
                                                                                                      break label342;
                                                                                                   case 1855275857:
                                                                                                      break;
                                                                                                   default:
                                                                                                      throw new IllegalAccessException("Error in hash");
                                                                                                }
                                                                                             }
                                                                                          }

                                                                                          var65x = m2276(var65x, 283131593);
                                                                                          break label343;
                                                                                       }

                                                                                       var65x = m2276(var65x, 67634733);
                                                                                    }

                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var65x) != -376130279) {
                                                                                       while (true) {
                                                                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var65x) != 756149273) {
                                                                                          }

                                                                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var65x)
                                                                                             == (1649969119 ^ var65x)) {
                                                                                             int var84 = 957266305 ^ var65x;
                                                                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var65x) == -376130279
                                                                                                && mpmpknulvboktiny.uzjqoqcmafkctsnf(var65x)
                                                                                                   == (2073048272 ^ var65x)) {
                                                                                                int var85 = 805825447 ^ var65x;
                                                                                                throw new RuntimeException("double");
                                                                                             }
                                                                                          }
                                                                                       }
                                                                                    }

                                                                                    while (true) {
                                                                                       switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var65x)) {
                                                                                          case 110247657:
                                                                                             int var83 = 2074751745 ^ var65x;
                                                                                             return;
                                                                                          case 955036003:
                                                                                             return;
                                                                                          case 1263078467:
                                                                                          default:
                                                                                             do {
                                                                                                while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var65x) != 885337362) {
                                                                                                }
                                                                                             } while (
                                                                                                mpmpknulvboktiny.uzjqoqcmafkctsnf(var65x)
                                                                                                   != (1907537344 ^ var65x)
                                                                                             );

                                                                                             int var82 = 626301447 ^ var65x;
                                                                                             throw new IOException("double");
                                                                                          case 1283141527:
                                                                                       }
                                                                                    }
                                                                                 }

                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var65x) != -1058218847) {
                                                                                    break label608;
                                                                                 }

                                                                                 var65x = m2276(var65x, 499099159);

                                                                                 label600: {
                                                                                    label599: {
                                                                                       label598: {
                                                                                          try {
                                                                                             if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var65x) != 149582479) {
                                                                                                throw null;
                                                                                             }
                                                                                          } catch (IllegalAccessException var76) {
                                                                                             switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var65x)) {
                                                                                                case 756149273:
                                                                                                   break label598;
                                                                                                case 1443216593:
                                                                                                   break label599;
                                                                                                default:
                                                                                                   throw new RuntimeException("Error in hash");
                                                                                             }
                                                                                          }

                                                                                          try {
                                                                                             throw new IllegalAccessException();
                                                                                          } catch (IllegalAccessException var75) {
                                                                                             switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var65x)) {
                                                                                                case 756149273:
                                                                                                   break;
                                                                                                case 1443216593:
                                                                                                   break label599;
                                                                                                default:
                                                                                                   throw new RuntimeException("Error in hash");
                                                                                             }
                                                                                          }
                                                                                       }

                                                                                       var65x = m2276(var65x, 1149649729);
                                                                                       break label600;
                                                                                    }

                                                                                    var65x = m2276(var65x, 1273284952);
                                                                                 }

                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var65x) != 153351699) {
                                                                                    break label613;
                                                                                 }

                                                                                 var65x ^= 461408079;
                                                                              }
                                                                           }

                                                                           while (true) {
                                                                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var65x) != 421471715) {
                                                                              }

                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var65x) == (617043956 ^ var65x)) {
                                                                                 int var89 = 679635056 ^ var65x;
                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var65x) == 1584828963
                                                                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var65x) == (1926830702 ^ var65x)) {
                                                                                    var89 = 118642887 ^ var65x;
                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var65x) == 1443216593
                                                                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var65x) == (677672810 ^ var65x)) {
                                                                                       var89 = 231749121 ^ var65x;
                                                                                       throw new IllegalAccessException("double");
                                                                                    }
                                                                                 }
                                                                              }
                                                                           }
                                                                        }

                                                                        while (true) {
                                                                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var65x) != -541197294) {
                                                                           }

                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var65x) == (505807437 ^ var65x)) {
                                                                              int var114 = 2092062854 ^ var65x;
                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var65x) == -718812053
                                                                                 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var65x) == (2088369334 ^ var65x)) {
                                                                                 var114 = 759387001 ^ var65x;
                                                                                 throw new IOException("double");
                                                                              }
                                                                           }
                                                                        }
                                                                     }

                                                                     while (true) {
                                                                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var65x) != -1248506621) {
                                                                        }

                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var65x) == (447486231 ^ var65x)) {
                                                                           int var106 = 1486580843 ^ var65x;
                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var65x) == 1090770401
                                                                              && mpmpknulvboktiny.uzjqoqcmafkctsnf(var65x) == (1367215351 ^ var65x)) {
                                                                              var106 = 986648501 ^ var65x;
                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var65x) == -167923623
                                                                                 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var65x) == (1243514231 ^ var65x)) {
                                                                                 var106 = 2077619771 ^ var65x;
                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var65x) == -542027438
                                                                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var65x) == (433455639 ^ var65x)) {
                                                                                    var106 = 1047948852 ^ var65x;
                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var65x) == -2009190814
                                                                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var65x) == (1534246873 ^ var65x)) {
                                                                                       var106 = 1588105240 ^ var65x;
                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var65x) == -272204509
                                                                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var65x) == (50919090 ^ var65x)) {
                                                                                          var106 = 707290223 ^ var65x;
                                                                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var65x) == -1484926408
                                                                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var65x)
                                                                                                == (2132067325 ^ var65x)) {
                                                                                             var106 = 1353974680 ^ var65x;
                                                                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var65x) == 615357049
                                                                                                && mpmpknulvboktiny.uzjqoqcmafkctsnf(var65x)
                                                                                                   == (180154002 ^ var65x)) {
                                                                                                var106 = 286250985 ^ var65x;
                                                                                                throw new RuntimeException();
                                                                                             }
                                                                                          }
                                                                                       }
                                                                                    }
                                                                                 }
                                                                              }
                                                                           }
                                                                        }
                                                                     }
                                                                  }

                                                                  while (true) {
                                                                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var65x) != -1960725509) {
                                                                     }

                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var65x) == (421856148 ^ var65x)) {
                                                                        int var99 = 25731218 ^ var65x;
                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var65x) == -1601044181
                                                                           && mpmpknulvboktiny.uzjqoqcmafkctsnf(var65x) == (1667804188 ^ var65x)) {
                                                                           var99 = 405681656 ^ var65x;
                                                                           throw new RuntimeException("double");
                                                                        }
                                                                     }
                                                                  }
                                                               }

                                                               while (true) {
                                                                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var65x) != -285304584) {
                                                                  }

                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var65x) == (359056300 ^ var65x)) {
                                                                     int var103 = 90235230 ^ var65x;
                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var65x) == -1058218847
                                                                        && mpmpknulvboktiny.uzjqoqcmafkctsnf(var65x) == (1633385698 ^ var65x)) {
                                                                        var103 = 613258789 ^ var65x;
                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var65x) == -2003127095
                                                                           && mpmpknulvboktiny.uzjqoqcmafkctsnf(var65x) == (1003085756 ^ var65x)) {
                                                                           var103 = 860761822 ^ var65x;
                                                                           throw new IOException("double");
                                                                        }
                                                                     }
                                                                  }
                                                               }
                                                            }

                                                            do {
                                                               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var65x) != 2015043904) {
                                                               }
                                                            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var65x) != (2072634739 ^ var65x));

                                                            int var98 = 1531748118 ^ var65x;
                                                            throw new IllegalAccessException("double");
                                                         }

                                                         while (true) {
                                                            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var65x) != -275976245) {
                                                            }

                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var65x) == (48142285 ^ var65x)) {
                                                               int var96 = 1127716801 ^ var65x;
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var65x) == 1137520544
                                                                  && mpmpknulvboktiny.uzjqoqcmafkctsnf(var65x) == (1772456447 ^ var65x)) {
                                                                  var96 = 313981026 ^ var65x;
                                                                  throw new IOException("double");
                                                               }
                                                            }
                                                         }
                                                      }

                                                      while (true) {
                                                         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var65x) != 1755513563) {
                                                         }

                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var65x) == (1008243435 ^ var65x)) {
                                                            int var94 = 1604635323 ^ var65x;
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var65x) == 2120779744
                                                               && mpmpknulvboktiny.uzjqoqcmafkctsnf(var65x) == (1045530642 ^ var65x)) {
                                                               var94 = 1834399363 ^ var65x;
                                                               throw new RuntimeException("double");
                                                            }
                                                         }
                                                      }
                                                   }

                                                   while (true) {
                                                      while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var65x) != 861003408) {
                                                      }

                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var65x) == (1977167364 ^ var65x)) {
                                                         int var92 = 2061417946 ^ var65x;
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var65x) == 1855275857
                                                            && mpmpknulvboktiny.uzjqoqcmafkctsnf(var65x) == (537666334 ^ var65x)) {
                                                            var92 = 671307893 ^ var65x;
                                                            throw new IOException("double");
                                                         }
                                                      }
                                                   }
                                                }

                                                while (true) {
                                                   while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var65x) != 153351699) {
                                                   }

                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var65x) == (1693999182 ^ var65x)) {
                                                      int var101 = 976766648 ^ var65x;
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var65x) == 1976267346
                                                         && mpmpknulvboktiny.uzjqoqcmafkctsnf(var65x) == (1208633620 ^ var65x)) {
                                                         var101 = 504900621 ^ var65x;
                                                         throw new RuntimeException("double");
                                                      }
                                                   }
                                                }
                                             };
                                             Thread var20 = new Thread(var38);
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != 174351955) {
                                                break label261;
                                             }

                                             var44 = 1657644473;
                                             var20.start();
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != 376253899) {
                                                break label293;
                                             }

                                             var44 = 327296850;
                                             Runnable var40 = () -> {
                                                int var59x;
                                                label647: {
                                                   label689: {
                                                      label645: {
                                                         label690: {
                                                            label643: {
                                                               label691: {
                                                                  label641: {
                                                                     label692: {
                                                                        label693: {
                                                                           label638: {
                                                                              label667: {
                                                                                 var59x = 1987744774;
                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59x) == -1277910989) {
                                                                                    var59x = 1799265178;

                                                                                    label635:
                                                                                    while (true) {
                                                                                       if (Thread.currentThread().isInterrupted() != (1799265178 ^ var59x)) {
                                                                                          int var94 = 1598965671 ^ var59x;
                                                                                          return;
                                                                                       }

                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59x) != 1509219539) {
                                                                                          break;
                                                                                       }

                                                                                       var59x ^= 1433985579;

                                                                                       Exception var10000xx;
                                                                                       label658: {
                                                                                          label659: {
                                                                                             label660: {
                                                                                                label629: {
                                                                                                   label628: {
                                                                                                      try {
                                                                                                         TimeUnit var8x = TimeUnit.SECONDS;
                                                                                                         var8x.sleep(1L);
                                                                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59x)
                                                                                                            != -231486071) {
                                                                                                            break label667;
                                                                                                         }

                                                                                                         var59x ^= 1904011790;
                                                                                                         if (this.f2249 != (1329238975 ^ var59x)) {
                                                                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59x)
                                                                                                               != 2043977210) {
                                                                                                               break label693;
                                                                                                            }

                                                                                                            var59x ^= 1809819337;
                                                                                                            if (this.f2250.get() == (619001206 ^ var59x)) {
                                                                                                               break label629;
                                                                                                            }

                                                                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59x)
                                                                                                               != 657042353) {
                                                                                                               break;
                                                                                                            }
                                                                                                            break label628;
                                                                                                         }
                                                                                                      } catch (UnauthorizedException var56x) {
                                                                                                         var62x = var56x;
                                                                                                         switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var59x)) {
                                                                                                            case -231486071:
                                                                                                               var59x = 1682321561 ^ var59x;
                                                                                                               break label659;
                                                                                                            case 657042353:
                                                                                                               var59x = 2128968798 ^ var59x;
                                                                                                               break label659;
                                                                                                            case 2043977210:
                                                                                                               var59x = 356178583 ^ var59x;
                                                                                                               break label659;
                                                                                                            default:
                                                                                                               throw new IllegalAccessException("Error in hash");
                                                                                                         }
                                                                                                      } catch (Exception var57x) {
                                                                                                         var10000xx = var57x;
                                                                                                         switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var59x)) {
                                                                                                            case -231486071:
                                                                                                               var59x = 1187663008 ^ var59x;
                                                                                                               break label658;
                                                                                                            case 657042353:
                                                                                                               var59x = 1550385255 ^ var59x;
                                                                                                               break label658;
                                                                                                            case 2043977210:
                                                                                                               var59x = 934717102 ^ var59x;
                                                                                                               break label658;
                                                                                                            default:
                                                                                                               throw new IOException("Error in hash");
                                                                                                         }
                                                                                                      }

                                                                                                      while (true) {
                                                                                                         switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var59x)) {
                                                                                                            case 159461752:
                                                                                                               var59x ^= 639095324;
                                                                                                               break label660;
                                                                                                            case 805008668:
                                                                                                            default:
                                                                                                               break label638;
                                                                                                            case 1095067672:
                                                                                                               break;
                                                                                                            case 2114339688:
                                                                                                               break label660;
                                                                                                         }
                                                                                                      }
                                                                                                   }

                                                                                                   var59x ^= 1304982741;
                                                                                                   break label660;
                                                                                                }

                                                                                                label459:
                                                                                                while (true) {
                                                                                                   switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var59x)) {
                                                                                                      case 125580145:
                                                                                                         var59x ^= 1988959747;
                                                                                                         break label459;
                                                                                                      case 454230043:
                                                                                                         break;
                                                                                                      case 1442489025:
                                                                                                      default:
                                                                                                         break label692;
                                                                                                      case 1896629837:
                                                                                                         break label459;
                                                                                                   }
                                                                                                }

                                                                                                label613: {
                                                                                                   label612: {
                                                                                                      label611: {
                                                                                                         label610: {
                                                                                                            label609: {
                                                                                                               label608: {
                                                                                                                  label607: {
                                                                                                                     label606: {
                                                                                                                        label605: {
                                                                                                                           label604: {
                                                                                                                              label603: {
                                                                                                                                 label602: {
                                                                                                                                    label601: {
                                                                                                                                       label600: {
                                                                                                                                          label662: {
                                                                                                                                             CurrentlyPlayingContext var5x;
                                                                                                                                             try {
                                                                                                                                                SpotifyApi var15x = this.spotifyApi;
                                                                                                                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                                      var59x
                                                                                                                                                   )
                                                                                                                                                   != -1824433238
                                                                                                                                                   )
                                                                                                                                                 {
                                                                                                                                                   break label667;
                                                                                                                                                }

                                                                                                                                                var59x ^= 1149253899;
                                                                                                                                                var5x = var15x.getInformationAboutUsersCurrentPlayback()
                                                                                                                                                   .build()
                                                                                                                                                   .execute();
                                                                                                                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                                      var59x
                                                                                                                                                   )
                                                                                                                                                   != -1220504592
                                                                                                                                                   )
                                                                                                                                                 {
                                                                                                                                                   break label692;
                                                                                                                                                }
                                                                                                                                             } catch (UnauthorizedException var54x) {
                                                                                                                                                var62x = var54x;
                                                                                                                                                switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(
                                                                                                                                                   var59x
                                                                                                                                                )) {
                                                                                                                                                   case -1824433238:
                                                                                                                                                      break label600;
                                                                                                                                                   case -1220504592:
                                                                                                                                                      break label601;
                                                                                                                                                   case -163986829:
                                                                                                                                                      break label605;
                                                                                                                                                   case 472204577:
                                                                                                                                                      break label603;
                                                                                                                                                   case 652025481:
                                                                                                                                                      break label604;
                                                                                                                                                   case 1059679802:
                                                                                                                                                      break label602;
                                                                                                                                                   case 1486592939:
                                                                                                                                                      break label662;
                                                                                                                                                   default:
                                                                                                                                                      throw new RuntimeException(
                                                                                                                                                         "Error in hash"
                                                                                                                                                      );
                                                                                                                                                }
                                                                                                                                             } catch (Exception var55x) {
                                                                                                                                                var10000xx = var55x;
                                                                                                                                                switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(
                                                                                                                                                   var59x
                                                                                                                                                )) {
                                                                                                                                                   case -1824433238:
                                                                                                                                                      break label607;
                                                                                                                                                   case -1220504592:
                                                                                                                                                      break label611;
                                                                                                                                                   case -163986829:
                                                                                                                                                      break label612;
                                                                                                                                                   case 472204577:
                                                                                                                                                      break label610;
                                                                                                                                                   case 652025481:
                                                                                                                                                      break label606;
                                                                                                                                                   case 1059679802:
                                                                                                                                                      break label608;
                                                                                                                                                   case 1486592939:
                                                                                                                                                      break label609;
                                                                                                                                                   default:
                                                                                                                                                      throw new IllegalAccessException(
                                                                                                                                                         "Error in hash"
                                                                                                                                                      );
                                                                                                                                                }
                                                                                                                                             }

                                                                                                                                             var59x ^= 2113626379;
                                                                                                                                             if (var5x == null) {
                                                                                                                                                while (true) {
                                                                                                                                                   switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(
                                                                                                                                                      var59x
                                                                                                                                                   )) {
                                                                                                                                                      case 247025627:
                                                                                                                                                      default:
                                                                                                                                                         break label641;
                                                                                                                                                      case 259376289:
                                                                                                                                                         var59x ^= 1755249696;
                                                                                                                                                         break label613;
                                                                                                                                                      case 1028690356:
                                                                                                                                                         break;
                                                                                                                                                      case 1127043668:
                                                                                                                                                         break label613;
                                                                                                                                                   }
                                                                                                                                                }
                                                                                                                                             }

                                                                                                                                             label593: {
                                                                                                                                                try {
                                                                                                                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                                         var59x
                                                                                                                                                      )
                                                                                                                                                      != 1486592939
                                                                                                                                                      )
                                                                                                                                                    {
                                                                                                                                                      break label643;
                                                                                                                                                   }

                                                                                                                                                   var59x ^= 1338560676;
                                                                                                                                                   if (var5x.getItem()
                                                                                                                                                      != null) {
                                                                                                                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                                            var59x
                                                                                                                                                         )
                                                                                                                                                         != 652025481
                                                                                                                                                         )
                                                                                                                                                       {
                                                                                                                                                         break label690;
                                                                                                                                                      }

                                                                                                                                                      var59x ^= 1511824287;
                                                                                                                                                      String var6x = var5x.getItem()
                                                                                                                                                         .getId();
                                                                                                                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                                            var59x
                                                                                                                                                         )
                                                                                                                                                         != -163986829
                                                                                                                                                         )
                                                                                                                                                       {
                                                                                                                                                         break label645;
                                                                                                                                                      }

                                                                                                                                                      var59x ^= 1564709098;
                                                                                                                                                      SpotifyApi var33x = this.spotifyApi;
                                                                                                                                                      Track var36x = var33x.getTrack(
                                                                                                                                                            var6x
                                                                                                                                                         )
                                                                                                                                                         .build()
                                                                                                                                                         .execute();
                                                                                                                                                      this.currentTrack = var36x;
                                                                                                                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                                            var59x
                                                                                                                                                         )
                                                                                                                                                         != 472204577
                                                                                                                                                         )
                                                                                                                                                       {
                                                                                                                                                         break label689;
                                                                                                                                                      }

                                                                                                                                                      var59x ^= 1684112739;
                                                                                                                                                      this.currentPlayingContext = var5x;
                                                                                                                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                                            var59x
                                                                                                                                                         )
                                                                                                                                                         != 1059679802
                                                                                                                                                         )
                                                                                                                                                       {
                                                                                                                                                         break label692;
                                                                                                                                                      }
                                                                                                                                                      break label593;
                                                                                                                                                   }
                                                                                                                                                } catch (UnauthorizedException var52x) {
                                                                                                                                                   var62x = var52x;
                                                                                                                                                   switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(
                                                                                                                                                      var59x
                                                                                                                                                   )) {
                                                                                                                                                      case -1824433238:
                                                                                                                                                         break label600;
                                                                                                                                                      case -1220504592:
                                                                                                                                                         break label601;
                                                                                                                                                      case -163986829:
                                                                                                                                                         break label605;
                                                                                                                                                      case 472204577:
                                                                                                                                                         break label603;
                                                                                                                                                      case 652025481:
                                                                                                                                                         break label604;
                                                                                                                                                      case 1059679802:
                                                                                                                                                         break label602;
                                                                                                                                                      case 1486592939:
                                                                                                                                                         break label662;
                                                                                                                                                      default:
                                                                                                                                                         throw new RuntimeException(
                                                                                                                                                            "Error in hash"
                                                                                                                                                         );
                                                                                                                                                   }
                                                                                                                                                } catch (Exception var53x) {
                                                                                                                                                   var10000xx = var53x;
                                                                                                                                                   switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(
                                                                                                                                                      var59x
                                                                                                                                                   )) {
                                                                                                                                                      case -1824433238:
                                                                                                                                                         break label607;
                                                                                                                                                      case -1220504592:
                                                                                                                                                         break label611;
                                                                                                                                                      case -163986829:
                                                                                                                                                         break label612;
                                                                                                                                                      case 472204577:
                                                                                                                                                         break label610;
                                                                                                                                                      case 652025481:
                                                                                                                                                         break label606;
                                                                                                                                                      case 1059679802:
                                                                                                                                                         break label608;
                                                                                                                                                      case 1486592939:
                                                                                                                                                         break label609;
                                                                                                                                                      default:
                                                                                                                                                         throw new IllegalAccessException(
                                                                                                                                                            "Error in hash"
                                                                                                                                                         );
                                                                                                                                                   }
                                                                                                                                                }

                                                                                                                                                var59x = m2276(
                                                                                                                                                   var59x,
                                                                                                                                                   659958916
                                                                                                                                                );
                                                                                                                                                break label613;
                                                                                                                                             }

                                                                                                                                             var59x ^= 1147708050;
                                                                                                                                             break label613;
                                                                                                                                          }

                                                                                                                                          var59x = m2276(
                                                                                                                                             var59x, 823343709
                                                                                                                                          );
                                                                                                                                          break label659;
                                                                                                                                       }

                                                                                                                                       var59x = 141058653
                                                                                                                                          ^ var59x;
                                                                                                                                       break label659;
                                                                                                                                    }

                                                                                                                                    var59x = 1290296150
                                                                                                                                       ^ var59x;
                                                                                                                                    break label659;
                                                                                                                                 }

                                                                                                                                 var59x = 501572847 ^ var59x;
                                                                                                                                 break label659;
                                                                                                                              }

                                                                                                                              var59x = 2038751628 ^ var59x;
                                                                                                                              break label659;
                                                                                                                           }

                                                                                                                           var59x = 2128341753 ^ var59x;
                                                                                                                           break label659;
                                                                                                                        }

                                                                                                                        var59x = m2276(var59x, 617050470);
                                                                                                                        break label659;
                                                                                                                     }

                                                                                                                     var59x = 1549244096 ^ var59x;
                                                                                                                     break label658;
                                                                                                                  }

                                                                                                                  var59x = 719593060 ^ var59x;
                                                                                                                  break label658;
                                                                                                               }

                                                                                                               var59x = 1063852246 ^ var59x;
                                                                                                               break label658;
                                                                                                            }

                                                                                                            var59x = 329205348 ^ var59x;
                                                                                                            break label658;
                                                                                                         }

                                                                                                         var59x = 1527291317 ^ var59x;
                                                                                                         break label658;
                                                                                                      }

                                                                                                      var59x = 1852057455 ^ var59x;
                                                                                                      break label658;
                                                                                                   }

                                                                                                   var59x = 105581919 ^ var59x;
                                                                                                   break label658;
                                                                                                }

                                                                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59x) != 476871336) {
                                                                                                   break label691;
                                                                                                }

                                                                                                var59x = 84602663 ^ var59x;

                                                                                                label510: {
                                                                                                   label509: {
                                                                                                      label508: {
                                                                                                         try {
                                                                                                            if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var59x)
                                                                                                               != 102690029) {
                                                                                                               throw null;
                                                                                                            }
                                                                                                         } catch (RuntimeException var49x) {
                                                                                                            switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var59x)) {
                                                                                                               case 876282768:
                                                                                                                  break label508;
                                                                                                               case 1841410522:
                                                                                                                  break label509;
                                                                                                               default:
                                                                                                                  throw new IllegalAccessException(
                                                                                                                     "Error in hash"
                                                                                                                  );
                                                                                                            }
                                                                                                         }

                                                                                                         try {
                                                                                                            throw new RuntimeException();
                                                                                                         } catch (RuntimeException var48x) {
                                                                                                            switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var59x)) {
                                                                                                               case 876282768:
                                                                                                                  break;
                                                                                                               case 1841410522:
                                                                                                                  break label509;
                                                                                                               default:
                                                                                                                  throw new IllegalAccessException(
                                                                                                                     "Error in hash"
                                                                                                                  );
                                                                                                            }
                                                                                                         }
                                                                                                      }

                                                                                                      var59x = 1423886947 ^ var59x;
                                                                                                      break label510;
                                                                                                   }

                                                                                                   var59x = 534879274 ^ var59x;
                                                                                                }

                                                                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59x) != -1832038262) {
                                                                                                   break label690;
                                                                                                }

                                                                                                var59x ^= 963064203;
                                                                                                continue;
                                                                                             }

                                                                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59x) != 1231686939) {
                                                                                                break label638;
                                                                                             }

                                                                                             var59x = m2276(var59x, 616627555);

                                                                                             label530: {
                                                                                                label529: {
                                                                                                   label528: {
                                                                                                      try {
                                                                                                         if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var59x)
                                                                                                            != 117231705) {
                                                                                                            throw null;
                                                                                                         }
                                                                                                      } catch (IllegalAccessException var51x) {
                                                                                                         switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var59x)) {
                                                                                                            case -1364185936:
                                                                                                               break label529;
                                                                                                            case 1869473282:
                                                                                                               break label528;
                                                                                                            default:
                                                                                                               throw new IOException("Error in hash");
                                                                                                         }
                                                                                                      }

                                                                                                      try {
                                                                                                         throw new IllegalAccessException();
                                                                                                      } catch (IllegalAccessException var50x) {
                                                                                                         switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var59x)) {
                                                                                                            case -1364185936:
                                                                                                               break label529;
                                                                                                            case 1869473282:
                                                                                                               break;
                                                                                                            default:
                                                                                                               throw new IOException("Error in hash");
                                                                                                         }
                                                                                                      }
                                                                                                   }

                                                                                                   var59x = m2276(var59x, 110898630);
                                                                                                   break label530;
                                                                                                }

                                                                                                var59x = 1588040848 ^ var59x;
                                                                                             }

                                                                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59x) != 1535936562) {
                                                                                                break label691;
                                                                                             }

                                                                                             var59x ^= 542050972;
                                                                                             continue;
                                                                                          }

                                                                                          UnauthorizedException var39 = var62x;
                                                                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59x) != -805156542) {
                                                                                             break label647;
                                                                                          }

                                                                                          var59x = 834986366 ^ var59x;
                                                                                          byte var38x = (byte)(1808050262 ^ var59x);
                                                                                          this.f2249 = (boolean)var38x;
                                                                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59x) != 1579500211) {
                                                                                             break label667;
                                                                                          }

                                                                                          var59x ^= 903868229;
                                                                                          var39.printStackTrace();
                                                                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59x) != -254134118) {
                                                                                             break label691;
                                                                                          }

                                                                                          var59x ^= 478166534;
                                                                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59x) != 349948074) {
                                                                                             break label691;
                                                                                          }

                                                                                          label490:
                                                                                          while (true) {
                                                                                             switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var59x)) {
                                                                                                case 17659907:
                                                                                                   var59x ^= 1285694079;
                                                                                                   break label490;
                                                                                                case 1252552695:
                                                                                                   break;
                                                                                                case 1459135579:
                                                                                                   break label490;
                                                                                                case 2057072644:
                                                                                                default:
                                                                                                   do {
                                                                                                      while (
                                                                                                         mpmpknulvboktiny.uzjqoqcmafkctsnf(var59x)
                                                                                                            != -1364185936
                                                                                                      ) {
                                                                                                      }
                                                                                                   } while (
                                                                                                      mpmpknulvboktiny.uzjqoqcmafkctsnf(var59x)
                                                                                                         != (861355928 ^ var59x)
                                                                                                   );

                                                                                                   int var66x = 1411382173 ^ var59x;
                                                                                                   throw new IllegalAccessException("double");
                                                                                             }
                                                                                          }

                                                                                          label725: {
                                                                                             label350: {
                                                                                                label349: {
                                                                                                   try {
                                                                                                      if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var59x)
                                                                                                         != 193933092) {
                                                                                                         throw null;
                                                                                                      }
                                                                                                   } catch (IllegalAccessException var45x) {
                                                                                                      switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var59x)) {
                                                                                                         case 103238458:
                                                                                                            break label350;
                                                                                                         case 1909119824:
                                                                                                            break label349;
                                                                                                         default:
                                                                                                            throw new IOException("Error in hash");
                                                                                                      }
                                                                                                   }

                                                                                                   try {
                                                                                                      throw new IllegalAccessException();
                                                                                                   } catch (IllegalAccessException var44x) {
                                                                                                      switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var59x)) {
                                                                                                         case 103238458:
                                                                                                            break label350;
                                                                                                         case 1909119824:
                                                                                                            break;
                                                                                                         default:
                                                                                                            throw new IOException("Error in hash");
                                                                                                      }
                                                                                                   }
                                                                                                }

                                                                                                var59x ^= 49613139;
                                                                                                break label725;
                                                                                             }

                                                                                             var59x ^= 1275640670;
                                                                                          }

                                                                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59x) != 1717735880) {
                                                                                             break label641;
                                                                                          }

                                                                                          var59x ^= 1743964579;
                                                                                          continue;
                                                                                       }

                                                                                       Exception var40x = var10000xx;
                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59x) != -1000232821) {
                                                                                          while (true) {
                                                                                             while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59x) != 2110637808) {
                                                                                             }

                                                                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59x)
                                                                                                == (695094323 ^ var59x)) {
                                                                                                int var64x = 1484334095 ^ var59x;
                                                                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59x) == -1000232821
                                                                                                   && mpmpknulvboktiny.uzjqoqcmafkctsnf(var59x)
                                                                                                      == (1518752373 ^ var59x)) {
                                                                                                   int var65x = 2723789 ^ var59x;
                                                                                                   throw new RuntimeException("double");
                                                                                                }
                                                                                             }
                                                                                          }
                                                                                       }

                                                                                       var59x = 386118340 ^ var59x;
                                                                                       var40x.printStackTrace();
                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59x) != 2088517291) {
                                                                                          break label647;
                                                                                       }

                                                                                       var59x = 2089217686 ^ var59x;
                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59x) != -1739896296) {
                                                                                          break label691;
                                                                                       }

                                                                                       label482:
                                                                                       while (true) {
                                                                                          switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var59x)) {
                                                                                             case 81930488:
                                                                                                var59x ^= 31733618;
                                                                                             case 418521196:
                                                                                                break label482;
                                                                                             case 1974314663:
                                                                                             default:
                                                                                                break label635;
                                                                                             case 2015489676:
                                                                                          }
                                                                                       }

                                                                                       label373: {
                                                                                          label372: {
                                                                                             label371: {
                                                                                                try {
                                                                                                   if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var59x) != 78378131) {
                                                                                                      throw null;
                                                                                                   }
                                                                                                } catch (IOException var47x) {
                                                                                                   switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var59x)) {
                                                                                                      case -1754599032:
                                                                                                         break label372;
                                                                                                      case 2110637808:
                                                                                                         break label371;
                                                                                                      default:
                                                                                                         throw new IllegalAccessException("Error in hash");
                                                                                                   }
                                                                                                }

                                                                                                try {
                                                                                                   throw new IOException();
                                                                                                } catch (IOException var46x) {
                                                                                                   switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var59x)) {
                                                                                                      case -1754599032:
                                                                                                         break label372;
                                                                                                      case 2110637808:
                                                                                                         break;
                                                                                                      default:
                                                                                                         throw new IllegalAccessException("Error in hash");
                                                                                                   }
                                                                                                }
                                                                                             }

                                                                                             var59x = m2276(var59x, 1823784779);
                                                                                             break label373;
                                                                                          }

                                                                                          var59x ^= 1910528420;
                                                                                       }

                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59x) != 409484459) {
                                                                                          break label689;
                                                                                       }

                                                                                       while (true) {
                                                                                          switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var59x)) {
                                                                                             case 266952125:
                                                                                                var59x ^= 137600015;
                                                                                                continue label635;
                                                                                             case 691172287:
                                                                                             default:
                                                                                                break label693;
                                                                                             case 750365967:
                                                                                                continue label635;
                                                                                             case 1757902602:
                                                                                          }
                                                                                       }
                                                                                    }
                                                                                 }

                                                                                 while (true) {
                                                                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59x) != -1277910989) {
                                                                                    }

                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59x) == (739254842 ^ var59x)) {
                                                                                       int var89 = 184100401 ^ var59x;
                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59x) == 1869473282
                                                                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var59x) == (1255252827 ^ var59x)
                                                                                          )
                                                                                        {
                                                                                          var89 = 1148647767 ^ var59x;
                                                                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59x) == 657042353
                                                                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var59x)
                                                                                                == (1481749119 ^ var59x)) {
                                                                                             var89 = 1170043587 ^ var59x;
                                                                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59x) == 1509219539
                                                                                                && mpmpknulvboktiny.uzjqoqcmafkctsnf(var59x)
                                                                                                   == (904333003 ^ var59x)) {
                                                                                                var89 = 1037856736 ^ var59x;
                                                                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59x) == 1909119824
                                                                                                   && mpmpknulvboktiny.uzjqoqcmafkctsnf(var59x)
                                                                                                      == (1814213038 ^ var59x)) {
                                                                                                   var89 = 954782947 ^ var59x;
                                                                                                   throw new IOException();
                                                                                                }
                                                                                             }
                                                                                          }
                                                                                       }
                                                                                    }
                                                                                 }
                                                                              }

                                                                              while (true) {
                                                                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59x) != -231486071) {
                                                                                 }

                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59x) == (417809811 ^ var59x)) {
                                                                                    int var86 = 163623623 ^ var59x;
                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59x) == -1824433238
                                                                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var59x) == (1094341034 ^ var59x)) {
                                                                                       var86 = 2100419070 ^ var59x;
                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59x) == 1579500211
                                                                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var59x) == (1492984216 ^ var59x)
                                                                                          )
                                                                                        {
                                                                                          var86 = 1071771504 ^ var59x;
                                                                                          throw new RuntimeException("double");
                                                                                       }
                                                                                    }
                                                                                 }
                                                                              }
                                                                           }

                                                                           do {
                                                                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59x) != 1231686939) {
                                                                              }
                                                                           } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59x) != (280392826 ^ var59x));

                                                                           int var63x = 482179118 ^ var59x;
                                                                           throw new IOException("double");
                                                                        }

                                                                        do {
                                                                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59x) != 2043977210) {
                                                                           }
                                                                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59x) != (693944979 ^ var59x));

                                                                        int var85 = 343551369 ^ var59x;
                                                                        throw new IOException("double");
                                                                     }

                                                                     while (true) {
                                                                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59x) != -1220504592) {
                                                                        }

                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59x) == (151263701 ^ var59x)) {
                                                                           int var83 = 295299171 ^ var59x;
                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59x) == 1059679802
                                                                              && mpmpknulvboktiny.uzjqoqcmafkctsnf(var59x) == (1673057496 ^ var59x)) {
                                                                              var83 = 703127767 ^ var59x;
                                                                              throw new RuntimeException("double");
                                                                           }
                                                                        }
                                                                     }
                                                                  }

                                                                  do {
                                                                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59x) != 1717735880) {
                                                                     }
                                                                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59x) != (1282799998 ^ var59x));

                                                                  int var82 = 724822009 ^ var59x;
                                                                  throw new RuntimeException("double");
                                                               }

                                                               while (true) {
                                                                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59x) != 1841410522) {
                                                                  }

                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59x) == (800267631 ^ var59x)) {
                                                                     int var76 = 1243108594 ^ var59x;
                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59x) == -254134118
                                                                        && mpmpknulvboktiny.uzjqoqcmafkctsnf(var59x) == (589765780 ^ var59x)) {
                                                                        var76 = 1686566066 ^ var59x;
                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59x) == 1535936562
                                                                           && mpmpknulvboktiny.uzjqoqcmafkctsnf(var59x) == (1687266095 ^ var59x)) {
                                                                           var76 = 1705229905 ^ var59x;
                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59x) == 349948074
                                                                              && mpmpknulvboktiny.uzjqoqcmafkctsnf(var59x) == (65703656 ^ var59x)) {
                                                                              var76 = 1477370573 ^ var59x;
                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59x) == -1739896296
                                                                                 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var59x) == (1415929818 ^ var59x)) {
                                                                                 var76 = 785085479 ^ var59x;
                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59x) == 476871336
                                                                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var59x) == (2002838106 ^ var59x)) {
                                                                                    var76 = 1662497635 ^ var59x;
                                                                                    throw new IllegalAccessException("double");
                                                                                 }
                                                                              }
                                                                           }
                                                                        }
                                                                     }
                                                                  }
                                                               }
                                                            }

                                                            do {
                                                               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59x) != 1486592939) {
                                                               }
                                                            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59x) != (1502662230 ^ var59x));

                                                            int var73 = 1637598710 ^ var59x;
                                                            throw new IllegalAccessException("double");
                                                         }

                                                         while (true) {
                                                            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59x) != -1832038262) {
                                                            }

                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59x) == (1494419362 ^ var59x)) {
                                                               int var74 = 1025307042 ^ var59x;
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59x) == 652025481
                                                                  && mpmpknulvboktiny.uzjqoqcmafkctsnf(var59x) == (73151180 ^ var59x)) {
                                                                  var74 = 727377574 ^ var59x;
                                                                  throw new RuntimeException("double");
                                                               }
                                                            }
                                                         }
                                                      }

                                                      do {
                                                         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59x) != -163986829) {
                                                         }
                                                      } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59x) != (1557363723 ^ var59x));

                                                      int var72 = 648540159 ^ var59x;
                                                      throw new RuntimeException("double");
                                                   }

                                                   while (true) {
                                                      while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59x) != 409484459) {
                                                      }

                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59x) == (186763457 ^ var59x)) {
                                                         int var69 = 2087641835 ^ var59x;
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59x) == 472204577
                                                            && mpmpknulvboktiny.uzjqoqcmafkctsnf(var59x) == (1535197548 ^ var59x)) {
                                                            var69 = 2121699979 ^ var59x;
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59x) == 103238458
                                                               && mpmpknulvboktiny.uzjqoqcmafkctsnf(var59x) == (1503409688 ^ var59x)) {
                                                               var69 = 1924282893 ^ var59x;
                                                               throw new IOException("double");
                                                            }
                                                         }
                                                      }
                                                   }
                                                }

                                                while (true) {
                                                   while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59x) != -805156542) {
                                                   }

                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59x) == (1612568878 ^ var59x)) {
                                                      int var67x = 2052586165 ^ var59x;
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59x) == 2088517291
                                                         && mpmpknulvboktiny.uzjqoqcmafkctsnf(var59x) == (164629871 ^ var59x)) {
                                                         var67x = 1059211218 ^ var59x;
                                                         throw new IllegalAccessException("double");
                                                      }
                                                   }
                                                }
                                             };
                                             Thread var21 = new Thread(var40);
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != -1676592496) {
                                                break label260;
                                             }

                                             var44 = 2064406590;
                                             var21.start();
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != -664616461) {
                                                break label259;
                                             }
                                          } catch (Exception var46) {
                                             switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var44)) {
                                                case -1836223304:
                                                   var44 = 1317695673 ^ var44;
                                                   break;
                                                case -1754197823:
                                                   var44 = 1849031734 ^ var44;
                                                   break;
                                                case -1722449216:
                                                   var44 = 1341222518 ^ var44;
                                                   break;
                                                case -1676592496:
                                                   var44 = 1331296636 ^ var44;
                                                   break;
                                                case -1099982406:
                                                   var44 = m2276(var44, 186002713);
                                                   break;
                                                case -664616461:
                                                   var44 = 668435984 ^ var44;
                                                   break;
                                                case 174351955:
                                                   var44 = 1033327332 ^ var44;
                                                   break;
                                                case 376253899:
                                                   var44 = 1041660823 ^ var44;
                                                   break;
                                                case 1751533690:
                                                   var44 = 299308833 ^ var44;
                                                   break;
                                                case 1838872240:
                                                   var44 = 1365803256 ^ var44;
                                                   break;
                                                default:
                                                   throw new IOException("Error in hash");
                                             }

                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != -421596814) {
                                                do {
                                                   while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != -421596814) {
                                                   }
                                                } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != (285589232 ^ var44));

                                                int var56 = 1428226925 ^ var44;
                                                throw new IllegalAccessException("double");
                                             }

                                             var44 = 1188375396 ^ var44;
                                             byte var35 = (byte)(437187914 ^ var44);
                                             this.authenticated = (boolean)var35;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != -797463984) {
                                                break label267;
                                             }

                                             var44 = 1231387856 ^ var44;
                                             var46.printStackTrace();
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != -1688449838) {
                                                do {
                                                   while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != -1688449838) {
                                                   }
                                                } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != (28696375 ^ var44));

                                                int var52 = 982628594 ^ var44;
                                                throw new IOException("double");
                                             }

                                             int var10000x = 1856826762 ^ var44;
                                             return;
                                          }

                                          var44 = 580991285;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != 352962985) {
                                             do {
                                                while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != 352962985) {
                                                }
                                             } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != 354864184);

                                             throw new IOException("double");
                                          }

                                          label242:
                                          while (true) {
                                             switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var44)) {
                                                case 51936375:
                                                   var44 = 573292742;
                                                   break label242;
                                                case 270207884:
                                                   break;
                                                case 549222386:
                                                   break label242;
                                                case 2056982978:
                                                default:
                                                   break label259;
                                             }
                                          }

                                          try {
                                             if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var44) != 37021524) {
                                                throw null;
                                             }

                                             throw new RuntimeException();
                                          } catch (RuntimeException var45) {
                                             switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var44)) {
                                                case -1334994078:
                                                   var44 = 1413165101 ^ var44;
                                                   break;
                                                case 291374641:
                                                   var44 = m2276(var44, 538788743);
                                                   break;
                                                default:
                                                   throw new IllegalAccessException("Error in hash");
                                             }
                                          }

                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == 297015816) {
                                             int var59 = 1072818001 ^ var44;
                                             return;
                                          }
                                       }

                                       while (true) {
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != -894652999) {
                                          }

                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == (733667902 ^ var44)) {
                                             int var57 = 940654603 ^ var44;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == 297015816
                                                && mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == (24166830 ^ var44)) {
                                                var57 = 749459143 ^ var44;
                                                throw new IOException("double");
                                             }
                                          }
                                       }
                                    }

                                    do {
                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != -1836223304) {
                                       }
                                    } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != 124605657);

                                    throw new IOException("double");
                                 }

                                 while (true) {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != 1838872240) {
                                    }

                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == (2009336261 ^ var44)) {
                                       int var66 = 915220628 ^ var44;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == -1334994078
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == (1746048353 ^ var44)) {
                                          var66 = 687429553 ^ var44;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == 1751533690
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == (2077023037 ^ var44)) {
                                             var66 = 1527119150 ^ var44;
                                             throw new IllegalAccessException("double");
                                          }
                                       }
                                    }
                                 }
                              }

                              while (true) {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != -1754197823) {
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == (1086358615 ^ var44)) {
                                    int var62 = 1747630150 ^ var44;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == -664616461
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == (752087237 ^ var44)) {
                                       var62 = 544957836 ^ var44;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == -298114943
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == (1298475185 ^ var44)) {
                                          var62 = 80402082 ^ var44;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == -1099982406
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == (1648229140 ^ var44)) {
                                             var62 = 1681285077 ^ var44;
                                             throw new RuntimeException();
                                          }
                                       }
                                    }
                                 }
                              }
                           }

                           while (true) {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != -1722449216) {
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == (1290683220 ^ var44)) {
                                 int var60 = 572768131 ^ var44;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == -1676592496
                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == (1808521686 ^ var44)) {
                                    var60 = 636554054 ^ var44;
                                    throw new RuntimeException("double");
                                 }
                              }
                           }
                        }

                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != 174351955) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != 706982172);

                        throw new RuntimeException("double");
                     }

                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != 376253899) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != 1520232434);

                     throw new IllegalAccessException("double");
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != -797463984) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == (1088841579 ^ var44)) {
                        int var53 = 1206605215 ^ var44;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == 291374641 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == (1749163026 ^ var44)) {
                           var53 = 1984384243 ^ var44;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == 1517451339 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == (1986956085 ^ var44)) {
                              var53 = 617153951 ^ var44;
                              throw new IllegalAccessException("double");
                           }
                        }
                     }
                  }
               };
               this.f2252 = var11;
               return;
            case 1569803399:
            default:
               throw new IOException();
            case 1987545626:
         }
      }
   }

   public void startConnection() {
      int var17;
      label128: {
         label136: {
            var17 = 1992112464;
            label118:
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == -1242969469) {
               var17 = 1755490930;
               if (this.authenticated) {
                  m2276(var17, 269706191);
                  return;
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != 1159025555) {
                  break label136;
               }

               var17 = 247800722;

               try {
                  Desktop var5 = Desktop.getDesktop();
                  URI var12 = this.authCodeUriRequest.execute();
                  var5.browse(var12);
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != 1982405776) {
                     break label118;
                  }

                  var17 = 449087976;
                  ExecutorService var7 = C359.INSTANCE.getExecutorService();
                  Runnable var14 = () -> {
                     int var27x;
                     label221: {
                        label232: {
                           var27x = 1803646386;
                           label168:
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27x) == 1544269203) {
                              var27x = 518184807;

                              label217: {
                                 Exception var10000x;
                                 label216: {
                                    label215: {
                                       label214: {
                                          label213: {
                                             label212: {
                                                label211: {
                                                   label210: {
                                                      label209: {
                                                         label208: {
                                                            try {
                                                               if (this.f2251 != null) {
                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27x) != -149488840) {
                                                                     break label221;
                                                                  }

                                                                  var27x = 1413869849;
                                                                  HttpServer var8 = this.f2251;
                                                                  byte var2 = 0;
                                                                  var8.stop(var2);
                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27x) != -1573943094) {
                                                                     break label232;
                                                                  }
                                                                  break label208;
                                                               }
                                                            } catch (Exception var31x) {
                                                               var10000x = var31x;
                                                               switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var27x)) {
                                                                  case -1733547925:
                                                                     break label212;
                                                                  case -1573943094:
                                                                     break label214;
                                                                  case -636519927:
                                                                     break label215;
                                                                  case -211057757:
                                                                     break label213;
                                                                  case -149488840:
                                                                     break label211;
                                                                  case 256313002:
                                                                     break label210;
                                                                  default:
                                                                     throw new IOException("Error in hash");
                                                               }
                                                            }

                                                            while (true) {
                                                               switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var27x)) {
                                                                  case 198676021:
                                                                     var27x = 2121101428;
                                                                  case 577668647:
                                                                     break label209;
                                                                  case 890170500:
                                                                  default:
                                                                     break label232;
                                                                  case 1428987644:
                                                               }
                                                            }
                                                         }

                                                         var27x = 2121101428;
                                                      }

                                                      try {
                                                         String var9 = ewtjabctir(m2250(), var27x);
                                                         EnumChatFormatting var18x = EnumChatFormatting.GREEN;
                                                         String var3 = ewtjabctir(m2251(), var27x);
                                                         C129.print(var9, var18x, var3);
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27x) != -211057757) {
                                                            break label168;
                                                         }

                                                         var27x ^= 226030969;
                                                         short var4 = (short)(1930791603 ^ var27x);
                                                         InetSocketAddress var19x = new InetSocketAddress(var4);
                                                         byte var22x = (byte)(1930790157 ^ var27x);
                                                         HttpServer var20x = HttpServer.create(var19x, var22x);
                                                         this.f2251 = var20x;
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27x) != -1733547925) {
                                                            break label168;
                                                         }

                                                         var27x ^= 1213491788;
                                                         HttpServer var12x = this.f2251;
                                                         String var21x = ewtjabctir(m2249(), var27x);
                                                         HttpHandler var24x = var1 -> {
                                                            int var81;
                                                            label415: {
                                                               label453: {
                                                                  label413: {
                                                                     label412: {
                                                                        label411: {
                                                                           label454: {
                                                                              label428: {
                                                                                 var81 = 1497855077;
                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var81) == -902061270) {
                                                                                    var81 = 1223846474;
                                                                                    PrintStream var2x = System.out;
                                                                                    StringBuilder var3x = new StringBuilder();
                                                                                    String var64 = ewtjabctir(m2258(), var81);
                                                                                    StringBuilder var41x = var3x.append(var64);
                                                                                    URI var66 = var1.getRequestURI();
                                                                                    String var43x = var41x.append(var66).toString();
                                                                                    var2x.println(var43x);
                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var81) != 1200837202) {
                                                                                       break label428;
                                                                                    }

                                                                                    var81 = 92532892;
                                                                                    PrintStream var9x = System.out;
                                                                                    StringBuilder var44x = new StringBuilder();
                                                                                    String var67 = ewtjabctir(m2252(), var81);
                                                                                    StringBuilder var45x = var44x.append(var67);
                                                                                    String var70 = var1.getRequestURI().getQuery();
                                                                                    String var47x = var45x.append(var70).toString();
                                                                                    var9x.println(var47x);
                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var81) == 740263136) {
                                                                                       var81 = 362895448;
                                                                                       String var4x = null;
                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var81) != -1391803712) {
                                                                                          break label454;
                                                                                       }

                                                                                       var81 = 1163264087;
                                                                                       String var13 = var1.getRequestURI().getQuery();
                                                                                       String var48x = ewtjabctir(m2260(), var81);
                                                                                       String[] var5xx = var13.split(var48x);
                                                                                       int var6 = var5xx.length;
                                                                                       int var7x = 0;
                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var81) != 716178106) {
                                                                                          do {
                                                                                             while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var81) != 716178106) {
                                                                                             }
                                                                                          } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var81) != 1847366176);

                                                                                          throw new IOException("double");
                                                                                       }

                                                                                       var81 = 1843779324;

                                                                                       label407:
                                                                                       while (true) {
                                                                                          if (var7x < var6) {
                                                                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var81) != 1865332707) {
                                                                                                break;
                                                                                             }

                                                                                             var81 = 397343610 ^ var81;
                                                                                             String var8x = var5xx[var7x];
                                                                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var81) != -765891533) {
                                                                                                do {
                                                                                                   while (
                                                                                                      mpmpknulvboktiny.uzjqoqcmafkctsnf(var81) != -765891533
                                                                                                   ) {
                                                                                                   }
                                                                                                } while (
                                                                                                   mpmpknulvboktiny.uzjqoqcmafkctsnf(var81)
                                                                                                      != (65104913 ^ var81)
                                                                                                );

                                                                                                int var97 = 320612829 ^ var81;
                                                                                                throw new IOException("double");
                                                                                             }

                                                                                             var81 = 1844548376 ^ var81;
                                                                                             String var51 = ewtjabctir(m2256(), var81);
                                                                                             if (var8x.startsWith(var51) == (398114462 ^ var81)) {
                                                                                                label321:
                                                                                                while (true) {
                                                                                                   switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var81)) {
                                                                                                      case 234473192:
                                                                                                         var81 ^= 617335481;
                                                                                                         break label321;
                                                                                                      case 1300224765:
                                                                                                         break;
                                                                                                      case 1483613543:
                                                                                                      default:
                                                                                                         break label453;
                                                                                                      case 2079801489:
                                                                                                         break label321;
                                                                                                   }
                                                                                                }

                                                                                                var7x += 863073318 ^ var81;
                                                                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var81) != -1685348039) {
                                                                                                   break label453;
                                                                                                }

                                                                                                var81 = 529368106 ^ var81;

                                                                                                try {
                                                                                                   if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var81) != 120208869) {
                                                                                                      throw null;
                                                                                                   }

                                                                                                   throw new IOException();
                                                                                                } catch (IOException var84) {
                                                                                                   switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var81)) {
                                                                                                      case -1516673384:
                                                                                                         var81 = 1504534552 ^ var81;
                                                                                                         break;
                                                                                                      case 1743224937:
                                                                                                         var81 = 1642249414 ^ var81;
                                                                                                         break;
                                                                                                      default:
                                                                                                         throw new IllegalAccessException("Error in hash");
                                                                                                   }

                                                                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var81) != 1760716378) {
                                                                                                      break label413;
                                                                                                   }

                                                                                                   while (true) {
                                                                                                      switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var81)) {
                                                                                                         case 90896855:
                                                                                                            var81 ^= 553359927;
                                                                                                            continue label407;
                                                                                                         case 660487520:
                                                                                                            break;
                                                                                                         case 1572023302:
                                                                                                            continue label407;
                                                                                                         case 1944809698:
                                                                                                         default:
                                                                                                            break label415;
                                                                                                      }
                                                                                                   }
                                                                                                }
                                                                                             }

                                                                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var81) != -1110051600) {
                                                                                                break label412;
                                                                                             }

                                                                                             var81 = 563464701 ^ var81;
                                                                                             int var53 = ewtjabctir(m2257(), var81).length();
                                                                                             var4x = var8x.substring(var53);
                                                                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var81) != -1317291239) {
                                                                                                break label415;
                                                                                             }

                                                                                             var81 = 450617120 ^ var81;
                                                                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var81) != 1738883609) {
                                                                                                break label453;
                                                                                             }

                                                                                             label396:
                                                                                             while (true) {
                                                                                                switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var81)) {
                                                                                                   case 119155445:
                                                                                                      var81 ^= 1458533948;
                                                                                                      break label396;
                                                                                                   case 186009281:
                                                                                                      break;
                                                                                                   case 1577889923:
                                                                                                      break label396;
                                                                                                   case 2080280492:
                                                                                                   default:
                                                                                                      break label411;
                                                                                                }
                                                                                             }

                                                                                             try {
                                                                                                if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var81) != 211125517) {
                                                                                                   throw null;
                                                                                                }

                                                                                                throw new RuntimeException();
                                                                                             } catch (RuntimeException var83) {
                                                                                                switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var81)) {
                                                                                                   case -908269725:
                                                                                                      var81 = 838728409 ^ var81;
                                                                                                      break;
                                                                                                   case -790694917:
                                                                                                      var81 = 853391434 ^ var81;
                                                                                                      break;
                                                                                                   default:
                                                                                                      throw new IOException("Error in hash");
                                                                                                }
                                                                                             }

                                                                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var81) != 1177760170) {
                                                                                                break;
                                                                                             }

                                                                                             var81 ^= 2079658335;
                                                                                          } else {
                                                                                             label404:
                                                                                             while (true) {
                                                                                                switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var81)) {
                                                                                                   case 82656621:
                                                                                                      var81 ^= 1591124374;
                                                                                                      break label404;
                                                                                                   case 933867413:
                                                                                                   default:
                                                                                                      break label428;
                                                                                                   case 1467566041:
                                                                                                      break;
                                                                                                   case 1694999357:
                                                                                                      break label404;
                                                                                                }
                                                                                             }
                                                                                          }

                                                                                          PrintStream var25x = System.out;
                                                                                          StringBuilder var54 = new StringBuilder();
                                                                                          String var71 = ewtjabctir(m2253(), var81);
                                                                                          StringBuilder var55 = var54.append(var71);
                                                                                          String var57 = var55.append(var4x).toString();
                                                                                          var25x.println(var57);
                                                                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var81) == -1717847215) {
                                                                                             var81 = 1469252286 ^ var81;
                                                                                             if (var4x != null) {
                                                                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var81) != 620998307) {
                                                                                                   break label411;
                                                                                                }

                                                                                                var81 = 999847349 ^ var81;
                                                                                                C384 var28xx = this.f2252;
                                                                                                var28xx.codeCallback(var4x);
                                                                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var81) != -104856822) {
                                                                                                   do {
                                                                                                      while (
                                                                                                         mpmpknulvboktiny.uzjqoqcmafkctsnf(var81) != -104856822
                                                                                                      ) {
                                                                                                      }
                                                                                                   } while (
                                                                                                      mpmpknulvboktiny.uzjqoqcmafkctsnf(var81)
                                                                                                         != (355752044 ^ var81)
                                                                                                   );

                                                                                                   int var98 = 1095991750 ^ var81;
                                                                                                   throw new IllegalAccessException("double");
                                                                                                }

                                                                                                var81 = 2038738177 ^ var81;
                                                                                             } else {
                                                                                                var81 = m2276(var81, 1109186740);
                                                                                             }

                                                                                             String var31xx = var1.getRequestURI().getQuery();
                                                                                             String var59 = ewtjabctir(m2254(), var81);
                                                                                             String var40x;
                                                                                             if (var31xx.contains(var59) != (649899360 ^ var81)) {
                                                                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var81) != 904227585) {
                                                                                                   while (true) {
                                                                                                      while (
                                                                                                         mpmpknulvboktiny.uzjqoqcmafkctsnf(var81) != -908269725
                                                                                                      ) {
                                                                                                      }

                                                                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var81)
                                                                                                         == (541589731 ^ var81)) {
                                                                                                         int var100 = 842868561 ^ var81;
                                                                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var81)
                                                                                                               == 904227585
                                                                                                            && mpmpknulvboktiny.uzjqoqcmafkctsnf(var81)
                                                                                                               == (650804973 ^ var81)) {
                                                                                                            var100 = 248077041 ^ var81;
                                                                                                            throw new IllegalAccessException("double");
                                                                                                         }
                                                                                                      }
                                                                                                   }
                                                                                                }

                                                                                                var81 = 1167640257 ^ var81;
                                                                                                var40x = ewtjabctir(m2259(), var81);
                                                                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var81) != 421747979) {
                                                                                                   break;
                                                                                                }

                                                                                                label352:
                                                                                                while (true) {
                                                                                                   switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var81)) {
                                                                                                      case 1504163:
                                                                                                         var81 ^= 1215807760;
                                                                                                         break label352;
                                                                                                      case 474905045:
                                                                                                         break;
                                                                                                      case 1533097203:
                                                                                                         break label352;
                                                                                                      case 1872142261:
                                                                                                      default:
                                                                                                         break label413;
                                                                                                   }
                                                                                                }

                                                                                                try {
                                                                                                   if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var81) != 66204133) {
                                                                                                      throw null;
                                                                                                   }

                                                                                                   throw new RuntimeException();
                                                                                                } catch (RuntimeException var82) {
                                                                                                   switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var81)) {
                                                                                                      case 738492938:
                                                                                                         var81 ^= 813940948;
                                                                                                         break;
                                                                                                      case 1520260489:
                                                                                                         var81 ^= 1582365220;
                                                                                                         break;
                                                                                                      default:
                                                                                                         throw new IllegalAccessException("Error in hash");
                                                                                                   }
                                                                                                }

                                                                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var81) != -1474657109) {
                                                                                                   break;
                                                                                                }

                                                                                                var81 = m2276(var81, 65347414);
                                                                                             } else {
                                                                                                var81 = 352524589 ^ var81;
                                                                                                var40x = ewtjabctir(m2255(), var81);
                                                                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var81) != -1644322199) {
                                                                                                   break label454;
                                                                                                }

                                                                                                var81 = 1163525006 ^ var81;
                                                                                             }

                                                                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var81) != -1221427685) {
                                                                                                break label411;
                                                                                             }

                                                                                             var81 = 1037897765 ^ var81;
                                                                                             short var60 = (short)(1262182190 ^ var81);
                                                                                             long var75 = var40x.length();
                                                                                             var1.sendResponseHeaders(var60, var75);
                                                                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var81) != 1507524402) {
                                                                                                do {
                                                                                                   while (
                                                                                                      mpmpknulvboktiny.uzjqoqcmafkctsnf(var81) != 1507524402
                                                                                                   ) {
                                                                                                   }
                                                                                                } while (
                                                                                                   mpmpknulvboktiny.uzjqoqcmafkctsnf(var81)
                                                                                                      != (495147238 ^ var81)
                                                                                                );

                                                                                                int var119 = 239181552 ^ var81;
                                                                                                throw new IOException("double");
                                                                                             }

                                                                                             var81 = 170816109 ^ var81;
                                                                                             OutputStream var78 = var1.getResponseBody();
                                                                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var81) == 145321050) {
                                                                                                var81 = 194254972 ^ var81;
                                                                                                byte[] var62 = var40x.getBytes();
                                                                                                var78.write(var62);
                                                                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var81) != 1409920954) {
                                                                                                   while (true) {
                                                                                                      while (
                                                                                                         mpmpknulvboktiny.uzjqoqcmafkctsnf(var81)
                                                                                                            != -1516673384
                                                                                                      ) {
                                                                                                      }

                                                                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var81)
                                                                                                         == (803806872 ^ var81)) {
                                                                                                         int var117 = 1907845577 ^ var81;
                                                                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var81)
                                                                                                               == 1409920954
                                                                                                            && mpmpknulvboktiny.uzjqoqcmafkctsnf(var81)
                                                                                                               == (414876631 ^ var81)) {
                                                                                                            var117 = 1714679950 ^ var81;
                                                                                                            throw new IllegalAccessException("double");
                                                                                                         }
                                                                                                      }
                                                                                                   }
                                                                                                }

                                                                                                var81 = 1501816453 ^ var81;
                                                                                                var78.close();
                                                                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var81) != -1743348848) {
                                                                                                   do {
                                                                                                      while (
                                                                                                         mpmpknulvboktiny.uzjqoqcmafkctsnf(var81)
                                                                                                            != -1743348848
                                                                                                      ) {
                                                                                                      }
                                                                                                   } while (
                                                                                                      mpmpknulvboktiny.uzjqoqcmafkctsnf(var81)
                                                                                                         != (1790205927 ^ var81)
                                                                                                   );

                                                                                                   int var116 = 455117220 ^ var81;
                                                                                                   throw new IOException("double");
                                                                                                }

                                                                                                var81 = 1770009224 ^ var81;
                                                                                                HttpServer var39x = this.f2251;
                                                                                                byte var63 = (byte)(2055397882 ^ var81);
                                                                                                var39x.stop(var63);
                                                                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var81) == -736686125) {
                                                                                                   int var115 = 1889781983 ^ var81;
                                                                                                   return;
                                                                                                }
                                                                                                break label412;
                                                                                             }
                                                                                          }
                                                                                          break;
                                                                                       }
                                                                                    }
                                                                                 }

                                                                                 while (true) {
                                                                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var81) != 421747979) {
                                                                                    }

                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var81) == (847837849 ^ var81)) {
                                                                                       int var102 = 441292747 ^ var81;
                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var81) == 1743224937
                                                                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var81) == (1479953723 ^ var81)) {
                                                                                          var102 = 1486673082 ^ var81;
                                                                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var81) == 1177760170
                                                                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var81)
                                                                                                == (1393506216 ^ var81)) {
                                                                                             var102 = 1753404084 ^ var81;
                                                                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var81) == -1717847215
                                                                                                && mpmpknulvboktiny.uzjqoqcmafkctsnf(var81)
                                                                                                   == (1623136280 ^ var81)) {
                                                                                                var102 = 1548867396 ^ var81;
                                                                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var81) == 1865332707
                                                                                                   && mpmpknulvboktiny.uzjqoqcmafkctsnf(var81)
                                                                                                      == (1913924535 ^ var81)) {
                                                                                                   var102 = 1353936006 ^ var81;
                                                                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var81) == -790694917
                                                                                                      && mpmpknulvboktiny.uzjqoqcmafkctsnf(var81)
                                                                                                         == (2053142671 ^ var81)) {
                                                                                                      var102 = 2022654718 ^ var81;
                                                                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var81)
                                                                                                            == 1520260489
                                                                                                         && mpmpknulvboktiny.uzjqoqcmafkctsnf(var81)
                                                                                                            == (325210496 ^ var81)) {
                                                                                                         var102 = 162011314 ^ var81;
                                                                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var81)
                                                                                                               == 145321050
                                                                                                            && mpmpknulvboktiny.uzjqoqcmafkctsnf(var81)
                                                                                                               == (1946265884 ^ var81)) {
                                                                                                            var102 = 1475320967 ^ var81;
                                                                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var81)
                                                                                                                  == 740263136
                                                                                                               && mpmpknulvboktiny.uzjqoqcmafkctsnf(var81)
                                                                                                                  == (22046461 ^ var81)) {
                                                                                                               var102 = 1601947967 ^ var81;
                                                                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var81)
                                                                                                                     == -902061270
                                                                                                                  && mpmpknulvboktiny.uzjqoqcmafkctsnf(var81)
                                                                                                                     == (1895063847 ^ var81)) {
                                                                                                                  var102 = 1223161091 ^ var81;
                                                                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var81)
                                                                                                                        == -1474657109
                                                                                                                     && mpmpknulvboktiny.uzjqoqcmafkctsnf(var81)
                                                                                                                        == (1774053860 ^ var81)) {
                                                                                                                     var102 = 1054517335 ^ var81;
                                                                                                                     throw new IOException();
                                                                                                                  }
                                                                                                               }
                                                                                                            }
                                                                                                         }
                                                                                                      }
                                                                                                   }
                                                                                                }
                                                                                             }
                                                                                          }
                                                                                       }
                                                                                    }
                                                                                 }
                                                                              }

                                                                              do {
                                                                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var81) != 1200837202) {
                                                                                 }
                                                                              } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var81) != (1536602535 ^ var81));

                                                                              int var124 = 2017688001 ^ var81;
                                                                              throw new IllegalAccessException("double");
                                                                           }

                                                                           while (true) {
                                                                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var81) != -1391803712) {
                                                                              }

                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var81) == (709655276 ^ var81)) {
                                                                                 int var122 = 28876258 ^ var81;
                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var81) == -1644322199
                                                                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var81) == (595127977 ^ var81)) {
                                                                                    var122 = 154069087 ^ var81;
                                                                                    throw new RuntimeException("double");
                                                                                 }
                                                                              }
                                                                           }
                                                                        }

                                                                        while (true) {
                                                                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var81) != -1221427685) {
                                                                           }

                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var81) == (1654395370 ^ var81)) {
                                                                              int var120 = 880256902 ^ var81;
                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var81) == 620998307
                                                                                 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var81) == (414207727 ^ var81)) {
                                                                                 var120 = 1232868801 ^ var81;
                                                                                 throw new RuntimeException("double");
                                                                              }
                                                                           }
                                                                        }
                                                                     }

                                                                     while (true) {
                                                                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var81) != -736686125) {
                                                                        }

                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var81) == (1502389773 ^ var81)) {
                                                                           int var113 = 1123657885 ^ var81;
                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var81) == -1110051600
                                                                              && mpmpknulvboktiny.uzjqoqcmafkctsnf(var81) == (1758407820 ^ var81)) {
                                                                              var113 = 393536062 ^ var81;
                                                                              throw new IOException("double");
                                                                           }
                                                                        }
                                                                     }
                                                                  }

                                                                  do {
                                                                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var81) != 1760716378) {
                                                                     }
                                                                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var81) != (714155276 ^ var81));

                                                                  int var99 = 774455482 ^ var81;
                                                                  throw new IOException("double");
                                                               }

                                                               while (true) {
                                                                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var81) != -1685348039) {
                                                                  }

                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var81) == (1247120571 ^ var81)) {
                                                                     int var95 = 1990226153 ^ var81;
                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var81) == 1738883609
                                                                        && mpmpknulvboktiny.uzjqoqcmafkctsnf(var81) == (858545427 ^ var81)) {
                                                                        var95 = 1136143691 ^ var81;
                                                                        throw new RuntimeException("double");
                                                                     }
                                                                  }
                                                               }
                                                            }

                                                            do {
                                                               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var81) != -1317291239) {
                                                               }
                                                            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var81) != (1035096390 ^ var81));

                                                            int var10000xx = 458495907 ^ var81;
                                                            throw new RuntimeException("double");
                                                         };
                                                         var12x.createContext(var21x, var24x);
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27x) != -636519927) {
                                                            break label168;
                                                         }

                                                         var27x ^= 2057899924;
                                                         this.f2251.start();
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27x) != 256313002) {
                                                            break label168;
                                                         }
                                                         break label217;
                                                      } catch (Exception var30x) {
                                                         var10000x = var30x;
                                                         switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var27x)) {
                                                            case -1733547925:
                                                               break label212;
                                                            case -1573943094:
                                                               break label214;
                                                            case -636519927:
                                                               break label215;
                                                            case -211057757:
                                                               break label213;
                                                            case -149488840:
                                                               break label211;
                                                            case 256313002:
                                                               break;
                                                            default:
                                                               throw new IOException("Error in hash");
                                                         }
                                                      }
                                                   }

                                                   var27x = m2276(var27x, 1157067190);
                                                   break label216;
                                                }

                                                var27x ^= 469585412;
                                                break label216;
                                             }

                                             var27x ^= 1980372078;
                                             break label216;
                                          }

                                          var27x ^= 2071126295;
                                          break label216;
                                       }

                                       var27x = m2276(var27x, 1364877434);
                                       break label216;
                                    }

                                    var27x ^= 1046380066;
                                 }

                                 Exception var5x = var10000x;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27x) == 687639320) {
                                    var27x ^= 735239486;
                                    var5x.printStackTrace();
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27x) == 1986683625) {
                                       int var34 = 1284992594 ^ var27x;
                                       return;
                                    }
                                    break label221;
                                 }
                                 break label168;
                              }

                              var27x ^= 585524280;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27x) == 410265451) {
                                 var27x = 1260999264 ^ var27x;

                                 label145: {
                                    label144: {
                                       label143: {
                                          try {
                                             if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var27x) != 231540630) {
                                                throw null;
                                             }
                                          } catch (IOException var29x) {
                                             switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var27x)) {
                                                case -585054736:
                                                   break label143;
                                                case 1094628457:
                                                   break label144;
                                                default:
                                                   throw new RuntimeException("Error in hash");
                                             }
                                          }

                                          try {
                                             throw new IOException();
                                          } catch (IOException var28x) {
                                             switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var27x)) {
                                                case -585054736:
                                                   break;
                                                case 1094628457:
                                                   break label144;
                                                default:
                                                   throw new RuntimeException("Error in hash");
                                             }
                                          }
                                       }

                                       var27x = m2276(var27x, 304981940);
                                       break label145;
                                    }

                                    var27x = m2276(var27x, 565078407);
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27x) != 1280178256) {
                                    do {
                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27x) != 1280178256) {
                                       }
                                    } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27x) != (307232470 ^ var27x));

                                    int var35 = 620306637 ^ var27x;
                                    throw new IllegalAccessException("double");
                                 }

                                 m2276(var27x, 1809030405);
                                 return;
                              }
                           }

                           while (true) {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27x) != 1544269203) {
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27x) == (1850696970 ^ var27x)) {
                                 int var36 = 1298276882 ^ var27x;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27x) == -211057757
                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var27x) == (2002991376 ^ var27x)) {
                                    var36 = 1621762852 ^ var27x;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27x) == -636519927
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var27x) == (1954194541 ^ var27x)) {
                                       var36 = 1449358791 ^ var27x;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27x) == -1733547925
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var27x) == (1331240933 ^ var27x)) {
                                          var36 = 1505830489 ^ var27x;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27x) == 687639320
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var27x) == (1428252497 ^ var27x)) {
                                             var36 = 1625545540 ^ var27x;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27x) == 410265451
                                                && mpmpknulvboktiny.uzjqoqcmafkctsnf(var27x) == (158851678 ^ var27x)) {
                                                var36 = 1332009737 ^ var27x;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27x) == 256313002
                                                   && mpmpknulvboktiny.uzjqoqcmafkctsnf(var27x) == (1123848485 ^ var27x)) {
                                                   var36 = 261663896 ^ var27x;
                                                   throw new IOException();
                                                }
                                             }
                                          }
                                       }
                                    }
                                 }
                              }
                           }
                        }

                        while (true) {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27x) != 315691131) {
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27x) == (746524500 ^ var27x)) {
                              int var43 = 1703082090 ^ var27x;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27x) == -1573943094 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var27x) == (819948131 ^ var27x)
                                 )
                               {
                                 var43 = 20899632 ^ var27x;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27x) == 1094628457
                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var27x) == (2074844582 ^ var27x)) {
                                    var43 = 49299709 ^ var27x;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27x) == -585054736
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var27x) == (557889741 ^ var27x)) {
                                       var43 = 576729711 ^ var27x;
                                       throw new IllegalAccessException("double");
                                    }
                                 }
                              }
                           }
                        }
                     }

                     while (true) {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27x) != -149488840) {
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27x) == (2007302698 ^ var27x)) {
                           int var47 = 1114287202 ^ var27x;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27x) == 1986683625 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var27x) == (2001765148 ^ var27x)) {
                              var47 = 641027838 ^ var27x;
                              throw new RuntimeException("double");
                           }
                        }
                     }
                  };
                  var7.submit(var14);
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != -702263488) {
                     break label128;
                  }
               } catch (Exception var19) {
                  switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var17)) {
                     case -702263488:
                        var17 = m2276(var17, 198051588);
                        break;
                     case 1982405776:
                        var17 = 533704062 ^ var17;
                        break;
                     default:
                        throw new IllegalAccessException("Error in hash");
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != -2007730336) {
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != -2007730336) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != (135737311 ^ var17));

                     int var23 = 1290833481 ^ var17;
                     throw new RuntimeException("double");
                  }

                  var17 = 936532943 ^ var17;
                  var19.printStackTrace();
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == 918989081) {
                     int var10000 = 1583946910 ^ var17;
                     return;
                  }
                  break label118;
               }

               var17 = 1576014905;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == -276782646) {
                  var17 = m2276(var17, 798435431);

                  try {
                     if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var17) != 229144209) {
                        throw null;
                     }

                     throw new IOException();
                  } catch (IOException var18) {
                     switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var17)) {
                        case -1824922893:
                           var17 = 1062226781 ^ var17;
                           break;
                        case 1038178344:
                           var17 = 1250647046 ^ var17;
                           break;
                        default:
                           throw new RuntimeException("Error in hash");
                     }
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == 1773910042) {
                     int var24 = 898023102 ^ var17;
                     return;
                  }
                  break label136;
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != -276782646) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (1486361961 ^ var17)) {
                  int var25 = 470750159 ^ var17;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == 1982405776 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (159918300 ^ var17)) {
                     var25 = 687973792 ^ var17;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == -1242969469 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (298168701 ^ var17)) {
                        var25 = 1529924882 ^ var17;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == 918989081 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (1037332830 ^ var17)) {
                           var25 = 406453344 ^ var17;
                           throw new IllegalAccessException();
                        }
                     }
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != 1159025555) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (1672843072 ^ var17)) {
               int var29 = 1177422113 ^ var17;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == 1773910042 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (233940567 ^ var17)) {
                  var29 = 273839227 ^ var17;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == -1824922893 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (740730050 ^ var17)) {
                     var29 = 728810248 ^ var17;
                     throw new IllegalAccessException("double");
                  }
               }
            }
         }
      }

      do {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != -702263488) {
         }
      } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != 2070529710);

      throw new IllegalAccessException("double");
   }

   public void build(String var1) {
      int var23;
      label94: {
         var23 = 197839506;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == 1582716048) {
            var23 = 1091058329;
            Builder var3 = new Builder();
            Builder var5 = var3.setClientId(var1);
            String var15 = ewtjabctir(m2269(), var23);
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) != 138532042) {
               break label94;
            }

            var23 = 1853273547;
            URI var16 = SpotifyHttpManager.makeUri(var15);
            Builder var6 = var5.setRedirectUri(var16);
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) != 1941286491) {
               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) != 1941286491) {
                  }
               } while (
                  mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) != 232333067
                     || mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) != 658012712
                     || mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) != 1073619202
               );

               throw new IllegalAccessException("double");
            }

            var23 = 624214185;
            SpotifyApi var7 = var6.build();
            this.spotifyApi = var7;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) != 698746185) {
               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) != 698746185) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) != 436052302);

               throw new IOException("double");
            }

            var23 = 1222964096;
            SpotifyApi var9 = this.spotifyApi;
            String var17 = ewtjabctir(m2267(), var23);
            com.wrapper.spotify.requests.authorization.authorization_code.AuthorizationCodeUriRequest.Builder var10 = var9.authorizationCodePKCEUri(var17);
            String var18 = ewtjabctir(m2268(), var23);
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == 1193778178) {
               var23 = 1993274802;
               com.wrapper.spotify.requests.authorization.authorization_code.AuthorizationCodeUriRequest.Builder var11 = var10.code_challenge_method(var18);
               String var19 = ewtjabctir(m2270(), var23);
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) != -1233670765) {
                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) != -1233670765) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) != 119829635);

                  throw new IllegalAccessException("double");
               }

               var23 = 613962365;
               com.wrapper.spotify.requests.authorization.authorization_code.AuthorizationCodeUriRequest.Builder var12 = var11.scope(var19);
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == 616731625) {
                  var23 = 418392241;
                  AuthorizationCodeUriRequest var13 = var12.build();
                  this.authCodeUriRequest = var13;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == -947829368) {
                     return;
                  }

                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) != -947829368) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) != 2038217024);

                  throw new RuntimeException("double");
               }
               break label94;
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) != 1582716048) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == (1291869678 ^ var23)) {
               int var10000 = 2099733016 ^ var23;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == 1193778178 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == (1314642705 ^ var23)) {
                  var10000 = 608407341 ^ var23;
                  throw new IllegalAccessException();
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) != 616731625) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == (1701788787 ^ var23)) {
            int var29 = 1743071271 ^ var23;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == 138532042 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == (1616024317 ^ var23)) {
               var29 = 1142265057 ^ var23;
               throw new IllegalAccessException("double");
            }
         }
      }
   }

   public void skipToPreviousTrack() {
      int var14 = 755225489;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == 1746836617) {
         var14 = 1819929850;

         label118: {
            label131: {
               try {
                  this.spotifyApi.skipUsersPlaybackToPreviousTrack().build().execute();
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != 1674536915) {
                     break label131;
                  }
               } catch (Exception var16) {
                  switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var14)) {
                     case 1674536915:
                        var14 = m2276(var14, 596934755);
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == 2137744586) {
                           var14 ^= 1128518372;
                           String var10 = ewtjabctir(m2271(), var14);
                           EnumChatFormatting var2 = EnumChatFormatting.RED;
                           String var11 = var16.getMessage();
                           C129.print(var10, var2, var11);
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == 1702228968) {
                              int var10000 = 1088953035 ^ var14;
                              return;
                           }
                        }
                        break label118;
                     default:
                        throw new RuntimeException("Error in hash");
                  }
               }

               var14 = 738054609;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != 1609469577) {
                  break label118;
               }

               label115:
               while (true) {
                  switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var14)) {
                     case 87813497:
                        var14 = 1255454179;
                     case 986260324:
                        break label115;
                     case 1839267798:
                     default:
                        break label131;
                     case 2143732313:
                  }
               }

               try {
                  if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var14) != 16542387) {
                     throw null;
                  }

                  throw new RuntimeException();
               } catch (RuntimeException var15) {
                  switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var14)) {
                     case 1428167586:
                        var14 ^= 1161483019;
                        break;
                     case 1453698842:
                        var14 ^= 1162503580;
                        break;
                     default:
                        throw new RuntimeException("Error in hash");
                  }
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != 2096530424) {
                  break label118;
               }

               while (true) {
                  switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var14)) {
                     case 239320168:
                        int var18 = 1138259145 ^ var14;
                        return;
                     case 677221375:
                     default:
                        break label118;
                     case 818113812:
                        break;
                     case 1170436414:
                        return;
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != 1453698842) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == (863351047 ^ var14)) {
                  int var24 = 1048979670 ^ var14;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == 1674536915 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == (129084529 ^ var14)) {
                     var24 = 273963974 ^ var14;
                     throw new RuntimeException("double");
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != 1702228968) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == (656125606 ^ var14)) {
               int var19 = 128596716 ^ var14;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == 2096530424 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == (136961419 ^ var14)) {
                  var19 = 301278997 ^ var14;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == 1609469577 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == (1604478185 ^ var14)) {
                     var19 = 1936989681 ^ var14;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == 2137744586 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == (200238628 ^ var14)) {
                        var19 = 275874550 ^ var14;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == 1428167586 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == (401926450 ^ var14)) {
                           var19 = 371119925 ^ var14;
                           throw new RuntimeException();
                        }
                     }
                  }
               }
            }
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != 1647650226) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != 1074646263
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != 1746836617
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != 1739219613
         );

         throw new RuntimeException("double");
      }
   }

   public void skipTrack() {
      int var18;
      label125: {
         label120: {
            var18 = 1550644953;
            label110:
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == -479742262) {
               var18 = 1133223907;

               try {
                  this.spotifyApi.skipUsersPlaybackToNextTrack().build().execute();
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) != 475856666) {
                     break label120;
                  }
               } catch (Exception var16) {
                  switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var18)) {
                     case 475856666:
                        var18 = 2011001519 ^ var18;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) != -1565037983) {
                           break label125;
                        }

                        var18 = 1944139222 ^ var18;
                        String var10 = ewtjabctir(m2272(), var18);
                        EnumChatFormatting var2 = EnumChatFormatting.RED;
                        String var11 = var16.getMessage();
                        C129.print(var10, var2, var11);
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == 1035912402) {
                           int var10000 = 1924649408 ^ var18;
                           return;
                        }
                        break label110;
                     default:
                        throw new IOException("Error in hash");
                  }
               }

               var18 = 1491665269;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) != -951579734) {
                  break label125;
               }

               var18 = m2276(var18, 1053537800);

               try {
                  if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var18) != 98772384) {
                     throw null;
                  }

                  throw new RuntimeException();
               } catch (RuntimeException var15) {
                  switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var18)) {
                     case -2001250085:
                        var18 = m2276(var18, 184219540);
                        break;
                     case 823507947:
                        var18 = 500083698 ^ var18;
                        break;
                     default:
                        throw new IOException("Error in hash");
                  }
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == -547298181) {
                  int var25 = 1324094933 ^ var18;
                  return;
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) != 1035912402) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == (362977590 ^ var18)) {
                  int var20 = 1302324481 ^ var18;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == -2001250085 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == (1491076717 ^ var18)) {
                     var20 = 1356203175 ^ var18;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == -547298181 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == (559496270 ^ var18)) {
                        var20 = 1258975117 ^ var18;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == -1476375855 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == (146163031 ^ var18)) {
                           var20 = 1846977603 ^ var18;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == -479742262 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == (86665871 ^ var18)) {
                              var20 = 1269862413 ^ var18;
                              throw new RuntimeException();
                           }
                        }
                     }
                  }
               }
            }
         }

         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) != 475856666) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) != 1936060684);

         throw new IllegalAccessException("double");
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) != 823507947) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == (1798831555 ^ var18)) {
            int var26 = 484231433 ^ var18;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == -951579734 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == (920325148 ^ var18)) {
               var26 = 1262664289 ^ var18;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == -1565037983 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == (1314803182 ^ var18)) {
                  var26 = 1151077479 ^ var18;
                  throw new IllegalAccessException("double");
               }
            }
         }
      }
   }

   // CFNOTE: Handled exception range with multiple entry points by splitting it
   // CFNOTE: Duplicated exception handlers to handle obfuscated exceptions
   public void toggleShuffleState() {
      int var19 = 88965278;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == 711722224) {
         var19 = 1494617547;

         label252: {
            label251: {
               label265: {
                  label266: {
                     Exception var10000;
                     label248: {
                        label247: {
                           label246: {
                              label245: {
                                 label244: {
                                    SpotifyApi var5;
                                    boolean var14;
                                    label267: {
                                       label268: {
                                          try {
                                             var5 = this.spotifyApi;
                                             if (!this.currentPlayingContext.getShuffle_state()) {
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) != -927961510) {
                                                   break label251;
                                                }

                                                var19 = 489327480;
                                                var14 = true;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) != -380347456) {
                                                   break label252;
                                                }
                                                break label268;
                                             }
                                          } catch (Exception var26) {
                                             var10000 = var26;
                                             switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var19)) {
                                                case -927961510:
                                                   break label247;
                                                case -380347456:
                                                   break label245;
                                                case 362363650:
                                                   break label244;
                                                case 490896755:
                                                   break label246;
                                                default:
                                                   throw new RuntimeException("Error in hash");
                                             }
                                          }

                                          var19 = 1671974830;

                                          try {
                                             var14 = false;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) != 490896755) {
                                                break label265;
                                             }
                                          } catch (Exception var25) {
                                             var10000 = var25;
                                             switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var19)) {
                                                case -927961510:
                                                   break label247;
                                                case -380347456:
                                                   break label245;
                                                case 362363650:
                                                   break label244;
                                                case 490896755:
                                                   break label246;
                                                default:
                                                   throw new RuntimeException("Error in hash");
                                             }
                                          }

                                          var19 = 1119037280;
                                          break label267;
                                       }

                                       var19 = 562978272;

                                       label180: {
                                          label179: {
                                             label298: {
                                                try {
                                                   if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var19) != 17036396) {
                                                      throw null;
                                                   }
                                                } catch (RuntimeException var23) {
                                                   switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var19)) {
                                                      case 208858881:
                                                         break label298;
                                                      case 360487505:
                                                         break label179;
                                                      default:
                                                         throw new IOException("Error in hash");
                                                   }
                                                }

                                                try {
                                                   throw new RuntimeException();
                                                } catch (RuntimeException var22) {
                                                   switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var19)) {
                                                      case 208858881:
                                                         break;
                                                      case 360487505:
                                                         break label179;
                                                      default:
                                                         throw new IOException("Error in hash");
                                                   }
                                                }
                                             }

                                             var19 = 844908951;
                                             break label180;
                                          }

                                          var19 = m2276(var19, 284416733);
                                       }

                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) != -1830662983) {
                                          break label251;
                                       }

                                       var19 = m2276(var19, 1894739703);
                                    }

                                    try {
                                       var5.toggleShuffleForUsersPlayback(var14).build().execute();
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) != 362363650) {
                                          break label265;
                                       }
                                       break label266;
                                    } catch (Exception var24) {
                                       var10000 = var24;
                                       switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var19)) {
                                          case -927961510:
                                             break label247;
                                          case -380347456:
                                             break label245;
                                          case 362363650:
                                             break;
                                          case 490896755:
                                             break label246;
                                          default:
                                             throw new RuntimeException("Error in hash");
                                       }
                                    }
                                 }

                                 var19 = 1664526510 ^ var19;
                                 break label248;
                              }

                              var19 = 1018102966 ^ var19;
                              break label248;
                           }

                           var19 = 1110294624 ^ var19;
                           break label248;
                        }

                        var19 = 2022932997 ^ var19;
                     }

                     Exception var4 = var10000;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) != 204242545) {
                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) != 204242545) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) != (477047760 ^ var19));

                        int var32 = 1130200955 ^ var19;
                        throw new IOException("double");
                     }

                     var19 = 671043541 ^ var19;
                     String var10 = ewtjabctir(m2273(), var19);
                     EnumChatFormatting var15 = EnumChatFormatting.RED;
                     String var16 = var4.getMessage();
                     C129.print(var10, var15, var16);
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == 869662936) {
                        int var31 = 24381231 ^ var19;
                        return;
                     }
                     break label251;
                  }

                  var19 ^= 159666460;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == 1505473506) {
                     var19 = 593347234 ^ var19;

                     label156: {
                        label155: {
                           label154: {
                              try {
                                 if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var19) != 172938756) {
                                    throw null;
                                 }
                              } catch (IOException var21) {
                                 switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var19)) {
                                    case 648688107:
                                       break label154;
                                    case 1129686771:
                                       break label155;
                                    default:
                                       throw new IllegalAccessException("Error in hash");
                                 }
                              }

                              try {
                                 throw new IOException();
                              } catch (IOException var20) {
                                 switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var19)) {
                                    case 648688107:
                                       break;
                                    case 1129686771:
                                       break label155;
                                    default:
                                       throw new IllegalAccessException("Error in hash");
                                 }
                              }
                           }

                           var19 = 9233373 ^ var19;
                           break label156;
                        }

                        var19 = 204673342 ^ var19;
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == 583872259) {
                        while (true) {
                           switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var19)) {
                              case 40752443:
                                 int var33 = 1666671316 ^ var19;
                                 return;
                              case 405885922:
                              default:
                                 break label252;
                              case 1811175394:
                                 return;
                              case 1845109410:
                           }
                        }
                     }
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) != 583872259) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == (502991935 ^ var19)) {
                     int var34 = 607046524 ^ var19;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == 362363650 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == (151502716 ^ var19)) {
                        var34 = 1815021982 ^ var19;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == 1505473506 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == (956097975 ^ var19)) {
                           var34 = 2023336362 ^ var19;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == 490896755 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == (1702764289 ^ var19)) {
                              var34 = 848748021 ^ var19;
                              throw new RuntimeException("double");
                           }
                        }
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) != -927961510) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == (1011928228 ^ var19)) {
                  int var40 = 2073158512 ^ var19;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == -1830662983 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == (1071645306 ^ var19)) {
                     var40 = 1526680003 ^ var19;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == 947272096 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == (954560688 ^ var19)) {
                        var40 = 467120685 ^ var19;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == 360487505 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == (1058083137 ^ var19)) {
                           var40 = 601307270 ^ var19;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == 869662936 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == (1125803495 ^ var19)) {
                              var40 = 20496307 ^ var19;
                              throw new RuntimeException();
                           }
                        }
                     }
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) != 648688107) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == (1788452343 ^ var19)) {
               int var38 = 1840222946 ^ var19;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == -380347456 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == (1818013430 ^ var19)) {
                  var38 = 1848115402 ^ var19;
                  throw new IllegalAccessException("double");
               }
            }
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) != 711722224) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) != 1227383507
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) != 208858881
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) != 467399759
         );

         throw new IOException("double");
      }
   }

   public void pausePlayback() {
      int var17;
      label107: {
         var17 = 667875760;
         label98:
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == 1048038785) {
            var17 = 574460696;

            try {
               this.spotifyApi.pauseUsersPlayback().build().execute();
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != 300718273) {
                  break label107;
               }
            } catch (Exception var16) {
               switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var17)) {
                  case 300718273:
                     var17 = 803162789 ^ var17;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == 1863765480) {
                        var17 ^= 1356237218;
                        String var10 = ewtjabctir(m2274(), var17);
                        EnumChatFormatting var2 = EnumChatFormatting.RED;
                        String var11 = var16.getMessage();
                        C129.print(var10, var2, var11);
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == -375226118) {
                           int var10000 = 397544764 ^ var17;
                           return;
                        }
                     }
                     break label98;
                  default:
                     throw new RuntimeException("Error in hash");
               }
            }

            var17 = 1180138044;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == 851169762) {
               var17 = 1753732700;

               try {
                  if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var17) != 176637909) {
                     throw null;
                  }

                  throw new IOException();
               } catch (IOException var15) {
                  switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var17)) {
                     case 1144959715:
                        var17 = 477660659;
                        break;
                     case 1416577539:
                        var17 = 510835695;
                        break;
                     default:
                        throw new IOException("Error in hash");
                  }
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == -473682024) {
                  m2276(var17, 1459542224);
                  return;
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != 1048038785) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (294009302 ^ var17)) {
               int var19 = 672248525 ^ var17;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == 1412622618 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (1784140682 ^ var17)) {
                  var19 = 871625886 ^ var17;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == -473682024 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (476087505 ^ var17)) {
                     var19 = 126933477 ^ var17;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == 1863765480 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (1563833818 ^ var17)) {
                        var19 = 874890385 ^ var17;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == -375226118 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (1870913373 ^ var17)) {
                           var19 = 1206789903 ^ var17;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == 851169762 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (311655334 ^ var17)) {
                              var19 = 1870672221 ^ var17;
                              throw new RuntimeException();
                           }
                        }
                     }
                  }
               }
            }
         }
      }

      do {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != 1416577539) {
         }
      } while (
         mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != 559434668
            || mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != 300718273
            || mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != 813306160
      );

      throw new RuntimeException("double");
   }

   public void resumePlayback() {
      int var14 = 296939223;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == -1919453512) {
         var14 = 2069298543;

         label136: {
            try {
               this.spotifyApi.startResumeUsersPlayback().build().execute();
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != -625480837) {
                  break label136;
               }
            } catch (Exception var16) {
               switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var14)) {
                  case -625480837:
                     var14 = 236778552 ^ var14;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != -1437578565) {
                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != -1437578565) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != (241326304 ^ var14));

                        int var23 = 1129386991 ^ var14;
                        throw new RuntimeException("double");
                     }

                     var14 = 133825925 ^ var14;
                     String var10 = ewtjabctir(m2275(), var14);
                     EnumChatFormatting var2 = EnumChatFormatting.RED;
                     String var11 = var16.getMessage();
                     C129.print(var10, var2, var11);
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != -1786747245) {
                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != -1786747245) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != (2090136708 ^ var14));

                        int var22 = 1370125660 ^ var14;
                        throw new IllegalAccessException("double");
                     }

                     int var10000 = 734489739 ^ var14;
                     return;
                  default:
                     throw new RuntimeException("Error in hash");
               }
            }

            var14 = 2076643918;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != -566717837) {
               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != -566717837) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != 1663778460);

               throw new IOException("double");
            }

            while (true) {
               switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var14)) {
                  case 265406640:
                     var14 = 219171447;
                  case 757482829:
                     try {
                        if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var14) != 156212566) {
                           throw null;
                        }

                        throw new IOException();
                     } catch (IOException var15) {
                        switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var14)) {
                           case -1887700325:
                              var14 = 2137417439 ^ var14;
                              break;
                           case 1753371576:
                              var14 = 60380155 ^ var14;
                              break;
                           default:
                              throw new IOException("Error in hash");
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != 1950927968) {
                           while (true) {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != 1950927968) {
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == (1833945087 ^ var14)) {
                                 int var24 = 507413286 ^ var14;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == 1753371576 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == (971042180 ^ var14)) {
                                    var24 = 1654911745 ^ var14;
                                    throw new IOException("double");
                                 }
                              }
                           }
                        }

                        m2276(var14, 1476295125);
                        return;
                     }
                  case 661862690:
                  default:
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != -1887700325) {
                        }
                     } while (
                        mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != 665602742
                           || mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != -876936502
                           || mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != 1459659294
                     );

                     throw new IllegalAccessException();
                  case 841500180:
               }
            }
         }

         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != -625480837) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != 1767773513);

         throw new IOException("double");
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != -1919453512) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != 569329946);

         throw new IllegalAccessException("double");
      }
   }

   public boolean isPlaying() {
      int var10;
      var10 = 1010517986;
      label108:
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == -505790703) {
         var10 = 1616300068;
         if (this.currentPlayingContext != null) {
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 45498659) {
               break label108;
            }

            var10 = 1610740916;
            if (this.currentPlayingContext.getIs_playing()) {
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == 1025443) {
                  var10 = 2118911958;
                  byte var7 = 1;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == -228573517) {
                     label91:
                     while (true) {
                        switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var10)) {
                           case 78852450:
                              var10 = 398712379;
                           case 2070439013:
                              try {
                                 if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var10) != 235628881) {
                                    throw null;
                                 }

                                 throw new IOException();
                              } catch (IOException var11) {
                                 switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var10)) {
                                    case -1105268264:
                                       var10 ^= 597624902;
                                       break;
                                    case 1362744699:
                                       var10 ^= 1585179858;
                                       break;
                                    default:
                                       throw new RuntimeException("Error in hash");
                                 }
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == -1561938967) {
                                 m2276(var10, 372335741);
                                 return (boolean)var7;
                              }
                              break label91;
                           case 465093530:
                              break;
                           case 2093846887:
                           default:
                              break label91;
                        }
                     }

                     while (true) {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 325947393) {
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == (414104777 ^ var10)) {
                           int var10000 = 855951987 ^ var10;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == -1561938967 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == (268058326 ^ var10)) {
                              var10000 = 1812163708 ^ var10;
                              throw new IllegalAccessException("double");
                           }
                        }
                     }
                  }
               }
               break label108;
            }

            var10 = m2276(var10, 184203031);
         } else {
            label105:
            while (true) {
               switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var10)) {
                  case 105568153:
                     break;
                  case 178799507:
                     var10 = 1794851747;
                  case 776859353:
                     break label105;
                  case 1613941921:
                  default:
                     break label108;
               }
            }
         }

         byte var21 = (byte)(1794851747 ^ var10);
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == 1473912091) {
            int var20 = 1217851811 ^ var10;
            return (boolean)var21;
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != -228573517) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == (148940347 ^ var10)) {
            int var13 = 1979995562 ^ var10;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == 1025443 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == (1861664531 ^ var10)) {
               var13 = 808721426 ^ var10;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == -1105268264 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == (380209205 ^ var10)) {
                  var13 = 1365881844 ^ var10;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == 1362744699 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == (721605067 ^ var10)) {
                     var13 = 610233345 ^ var10;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == 1473912091 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == (1760017511 ^ var10)) {
                        var13 = 623231792 ^ var10;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == 45498659 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == (1665301193 ^ var10)) {
                           var13 = 1732998294 ^ var10;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == -505790703 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == (1813172680 ^ var10)) {
                              var13 = 1446249506 ^ var10;
                              throw new IOException();
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   static {
      f2256[0] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀    ";
      f2256[1] = "⠀⠀⠀⠀⣠⣶⡾⠏⠉⠙⠳⢦⡀⠀⠀⠀⢠⠞⠉⠙⠲⡀⠀    ";
      f2256[2] = "⠀⠀⠀⣴⠿⠏⠀⠀⠀⠀⠀⠀⢳⡀⠀⡏⠀⠀⠀⠀⠀⢷     ";
      f2256[3] = "⠀⠀⢠⣟⣋⡀⢀⣀⣀⡀⠀⣀⡀⣧⠀⢸⠀⠀⠀⠀⠀ ⡇    ";
      f2256[4] = "⠀⠀⢸⣯⡭⠁⠸⣛⣟⠆⡴⣻⡲⣿⠀⣸⠀⠀OK⠀ ⡇    ";
      f2256[5] = "⠀⠀⣟⣿⡭⠀⠀⠀⠀⠀⢱⠀⠀⣿⠀⢹⠀⠀⠀⠀⠀ ⡇    ";
      f2256[6] = "⠀⠀⠙⢿⣯⠄⠀⠀⠀⢀⡀⠀⠀⡿⠀⠀⡇⠀⠀⠀⠀⡼     ";
      f2256[7] = "⠀⠀⠀⠀⠹⣶⠆⠀⠀⠀⠀⠀⡴⠃⠀⠀⠘⠤⣄⣠⠞⠀     ";
      f2256[8] = "⠀⠀⠀⠀⠀⢸⣷⡦⢤⡤⢤⣞⣁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀    ";
      f2256[9] = "⠀⠀⢀⣤⣴⣿⣏⠁⠀⠀⠸⣏⢯⣷⣖⣦⡀⠀⠀⠀⠀⠀⠀    ";
      f2256[10] = "⢀⣾⣽⣿⣿⣿⣿⠛⢲⣶⣾⢉⡷⣿⣿⠵⣿⠀⠀⠀⠀⠀⠀    ";
      f2256[11] = "⣼⣿⠍⠉⣿⡭⠉⠙⢺⣇⣼⡏⠀⠀⠀⣄⢸⠀⠀⠀⠀⠀⠀    ";
      f2256[12] = "⣿⣿⣧⣀⣿.........⣀⣰⣏⣘⣆⣀⠀⠀       ";
      int var12 = 2049787229;
      int var9 = new Random(-2420338328104121752L).nextInt();
      f2253 = -606059073 ^ var9;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == -781571349) {
         var12 = 1646722480;
         GsonBuilder var0 = new GsonBuilder();
         GSON = var0.setPrettyPrinting().setLenient().create();
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == 288877955) {
            var12 = 1374125569;
            File var1 = C359.DIRECTORY;
            String var2 = ewtjabctir(m2248(), var12);
            File var6 = new File(var1, var2);
            CLIENT_ID_DIR = var6;
            return;
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 288877955) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == (344336310 ^ var12)) {
            int var10000 = 961577423 ^ var12;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == -1891897334 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == (929904111 ^ var12)) {
               var10000 = 990146474 ^ var12;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == -781571349 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == (1117306834 ^ var12)) {
                  var10000 = 40720872 ^ var12;
                  throw new IllegalAccessException();
               }
            }
         }
      }
   }

   public static String ewtjabctir(byte[] var0, int var1) {
      byte[] var8 = Integer.toString(var1).getBytes();
      int var9 = 0;

      while (true) {
         int var17 = var0.length;
         if (var9 >= var17) {
            Charset var5 = StandardCharsets.UTF_16;
            return new String(var0, var5);
         }

         byte var20 = var0[var9];
         int var33 = var8.length;
         int var30 = var9 % var33;
         byte var27 = var8[var30];
         byte var22 = (byte)(var20 ^ var27);
         var0[var9] = var22;
         byte var23 = var0[var9];
         byte[] var28 = f2255;
         int var35 = f2255.length;
         int var32 = var9 % var35;
         byte var29 = var28[var32];
         byte var25 = (byte)(var23 ^ var29);
         var0[var9] = var25;
         var9++;
      }
   }

   private static byte[] m2247() {
      return new byte[]{98, 8, 107, 105, 117, 58, 12, 96, 15, 30, 100, 63, 83, 88, 41, 88, 113, 76, 22, 44, 80, 65, 63, 37, 104};
   }

   private static byte[] m2248() {
      return new byte[]{-83, -60, 92, 14, 68, 120, 57, 58, 57, 83, 85, 101, 100, 10, 24, 19, 68, 48, 32, 81, 97, 92, 8, 123, 89, 35, 61, 49, 95, 34};
   }

   private static byte[] m2249() {
      return new byte[]{-91, -50, 95, 119};
   }

   private static byte[] m2250() {
      return new byte[]{-82, -58, 89, 11, 68, 122, 61, 59, 61, 82, 86, 103, 97, 15, 24, 17};
   }

   private static byte[] m2251() {
      return new byte[]{
         -82,
         -58,
         89,
         8,
         68,
         102,
         61,
         49,
         61,
         71,
         86,
         125,
         97,
         12,
         24,
         72,
         64,
         25,
         36,
         120,
         98,
         28,
         13,
         123,
         89,
         37,
         57,
         127,
         91,
         44,
         8,
         94,
         82,
         93,
         47,
         49,
         14,
         20,
         106,
         98,
         106,
         96,
         126,
         83,
         29,
         15,
         112,
         43,
         23,
         36,
         80,
         81,
         89,
         61,
         68,
         42,
         61,
         53,
         61,
         86,
         86,
         126,
         97,
         5,
         24,
         1,
         64,
         27,
         36,
         117,
         98,
         4,
         13,
         125,
         89,
         61,
         57,
         49,
         91,
         99
      };
   }

   private static byte[] m2252() {
      return new byte[]{-91, -59, 94, 11, 71, 87, 53, 23, 54, 126, 81, 85, 97, 64, 16, 87, 72, 94};
   }

   private static byte[] m2253() {
      return new byte[]{-92, -62, 82, 26, 68, 69, 53, 22, 61, 99, 81, 38, 99, 84, 25, 65};
   }

   private static byte[] m2254() {
      return new byte[]{-86, -61, 82, 50, 76, 108, 63, 50, 63, 77};
   }

   private static byte[] m2255() {
      return new byte[]{
         -92,
         -63,
         83,
         14,
         69,
         101,
         57,
         53,
         54,
         68,
         82,
         107,
         97,
         13,
         24,
         77,
         69,
         1,
         46,
         117,
         104,
         83,
         15,
         85,
         93,
         35,
         49,
         39,
         95,
         37,
         8,
         83,
         81,
         72,
         42,
         52,
         7,
         31,
         96,
         126,
         104,
         96,
         121,
         65,
         21,
         4,
         119,
         110,
         23,
         61,
         83,
         83,
         95,
         36,
         77,
         32,
         52,
         114,
         63,
         93,
         81,
         110,
         106,
         77,
         31,
         20,
         67,
         19,
         39,
         126,
         100,
         31,
         7,
         127,
         80,
         53,
         56,
         122,
         92,
         53,
         3,
         92,
         86,
         82,
         44,
         116,
         14,
         11,
         108,
         127,
         96,
         35,
         116,
         81,
         28,
         13,
         116,
         110,
         28,
         126
      };
   }

   private static byte[] m2256() {
      return new byte[]{-81, -50, 83, 59, 68, 97, 56, 50, 61, 72, 93, 58};
   }

   private static byte[] m2257() {
      return new byte[]{-91, -57, 82, 58, 77, 101, 56, 53, 54, 66, 84, 59};
   }

   private static byte[] m2258() {
      return new byte[]{-83, -59, 89, 15, 77, 92, 58, 29, 56, 10, 85, 48, 97, 75};
   }

   private static byte[] m2259() {
      return new byte[]{
         -83,
         -63,
         93,
         9,
         70,
         124,
         61,
         49,
         60,
         78,
         85,
         108,
         101,
         24,
         26,
         24,
         64,
         24,
         37,
         106,
         97,
         27,
         9,
         122,
         91,
         40,
         57,
         121,
         90,
         39,
         11,
         79,
         86,
         72,
         45,
         63,
         14,
         14,
         107,
         104,
         105,
         46,
         122,
         95,
         31,
         6,
         112,
         105,
         22,
         117,
         83,
         52,
         93,
         3,
         70,
         102,
         61,
         39,
         60,
         13,
         85,
         106,
         101,
         10,
         26,
         5,
         64,
         94,
         37,
         113,
         97,
         24,
         9,
         97,
         91,
         113,
         57,
         58,
         90,
         42,
         11,
         85,
         86,
         79,
         45,
         50,
         14,
         65,
         107,
         110,
         105,
         47,
         122,
         76,
         31,
         16,
         112,
         45,
         22,
         44,
         83,
         87,
         93,
         52,
         70,
         109,
         61,
         61,
         60,
         90,
         85,
         37,
         101,
         75,
         26,
         3,
         64,
         31,
         37,
         105,
         97,
         18,
         9,
         54,
         91,
         55,
         57,
         44,
         90,
         40,
         11,
         26,
         86,
         83,
         45,
         57,
         14,
         65,
         107,
         78,
         105,
         34,
         122,
         75,
         31,
         2,
         112,
         110,
         22,
         50,
         83,
         74,
         93,
         35,
         70,
         40
      };
   }

   private static byte[] m2260() {
      return new byte[]{-83, -58, 93, 124};
   }

   private static byte[] m2261() {
      return new byte[]{-92, -59, 93, 13, 69, 124, 57, 62, 55, 88, 82, 97, 99, 8, 28, 16};
   }

   private static byte[] m2262() {
      return new byte[]{
         -92,
         -59,
         93,
         29,
         69,
         99,
         57,
         63,
         55,
         66,
         82,
         109,
         99,
         13,
         28,
         29,
         73,
         23,
         32,
         117,
         96,
         16,
         10,
         52,
         80,
         36,
         62,
         51,
         89,
         99,
         15,
         110,
         88,
         77,
         40,
         60,
         15,
         17,
         109,
         113,
         96,
         37,
         122,
         88,
         28,
         72,
         116,
         32,
         29,
         116
      };
   }

   private static byte[] m2263() {
      return new byte[]{
         -91,
         -63,
         90,
         98,
         68,
         62,
         61,
         110,
         54,
         30,
         82,
         56,
         106,
         88,
         25,
         11,
         72,
         23,
         47,
         35,
         97,
         73,
         14,
         35,
         89,
         63,
         49,
         102,
         95,
         124,
         3,
         14,
         80,
         9,
         39,
         104,
         6,
         7,
         105,
         40,
         105,
         115,
         125,
         27,
         21,
         91,
         119,
         62,
         28,
         96,
         82,
         13,
         82,
         98,
         76,
         105,
         61,
         105,
         62,
         29,
         85,
         48,
         106,
         82,
         31,
         11,
         72,
         24,
         38,
         124,
         105,
         26,
         6,
         39,
         89,
         105,
         57,
         105,
         88,
         123,
         3,
         83,
         86,
         9,
         39,
         97,
         15,
         6,
         97,
         113,
         97,
         113,
         125,
         23,
         29,
         83,
         112,
         53,
         28,
         101,
         84,
         95,
         82,
         62,
         69,
         111,
         53,
         108,
         54,
         74,
         85,
         51,
         98,
         91
      };
   }

   private static byte[] m2264() {
      return new byte[]{-82, -61, 94, 13, 64, 127, 58, 58, 58, 88, 80, 99, 100, 11, 28, 23};
   }

   private static byte[] m2265() {
      return new byte[]{
         -82,
         -61,
         94,
         10,
         64,
         96,
         58,
         62,
         58,
         73,
         80,
         100,
         100,
         77,
         28,
         28,
         68,
         28,
         36,
         126,
         101,
         4,
         10,
         117,
         94,
         36,
         61,
         49,
         93,
         96,
         13,
         95,
         85,
         88,
         43,
         56,
         13,
         11,
         109,
         123,
         109,
         32,
         122,
         13,
         25,
         66,
         117,
         90,
         18,
         49,
         87,
         91,
         94,
         61,
         71,
         125,
         57,
         50,
         58,
         11,
         82,
         120,
         102,
         15,
         29,
         64,
         70,
         24,
         35,
         111,
         101,
         0,
         13,
         121,
         93,
         48,
         61,
         48,
         95,
         52,
         15,
         87,
         84,
         89,
         41,
         48,
         10,
         17,
         109,
         121,
         106,
         107
      };
   }

   private static byte[] m2266() {
      return new byte[]{
         -83,
         -49,
         88,
         11,
         69,
         106,
         61,
         63,
         60,
         93,
         85,
         98,
         96,
         27,
         25,
         5,
         64,
         28,
         37,
         115,
         97,
         30,
         12,
         53,
         88,
         35,
         57,
         61,
         90,
         47,
         11,
         81,
         83,
         81,
         46,
         127,
         14,
         68,
         107,
         54
      };
   }

   private static byte[] m2267() {
      return new byte[]{
         -83,
         -59,
         89,
         12,
         76,
         33,
         56,
         42,
         54,
         97,
         85,
         56,
         97,
         38,
         16,
         95,
         69,
         43,
         47,
         113,
         97,
         94,
         13,
         109,
         81,
         101,
         60,
         110,
         80,
         9,
         11,
         88,
         82,
         16,
         39,
         16,
         11,
         32,
         97,
         114,
         105,
         11,
         126,
         20,
         21,
         34,
         117,
         121,
         28,
         109,
         83,
         125,
         89,
         63,
         76,
         125,
         56,
         60,
         54,
         68,
         85,
         32,
         97,
         16,
         16,
         93,
         69,
         26,
         47,
         111,
         97,
         52,
         13,
         100,
         81,
         108,
         60,
         24,
         80,
         25,
         11,
         77,
         82,
         121,
         39,
         55,
         11,
         12
      };
   }

   private static byte[] m2268() {
      return new byte[]{-83, -59, 89, 8, 76, 62, 56, 101, 54, 30};
   }

   private static byte[] m2269() {
      return new byte[]{
         -83,
         -57,
         82,
         48,
         69,
         123,
         52,
         39,
         61,
         87,
         85,
         53,
         106,
         70,
         25,
         66,
         73,
         78,
         36,
         39,
         97,
         70,
         6,
         58,
         88,
         103,
         48,
         118,
         91,
         124,
         11,
         18,
         89,
         15,
         46,
         107,
         7,
         84,
         106,
         32,
         105,
         114,
         117,
         23
      };
   }

   private static byte[] m2270() {
      return new byte[]{
         -83,
         -50,
         82,
         47,
         71,
         126,
         56,
         61,
         63,
         94,
         85,
         43,
         106,
         25,
         27,
         10,
         69,
         21,
         38,
         122,
         97,
         85,
         6,
         102,
         90,
         57,
         60,
         50,
         89,
         62,
         11,
         87,
         89,
         93,
         44,
         48,
         11,
         0,
         104,
         54,
         105,
         59,
         117,
         81,
         30,
         6,
         117,
         115,
         21,
         63,
         83,
         17,
         82,
         47,
         71,
         126,
         56,
         61,
         63,
         94,
         85,
         43,
         106,
         25,
         27,
         10,
         69,
         21,
         38,
         122,
         97,
         85,
         6,
         102,
         90,
         57,
         60,
         50,
         89,
         62,
         11,
         87,
         89,
         93,
         44,
         48,
         11,
         0,
         104,
         54,
         105,
         56,
         117,
         74,
         30,
         20,
         117,
         110,
         21,
         46,
         83,
         88,
         82,
         53,
         71,
         99,
         56,
         120,
         63,
         89,
         85,
         117,
         106,
         14,
         27,
         29,
         69,
         89,
         38,
         115,
         97,
         23,
         6,
         114,
         90,
         60,
         60,
         53,
         89,
         62,
         11,
         24,
         89,
         76,
         44,
         63,
         11,
         10,
         104,
         98,
         105,
         42,
         117,
         68,
         30,
         4,
         117,
         108,
         21,
         119,
         83,
         66,
         82,
         46,
         71,
         108,
         56,
         44,
         63,
         73,
         85,
         38,
         106,
         30,
         27,
         28,
         69,
         17,
         38,
         108,
         97,
         85,
         6,
         100,
         90,
         48,
         60,
         50,
         89,
         35,
         11,
         24,
         89,
         95,
         44,
         38,
         11,
         25,
         104,
         105,
         105,
         45,
         117,
         75,
         30,
         19,
         117,
         107,
         21,
         35,
         83,
         28,
         82,
         42,
         71,
         97,
         56,
         57,
         63,
         85,
         85,
         111,
         106,
         5,
         27,
         8
      };
   }

   private static byte[] m2271() {
      return new byte[]{-82, -58, 89, 13, 66, 114, 58, 61, 62, 88, 85, 100, 100, 9, 17, 23};
   }

   private static byte[] m2272() {
      return new byte[]{-83, -59, 91, 9, 71, 121, 60, 55, 56, 94, 85, 100, 99, 13, 27, 18};
   }

   private static byte[] m2273() {
      return new byte[]{-83, -57, 83, 13, 69, 125, 52, 57, 56, 91, 84, 110, 100, 14, 30, 25};
   }

   private static byte[] m2274() {
      return new byte[]{-83, -62, 93, 9, 66, 122, 53, 59, 56, 91, 85, 99, 101, 13, 30, 17};
   }

   private static byte[] m2275() {
      return new byte[]{-83, -50, 89, 14, 68, 126, 60, 61, 59, 88, 85, 111, 97, 10, 24, 21};
   }

   private static int m2276(int var0, int var1) {
      return var1 ^ var0;
   }
}
