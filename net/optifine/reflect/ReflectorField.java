package net.optifine.reflect;

import java.lang.reflect.Field;

public class ReflectorField implements IResolvable {
    private IFieldLocator fieldLocator = null;
    private boolean checked = false;
    private Field targetField = null;

    public ReflectorField(ReflectorClass par0, String par1) {
        this(new FieldLocatorName(par0, par1));
    }

    public ReflectorField(ReflectorClass par0, Class par1) {
        this(par0, par1, 0);
    }

    public ReflectorField(ReflectorClass par0, Class par1, int par2) {
        this(new FieldLocatorType(par0, par1, par2));
    }

    public ReflectorField(Field par0) {
        this(new FieldLocatorFixed(par0));
    }

    public ReflectorField(IFieldLocator par0) {
        this.fieldLocator = par0;
        ReflectorResolver.register(this);
    }

    public Field getTargetField() {
        if (this.checked) {
            return this.targetField;
        }

        this.checked = true;
        this.targetField = this.fieldLocator.getField();
        if (this.targetField != null) {
            this.targetField.setAccessible(true);
        }

        return this.targetField;
    }

    public Object getValue() {
        return Reflector.getFieldValue(null, this);
    }

    public void setValue(Object par0) {
        Reflector.setFieldValue(null, this, par0);
    }

    public void setValue(Object par0, Object par1) {
        Reflector.setFieldValue(par0, this, par1);
    }

    public boolean exists() {
        return this.getTargetField() != null;
    }

    @Override
    public void resolve() {
        Field var1 = this.getTargetField();
    }
}
