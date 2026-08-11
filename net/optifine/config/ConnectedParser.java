package net.optifine.config;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;
import net.minecraft.block.Block;
import net.minecraft.block.BlockDoublePlant;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.item.EnumDyeColor;
import net.minecraft.item.Item;
import net.minecraft.src.Config;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumWorldBlockLayer;
import net.minecraft.util.IStringSerializable;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.biome.BiomeGenBase;
import net.optifine.ConnectedProperties;
import net.optifine.util.EntityUtils;

public class ConnectedParser {
    private String context = null;
    public static final VillagerProfession[] PROFESSIONS_INVALID = new VillagerProfession[0];
    public static final EnumDyeColor[] DYE_COLORS_INVALID = new EnumDyeColor[0];
    private static final INameGetter<Enum> NAME_GETTER_ENUM = new INameGetter<Enum>() {
        public String getName(Enum par0) {
            return par0.name();
        }
    };
    private static final INameGetter<EnumDyeColor> NAME_GETTER_DYE_COLOR = new INameGetter<EnumDyeColor>() {
        public String getName(EnumDyeColor par0) {
            return par0.getName();
        }
    };

    public ConnectedParser(String par0) {
        this.context = par0;
    }

    public String parseName(String par0) {
        String var2 = par0;
        int var3 = par0.lastIndexOf(47);
        if (var3 >= 0) {
            var2 = par0.substring(var3 + 1);
        }

        int var4 = var2.lastIndexOf(46);
        if (var4 >= 0) {
            var2 = var2.substring(0, var4);
        }

        return var2;
    }

    public String parseBasePath(String par0) {
        int var2 = par0.lastIndexOf(47);
        return var2 < 0 ? "" : par0.substring(0, var2);
    }

    public MatchBlock[] parseMatchBlocks(String par0) {
        if (par0 == null) {
            return null;
        }

        ArrayList var2 = new ArrayList();
        String[] var3 = Config.tokenize(par0, " ");

        for (int var4 = 0; var4 < var3.length; var4++) {
            String var5 = var3[var4];
            MatchBlock[] var6 = this.parseMatchBlock(var5);
            if (var6 != null) {
                var2.addAll(Arrays.asList(var6));
            }
        }

        return var2.toArray(new MatchBlock[var2.size()]);
    }

    public IBlockState parseBlockState(String par0, IBlockState par1) {
        MatchBlock[] var3 = this.parseMatchBlock(par0);
        if (var3 == null) {
            return par1;
        }

        if (var3.length != 1) {
            return par1;
        }

        MatchBlock var4 = var3[0];
        int var5 = var4.getBlockId();
        Block var6 = Block.getBlockById(var5);
        return var6.getDefaultState();
    }

    public MatchBlock[] parseMatchBlock(String par0) {
        if (par0 == null) {
            return null;
        }

        par0 = par0.trim();
        if (par0.length() <= 0) {
            return null;
        }

        String[] var2 = Config.tokenize(par0, ":");
        String var3 = "minecraft";
        byte var4 = 0;
        if (var2.length > 1 && this.isFullBlockName(var2)) {
            var3 = var2[0];
            var4 = 1;
        } else {
            var3 = "minecraft";
            var4 = 0;
        }

        String var5 = var2[var4];
        String[] var6 = Arrays.copyOfRange(var2, var4 + 1, var2.length);
        Block[] var7 = this.parseBlockPart(var3, var5);
        if (var7 == null) {
            return null;
        }

        MatchBlock[] var8 = new MatchBlock[var7.length];

        for (int var9 = 0; var9 < var7.length; var9++) {
            Block var10 = var7[var9];
            int var11 = Block.getIdFromBlock(var10);
            int[] var12 = null;
            if (var6.length > 0) {
                var12 = this.parseBlockMetadatas(var10, var6);
                if (var12 == null) {
                    return null;
                }
            }

            MatchBlock var13 = new MatchBlock(var11, var12);
            var8[var9] = var13;
        }

        return var8;
    }

    public boolean isFullBlockName(String[] par0) {
        if (par0.length < 2) {
            return false;
        }

        String var2 = par0[1];
        return var2.length() < 1 ? false : (this.startsWithDigit(var2) ? false : !var2.contains("="));
    }

