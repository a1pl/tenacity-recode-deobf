package net.optifine.config;

import net.minecraft.src.Config;

public class VillagerProfession {
    private int profession;
    private int[] careers;

    public VillagerProfession(int par0) {
        this(par0, (int[])null);
    }

    public VillagerProfession(int par0, int par1) {
        this(par0, new int[]{par1});
    }

    public VillagerProfession(int par0, int[] par1) {
        this.profession = par0;
        this.careers = par1;
    }

    public boolean matches(int par0, int par1) {
        return this.profession != par0 ? false : this.careers == null || Config.equalsOne(par1, this.careers);
    }

    private boolean hasCareer(int par0) {
        return this.careers == null ? false : Config.equalsOne(par0, this.careers);
    }

    public boolean addCareer(int par0) {
        if (this.careers == null) {
            this.careers = new int[]{par0};
            return true;
        }

        if (this.hasCareer(par0)) {
            return false;
        }

        this.careers = Config.addIntToArray(this.careers, par0);
        return true;
    }

    public int getProfession() {
        return this.profession;
    }

    public int[] getCareers() {
        return this.careers;
    }

    @Override
    public String toString() {
        return this.careers == null
            ? "" + this.profession
            : "" + this.profession + ":" + Config.arrayToString(this.careers);
    }
}
