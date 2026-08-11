package net.minecraft.util;

import com.google.common.base.Predicate;
import com.google.common.collect.Iterators;
import com.google.common.collect.Maps;
import java.util.Iterator;
import java.util.Map;
import java.util.Random;

public enum EnumFacing implements IStringSerializable {
    DOWN(0, 1, -1, "down", EnumFacing.AxisDirection.NEGATIVE, EnumFacing.Axis.Y, new Vec3i(0, -1, 0)),
    UP(1, 0, -1, "up", EnumFacing.AxisDirection.POSITIVE, EnumFacing.Axis.Y, new Vec3i(0, 1, 0)),
    NORTH(2, 3, 2, "north", EnumFacing.AxisDirection.NEGATIVE, EnumFacing.Axis.Z, new Vec3i(0, 0, -1)),
    SOUTH(3, 2, 0, "south", EnumFacing.AxisDirection.POSITIVE, EnumFacing.Axis.Z, new Vec3i(0, 0, 1)),
    WEST(4, 5, 1, "west", EnumFacing.AxisDirection.NEGATIVE, EnumFacing.Axis.X, new Vec3i(-1, 0, 0)),
    EAST(5, 4, 3, "east", EnumFacing.AxisDirection.POSITIVE, EnumFacing.Axis.X, new Vec3i(1, 0, 0));

    private final int index;
    private final int opposite;
    private final int horizontalIndex;
    private final String name;
    private final EnumFacing.Axis axis;
    private final EnumFacing.AxisDirection axisDirection;
    private final Vec3i directionVec;
    public static final EnumFacing[] VALUES = new EnumFacing[6];
    private static final EnumFacing[] HORIZONTALS = new EnumFacing[4];
    private static final Map<String, EnumFacing> NAME_LOOKUP = Maps.newHashMap();

    EnumFacing(
        int par2, int par3, int par4, String par5, EnumFacing.AxisDirection par6, EnumFacing.Axis par7, Vec3i par8
    ) {
        this.index = par2;
        this.horizontalIndex = par4;
        this.opposite = par3;
        this.name = par5;
        this.axis = par7;
        this.axisDirection = par6;
        this.directionVec = par8;
    }

    public int getIndex() {
        return this.index;
    }

    public int getHorizontalIndex() {
        return this.horizontalIndex;
    }

    public EnumFacing.AxisDirection getAxisDirection() {
        return this.axisDirection;
    }

    public EnumFacing getOpposite() {
        return VALUES[this.opposite];
    }

    public EnumFacing rotateAround(EnumFacing.Axis par0) {
        switch (par0) {
            case X:
                if (this != WEST && this != EAST) {
                    return this.rotateX();
                }

                return this;
            case Y:
                if (this != UP && this != DOWN) {
                    return this.rotateY();
                }

                return this;
            case Z:
                if (this != NORTH && this != SOUTH) {
                    return this.rotateZ();
                }

                return this;
            default:
                throw new IllegalStateException("Unable to get CW facing for axis " + par0);
        }
    }

    public EnumFacing rotateY() {
        switch (this) {
            case NORTH:
                return EAST;
            case EAST:
                return SOUTH;
            case SOUTH:
                return WEST;
            case WEST:
                return NORTH;
            default:
                throw new IllegalStateException("Unable to get Y-rotated facing of " + this);
        }
    }

    private EnumFacing rotateX() {
        switch (this) {
            case NORTH:
                return DOWN;
            case EAST:
            case WEST:
            default:
                throw new IllegalStateException("Unable to get X-rotated facing of " + this);
            case SOUTH:
                return UP;
            case UP:
                return NORTH;
            case DOWN:
                return SOUTH;
        }
    }

    private EnumFacing rotateZ() {
        switch (this) {
            case EAST:
                return DOWN;
            case SOUTH:
            default:
                throw new IllegalStateException("Unable to get Z-rotated facing of " + this);
            case WEST:
                return UP;
            case UP:
                return EAST;
            case DOWN:
                return WEST;
        }
    }

    public EnumFacing rotateYCCW() {
        switch (this) {
            case NORTH:
                return WEST;
            case EAST:
                return NORTH;
            case SOUTH:
                return EAST;
            case WEST:
                return SOUTH;
            default:
                throw new IllegalStateException("Unable to get CCW facing of " + this);
        }
    }

    public int getFrontOffsetX() {
        return this.axis == EnumFacing.Axis.X ? this.axisDirection.getOffset() : 0;
    }

    public int getFrontOffsetY() {
        return this.axis == EnumFacing.Axis.Y ? this.axisDirection.getOffset() : 0;
    }

    public int getFrontOffsetZ() {
        return this.axis == EnumFacing.Axis.Z ? this.axisDirection.getOffset() : 0;
    }

    public String getName2() {
        return this.name;
    }

    public EnumFacing.Axis getAxis() {
        return this.axis;
    }