    public boolean startsWithDigit(String par0) {
        if (par0 == null) {
            return false;
        }

        if (par0.length() < 1) {
            return false;
        }

        char var2 = par0.charAt(0);
        return Character.isDigit(var2);
    }

    public Block[] parseBlockPart(String par0, String par1) {
        if (this.startsWithDigit(par1)) {
            int[] var8 = this.parseIntList(par1);
            if (var8 == null) {
                return null;
            }

            Block[] var9 = new Block[var8.length];

            for (int var5 = 0; var5 < var8.length; var5++) {
                int var6 = var8[var5];
                Block var7 = Block.getBlockById(var6);
                if (var7 == null) {
                    this.warn("Block not found for id: " + var6);
                    return null;
                }

                var9[var5] = var7;
            }

            return var9;
        } else {
            String var3 = par0 + ":" + par1;
            Block var4 = Block.getBlockFromName(var3);
            if (var4 == null) {
                this.warn("Block not found for name: " + var3);
                return null;
            } else {
                return new Block[]{var4};
            }
        }
    }

    public int[] parseBlockMetadatas(Block par0, String[] par1) {
        if (par1.length <= 0) {
            return null;
        }

        String var3 = par1[0];
        if (this.startsWithDigit(var3)) {
            return this.parseIntList(var3);
        }

        IBlockState var4 = par0.getDefaultState();
        Collection var5 = var4.getPropertyNames();
        HashMap var6 = new HashMap();

        for (int var7 = 0; var7 < par1.length; var7++) {
            String var8 = par1[var7];
            if (var8.length() > 0) {
                String[] var9 = Config.tokenize(var8, "=");
                if (var9.length != 2) {
                    this.warn("Invalid block property: " + var8);
                    return null;
                }

                String var10 = var9[0];
                String var11 = var9[1];
                IProperty var12 = ConnectedProperties.getProperty(var10, var5);
                if (var12 == null) {
                    this.warn("Property not found: " + var10 + ", block: " + par0);
                    return null;
                }

                List var13 = (List)var6.get(var10);
                if (var13 == null) {
                    var13 = new ArrayList();
                    var6.put(var12, var13);
                }

                String[] var14 = Config.tokenize(var11, ",");

                for (int var15 = 0; var15 < var14.length; var15++) {
                    String var16 = var14[var15];
                    Comparable var17 = parsePropertyValue(var12, var16);
                    if (var17 == null) {
                        this.warn("Property value not found: " + var16 + ", property: " + var10 + ", block: " + par0);
                        return null;
                    }

                    var13.add(var17);
                }
            }
        }

        if (var6.isEmpty()) {
            return null;
        }

        ArrayList var19 = new ArrayList();

        for (int var20 = 0; var20 < 16; var20++) {
            int var22 = var20;

            try {
                IBlockState var24 = this.getStateFromMeta(par0, var22);
                if (this.matchState(var24, var6)) {
                    var19.add(var22);
                }
            } catch (IllegalArgumentException var18) {
            }
        }

        if (var19.size() == 16) {
            return null;
        }

        int[] var21 = new int[var19.size()];

        for (int var23 = 0; var23 < var21.length; var23++) {
            var21[var23] = (Integer)var19.get(var23);
        }

        return var21;
    }

    private IBlockState getStateFromMeta(Block par0, int par1) {
        try {
            IBlockState var3 = par0.getStateFromMeta(par1);
            if (par0 == Blocks.double_plant && par1 > 7) {
                IBlockState var4 = par0.getStateFromMeta(par1 & 7);
                var3 = var3.withProperty(BlockDoublePlant.VARIANT, var4.getValue(BlockDoublePlant.VARIANT));
            }

            return var3;
        } catch (IllegalArgumentException var5) {
            return par0.getDefaultState();
        }
    }

    public static Comparable parsePropertyValue(IProperty par0, String par1) {
        Class var2 = par0.getValueClass();
        Comparable var3 = parseValue(par1, var2);
        if (var3 == null) {
            Collection var4 = par0.getAllowedValues();
            var3 = getPropertyValue(par1, var4);
        }

        return var3;
    }

