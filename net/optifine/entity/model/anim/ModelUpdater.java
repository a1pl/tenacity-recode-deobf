package net.optifine.entity.model.anim;

public class ModelUpdater {
    private ModelVariableUpdater[] modelVariableUpdaters;

    public ModelUpdater(ModelVariableUpdater[] par0) {
        this.modelVariableUpdaters = par0;
    }

    public void update() {
        for (int var1 = 0; var1 < this.modelVariableUpdaters.length; var1++) {
            ModelVariableUpdater var2 = this.modelVariableUpdaters[var1];
            var2.update();
        }
    }

    public boolean initialize(IModelResolver par0) {
        for (int var2 = 0; var2 < this.modelVariableUpdaters.length; var2++) {
            ModelVariableUpdater var3 = this.modelVariableUpdaters[var2];
            if (!var3.initialize(par0)) {
                return false;
            }
        }

        return true;
    }
}
