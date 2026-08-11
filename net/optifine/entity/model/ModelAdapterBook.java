package net.optifine.entity.model;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelBook;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.renderer.tileentity.TileEntityEnchantmentTableRenderer;
import net.minecraft.client.renderer.tileentity.TileEntityRendererDispatcher;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraft.src.Config;
import net.minecraft.tileentity.TileEntityEnchantmentTable;
import net.optifine.reflect.Reflector;

public class ModelAdapterBook extends ModelAdapter {
    public ModelAdapterBook() {
        super(TileEntityEnchantmentTable.class, "book", 0.0F);
    }

    @Override
    public ModelBase makeModel() {
        return new ModelBook();
    }

    @Override
    public ModelRenderer getModelRenderer(ModelBase par0, String par1) {
        if (!(par0 instanceof ModelBook)) {
            return null;
        }

        ModelBook var3 = (ModelBook)par0;
        return par1.equals("cover_right")
            ? var3.coverRight
            : (
                par1.equals("cover_left")
                    ? var3.coverLeft
                    : (
                        par1.equals("pages_right")
                            ? var3.pagesRight
                            : (
                                par1.equals("pages_left")
                                    ? var3.pagesLeft
                                    : (
                                        par1.equals("flipping_page_right")
                                            ? var3.flippingPageRight
                                            : (
                                                par1.equals("flipping_page_left")
                                                    ? var3.flippingPageLeft
                                                    : (par1.equals("book_spine") ? var3.bookSpine : null)
                                            )
                                    )
                            )
                    )
            );
    }

    @Override
    public String[] getModelRendererNames() {
        return new String[]{
            "cover_right",
            "cover_left",
            "pages_right",
            "pages_left",
            "flipping_page_right",
            "flipping_page_left",
            "book_spine"
        };
    }

    @Override
    public IEntityRenderer makeEntityRender(ModelBase par0, float par1) {
        TileEntityRendererDispatcher var3 = TileEntityRendererDispatcher.instance;
        TileEntitySpecialRenderer var4 = var3.getSpecialRendererByClass(TileEntityEnchantmentTable.class);
        if (!(var4 instanceof TileEntityEnchantmentTableRenderer)) {
            return null;
        }

        if (var4.getEntityClass() == null) {
            var4 = new TileEntityEnchantmentTableRenderer();
            var4.setRendererDispatcher(var3);
        }

        if (!Reflector.TileEntityEnchantmentTableRenderer_modelBook.exists()) {
            Config.warn("Field not found: TileEntityEnchantmentTableRenderer.modelBook");
            return null;
        } else {
            Reflector.setFieldValue(var4, Reflector.TileEntityEnchantmentTableRenderer_modelBook, par0);
            return var4;
        }
    }
}
