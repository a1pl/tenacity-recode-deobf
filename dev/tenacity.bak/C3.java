package dev.tenacity;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.mojang.authlib.Agent;
import com.mojang.authlib.exceptions.AuthenticationException;
import com.mojang.authlib.yggdrasil.YggdrasilAuthenticationService;
import com.mojang.authlib.yggdrasil.YggdrasilUserAuthentication;
import java.net.Proxy;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import net.minecraft.client.Minecraft;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.Session;

public class C3 {
    public static Minecraft mc = Minecraft.getMinecraft();
    public static int stage = -1;
    public static C3.AltType currentLoginMethod = C3.AltType.MOJANG;
    @Expose
    @SerializedName("uuid")
    public String uuid;
    @Expose
    @SerializedName("username")
    public String username;
    @Expose
    @SerializedName("email")
    public String email;
    @Expose
    @SerializedName("password")
    public String password;
    @Expose
    @SerializedName("altState")
    public C3.AltState altState;
    @Expose
    @SerializedName("altType")
    public C3.AltType altType;
    @Expose
    @SerializedName("hypixelBan")
    public C115 hypixelBan;
    @Expose
    @SerializedName("favorite")
    public boolean favorite;
    @Expose
    @SerializedName("refreshToken")
    public String refreshToken;
    @Expose
    @SerializedName("mcToken")
    public String mcToken;
    public ResourceLocation head;
    public boolean headTexture;
    public int headTries;

    public C3(String par0, String par1) {
        this.email = par0;
        this.password = par1;
    }

    public C3() {
    }

    private void m4(boolean par0) {
        C19.trace(
            "--- Alt.login() START  email=" + this.email + "  altType=" + this.altType + "  microsoft=" + par0 + " ---"
        );
        stage = 0;
        if (this.altType != C3.AltType.CRACKED
            && (
                par0
                    || !this.password.isEmpty()
                    || this.altType == C3.AltType.TOKEN
                    || this.altType == C3.AltType.COOKIE
            )) {
            C19.trace("Branch: authenticated login → createSession()");
            Session var3 = this.m5(this.email, this.password, par0);
            if (var3 == null) {
                stage = 1;
                this.altState = C3.AltState.LOGIN_FAIL;
                C19.trace("--- Alt.login() END  result=FAIL ---");
            } else {
                mc.session = var3;
                this.uuid = var3.getPlayerID();
                this.username = var3.getUsername();
                stage = 2;
                this.altState = C3.AltState.LOGIN_SUCCESS;
                this.altType = currentLoginMethod;
                C361.INSTANCE.getAltManager().currentSessionAlt = this;
                C19.trace(
                    "--- Alt.login() END  result=SUCCESS  username="
                        + this.username
                        + "  method="
                        + currentLoginMethod
                        + " ---"
                );
            }
        } else {
            C19.trace("Branch: CRACKED – setting random UUID session");
            String var2 = UUID.randomUUID().toString();
            mc.session = new Session(this.email, var2, "", "mojang");
            this.username = this.email;
            this.uuid = var2;
            this.altState = C3.AltState.LOGIN_SUCCESS;
            this.altType = C3.AltType.CRACKED;
            stage = 2;
            C361.INSTANCE.getAltManager().currentSessionAlt = this;
            C19.trace("--- Alt.login() END  result=CRACKED_SUCCESS ---");
        }
    }

    public void loginAsync() {
        this.loginAsync(this.altType == C3.AltType.MICROSOFT || this.altType == C3.AltType.COOKIE);
    }

    public void loginAsync(boolean par0) {
        new Thread(() -> {
            this.m4(par0);
            C420.saveAltsNow();
        }).start();
    }

