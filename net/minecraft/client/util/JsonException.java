package net.minecraft.client.util;

import com.google.common.collect.Lists;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.List;
import org.apache.commons.lang3.StringUtils;

public class JsonException extends IOException {
    private final List<JsonException.Entry> field_151383_a = Lists.newArrayList();
    private final String exceptionMessage;

    public JsonException(String par0) {
        this.field_151383_dev.tenacity.add(new JsonException.Entry());
        this.exceptionMessage = par0;
    }

    public JsonException(String par0, Throwable par1) {
        super(par1);
        this.field_151383_dev.tenacity.add(new JsonException.Entry());
        this.exceptionMessage = par0;
    }

    public void func_151380_a(String par0) {
        this.field_151383_dev.tenacity.get(0).func_151373_a(par0);
    }

    public void func_151381_b(String par0) {
        this.field_151383_dev.tenacity.get(0).field_151376_a = par0;
        this.field_151383_dev.tenacity.add(0, new JsonException.Entry());
    }

    @Override
    public String getMessage() {
        return "Invalid "
            + this.field_151383_dev.tenacity.get(this.field_151383_dev.tenacity.size() - 1).toString()
            + ": "
            + this.exceptionMessage;
    }

    public static JsonException func_151379_a(Exception par0) {
        if (par0 instanceof JsonException) {
            return (JsonException)par0;
        }

        String var1 = par0.getMessage();
        if (par0 instanceof FileNotFoundException) {
            var1 = "File not found";
        }

        return new JsonException(var1, par0);
    }

    public static class Entry {
        private String field_151376_a = null;
        private final List<String> field_151375_b = Lists.newArrayList();

        private Entry() {
        }

        private void func_151373_a(String par0) {
            this.field_151375_b.add(0, par0);
        }

        public String func_151372_b() {
            return StringUtils.join(this.field_151375_b, "->");
        }

        @Override
        public String toString() {
            return this.field_151376_a != null
                ? (
                    !this.field_151375_b.isEmpty()
                        ? this.field_151376_a + " " + this.func_151372_b()
                        : this.field_151376_a
                )
                : (!this.field_151375_b.isEmpty() ? "(Unknown file) " + this.func_151372_b() : "(Unknown file)");
        }
    }
}
