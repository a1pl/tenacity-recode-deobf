package net.minecraft.client.resources;

public class Language implements Comparable<Language> {
    private final String languageCode;
    private final String region;
    private final String name;
    private final boolean bidirectional;

    public Language(String par0, String par1, String par2, boolean par3) {
        this.languageCode = par0;
        this.region = par1;
        this.name = par2;
        this.bidirectional = par3;
    }

    public String getLanguageCode() {
        return this.languageCode;
    }

    public boolean isBidirectional() {
        return this.bidirectional;
    }

    @Override
    public String toString() {
        return String.format("%s (%s)", this.name, this.region);
    }

    @Override
    public boolean equals(Object par0) {
        return this == par0
            ? true
            : (!(par0 instanceof Language) ? false : this.languageCode.equals(((Language)par0).languageCode));
    }

    @Override
    public int hashCode() {
        return this.languageCode.hashCode();
    }

    public int compareTo(Language par0) {
        return this.languageCode.compareTo(par0.languageCode);
    }
}
