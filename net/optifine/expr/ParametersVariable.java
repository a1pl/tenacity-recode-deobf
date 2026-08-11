package net.optifine.expr;

import java.util.ArrayList;
import java.util.Arrays;

public class ParametersVariable implements IParameters {
    private ExpressionType[] first;
    private ExpressionType[] repeat;
    private ExpressionType[] last;
    private int maxCount = Integer.MAX_VALUE;
    private static final ExpressionType[] EMPTY = new ExpressionType[0];

    public ParametersVariable() {
        this((ExpressionType[])null, (ExpressionType[])null, (ExpressionType[])null);
    }

    public ParametersVariable(ExpressionType[] par0, ExpressionType[] par1, ExpressionType[] par2) {
        this(par0, par1, par2, Integer.MAX_VALUE);
    }

    public ParametersVariable(ExpressionType[] par0, ExpressionType[] par1, ExpressionType[] par2, int par3) {
        this.first = normalize(par0);
        this.repeat = normalize(par1);
        this.last = normalize(par2);
        this.maxCount = par3;
    }

    private static ExpressionType[] normalize(ExpressionType[] par0) {
        return par0 == null ? EMPTY : par0;
    }

    public ExpressionType[] getFirst() {
        return this.first;
    }

    public ExpressionType[] getRepeat() {
        return this.repeat;
    }

    public ExpressionType[] getLast() {
        return this.last;
    }

    public int getCountRepeat() {
        return this.first == null ? 0 : this.first.length;
    }

    @Override
    public ExpressionType[] getParameterTypes(IExpression[] par0) {
        int var2 = this.first.length + this.last.length;
        int var3 = par0.length - var2;
        int var4 = 0;

        for (int var5 = 0;
            var5 + this.repeat.length <= var3 && var2 + var5 + this.repeat.length <= this.maxCount;
            var5 += this.repeat.length
        ) {
            var4++;
        }

        ArrayList var7 = new ArrayList();
        var7.addAll(Arrays.asList(this.first));

        for (int var6 = 0; var6 < var4; var6++) {
            var7.addAll(Arrays.asList(this.repeat));
        }

        var7.addAll(Arrays.asList(this.last));
        return var7.toArray(new ExpressionType[var7.size()]);
    }

    public ParametersVariable first(ExpressionType... par0) {
        return new ParametersVariable(par0, this.repeat, this.last);
    }

    public ParametersVariable repeat(ExpressionType... par0) {
        return new ParametersVariable(this.first, par0, this.last);
    }

    public ParametersVariable last(ExpressionType... par0) {
        return new ParametersVariable(this.first, this.repeat, par0);
    }

    public ParametersVariable maxCount(int par0) {
        return new ParametersVariable(this.first, this.repeat, this.last, par0);
    }
}
