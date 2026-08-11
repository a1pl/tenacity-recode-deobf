package net.minecraft.client.audio;

import com.google.common.collect.Maps;
import java.util.Map;

public enum SoundCategory {
    MASTER("master", 0),
    MUSIC("music", 1),
    RECORDS("record", 2),
    WEATHER("weather", 3),
    BLOCKS("block", 4),
    MOBS("hostile", 5),
    ANIMALS("neutral", 6),
    PLAYERS("player", 7),
    AMBIENT("ambient", 8);

    private static final Map<String, SoundCategory> NAME_CATEGORY_MAP = Maps.newHashMap();
    private static final Map<Integer, SoundCategory> ID_CATEGORY_MAP = Maps.newHashMap();
    private final String categoryName;
    private final int categoryId;

    SoundCategory(String par2, int par3) {
        this.categoryName = par2;
        this.categoryId = par3;
    }

    public String getCategoryName() {
        return this.categoryName;
    }

    public int getCategoryId() {
        return this.categoryId;
    }

    public static SoundCategory getCategory(String par0) {
        return NAME_CATEGORY_MAP.get(par0);
    }

    static {
        for (SoundCategory var3 : values()) {
            if (NAME_CATEGORY_MAP.containsKey(var3.getCategoryName())
                || ID_CATEGORY_MAP.containsKey(var3.getCategoryId())) {
                throw new Error("Clash in Sound Category ID & Name pools! Cannot insert " + var3);
            }

            NAME_CATEGORY_MAP.put(var3.getCategoryName(), var3);
            ID_CATEGORY_MAP.put(var3.getCategoryId(), var3);
        }
    }
}
