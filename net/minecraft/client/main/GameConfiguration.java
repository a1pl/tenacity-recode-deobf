package net.minecraft.client.main;

import com.mojang.authlib.properties.PropertyMap;
import java.io.File;
import java.net.Proxy;
import net.minecraft.util.Session;

public class GameConfiguration {
    public final GameConfiguration.UserInformation userInfo;
    public final GameConfiguration.DisplayInformation displayInfo;
    public final GameConfiguration.FolderInformation folderInfo;
    public final GameConfiguration.GameInformation gameInfo;
    public final GameConfiguration.ServerInformation serverInfo;

    public GameConfiguration(
        GameConfiguration.UserInformation par0,
        GameConfiguration.DisplayInformation par1,
        GameConfiguration.FolderInformation par2,
        GameConfiguration.GameInformation par3,
        GameConfiguration.ServerInformation par4
    ) {
        this.userInfo = par0;
        this.displayInfo = par1;
        this.folderInfo = par2;
        this.gameInfo = par3;
        this.serverInfo = par4;
    }

    public static class DisplayInformation {
        public final int width;
        public final int height;
        public final boolean fullscreen;
        public final boolean checkGlErrors;

        public DisplayInformation(int par0, int par1, boolean par2, boolean par3) {
            this.width = par0;
            this.height = par1;
            this.fullscreen = par2;
            this.checkGlErrors = par3;
        }
    }

    public static class FolderInformation {
        public final File mcDataDir;
        public final File resourcePacksDir;
        public final File assetsDir;
        public final String assetIndex;

        public FolderInformation(File par0, File par1, File par2, String par3) {
            this.mcDataDir = par0;
            this.resourcePacksDir = par1;
            this.assetsDir = par2;
            this.assetIndex = par3;
        }
    }

    public static class GameInformation {
        public final boolean isDemo;
        public final String version;

        public GameInformation(boolean par0, String par1) {
            this.isDemo = par0;
            this.version = par1;
        }
    }

    public static class ServerInformation {
        public final String serverName;
        public final int serverPort;

        public ServerInformation(String par0, int par1) {
            this.serverName = par0;
            this.serverPort = par1;
        }
    }

    public static class UserInformation {
        public final Session session;
        public final PropertyMap userProperties;
        public final PropertyMap profileProperties;
        public final Proxy proxy;

        public UserInformation(Session par0, PropertyMap par1, PropertyMap par2, Proxy par3) {
            this.session = par0;
            this.userProperties = par1;
            this.profileProperties = par2;
            this.proxy = par3;
        }
    }
}