    private Session m5(String par0, String par1, boolean par2) {
        C19.trace(
            "createSession()  altType="
                + this.altType
                + "  hasRefreshToken="
                + (this.refreshToken != null && !this.refreshToken.isEmpty())
                + "  hasMcToken="
                + (this.mcToken != null && !this.mcToken.isEmpty())
        );
        if (this.altType == C3.AltType.COOKIE) {
            C19.trace("Branch: COOKIE login");
            if (this.refreshToken != null && !this.refreshToken.isEmpty()) {
                C435.post(C134.INFO, "Alt Manager", "Logging in with saved cookies...", 12.0F);
                C19.LoginData var12 = C140.loginWithParsedCookies(this.refreshToken);
                if (var12 != null && var12.isGood()) {
                    currentLoginMethod = C3.AltType.COOKIE;
                    this.refreshToken = var12.newRefreshToken;
                    C19.trace("COOKIE login OK  username=" + var12.username);
                    return new Session(var12.username, var12.uuid, var12.mcToken, "microsoft");
                }

                C19.trace("COOKIE login FAIL");
            }

            return null;
        } else if (this.altType == C3.AltType.TOKEN) {
            C19.trace("Branch: TOKEN login");
            if (this.mcToken != null && !this.mcToken.isEmpty()) {
                C435.post(C134.INFO, "Alt Manager", "Validating token session...", 12.0F);
                C19.LoginData var11 = C19.loginWithMinecraftToken(this.mcToken);
                if (var11 != null && var11.isGood()) {
                    this.username = var11.username;
                    this.uuid = var11.uuid;
                    currentLoginMethod = C3.AltType.TOKEN;
                    C19.trace("TOKEN login OK  username=" + this.username);
                    C435.post(C134.SUCCESS, "Token Login", "Successfully logged in as " + this.username, 3.0F);
                    return new Session(this.username, this.uuid, var11.mcToken, "mojang");
                }

                C435.post(C134.DISABLE, "Token Login", "Failed to login. Token is invalid or expired.", 5.0F);
            }

            C19.trace("TOKEN: no mcToken present, aborting");
            return null;
        } else if (!par2 && this.altType != C3.AltType.MICROSOFT) {
            C19.trace("Branch: MOJANG/Yggdrasil login  username=" + par0);
            YggdrasilAuthenticationService var10 = new YggdrasilAuthenticationService(Proxy.NO_PROXY, "");
            YggdrasilUserAuthentication var5 = (YggdrasilUserAuthentication)var10.createUserAuthentication(
                Agent.MINECRAFT
            );
            var5.setUsername(par0);
            var5.setPassword(par1);

            try {
                long var6 = System.currentTimeMillis();
                C19.trace("MOJANG: calling Yggdrasil logIn() ...");
                var5.logIn();
                C19.trace(
                    "MOJANG: logIn() OK in " + C19.elapsed(var6) + "ms  profile=" + var5.getSelectedProfile().getName()
                );
                currentLoginMethod = C3.AltType.MOJANG;
                return new Session(
                    var5.getSelectedProfile().getName(),
                    var5.getSelectedProfile().getId().toString(),
                    var5.getAuthenticatedToken(),
                    "mojang"
                );
            } catch (AuthenticationException var8) {
                C19.trace("MOJANG: logIn() EXCEPTION: " + var8.getMessage());
                var8.printStackTrace();
                return null;
            }
        } else {
            C19.trace(
                "Branch: MICROSOFT login  hasRefreshToken="
                    + (this.refreshToken != null && !this.refreshToken.isEmpty())
            );
            if (this.refreshToken != null && !this.refreshToken.isEmpty()) {
                C435.post(C134.INFO, "Alt Manager", "Logging in with saved session...", 12.0F);
                C19.LoginData var4 = C19.login(this.refreshToken);
                if (var4 != null && var4.isGood()) {
                    currentLoginMethod = C3.AltType.MICROSOFT;
                    this.refreshToken = var4.newRefreshToken;
                    return new Session(var4.username, var4.uuid, var4.mcToken, "microsoft");
                }

                C19.trace("Saved refresh token login FAILED, falling through to browser auth");
            }

            C435.post(C134.INFO, "Alt Manager", "Opening browser to complete Microsoft authentication...", 12.0F);
            CompletableFuture var9 = new CompletableFuture();
            C19.getRefreshToken(par1x -> {
                if (par1x != null) {
                    C19.trace("Browser auth: got refresh token, calling MicrosoftLogin.login()");
                    System.out.println("Refresh token: " + par1x);
                    C19.LoginData var3 = C19.login(par1x);
                    if (var3 != null && var3.isGood()) {
                        this.refreshToken = var3.newRefreshToken;
                    }

                    currentLoginMethod = C3.AltType.MICROSOFT;
                    var9.complete(new Session(var3.username, var3.uuid, var3.mcToken, "microsoft"));
                } else {
                    C19.trace("Browser auth: user cancelled or no token received");
                    var9.complete(null);
                }
            });
            return (Session)var9.join();
        }
    }

    public String getType() {
        return this.altType == null ? "Not logged in" : this.altType.getName();
    }

    @Override
    public String toString() {
        return "Alt{uuid='"
            + this.uuid
            + '\''
            + ", username='"
            + this.username
            + '\''
            + ", email='"
            + this.email
            + '\''
            + ", password='"
            + this.password
            + '\''
            + ", altState="
            + this.altState
            + ", altType="
            + this.altType
            + ", headTries="
            + this.headTries
            + '}';
    }

    public enum AltState {
        @Expose
        @SerializedName("1")
        LOGIN_FAIL("p"),
        @Expose
        @SerializedName("2")
        LOGIN_SUCCESS("o");

        private final String f2381;

        public String getIcon() {
            return this.f2381;
        }

        AltState(String par2) {
            this.f2381 = par2;
        }
    }

    public enum AltType {
        @Expose
        @SerializedName("1")
        MICROSOFT("Microsoft"),
        @Expose
        @SerializedName("2")
        MOJANG("Mojang"),
        @Expose
        @SerializedName("3")
        CRACKED("Cracked"),
        @Expose
        @SerializedName("4")
        COOKIE("Cookie"),
        @Expose
        @SerializedName("5")
        TOKEN("Token");

        private final String f602;

        public String getName() {
            return this.f602;
        }

        AltType(String par2) {
            this.f602 = par2;
        }
    }
}
