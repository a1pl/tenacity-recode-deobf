package net.optifine.config;

public class GlVersion {
    private int major;
    private int minor;
    private int release;
    private String suffix;

    public GlVersion(int par0, int par1) {
        this(par0, par1, 0);
    }

    public GlVersion(int par0, int par1, int par2) {
        this(par0, par1, par2, (String)null);
    }

    public GlVersion(int par0, int par1, int par2, String par3) {
        this.major = par0;
        this.minor = par1;
        this.release = par2;
        this.suffix = par3;
    }

    public int getMajor() {
        return this.major;
    }

    public int getMinor() {
        return this.minor;
    }

    public int getRelease() {
        return this.release;
    }

    public int toInt() {
        return this.minor > 9
            ? this.major * 100 + this.minor
            : (
                this.release > 9
                    ? this.major * 100 + this.minor * 10 + 9
                    : this.major * 100 + this.minor * 10 + this.release
            );
    }

    @Override
    public String toString() {
        return this.suffix == null
            ? "" + this.major + "." + this.minor + "." + this.release
            : "" + this.major + "." + this.minor + "." + this.release + this.suffix;
    }
}