    public static Comparable getPropertyValue(String par0, Collection par1) {
        for (Object var3 : par1) {
            Comparable var4 = (Comparable)var3;
            if (getValueName(var4).equals(par0)) {
                return var4;
            }
        }

        return null;
    }

    private static Object getValueName(Comparable par0) {
        if (par0 instanceof IStringSerializable) {
            IStringSerializable var1 = (IStringSerializable)par0;
            return var1.getName();
        } else {
            return par0.toString();
        }
    }

    public static Comparable parseValue(String par0, Class par1) {
        if (par1 == String.class) {
            return par0;
        } else if (par1 == Boolean.class) {
            return Boolean.valueOf(par0);
        } else if (par1 == Float.class) {
            return Float.valueOf(par0);
        } else if (par1 == Double.class) {
            return Double.valueOf(par0);
        } else if (par1 == Integer.class) {
            return Integer.valueOf(par0);
        } else {
            return par1 == Long.class ? Long.valueOf(par0) : null;
        }
    }

    public boolean matchState(IBlockState par0, Map<IProperty, List<Comparable>> par1) {
        for (IProperty var4 : par1.keySet()) {
            List var5 = (List)par1.get(var4);
            Comparable var6 = par0.getValue(var4);
            if (var6 == null) {
                return false;
            }

            if (!var5.contains(var6)) {
                return false;
            }
        }

        return true;
    }

    public BiomeGenBase[] parseBiomes(String par0) {
        if (par0 == null) {
            return null;
        }

        par0 = par0.trim();
        boolean var2 = false;
        if (par0.startsWith("!")) {
            var2 = true;
            par0 = par0.substring(1);
        }

        String[] var3 = Config.tokenize(par0, " ");
        ArrayList var4 = new ArrayList();

        for (int var5 = 0; var5 < var3.length; var5++) {
            String var6 = var3[var5];
            BiomeGenBase var7 = this.findBiome(var6);
            if (var7 == null) {
                this.warn("Biome not found: " + var6);
            } else {
                var4.add(var7);
            }
        }

        if (var2) {
            ArrayList var9 = new ArrayList<>(Arrays.asList(BiomeGenBase.getBiomeGenArray()));
            var9.removeAll(var4);
            var4 = var9;
        }

        return var4.toArray(new BiomeGenBase[var4.size()]);
    }

    public BiomeGenBase findBiome(String par0) {
        par0 = par0.toLowerCase();
        if (par0.equals("nether")) {
            return BiomeGenBase.hell;
        }

        BiomeGenBase[] var2 = BiomeGenBase.getBiomeGenArray();

        for (int var3 = 0; var3 < var2.length; var3++) {
            BiomeGenBase var4 = var2[var3];
            if (var4 != null) {
                String var5 = var4.biomeName.replace(" ", "").toLowerCase();
                if (var5.equals(par0)) {
                    return var4;
                }
            }
        }

        return null;
    }

    public int parseInt(String par0, int par1) {
        if (par0 == null) {
            return par1;
        } else {
            par0 = par0.trim();
            int var3 = Config.parseInt(par0, -1);
            if (var3 < 0) {
                this.warn("Invalid number: " + par0);
                return par1;
            } else {
                return var3;
            }
        }
    }

    public int[] parseIntList(String par0) {
        if (par0 == null) {
            return null;
        }

        ArrayList var2 = new ArrayList();
        String[] var3 = Config.tokenize(par0, " ,");

        for (int var4 = 0; var4 < var3.length; var4++) {
            String var5 = var3[var4];
            if (var5.contains("-")) {
                String[] var12 = Config.tokenize(var5, "-");
                if (var12.length != 2) {
                    this.warn("Invalid interval: " + var5 + ", when parsing: " + par0);
                } else {
                    int var7 = Config.parseInt(var12[0], -1);
                    int var8 = Config.parseInt(var12[1], -1);
                    if (var7 >= 0 && var8 >= 0 && var7 <= var8) {
                        for (int var9 = var7; var9 <= var8; var9++) {
                            var2.add(var9);
                        }
                    } else {
                        this.warn("Invalid interval: " + var5 + ", when parsing: " + par0);
                    }
                }
            } else {
                int var6 = Config.parseInt(var5, -1);
                if (var6 < 0) {
                    this.warn("Invalid number: " + var5 + ", when parsing: " + par0);
                } else {
                    var2.add(var6);
                }
            }
        }

        int[] var10 = new int[var2.size()];

        for (int var11 = 0; var11 < var10.length; var11++) {
            var10[var11] = (Integer)var2.get(var11);
        }

        return var10;
    }

