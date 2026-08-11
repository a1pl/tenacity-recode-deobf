package net.minecraft.client.gui.spectator.categories;

import com.google.common.base.MoreObjects;
import java.util.List;
import net.minecraft.client.gui.spectator.ISpectatorMenuObject;
import net.minecraft.client.gui.spectator.ISpectatorMenuView;
import net.minecraft.client.gui.spectator.SpectatorMenu;

public class SpectatorDetails {
    private final ISpectatorMenuView field_178684_a;
    private final List<ISpectatorMenuObject> field_178682_b;
    private final int field_178683_c;

    public SpectatorDetails(ISpectatorMenuView par0, List<ISpectatorMenuObject> par1, int par2) {
        this.field_178684_a = par0;
        this.field_178682_b = par1;
        this.field_178683_c = par2;
    }

    public ISpectatorMenuObject func_178680_a(int par0) {
        return par0 >= 0 && par0 < this.field_178682_b.size()
            ? (ISpectatorMenuObject)MoreObjects.firstNonNull(
                this.field_178682_b.get(par0), SpectatorMenu.field_178657_a
            )
            : SpectatorMenu.field_178657_a;
    }

    public int func_178681_b() {
        return this.field_178683_c;
    }
}
