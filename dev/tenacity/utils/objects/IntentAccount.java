package dev.tenacity.utils.objects;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import java.io.IOException;
import java.util.Random;
import thpirxhcgbnlbfjy.xrwijzytesdfpioq;

public class IntentAccount {
    @Expose
    @SerializedName("username")
    public String username;
    @Expose
    @SerializedName("email")
    public String email;
    @Expose
    @SerializedName("intent_uid")
    public int intent_uid;
    @Expose
    @SerializedName("client_uid")
    public int client_uid;
    @Expose
    @SerializedName("discord_tag")
    public String discord_tag;
    @Expose
    @SerializedName("discord_id")
    public String discord_id;
    @Expose
    @SerializedName("twoFactor")
    public boolean twoFactor;
    @Expose
    @SerializedName("api_key")
    public String api_key;
    @Expose
    @SerializedName("loggedIn")
    public boolean loggedIn;
    private static int f2385;
    private transient int f2386;
    private static String[] f2387 = new String[15];

    public IntentAccount() {
        super();
        int var4 = 838437077 ^ 204883740;
        
        

        while (true) {
            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var4)) {
                case 130195290:
                    var4 = 1850106267 ^ var4;
                case 1809306924:
                    var4 = 723526510 ^ 1998818626 ^ Integer.parseInt("260702334");
                    this.f2386 = 1804744600 ^ f2385;

                    while (true) {
                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var4)) {
                            case 31101495:
                                var4 = 908392897 ^ var4;
                                return;
                            case 1368145874:
                                break;
                            case 1979130106:
                            default:
                                throw new IOException();
                            case 2065582808:
                                return;
                        }
                    }
                case 954617820:
                default:
                    throw new IOException();
                case 1664123962:
            }
        }
    }

    static {
        f2387[0] = "⢀⡴⠑⡄⠀⠀⠀⠀⠀⠀⠀⣀⣀⣤⣤⣤⣀⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f2387[1] = "⠸⡇⠀⠿⡀⠀⠀⠀⣀⡴⢿⣿⣿⣿⣿⣿⣿⣿⣷⣦⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f2387[2] = "⠀⠀⠀⠀⠑⢄⣠⠾⠁⣀⣄⡈⠙⣿⣿⣿⣿⣿⣿⣿⣿⣆⠀⠀⠀⠀⠀⠀⠀⠀";
        f2387[3] = "⠀⠀⠀⠀⢀⡀⠁⠀⠀⠈⠙⠛⠂⠈⣿⣿⣿⣿⣿⠿⡿⢿⣆⠀⠀⠀⠀⠀⠀⠀";
        f2387[4] = "⠀⠀⠀⢀⡾⣁⣀⠀⠴⠂⠙⣗⡀⠀⢻⣿⣿⠭⢤⣴⣦⣤⣹⠀⠀⠀⢀⢴⣶⣆";
        f2387[5] = "⠀⠀⢀⣾⣿⣿⣿⣷⣮⣽⣾⣿⣥⣴⣿⣿⡿⢂⠔⢚⡿⢿⣿⣦⣴⣾⠁⠸⣼⡿";
        f2387[6] = "⠀⢀⡞⠁⠙⠻⠿⠟⠉⠀⠛⢹⣿⣿⣿⣿⣿⣌⢤⣼⣿⣾⣿⡟⠉⠀⠀⠀⠀⠀";
        f2387[7] = "⠀⣾⣷⣶⠇⠀⠀⣤⣄⣀⡀⠈⠻⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
        f2387[8] = "⠀⠉⠈⠉⠀⠀⢦⡈⢻⣿⣿⣿⣶⣶⣶⣶⣤⣽⡹⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
        f2387[9] = "⠀⠀⠀⠀⠀⠀⠀⠉⠲⣽⡻⢿⣿⣿⣿⣿⣿⣿⣷⣜⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
        f2387[10] = "⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⣷⣶⣮⣭⣽⣿⣿⣿⣿⣿⣿⣿⠀⠀⠀⠀⠀⠀⠀";
        f2387[11] = "⠀⠀⠀⠀⠀⠀⣀⣀⣈⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠇⠀⠀⠀⠀⠀⠀⠀";
        f2387[12] = "⠀⠀⠀⠀⠀⠀⢿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠃⠀⠀⠀⠀⠀⠀⠀⠀";
        f2387[13] = "⠀⠀⠀⠀⠀⠀⠀⠹⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠟⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f2387[14] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠉⠛⠻⠿⠿⠿⠿⠛⠉              ";
        int var3 = new Random(8735132356657866182L).nextInt();
        f2385 = 1641828904 ^ var3;
    }
}
