package net.optifine.reflect;

import java.lang.reflect.Constructor;
import net.optifine.Log;
import net.optifine.util.ArrayUtils;

public class ReflectorConstructor implements IResolvable {
    private ReflectorClass reflectorClass = null;
    private Class[] parameterTypes = null;
    private boolean checked = false;
    private Constructor targetConstructor = null;

    public ReflectorConstructor(ReflectorClass par0, Class[] par1) {
        this.reflectorClass = par0;
        this.parameterTypes = par1;
        ReflectorResolver.register(this);
    }

    public Constructor getTargetConstructor() {
        if (this.checked) {
            return this.targetConstructor;
        }

        this.checked = true;
        Class var1 = this.reflectorClass.getTargetClass();
        if (var1 == null) {
            return null;
        }

        try {
            this.targetConstructor = findConstructor(var1, this.parameterTypes);
            if (this.targetConstructor == null) {
                Log.dbg(
                    "(Reflector) Constructor not present: "
                        + var1.getName()
                        + ", params: "
                        + ArrayUtils.arrayToString(this.parameterTypes)
                );
            }

            if (this.targetConstructor != null) {
                this.targetConstructor.setAccessible(true);
            }
        } catch (Throwable var3) {
            var3.printStackTrace();
        }

        return this.targetConstructor;
    }

    private static Constructor findConstructor(Class par0, Class[] par1) {
        Constructor[] var2 = par0.getDeclaredConstructors();

        for (int var3 = 0; var3 < var2.length; var3++) {
            Constructor var4 = var2[var3];
            Class[] var5 = var4.getParameterTypes();
            if (Reflector.matchesTypes(par1, var5)) {
                return var4;
            }
        }

        return null;
    }

    public boolean exists() {
        return this.checked ? this.targetConstructor != null : this.getTargetConstructor() != null;
    }

    public void deactivate() {
        this.checked = true;
        this.targetConstructor = null;
    }

    public Object newInstance(Object... par0) {
        return Reflector.newInstance(this, par0);
    }

    @Override
    public void resolve() {
        Constructor var1 = this.getTargetConstructor();
    }
}
