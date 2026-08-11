package dev.tenacity.module.impl.render.killeffects;


import dev.tenacity.event.impl.player.ChatReceivedEvent;
import dev.tenacity.utils.client.addons.vector.Vector3d;
import dev.tenacity.module.Category;
import dev.tenacity.utils.client.addons.mobends.data.EntityData;
import dev.tenacity.event.impl.game.WorldEvent;
import dev.tenacity.module.Module;
import dev.tenacity.module.settings.impl.ModeSetting;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.StringUtils;

public class KillEffects extends Module {
    public static final ModeSetting killEffect = new ModeSetting("Kill Effect", "Blood Explosion", "Blood Explosion", "Lightning Bolt");
    private final Map<String, KillEffects.Location> f3119 = new ConcurrentHashMap<>();
    private final EffectManager f3120 = new EffectManager();

    public KillEffects() {
        super("KillEffects", Category.RENDER, "Plays animation on killing another player");
        this.addSettings(killEffect);
    }

    @Override
    public void onLivingDeathEvent(EntityData par0) {
        if (par0.getSource().getEntity() != null
            && par0.getSource().getEntity().equals(mc.thePlayer)
            && par0.getEntity() != mc.thePlayer) {
            String var2 = par0.getEntity().getName();
            KillEffects.Location var3 = this.f3119.remove(var2);
            if (var3 != null) {
                this.f3120.playKillEffect(var3);
            } else {
                EntityLivingBase var4 = par0.getEntity();
                this.f3120.playKillEffect(new KillEffects.Location(var4.posX, var4.posY, var4.posZ, var4.getEyeHeight()));
            }
        }
    }

    @Override
    public void onChatReceivedEvent(ChatReceivedEvent par0) {
        String var2 = StringUtils.stripControlCodes(par0.message.getUnformattedText());
        if (mc.thePlayer != null && !var2.contains(":") && var2.contains("by " + mc.thePlayer.getName())) {
            String var3 = var2.trim().split(" ")[0];
            KillEffects.Location var4 = this.f3119.remove(var3);
            if (var4 != null) {
                this.f3120.playKillEffect(var4);
            }
        }
    }

    @Override
    public void onRendererLivingEntityEvent(Vector3d par0) {
        if (par0.isPost() && par0.getEntity() instanceof EntityPlayer && par0.getEntity() != mc.thePlayer) {
            EntityLivingBase var2 = par0.getEntity();
            this.f3119.put(var2.getName(), new KillEffects.Location(var2.posX, var2.posY, var2.posZ, var2.getEyeHeight()));
        }
    }

    @Override
    public void onWorldEvent(WorldEvent par0) {
        this.f3119.clear();
    }

    public static class Location {
        public double x;
        public double y;
        public double z;
        public double eyeHeight;

        public Location(double par0, double par1, double par2, double par3) {
            this.x = par0;
            this.y = par2;
            this.z = par2;
            this.eyeHeight = par3;
        }
    }
}
