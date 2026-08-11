package net.minecraft.client.resources;

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.SortedSet;
import net.minecraft.client.resources.data.IMetadataSerializer;
import net.minecraft.client.resources.data.LanguageMetadataSection;
import net.minecraft.util.StringTranslate;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class LanguageManager implements IResourceManagerReloadListener {
    private static final Logger logger = LogManager.getLogger();
    private final IMetadataSerializer theMetadataSerializer;
    private String currentLanguage;
    protected static final Locale currentLocale = new Locale();
    private Map<String, Language> languageMap = Maps.newHashMap();

    public LanguageManager(IMetadataSerializer par0, String par1) {
        this.theMetadataSerializer = par0;
        this.currentLanguage = par1;
        I18n.setLocale(currentLocale);
    }

    public void parseLanguageMetadata(List<IResourcePack> par0) {
        this.languageMap.clear();

        for (IResourcePack var3 : par0) {
            try {
                LanguageMetadataSection var4 = var3.getPackMetadata(this.theMetadataSerializer, "language");
                if (var4 != null) {
                    for (Language var6 : var4.getLanguages()) {
                        if (!this.languageMap.containsKey(var6.getLanguageCode())) {
                            this.languageMap.put(var6.getLanguageCode(), var6);
                        }
                    }
                }
            } catch (RuntimeException var7) {
                logger.warn("Unable to parse metadata section of resourcepack: " + var3.getPackName(), var7);
            } catch (IOException var8) {
                logger.warn("Unable to parse metadata section of resourcepack: " + var3.getPackName(), var8);
            }
        }
    }

    @Override
    public void onResourceManagerReload(IResourceManager par0) {
        ArrayList var2 = Lists.newArrayList(new String[]{"en_US"});
        if (!"en_US".equals(this.currentLanguage)) {
            var2.add(this.currentLanguage);
        }

        currentLocale.loadLocaleDataFiles(par0, var2);
        StringTranslate.replaceWith(currentLocale.properties);
    }

    public boolean isCurrentLocaleUnicode() {
        return currentLocale.isUnicode();
    }

    public boolean isCurrentLanguageBidirectional() {
        return this.getCurrentLanguage() != null && this.getCurrentLanguage().isBidirectional();
    }

    public void setCurrentLanguage(Language par0) {
        this.currentLanguage = par0.getLanguageCode();
    }

    public Language getCurrentLanguage() {
        return this.languageMap.containsKey(this.currentLanguage)
            ? this.languageMap.get(this.currentLanguage)
            : this.languageMap.get("en_US");
    }

    public SortedSet<Language> getLanguages() {
        return Sets.newTreeSet(this.languageMap.values());
    }
}