    public static EnumFacing byName(String par0) {
        return par0 == null ? null : NAME_LOOKUP.get(par0.toLowerCase());
    }

    public static EnumFacing getFront(int par0) {
        return VALUES[MathHelper.abs_int(par0 % VALUES.length)];
    }

    public static EnumFacing getHorizontal(int par0) {
        return HORIZONTALS[MathHelper.abs_int(par0 % HORIZONTALS.length)];
    }

    public static EnumFacing fromAngle(double par0) {
        return getHorizontal(MathHelper.floor_double(par0 / 90.0 + 0.5) & 3);
    }

    public static EnumFacing random(Random par0) {
        return values()[par0.nextInt(values().length)];
    }

    public static EnumFacing getFacingFromVector(float par0, float par1, float par2) {
        EnumFacing var3 = NORTH;
        float var4 = Float.MIN_VALUE;

        for (EnumFacing var8 : values()) {
            float var9 = par0 * var8.directionVec.getX()
                + par1 * var8.directionVec.getY()
                + par2 * var8.directionVec.getZ();
            if (var9 > var4) {
                var4 = var9;
                var3 = var8;
            }
        }

        return var3;
    }

    @Override
    public String toString() {
        return this.name;
    }

    @Override
    public String getName() {
        return this.name;
    }

    public static EnumFacing getFacingFromAxis(EnumFacing.AxisDirection par0, EnumFacing.Axis par1) {
        for (EnumFacing var5 : values()) {
            if (var5.getAxisDirection() == par0 && var5.getAxis() == par1) {
                return var5;
            }
        }

        throw new IllegalArgumentException("No such direction: " + par0 + " " + par1);
    }

    public Vec3i getDirectionVec() {
        return this.directionVec;
    }

    static {
        for (EnumFacing var3 : values()) {
            VALUES[var3.index] = var3;
            if (var3.getAxis().isHorizontal()) {
                HORIZONTALS[var3.horizontalIndex] = var3;
            }

            NAME_LOOKUP.put(var3.getName2().toLowerCase(), var3);
        }
    }

    public enum Axis implements Predicate<EnumFacing>, IStringSerializable {
        X("x", EnumFacing.Plane.HORIZONTAL),
        Y("y", EnumFacing.Plane.VERTICAL),
        Z("z", EnumFacing.Plane.HORIZONTAL);

        private static final Map<String, EnumFacing.Axis> NAME_LOOKUP = Maps.newHashMap();
        private final String name;
        private final EnumFacing.Plane plane;

        Axis(String par2, EnumFacing.Plane par3) {
            this.name = par2;
            this.plane = par3;
        }

        public static EnumFacing.Axis byName(String par0) {
            return par0 == null ? null : NAME_LOOKUP.get(par0.toLowerCase());
        }

        public String getName2() {
            return this.name;
        }

        public boolean isVertical() {
            return this.plane == EnumFacing.Plane.VERTICAL;
        }

        public boolean isHorizontal() {
            return this.plane == EnumFacing.Plane.HORIZONTAL;
        }

        @Override
        public String toString() {
            return this.name;
        }

        public boolean apply(EnumFacing par0) {
            return par0 != null && par0.getAxis() == this;
        }

        public EnumFacing.Plane getPlane() {
            return this.plane;
        }

        @Override
        public String getName() {
            return this.name;
        }

        static {
            for (EnumFacing.Axis var3 : values()) {
                NAME_LOOKUP.put(var3.getName2().toLowerCase(), var3);
            }
        }
    }

    public enum AxisDirection {
        POSITIVE(1, "Towards positive"),
        NEGATIVE(-1, "Towards negative");

        private final int offset;
        private final String description;

        AxisDirection(int par2, String par3) {
            this.offset = par2;
            this.description = par3;
        }

        public int getOffset() {
            return this.offset;
        }

        @Override
        public String toString() {
            return this.description;
        }
    }

    public enum Plane implements Predicate<EnumFacing>, Iterable<EnumFacing> {
        HORIZONTAL,
        VERTICAL;

        public EnumFacing[] facings() {
            switch (this) {
                case HORIZONTAL:
                    return new EnumFacing[]{EnumFacing.NORTH, EnumFacing.EAST, EnumFacing.SOUTH, EnumFacing.WEST};
                case VERTICAL:
                    return new EnumFacing[]{EnumFacing.UP, EnumFacing.DOWN};
                default:
                    throw new Error("Someone's been tampering with the universe!");
            }
        }

        public EnumFacing random(Random par0) {
            EnumFacing[] var2 = this.facings();
            return var2[par0.nextInt(var2.length)];
        }

        public boolean apply(EnumFacing par0) {
            return par0 != null && par0.getAxis().getPlane() == this;
        }

        @Override
        public Iterator<EnumFacing> iterator() {
            return Iterators.forArray(this.facings());
        }
    }
}
