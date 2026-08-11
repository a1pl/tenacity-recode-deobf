package net.minecraft.util;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.projectile.EntityArrow;
import net.minecraft.entity.projectile.EntityFireball;
import net.minecraft.world.Explosion;

public class DamageSource {
    public static DamageSource inFire = new DamageSource("inFire").setFireDamage();
    public static DamageSource lightningBolt = new DamageSource("lightningBolt");
    public static DamageSource onFire = new DamageSource("onFire").setDamageBypassesArmor().setFireDamage();
    public static DamageSource lava = new DamageSource("lava").setFireDamage();
    public static DamageSource inWall = new DamageSource("inWall").setDamageBypassesArmor();
    public static DamageSource drown = new DamageSource("drown").setDamageBypassesArmor();
    public static DamageSource starve = new DamageSource("starve").setDamageBypassesArmor().setDamageIsAbsolute();
    public static DamageSource cactus = new DamageSource("cactus");
    public static DamageSource fall = new DamageSource("fall").setDamageBypassesArmor();
    public static DamageSource outOfWorld = new DamageSource("outOfWorld")
        .setDamageBypassesArmor()
        .setDamageAllowedInCreativeMode();
    public static DamageSource generic = new DamageSource("generic").setDamageBypassesArmor();
    public static DamageSource magic = new DamageSource("magic").setDamageBypassesArmor().setMagicDamage();
    public static DamageSource wither = new DamageSource("wither").setDamageBypassesArmor();
    public static DamageSource anvil = new DamageSource("anvil");
    public static DamageSource fallingBlock = new DamageSource("fallingBlock");
    private boolean isUnblockable;
    private boolean isDamageAllowedInCreativeMode;
    private boolean damageIsAbsolute;
    private float hungerDamage = 0.3F;
    private boolean fireDamage;
    private boolean projectile;
    private boolean difficultyScaled;
    private boolean magicDamage;
    private boolean explosion;
    public String damageType;

    public static DamageSource causeMobDamage(EntityLivingBase par0) {
        return new EntityDamageSource("mob", par0);
    }

    public static DamageSource causePlayerDamage(EntityPlayer par0) {
        return new EntityDamageSource("player", par0);
    }

    public static DamageSource causeArrowDamage(EntityArrow par0, Entity par1) {
        return new EntityDamageSourceIndirect("arrow", par0, par1).setProjectile();
    }

    public static DamageSource causeFireballDamage(EntityFireball par0, Entity par1) {
        return par1 == null
            ? new EntityDamageSourceIndirect("onFire", par0, par0).setFireDamage().setProjectile()
            : new EntityDamageSourceIndirect("fireball", par0, par1).setFireDamage().setProjectile();
    }

    public static DamageSource causeThrownDamage(Entity par0, Entity par1) {
        return new EntityDamageSourceIndirect("thrown", par0, par1).setProjectile();
    }

    public static DamageSource causeIndirectMagicDamage(Entity par0, Entity par1) {
        return new EntityDamageSourceIndirect("indirectMagic", par0, par1).setDamageBypassesArmor().setMagicDamage();
    }

    public static DamageSource causeThornsDamage(Entity par0) {
        return new EntityDamageSource("thorns", par0).setIsThornsDamage().setMagicDamage();
    }

    public static DamageSource setExplosionSource(Explosion par0) {
        return par0 != null && par0.getExplosivePlacedBy() != null
            ? new EntityDamageSource("explosion.player", par0.getExplosivePlacedBy())
                .setDifficultyScaled()
                .setExplosion()
            : new DamageSource("explosion").setDifficultyScaled().setExplosion();
    }

    public boolean isProjectile() {
        return this.projectile;
    }

    public DamageSource setProjectile() {
        this.projectile = true;
        return this;
    }

    public boolean isExplosion() {
        return this.explosion;
    }

    public DamageSource setExplosion() {
        this.explosion = true;
        return this;
    }

    public boolean isUnblockable() {
        return this.isUnblockable;
    }

    public float getHungerDamage() {
        return this.hungerDamage;
    }

    public boolean canHarmInCreative() {
        return this.isDamageAllowedInCreativeMode;
    }

    public boolean isDamageAbsolute() {
        return this.damageIsAbsolute;
    }

    protected DamageSource(String par0) {
        this.damageType = par0;
    }

    public Entity getSourceOfDamage() {
        return this.getEntity();
    }

    public Entity getEntity() {
        return null;
    }

    protected DamageSource setDamageBypassesArmor() {
        this.isUnblockable = true;
        this.hungerDamage = 0.0F;
        return this;
    }

    protected DamageSource setDamageAllowedInCreativeMode() {
        this.isDamageAllowedInCreativeMode = true;
        return this;
    }

    protected DamageSource setDamageIsAbsolute() {
        this.damageIsAbsolute = true;
        this.hungerDamage = 0.0F;
        return this;
    }

    protected DamageSource setFireDamage() {
        this.fireDamage = true;
        return this;
    }

    public IChatComponent getDeathMessage(EntityLivingBase par0) {
        EntityLivingBase var2 = par0.getAttackingEntity();
        String var3 = "death.attack." + this.damageType;
        String var4 = var3 + ".player";
        return var2 != null && StatCollector.canTranslate(var4)
            ? new ChatComponentTranslation(var4, par0.getDisplayName(), var2.getDisplayName())
            : new ChatComponentTranslation(var3, par0.getDisplayName());
    }

    public boolean isFireDamage() {
        return this.fireDamage;
    }

    public String getDamageType() {
        return this.damageType;
    }

    public DamageSource setDifficultyScaled() {
        this.difficultyScaled = true;
        return this;
    }

    public boolean isDifficultyScaled() {
        return this.difficultyScaled;
    }

    public boolean isMagicDamage() {
        return this.magicDamage;
    }

    public DamageSource setMagicDamage() {
        this.magicDamage = true;
        return this;
    }

    public boolean isCreativePlayer() {
        Entity var1 = this.getEntity();
        return var1 instanceof EntityPlayer && ((EntityPlayer)var1).capabilities.isCreativeMode;
    }
}