    public boolean[] parseFaces(String par0, boolean[] par1) {
        if (par0 == null) {
            return par1;
        }

        EnumSet var3 = EnumSet.allOf(EnumFacing.class);
        String[] var4 = Config.tokenize(par0, " ,");

        for (int var5 = 0; var5 < var4.length; var5++) {
            String var6 = var4[var5];
            if (var6.equals("sides")) {
                var3.add(EnumFacing.NORTH);
                var3.add(EnumFacing.SOUTH);
                var3.add(EnumFacing.WEST);
                var3.add(EnumFacing.EAST);
            } else if (var6.equals("all")) {
                var3.addAll(Arrays.asList(EnumFacing.VALUES));
            } else {
                EnumFacing var7 = this.parseFace(var6);
                if (var7 != null) {
                    var3.add(var7);
                }
            }
        }

        boolean[] var8 = new boolean[EnumFacing.VALUES.length];

        for (int var9 = 0; var9 < var8.length; var9++) {
            var8[var9] = var3.contains(EnumFacing.VALUES[var9]);
        }

        return var8;
    }

    public EnumFacing parseFace(String par0) {
        par0 = par0.toLowerCase();
        if (par0.equals("bottom") || par0.equals("down")) {
            return EnumFacing.DOWN;
        }

        if (par0.equals("top") || par0.equals("up")) {
            return EnumFacing.UP;
        }

        if (par0.equals("north")) {
            return EnumFacing.NORTH;
        }

        if (par0.equals("south")) {
            return EnumFacing.SOUTH;
        }

        if (par0.equals("east")) {
            return EnumFacing.EAST;
        }

        if (par0.equals("west")) {
            return EnumFacing.WEST;
        }

        Config.warn("Unknown face: " + par0);
        return null;
    }

    public void dbg(String par0) {
        Config.dbg("" + this.context + ": " + par0);
    }

    public void warn(String par0) {
        Config.warn("" + this.context + ": " + par0);
    }

    public RangeListInt parseRangeListInt(String par0) {
        if (par0 == null) {
            return null;
        }

        RangeListInt var2 = new RangeListInt();
        String[] var3 = Config.tokenize(par0, " ,");

        for (int var4 = 0; var4 < var3.length; var4++) {
            String var5 = var3[var4];
            RangeInt var6 = this.parseRangeInt(var5);
            if (var6 == null) {
                return null;
            }

            var2.addRange(var6);
        }

        return var2;
    }

    private RangeInt parseRangeInt(String par0) {
        if (par0 == null) {
            return null;
        }

        if (par0.indexOf(45) >= 0) {
            String[] var5 = Config.tokenize(par0, "-");
            if (var5.length != 2) {
                this.warn("Invalid range: " + par0);
                return null;
            }

            int var3 = Config.parseInt(var5[0], -1);
            int var4 = Config.parseInt(var5[1], -1);
            if (var3 >= 0 && var4 >= 0) {
                return new RangeInt(var3, var4);
            }

            this.warn("Invalid range: " + par0);
            return null;
        } else {
            int var2 = Config.parseInt(par0, -1);
            if (var2 < 0) {
                this.warn("Invalid integer: " + par0);
                return null;
            } else {
                return new RangeInt(var2, var2);
            }
        }
    }

    public boolean parseBoolean(String par0, boolean par1) {
        if (par0 == null) {
            return par1;
        }

        String var3 = par0.toLowerCase().trim();
        if (var3.equals("true")) {
            return true;
        }

        if (var3.equals("false")) {
            return false;
        }

        this.warn("Invalid boolean: " + par0);
        return par1;
    }

    public Boolean parseBooleanObject(String par0) {
        if (par0 == null) {
            return null;
        }

        String var2 = par0.toLowerCase().trim();
        if (var2.equals("true")) {
            return Boolean.TRUE;
        }

        if (var2.equals("false")) {
            return Boolean.FALSE;
        }

        this.warn("Invalid boolean: " + par0);
        return null;
    }

