package net.minecraft.client.renderer.block.statemap;

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.resources.model.ModelResourceLocation;

public class StateMap extends StateMapperBase {
    private final IProperty<?> name;
    private final String suffix;
    private final List<IProperty<?>> ignored;

    private StateMap(IProperty<?> par0, String par1, List<IProperty<?>> par2) {
        this.name = par0;
        this.suffix = par1;
        this.ignored = par2;
    }

    @Override
    protected ModelResourceLocation getModelResourceLocation(IBlockState par0) {
        LinkedHashMap var2 = Maps.newLinkedHashMap(par0.getProperties());
        String var3;
        if (this.name == null) {
            var3 = Block.blockRegistry.getNameForObject(par0.getBlock()).toString();
        } else {
            var3 = ((IProperty<Object>)this.name).getName((Comparable)var2.remove(this.name));
        }

        if (this.suffix != null) {
            var3 = var3 + this.suffix;
        }

        for (IProperty var5 : this.ignored) {
            var2.remove(var5);
        }

        return new ModelResourceLocation(var3, this.getPropertyString(var2));
    }

    public static class Builder {
        private IProperty<?> name;
        private String suffix;
        private final List<IProperty<?>> ignored = Lists.newArrayList();

        public StateMap.Builder withName(IProperty<?> par0) {
            this.name = par0;
            return this;
        }

        public StateMap.Builder withSuffix(String par0) {
            this.suffix = par0;
            return this;
        }

        public StateMap.Builder ignore(IProperty<?>... par0) {
            Collections.addAll(this.ignored, par0);
            return this;
        }

        public StateMap build() {
            return new StateMap(this.name, this.suffix, this.ignored);
        }
    }
}
