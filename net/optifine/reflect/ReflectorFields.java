package net.optifine.reflect;

public class ReflectorFields {
    private ReflectorClass reflectorClass;
    private Class fieldType;
    private int fieldCount;
    private ReflectorField[] reflectorFields;

    public ReflectorFields(ReflectorClass par0, Class par1, int par2) {
        this.reflectorClass = par0;
        this.fieldType = par1;
        if (par0.exists() && par1 != null) {
            this.reflectorFields = new ReflectorField[par2];

            for (int var4 = 0; var4 < this.reflectorFields.length; var4++) {
                this.reflectorFields[var4] = new ReflectorField(par0, par1, var4);
            }
        }
    }

    public ReflectorClass getReflectorClass() {
        return this.reflectorClass;
    }

    public Class getFieldType() {
        return this.fieldType;
    }

    public int getFieldCount() {
        return this.fieldCount;
    }

    public ReflectorField getReflectorField(int par0) {
        return par0 >= 0 && par0 < this.reflectorFields.length ? this.reflectorFields[par0] : null;
    }
}
