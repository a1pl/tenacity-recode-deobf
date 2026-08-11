package net.optifine.reflect;

import java.lang.reflect.Method;
import java.util.ArrayList;
import net.optifine.Log;

public class ReflectorMethod implements IResolvable {
    private ReflectorClass reflectorClass = null;
    private String targetMethodName = null;
    private Class[] targetMethodParameterTypes = null;
    private boolean checked = false;
    private Method targetMethod = null;

    public ReflectorMethod(ReflectorClass par0, String par1) {
        this(par0, par1, (Class[])null);
    }

    public ReflectorMethod(ReflectorClass par0, String par1, Class[] par2) {
        this.reflectorClass = par0;
        this.targetMethodName = par1;
        this.targetMethodParameterTypes = par2;
        ReflectorResolver.register(this);
    }

    public Method getTargetMethod() {
        if (this.checked) {
            return this.targetMethod;
        }

        this.checked = true;
        Class var1 = this.reflectorClass.getTargetClass();
        if (var1 == null) {
            return null;
        }

        try {
            if (this.targetMethodParameterTypes == null) {
                Method[] var2 = getMethods(var1, this.targetMethodName);
                if (var2.length <= 0) {
                    Log.log("(Reflector) Method not present: " + var1.getName() + "." + this.targetMethodName);
                    return null;
                }

                if (var2.length > 1) {
                    Log.warn("(Reflector) More than one method found: " + var1.getName() + "." + this.targetMethodName);

                    for (int var3 = 0; var3 < var2.length; var3++) {
                        Method var4 = var2[var3];
                        Log.warn("(Reflector)  - " + var4);
                    }

                    return null;
                }

                this.targetMethod = var2[0];
            } else {
                this.targetMethod = getMethod(var1, this.targetMethodName, this.targetMethodParameterTypes);
            }

            if (this.targetMethod == null) {
                Log.log("(Reflector) Method not present: " + var1.getName() + "." + this.targetMethodName);
                return null;
            } else {
                this.targetMethod.setAccessible(true);
                return this.targetMethod;
            }
        } catch (Throwable var5) {
            var5.printStackTrace();
            return null;
        }
    }

    public boolean exists() {
        return this.checked ? this.targetMethod != null : this.getTargetMethod() != null;
    }

    public Class getReturnType() {
        Method var1 = this.getTargetMethod();
        return var1 == null ? null : var1.getReturnType();
    }

    public void deactivate() {
        this.checked = true;
        this.targetMethod = null;
    }

    public Object call(Object... par0) {
        return Reflector.call(this, par0);
    }

    public boolean callBoolean(Object... par0) {
        return Reflector.callBoolean(this, par0);
    }

    public int callInt(Object... par0) {
        return Reflector.callInt(this, par0);
    }

    public float callFloat(Object... par0) {
        return Reflector.callFloat(this, par0);
    }

    public double callDouble(Object... par0) {
        return Reflector.callDouble(this, par0);
    }

    public String callString(Object... par0) {
        return Reflector.callString(this, par0);
    }

    public Object call(Object par0) {
        return Reflector.call(this, par0);
    }

    public boolean callBoolean(Object par0) {
        return Reflector.callBoolean(this, par0);
    }

    public int callInt(Object par0) {
        return Reflector.callInt(this, par0);
    }

    public float callFloat(Object par0) {
        return Reflector.callFloat(this, par0);
    }

    public double callDouble(Object par0) {
        return Reflector.callDouble(this, par0);
    }

    public String callString1(Object par0) {
        return Reflector.callString(this, par0);
    }

    public void callVoid(Object... par0) {
        Reflector.callVoid(this, par0);
    }

    public static Method getMethod(Class par0, String par1, Class[] par2) {
        Method[] var3 = par0.getDeclaredMethods();

        for (int var4 = 0; var4 < var3.length; var4++) {
            Method var5 = var3[var4];
            if (var5.getName().equals(par1)) {
                Class[] var6 = var5.getParameterTypes();
                if (Reflector.matchesTypes(par2, var6)) {
                    return var5;
                }
            }
        }

        return null;
    }

    public static Method[] getMethods(Class par0, String par1) {
        ArrayList var2 = new ArrayList();
        Method[] var3 = par0.getDeclaredMethods();

        for (int var4 = 0; var4 < var3.length; var4++) {
            Method var5 = var3[var4];
            if (var5.getName().equals(par1)) {
                var2.add(var5);
            }
        }

        return var2.toArray(new Method[var2.size()]);
    }

    @Override
    public void resolve() {
        Method var1 = this.getTargetMethod();
    }
}
