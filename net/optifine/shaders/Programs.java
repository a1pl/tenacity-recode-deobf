package net.optifine.shaders;

import java.util.ArrayList;
import java.util.List;

public class Programs {
    private List<Program> programs = new ArrayList<>();
    private Program programNone = this.make("", ProgramStage.NONE, true);

    public Program make(String par0, ProgramStage par1, Program par2) {
        int var4 = this.programs.size();
        Program var5 = new Program(var4, par0, par1, par2);
        this.programs.add(var5);
        return var5;
    }

    private Program make(String par0, ProgramStage par1, boolean par2) {
        int var4 = this.programs.size();
        Program var5 = new Program(var4, par0, par1, par2);
        this.programs.add(var5);
        return var5;
    }

    public Program makeGbuffers(String par0, Program par1) {
        return this.make(par0, ProgramStage.GBUFFERS, par1);
    }

    public Program makeComposite(String par0) {
        return this.make(par0, ProgramStage.COMPOSITE, this.programNone);
    }

    public Program makeDeferred(String par0) {
        return this.make(par0, ProgramStage.DEFERRED, this.programNone);
    }

    public Program makeShadow(String par0, Program par1) {
        return this.make(par0, ProgramStage.SHADOW, par1);
    }

    public Program makeVirtual(String par0) {
        return this.make(par0, ProgramStage.NONE, true);
    }

    public Program[] makeComposites(String par0, int par1) {
        Program[] var3 = new Program[par1];

        for (int var4 = 0; var4 < par1; var4++) {
            String var5 = var4 == 0 ? par0 : par0 + var4;
            var3[var4] = this.makeComposite(var5);
        }

        return var3;
    }

    public Program[] makeDeferreds(String par0, int par1) {
        Program[] var3 = new Program[par1];

        for (int var4 = 0; var4 < par1; var4++) {
            String var5 = var4 == 0 ? par0 : par0 + var4;
            var3[var4] = this.makeDeferred(var5);
        }

        return var3;
    }

    public Program getProgramNone() {
        return this.programNone;
    }

    public int getCount() {
        return this.programs.size();
    }

    public Program getProgram(String par0) {
        if (par0 == null) {
            return null;
        }

        for (int var2 = 0; var2 < this.programs.size(); var2++) {
            Program var3 = this.programs.get(var2);
            String var4 = var3.getName();
            if (var4.equals(par0)) {
                return var3;
            }
        }

        return null;
    }

    public String[] getProgramNames() {
        String[] var1 = new String[this.programs.size()];

        for (int var2 = 0; var2 < var1.length; var2++) {
            var1[var2] = this.programs.get(var2).getName();
        }

        return var1;
    }

    public Program[] getPrograms() {
        return this.programs.toArray(new Program[this.programs.size()]);
    }

    public Program[] getPrograms(Program par0, Program par1) {
        int var3 = par0.getIndex();
        int var4 = par1.getIndex();
        if (var3 > var4) {
            int var5 = var3;
            var3 = var4;
            var4 = var5;
        }

        Program[] var7 = new Program[var4 - var3 + 1];

        for (int var6 = 0; var6 < var7.length; var6++) {
            var7[var6] = this.programs.get(var3 + var6);
        }

        return var7;
    }

    @Override
    public String toString() {
        return this.programs.toString();
    }
}
