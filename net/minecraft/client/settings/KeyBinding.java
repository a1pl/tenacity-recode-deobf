package net.minecraft.client.settings;

import com.google.common.collect.Lists;
import com.google.common.collect.Sets;
import java.util.List;
import java.util.Set;
import net.minecraft.client.resources.I18n;
import net.minecraft.util.IntHashMap;

public class KeyBinding implements Comparable<KeyBinding> {
    private static final List<KeyBinding> keybindArray = Lists.newArrayList();
    private static final IntHashMap<KeyBinding> hash = new IntHashMap<>();
    private static final Set<String> keybindSet = Sets.newHashSet();
    private final String keyDescription;
    private final int keyCodeDefault;
    private final String keyCategory;
    private int keyCode;
    public boolean pressed;
    private int pressTime;

    public int getPressTime() {
        return this.pressTime;
    }

    public static void onTick(int par0) {
        if (par0 != 0) {
            KeyBinding var1 = hash.lookup(par0);
            if (var1 != null) {
                var1.pressTime++;
            }
        }
    }

    public static void setKeyBindState(int par0, boolean par1) {
        if (par0 != 0) {
            KeyBinding var2 = hash.lookup(par0);
            if (var2 != null) {
                var2.pressed = par1;
            }
        }
    }

    public static void unPressAllKeys() {
        for (KeyBinding var1 : keybindArray) {
            var1.unpressKey();
        }
    }

    public static void resetKeyBindingArrayAndHash() {
        hash.clearMap();

        for (KeyBinding var1 : keybindArray) {
            hash.addKey(var1.keyCode, var1);
        }
    }

    public static Set<String> getKeybinds() {
        return keybindSet;
    }

    public KeyBinding(String par0, int par1, String par2) {
        this.keyDescription = par0;
        this.keyCode = par1;
        this.keyCodeDefault = par1;
        this.keyCategory = par2;
        keybindArray.add(this);
        hash.addKey(par1, this);
        keybindSet.add(par2);
    }

    public boolean isKeyDown() {
        return this.pressed;
    }

    public String getKeyCategory() {
        return this.keyCategory;
    }

    public boolean isPressed() {
        if (this.pressTime == 0) {
            return false;
        }

        this.pressTime--;
        return true;
    }

    private void unpressKey() {
        this.pressTime = 0;
        this.pressed = false;
    }

    public String getKeyDescription() {
        return this.keyDescription;
    }

    public int getKeyCodeDefault() {
        return this.keyCodeDefault;
    }

    public int getKeyCode() {
        return this.keyCode;
    }

    public void setKeyCode(int par0) {
        this.keyCode = par0;
    }

    public int compareTo(KeyBinding par0) {
        int var2 = I18n.format(this.keyCategory).compareTo(I18n.format(par0.keyCategory));
        if (var2 == 0) {
            var2 = I18n.format(this.keyDescription).compareTo(I18n.format(par0.keyDescription));
        }

        return var2;
    }

    public static List<KeyBinding> getKeybindArray() {
        return keybindArray;
    }
}