    public static int parseColor(String par0, int par1) {
        if (par0 == null) {
            return par1;
        }

        par0 = par0.trim();

        try {
            return Integer.parseInt(par0, 16) & 16777215;
        } catch (NumberFormatException var3) {
            return par1;
        }
    }

    public static int parseColor4(String par0, int par1) {
        if (par0 == null) {
            return par1;
        }

        par0 = par0.trim();

        try {
            return (int)(Long.parseLong(par0, 16) & -1L);
        } catch (NumberFormatException var3) {
            return par1;
        }
    }

    public EnumWorldBlockLayer parseBlockRenderLayer(String par0, EnumWorldBlockLayer par1) {
        if (par0 == null) {
            return par1;
        }

        par0 = par0.toLowerCase().trim();
        EnumWorldBlockLayer[] var3 = EnumWorldBlockLayer.values();

        for (int var4 = 0; var4 < var3.length; var4++) {
            EnumWorldBlockLayer var5 = var3[var4];
            if (par0.equals(var5.name().toLowerCase())) {
                return var5;
            }
        }

        return par1;
    }

    public <T> T parseObject(String par0, T[] par1, INameGetter par2, String par3) {
        if (par0 == null) {
            return null;
        }

        String var5 = par0.toLowerCase().trim();

        for (int var6 = 0; var6 < par1.length; var6++) {
            Object var7 = par1[var6];
            String var8 = par2.getName(var7);
            if (var8 != null && var8.toLowerCase().equals(var5)) {
                return (T)var7;
            }
        }

        this.warn("Invalid " + par3 + ": " + par0);
        return null;
    }

    public <T> T[] parseObjects(String par0, T[] par1, INameGetter par2, String par3, T[] par4) {
        if (par0 == null) {
            return null;
        }

        par0 = par0.toLowerCase().trim();
        String[] var6 = Config.tokenize(par0, " ");
        Object[] var7 = (Object[])Array.newInstance(par1.getClass().getComponentType(), var6.length);

        for (int var8 = 0; var8 < var6.length; var8++) {
            String var9 = var6[var8];
            Object var10 = this.parseObject(var9, par1, par2, par3);
            if (var10 == null) {
                return (T[])par4;
            }

            var7[var8] = var10;
        }

        return (T[])var7;
    }

    public Enum parseEnum(String par0, Enum[] par1, String par2) {
        return this.parseObject(par0, par1, NAME_GETTER_ENUM, par2);
    }

    public Enum[] parseEnums(String par0, Enum[] par1, String par2, Enum[] par3) {
        return this.parseObjects(par0, par1, NAME_GETTER_ENUM, par2, par3);
    }

    public EnumDyeColor[] parseDyeColors(String par0, String par1, EnumDyeColor[] par2) {
        return this.parseObjects(par0, EnumDyeColor.values(), NAME_GETTER_DYE_COLOR, par1, par2);
    }

    public Weather[] parseWeather(String par0, String par1, Weather[] par2) {
        return this.parseObjects(par0, Weather.values(), NAME_GETTER_ENUM, par1, par2);
    }

    public NbtTagValue parseNbtTagValue(String par0, String par1) {
        return par0 != null && par1 != null ? new NbtTagValue(par0, par1) : null;
    }

    public VillagerProfession[] parseProfessions(String par0) {
        if (par0 == null) {
            return null;
        }

        ArrayList var2 = new ArrayList();
        String[] var3 = Config.tokenize(par0, " ");

        for (int var4 = 0; var4 < var3.length; var4++) {
            String var5 = var3[var4];
            VillagerProfession var6 = this.parseProfession(var5);
            if (var6 == null) {
                this.warn("Invalid profession: " + var5);
                return PROFESSIONS_INVALID;
            }

            var2.add(var6);
        }

        return var2.isEmpty() ? null : var2.toArray(new VillagerProfession[var2.size()]);
    }

