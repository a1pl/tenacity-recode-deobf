package net.optifine.shaders.config;

import java.util.ArrayList;
import net.optifine.Lang;
import net.optifine.shaders.ShaderUtils;
import net.optifine.shaders.Shaders;

public class ShaderOptionProfile extends ShaderOption {
    private ShaderProfile[] profiles = null;
    private ShaderOption[] options = null;
    private static final String NAME_PROFILE = "<profile>";
    private static final String VALUE_CUSTOM = "<custom>";

    public ShaderOptionProfile(ShaderProfile[] par0, ShaderOption[] par1) {
        super(
            "<profile>",
            "",
            detectProfileName(par0, par1),
            getProfileNames(par0),
            detectProfileName(par0, par1, true),
            (String)null
        );
        this.profiles = par0;
        this.options = par1;
    }

    @Override
    public void nextValue() {
        super.nextValue();
        if (this.getValue().equals("<custom>")) {
            super.nextValue();
        }

        this.applyProfileOptions();
    }

    public void updateProfile() {
        ShaderProfile var1 = this.getProfile(this.getValue());
        if (var1 == null || !ShaderUtils.matchProfile(var1, this.options, false)) {
            String var2 = detectProfileName(this.profiles, this.options);
            this.setValue(var2);
        }
    }

    private void applyProfileOptions() {
        ShaderProfile var1 = this.getProfile(this.getValue());
        if (var1 != null) {
            String[] var2 = var1.getOptions();

            for (int var3 = 0; var3 < var2.length; var3++) {
                String var4 = var2[var3];
                ShaderOption var5 = this.getOption(var4);
                if (var5 != null) {
                    String var6 = var1.getValue(var4);
                    var5.setValue(var6);
                }
            }
        }
    }

    private ShaderOption getOption(String par0) {
        for (int var2 = 0; var2 < this.options.length; var2++) {
            ShaderOption var3 = this.options[var2];
            if (var3.getName().equals(par0)) {
                return var3;
            }
        }

        return null;
    }

    private ShaderProfile getProfile(String par0) {
        for (int var2 = 0; var2 < this.profiles.length; var2++) {
            ShaderProfile var3 = this.profiles[var2];
            if (var3.getName().equals(par0)) {
                return var3;
            }
        }

        return null;
    }

    @Override
    public String getNameText() {
        return Lang.get("of.shaders.profile");
    }

    @Override
    public String getValueText(String par0) {
        return par0.equals("<custom>")
            ? Lang.get("of.general.custom", "<custom>")
            : Shaders.translate("profile." + par0, par0);
    }

    @Override
    public String getValueColor(String par0) {
        return par0.equals("<custom>") ? "§c" : "§a";
    }

    @Override
    public String getDescriptionText() {
        String var1 = Shaders.translate("profile.comment", (String)null);
        if (var1 != null) {
            return var1;
        }

        StringBuffer var2 = new StringBuffer();

        for (int var3 = 0; var3 < this.profiles.length; var3++) {
            String var4 = this.profiles[var3].getName();
            if (var4 != null) {
                String var5 = Shaders.translate("profile." + var4 + ".comment", (String)null);
                if (var5 != null) {
                    var2.append(var5);
                    if (!var5.endsWith(". ")) {
                        var2.append(". ");
                    }
                }
            }
        }

        return var2.toString();
    }

    private static String detectProfileName(ShaderProfile[] par0, ShaderOption[] par1) {
        return detectProfileName(par0, par1, false);
    }

    private static String detectProfileName(ShaderProfile[] par0, ShaderOption[] par1, boolean par2) {
        ShaderProfile var3 = ShaderUtils.detectProfile(par0, par1, par2);
        return var3 == null ? "<custom>" : var3.getName();
    }

    private static String[] getProfileNames(ShaderProfile[] par0) {
        ArrayList var1 = new ArrayList();

        for (int var2 = 0; var2 < par0.length; var2++) {
            ShaderProfile var3 = par0[var2];
            var1.add(var3.getName());
        }

        var1.add("<custom>");
        return var1.toArray(new String[var1.size()]);
    }
}
