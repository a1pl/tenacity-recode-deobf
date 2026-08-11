package net.optifine.entity.model.anim;

import net.optifine.expr.IExpression;

public class RenderResolverEntity implements IRenderResolver {
    @Override
    public IExpression getParameter(String par0) {
        RenderEntityParameterBool var2 = RenderEntityParameterBool.parse(par0);
        if (var2 != null) {
            return var2;
        }

        RenderEntityParameterFloat var3 = RenderEntityParameterFloat.parse(par0);
        return var3 != null ? var3 : null;
    }
}
