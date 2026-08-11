package net.optifine.reflect;

import java.lang.reflect.Field;

public class FieldLocatorFixed implements IFieldLocator {
    private Field field;

    public FieldLocatorFixed(Field par0) {
        this.field = par0;
    }

    @Override
    public Field getField() {
        return this.field;
    }
}