    private VillagerProfession parseProfession(String par0) {
        par0 = par0.toLowerCase();
        String[] var2 = Config.tokenize(par0, ":");
        if (var2.length > 2) {
            return null;
        }

        String var3 = var2[0];
        String var4 = null;
        if (var2.length > 1) {
            var4 = var2[1];
        }

        int var5 = parseProfessionId(var3);
        if (var5 < 0) {
            return null;
        }

        int[] var6 = null;
        if (var4 != null) {
            var6 = parseCareerIds(var5, var4);
            if (var6 == null) {
                return null;
            }
        }

        return new VillagerProfession(var5, var6);
    }

    private static int parseProfessionId(String par0) {
        int var1 = Config.parseInt(par0, -1);
        return var1 >= 0
            ? var1
            : (
                par0.equals("farmer")
                    ? 0
                    : (
                        par0.equals("librarian")
                            ? 1
                            : (
                                par0.equals("priest")
                                    ? 2
                                    : (
                                        par0.equals("blacksmith")
                                            ? 3
                                            : (par0.equals("butcher") ? 4 : (par0.equals("nitwit") ? 5 : -1))
                                    )
                            )
                    )
            );
    }

    private static int[] parseCareerIds(int par0, String par1) {
        HashSet var2 = new HashSet();
        String[] var3 = Config.tokenize(par1, ",");

        for (int var4 = 0; var4 < var3.length; var4++) {
            String var5 = var3[var4];
            int var6 = parseCareerId(par0, var5);
            if (var6 < 0) {
                return null;
            }

            var2.add(var6);
        }

        Integer[] var7 = var2.toArray(new Integer[var2.size()]);
        int[] var8 = new int[var7.length];

        for (int var9 = 0; var9 < var8.length; var9++) {
            var8[var9] = var7[var9];
        }

        return var8;
    }

    private static int parseCareerId(int par0, String par1) {
        int var2 = Config.parseInt(par1, -1);
        if (var2 >= 0) {
            return var2;
        }

        if (par0 == 0) {
            if (par1.equals("farmer")) {
                return 1;
            }

            if (par1.equals("fisherman")) {
                return 2;
            }

            if (par1.equals("shepherd")) {
                return 3;
            }

            if (par1.equals("fletcher")) {
                return 4;
            }
        }

        if (par0 == 1) {
            if (par1.equals("librarian")) {
                return 1;
            }

            if (par1.equals("cartographer")) {
                return 2;
            }
        }

        if (par0 == 2 && par1.equals("cleric")) {
            return 1;
        }

        if (par0 == 3) {
            if (par1.equals("armor")) {
                return 1;
            }

            if (par1.equals("weapon")) {
                return 2;
            }

            if (par1.equals("tool")) {
                return 3;
            }
        }

        if (par0 == 4) {
            if (par1.equals("butcher")) {
                return 1;
            }

            if (par1.equals("leather")) {
                return 2;
            }
        }

        return par0 == 5 && par1.equals("nitwit") ? 1 : -1;
    }

    public int[] parseItems(String par0) {
        par0 = par0.trim();
        TreeSet var2 = new TreeSet();
        String[] var3 = Config.tokenize(par0, " ");

        for (int var4 = 0; var4 < var3.length; var4++) {
            String var5 = var3[var4];
            ResourceLocation var6 = new ResourceLocation(var5);
            Item var7 = Item.itemRegistry.getObject(var6);
            if (var7 == null) {
                this.warn("Item not found: " + var5);
            } else {
                int var8 = Item.getIdFromItem(var7);
                if (var8 < 0) {
                    this.warn("Item has no ID: " + var7 + ", name: " + var5);
                } else {
                    var2.add(new Integer(var8));
                }
            }
        }

        Integer[] var10 = var2.toArray(new Integer[var2.size()]);
        return Config.toPrimitive(var10);
    }

    public int[] parseEntities(String par0) {
        par0 = par0.trim();
        TreeSet var2 = new TreeSet();
        String[] var3 = Config.tokenize(par0, " ");

        for (int var4 = 0; var4 < var3.length; var4++) {
            String var5 = var3[var4];
            int var6 = EntityUtils.getEntityIdByName(var5);
            if (var6 < 0) {
                this.warn("Entity not found: " + var5);
            } else {
                var2.add(new Integer(var6));
            }
        }

        Integer[] var8 = var2.toArray(new Integer[var2.size()]);
        return Config.toPrimitive(var8);
    }
}
