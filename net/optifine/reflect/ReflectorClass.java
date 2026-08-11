package net.optifine.reflect;

public class ReflectorClass implements IResolvable {
    private String targetClassName = null;
    private boolean checked = false;
    private Class targetClass = null;

    public ReflectorClass(String par0) {
        this.targetClassName = par0;
        ReflectorResolver.register(this);
    }

    public ReflectorClass(Class par0) {
        this.targetClass = par0;
        this.targetClassName = par0.getName();
        this.checked = true;
    }

    public Class getTargetClass() {
        if (this.checked) {
            return this.targetClass;
        }

        this.checked = true;

        try {
            this.targetClass = Class.forName(this.targetClassName);
        } catch (ClassNotFoundException var2) {
        } catch (Throwable var3) {
            var3.printStackTrace();
        }

        return this.targetClass;
    }

    public boolean exists() {
        return this.getTargetClass() != null;
    }

    public String getTargetClassName() {
        return this.targetClassName;
    }

    public boolean isInstance(Object par0) {
        return this.getTargetClass() != null && this.getTargetClass().isInstance(par0);
    }

    public ReflectorField makeField(String par0) {
        return new ReflectorField(this, par0);
    }

    public ReflectorMethod makeMethod(String par0) {
        return new ReflectorMethod(this, par0);
    }

    public ReflectorMethod makeMethod(String par0, Class[] par1) {
        return new ReflectorMethod(this, par0, par1);
    }

    @Override
    public void resolve() {
        Class var1 = this.getTargetClass();
    }
}
