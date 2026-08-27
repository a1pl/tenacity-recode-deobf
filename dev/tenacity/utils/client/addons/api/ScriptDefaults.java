package dev.tenacity.utils.client.addons.api;

import cc.novoline.Novoline;
// TODO(port): import cc.novoline.gui.button.RoundedButton;  -- not yet ported from novoline/
// TODO(port): import cc.novoline.gui.screen.setting.Setting;  -- not yet ported from novoline/
// TODO(port): import cc.novoline.gui.screen.setting.SettingType;  -- not yet ported from novoline/
import cc.novoline.modules.AbstractModule;
import cc.novoline.modules.EnumModuleType;
import cc.novoline.modules.ModuleManager;
import dev.tenacity.utils.client.addons.api.objects.*;
import dev.tenacity.utils.client.addons.api.objects.Vec3;
import dev.tenacity.utils.client.addons.api.packets.PacketHandler;
import dev.tenacity.utils.client.addons.api.packets.clientbound.SPacket;
import dev.tenacity.utils.client.addons.api.packets.serverbound.CPacket;
import cc.novoline.utils.RenderUtils;
import cc.novoline.utils.RotationUtil;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.*;
import net.minecraft.client.gui.inventory.GuiContainerCreative;
import net.minecraft.client.gui.inventory.GuiInventory;
import net.minecraft.client.network.NetworkPlayerInfo;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.GLAllocation;
import net.minecraft.client.renderer.RenderGlobal;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.resources.ResourcePackRepository;
import net.minecraft.client.settings.KeyBinding;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.inventory.ContainerChest;
import net.minecraft.inventory.IInventory;
import net.minecraft.network.EnumConnectionState;
import net.minecraft.network.EnumPacketDirection;
import net.minecraft.network.Packet;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import net.minecraft.scoreboard.Team;
import net.minecraft.util.*;
import net.minecraft.world.ChunkCoordIntPair;
import org.lwjglx.input.Keyboard;
import org.lwjglx.input.Mouse;
import org.lwjglx.opengl.Display;
import org.lwjgl.opengl.GL11;
import org.lwjglx.util.glu.GLU;

import java.io.File;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import java.util.*;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * Base class every compiled script extends. Scripts implement no required interface - hook
 * methods ({@code onEnable}, {@code onChat}, {@code onPreMotion}, etc, see {@link ScriptModule})
 * are found and invoked purely by reflection, matching Raven's design. This class is the entire
 * API surface visible to script source: everything a script can call lives in one of the nested
 * static classes below.
 */
@SuppressWarnings("unused")
public class ScriptDefaults {

    private static ExecutorService cachedExecutor;
    private static final Minecraft mc = Minecraft.getMinecraft();

    public static class client {

        public static boolean allowFlying() {
            return mc.thePlayer.capabilities.isAllowFlying();
        }

        public static void removePotionEffect(int id) {
            if (mc.thePlayer == null) {
                return;
            }
            mc.thePlayer.removePotionEffectClient(id);
        }

        public static void addEnemy(String username) {
            Novoline.getInstance().getPlayerManager().setType(username, cc.novoline.modules.PlayerManager.EnumPlayerType.TARGET);
        }

        public static void removeEnemy(String username) {
            Novoline.getInstance().getPlayerManager().removeType(username, cc.novoline.modules.PlayerManager.EnumPlayerType.TARGET);
        }

        public static void addFriend(String username) {
            Novoline.getInstance().getPlayerManager().setType(username, cc.novoline.modules.PlayerManager.EnumPlayerType.FRIEND);
        }

        public static void removeFriend(String username) {
            Novoline.getInstance().getPlayerManager().removeType(username, cc.novoline.modules.PlayerManager.EnumPlayerType.FRIEND);
        }

        public static boolean isFriend(String username) {
            return Novoline.getInstance().getPlayerManager().hasType(username, cc.novoline.modules.PlayerManager.EnumPlayerType.FRIEND);
        }

        public static boolean isEnemy(String username) {
            return Novoline.getInstance().getPlayerManager().hasType(username, cc.novoline.modules.PlayerManager.EnumPlayerType.TARGET);
        }

        public static void async(final Runnable method) {
            if (cachedExecutor == null) {
                cachedExecutor = Executors.newCachedThreadPool();
            }
            cachedExecutor.execute(method);
        }

        public static int getFPS() {
            return mc.getDebugFPS();
        }

        public static void chat(String message) {
            mc.thePlayer.sendChatMessage(message);
        }

        public static void print(String string) {
            DebugUtil.log(string);
        }

        public static void print(Object object) {
            DebugUtil.log(String.valueOf(object));
        }

        public static void print(Message component) {
            mc.thePlayer.addChatComponentMessage(component.component);
        }

        public static void setTimer(float timer) {
            mc.timer.timerSpeed = timer;
        }

        public static boolean isCreative() {
            return mc.thePlayer.capabilities.isCreative();
        }

        @SuppressWarnings({"unchecked", "rawtypes"})
        public static void processPacket(SPacket packet) {
            ((Packet) packet.packet).processPacket(mc.getNetHandler());
        }

        public static void processPacketNoEvent(SPacket packet) {
            processPacket(packet);
        }

        public static String getTitle() {
            return "";
        }

        public static String getSubTitle() {
            return "";
        }

        public static String getRecordPlaying() {
            return mc.ingameGUI.getRecordPlaying();
        }

        public static boolean isFlying() {
            return mc.thePlayer.capabilities.isFlying();
        }

        public static void attack(Entity entity) {
            mc.playerController.attackEntity(mc.thePlayer, entity.entity);
            mc.thePlayer.swingItem();
        }

        public static boolean isSinglePlayer() {
            return mc.isSingleplayer();
        }

        public static boolean isSpectator() {
            return mc.thePlayer.isSpectator();
        }

        public static void setFlying(boolean flying) {
            mc.thePlayer.capabilities.setFlying(flying);
        }

        public static void setJump(boolean jump) {
            mc.thePlayer.movementInput.setJump(jump);
        }

        public static void setJumping(boolean jump) {
            mc.thePlayer.setJumping(jump);
        }

        public static void setRenderArmPitch(float pitch) {
            mc.thePlayer.prevRenderArmPitch = pitch;
            mc.thePlayer.renderArmPitch = pitch;
        }

        public static void disconnect() {
            boolean isLocal = mc.isIntegratedServerRunning();
            mc.theWorld.sendQuittingDisconnectingPacket();
            mc.loadWorld(null);
            if (isLocal) {
                mc.displayGuiScreen(new GuiMainMenu());
                return;
            }
            mc.displayGuiScreen(new GuiMultiplayer(new GuiMainMenu()));
        }

        public static float getRenderArmPitch() {
            return mc.thePlayer.renderArmPitch;
        }

        public static void setRenderArmYaw(float yaw) {
            mc.thePlayer.renderArmYaw = yaw;
        }

        public static float getRenderArmYaw() {
            return mc.thePlayer.renderArmYaw;
        }

        public static long getTotalMemory() {
            return Runtime.getRuntime().totalMemory();
        }

        public static long getFreeMemory() {
            return Runtime.getRuntime().freeMemory();
        }

        public static long getMaxMemory() {
            return Runtime.getRuntime().maxMemory();
        }

        public static List<String[]> getResourcePacks() {
            List<String[]> packs = new ArrayList<>();
            if (mc.getResourcePackRepository().getRepositoryEntries() == null || mc.getResourcePackRepository().getRepositoryEntries().isEmpty()) {
                packs.add(new String[]{"Default", ""});
            } else {
                for (ResourcePackRepository.Entry entry : mc.getResourcePackRepository().getRepositoryEntries()) {
                    packs.add(new String[]{entry.getResourcePackName(), entry.getTexturePackDescription()});
                }
            }
            Collections.reverse(packs);
            return packs;
        }

        public static void jump() {
            mc.thePlayer.jump();
        }

        public static boolean allowEditing() {
            if (mc.thePlayer == null || mc.thePlayer.capabilities == null) {
                return false;
            }
            return mc.thePlayer.capabilities.isAllowEdit();
        }

        public static int getItemInUseCount() {
            return mc.thePlayer.getItemInUseCount();
        }

        public static int getItemInUseDuration() {
            return mc.thePlayer.getItemInUseDuration();
        }

        public static void log(final Object obj) {
            Novoline.getLogger().info(String.valueOf(obj));
        }

        public static void setSneaking(boolean sneak) {
            mc.thePlayer.setSneaking(sneak);
        }

        public static void setSneak(boolean sneak) {
            mc.thePlayer.movementInput.setSneak(sneak);
        }

        public static boolean isSneak() {
            return mc.thePlayer.movementInput.sneak();
        }

        public static Entity getPlayer() {
            if (mc == null || mc.thePlayer == null) {
                return null;
            }
            return Entity.convert(mc.thePlayer);
        }

        public static boolean isRiding() {
            return mc.thePlayer.isRiding();
        }

        public static Vec3 getMotion() {
            return new Vec3(mc.thePlayer.motionX, mc.thePlayer.motionY, mc.thePlayer.motionZ);
        }

        public static void sleep(long ms) {
            try {
                Thread.sleep(ms);
            } catch (InterruptedException ignored) {
            }
        }

        public static void ping() {
            mc.thePlayer.playSound("note.pling", 1.0f, 1.0f);
        }

        public static void playSound(String name, float volume, float pitch) {
            mc.thePlayer.playSound(name, volume, pitch);
        }

        public static boolean isMoving() {
            return cc.novoline.utils.MoveUtil.isMoving();
        }

        public static boolean isJump() {
            return mc.thePlayer.movementInput.jump();
        }

        public static float getStrafe() {
            return mc.thePlayer.movementInput.getMoveStrafe();
        }

        public static String getTabHeader() {
            if (mc == null || mc.ingameGUI == null || mc.ingameGUI.getTabList() == null) {
                return "";
            }
            IChatComponent header = mc.ingameGUI.getTabList().getHeader();
            return header != null ? header.getUnformattedText() : "";
        }

        public static String getTabFooter() {
            if (mc == null || mc.ingameGUI == null || mc.ingameGUI.getTabList() == null) {
                return "";
            }
            IChatComponent footer = mc.ingameGUI.getTabList().getFooter();
            return footer != null ? footer.getUnformattedText() : "";
        }

        public static float getForward() {
            return mc.thePlayer.movementInput.getMoveForward();
        }

        public static void closeScreen() {
            if (mc.currentScreen instanceof cc.novoline.gui.screen.dropdown.DropdownGUI) {
                mc.displayGuiScreen(null);
                return;
            }
            mc.thePlayer.closeScreen();
        }

        public static String getScreen() {
            return mc.currentScreen == null ? "" : mc.currentScreen.getClass().getSimpleName();
        }

        public static float[] getRotationsToEntity(Entity entity) {
            if (!(entity.entity instanceof EntityLivingBase)) {
                return new float[]{mc.thePlayer.rotationYaw, mc.thePlayer.rotationPitch};
            }
            return RotationUtil.getAngles((EntityLivingBase) entity.entity);
        }

        public static void sendPacket(CPacket packet) {
            Packet<?> converted = PacketHandler.convertCPacket(packet);
            if (converted == null) {
                return;
            }
            mc.thePlayer.connection.sendPacket(converted);
        }

        public static void sendPacketNoEvent(CPacket packet) {
            Packet<?> converted = PacketHandler.convertCPacket(packet);
            if (converted == null) {
                return;
            }
            mc.thePlayer.connection.sendPacketNoEvent(converted);
        }

        public static boolean inFocus() {
            return mc.inGameHasFocus;
        }

        public static void dropItem(boolean dropStack) {
            mc.thePlayer.dropOneItem(dropStack);
        }

        public static void setMotion(double x, double y, double z) {
            mc.thePlayer.motionX = x;
            mc.thePlayer.motionY = y;
            mc.thePlayer.motionZ = z;
        }

        public static double getJumpHeight() {
            double motionY = 0.42f;
            final PotionEffect effect = mc.thePlayer.getActivePotionEffect(Potion.jump);
            if (effect != null) {
                motionY += (effect.getAmplifier() + 1) * 0.1F;
            }
            return motionY;
        }

        public static void setSpeed(double speed) {
            cc.novoline.utils.MoveUtil.setSpeed(speed);
        }

        public static void setForward(float forward) {
            mc.thePlayer.movementInput.setMoveForward(forward);
        }

        public static void setStrafe(float strafe) {
            mc.thePlayer.movementInput.setMoveStrafe(strafe);
        }

        public static String getServerIP() {
            if (mc.getCurrentServerData() == null || mc.isSingleplayer()) {
                return "";
            }
            return mc.getCurrentServerData().serverIP;
        }

        public static int[] getDisplaySize() {
            final ScaledResolution scaledResolution = new ScaledResolution(mc);
            return new int[]{scaledResolution.getScaledWidth(), scaledResolution.getScaledHeight(), scaledResolution.getScaleFactor()};
        }

        public static float getServerDirection(PlayerState state) {
            return state.yaw;
        }

        public static Object[] raycastBlock(final double distance) {
            return raycastBlock(distance, mc.thePlayer.rotationYaw, mc.thePlayer.rotationPitch);
        }

        public static Object[] raycastBlock(final double distance, final float yaw, final float pitch) {
            final net.minecraft.util.Vec3 eyeVec = mc.thePlayer.getPositionEyes(1.0f);
            final net.minecraft.util.Vec3 lookVec = RotationUtil.getVectorForRotation(pitch, yaw);
            final net.minecraft.util.Vec3 sumVec = eyeVec.addVector(lookVec.xCoord * distance, lookVec.yCoord * distance, lookVec.zCoord * distance);
            final MovingObjectPosition mop = mc.theWorld.rayTraceBlocks(eyeVec, sumVec, false, false, false);
            if (mop == null || mop.typeOfHit != MovingObjectPosition.MovingObjectType.BLOCK) {
                return null;
            }
            Vec3 pos = new Vec3(mop.getBlockPos());
            final Vec3 offset = new Vec3(mop.hitVec.xCoord - pos.x, mop.hitVec.yCoord - pos.y, mop.hitVec.zCoord - pos.z);
            return new Object[]{pos, offset, mop.facing.name()};
        }

        public static Object[] raycastEntity(final double distance) {
            return raycastEntity(distance, mc.thePlayer.rotationYaw, mc.thePlayer.rotationPitch);
        }

        public static Object[] raycastEntity(final double distance, final float yaw, final float pitch) {
            net.minecraft.entity.Entity pointedEntity = null;
            MovingObjectPosition mop = mc.thePlayer.rayTrace(distance, 1.0f);
            final net.minecraft.util.Vec3 eyeVec = mc.thePlayer.getPositionEyes(1.0f);
            final net.minecraft.util.Vec3 lookVec = RotationUtil.getVectorForRotation(pitch, yaw);
            final net.minecraft.util.Vec3 vec32 = eyeVec.addVector(lookVec.xCoord * distance, lookVec.yCoord * distance, lookVec.zCoord * distance);
            net.minecraft.util.Vec3 vec33 = null;
            final List<net.minecraft.entity.Entity> list = mc.theWorld.getEntitiesWithinAABBExcludingEntity(mc.getRenderViewEntity(),
                    mc.getRenderViewEntity().getEntityBoundingBox().addCoord(lookVec.xCoord * distance, lookVec.yCoord * distance, lookVec.zCoord * distance).expand(1.0, 1.0, 1.0));
            double d2 = distance;
            for (net.minecraft.entity.Entity entity : list) {
                if (entity instanceof EntityLivingBase && entity.canBeCollidedWith()) {
                    if (((EntityLivingBase) entity).deathTime == 0) {
                        final float cbs = entity.getCollisionBorderSize();
                        final AxisAlignedBB axisalignedbb = entity.getEntityBoundingBox().expand(cbs, cbs, cbs);
                        final MovingObjectPosition movingobjectposition = axisalignedbb.calculateIntercept(eyeVec, vec32);
                        if (axisalignedbb.isVecInside(eyeVec)) {
                            if (0.0 < d2 || d2 == 0.0) {
                                pointedEntity = entity;
                                vec33 = movingobjectposition == null ? eyeVec : movingobjectposition.hitVec;
                                d2 = 0.0;
                            }
                        } else if (movingobjectposition != null) {
                            final double d3 = eyeVec.distanceTo(movingobjectposition.hitVec);
                            if (d3 < d2 || d2 == 0.0) {
                                pointedEntity = entity;
                                vec33 = movingobjectposition.hitVec;
                                d2 = d3;
                            }
                        }
                    }
                }
            }
            if (pointedEntity != null && (d2 < distance || mop == null)) {
                mop = new MovingObjectPosition(pointedEntity, vec33);
                final Vec3 offset = new Vec3(mop.hitVec.xCoord - pointedEntity.posX, mop.hitVec.yCoord - pointedEntity.posY, mop.hitVec.zCoord - pointedEntity.posZ);
                return new Object[]{new Entity(mop.entityHit), offset, eyeVec.squareDistanceTo(mop.hitVec)};
            }
            return null;
        }

        public static boolean placeBlock(Vec3 targetPos, String side, Vec3 hitVec) {
            return mc.playerController.onPlayerRightClick(mc.thePlayer, mc.theWorld, mc.thePlayer.getHeldItem(), Vec3.getBlockPos(targetPos), EnumFacing.valueOf(side), Vec3.getVec3(hitVec));
        }

        public static float[] getRotationsToBlock(Vec3 position) {
            return RotationUtil.getAngles(new BlockPos(position.x, position.y, position.z));
        }

        public static void setSprinting(boolean sprinting) {
            mc.thePlayer.setSprinting(sprinting);
        }

        public static void swing() {
            mc.thePlayer.swingItem();
        }

        public static long time() {
            return System.currentTimeMillis();
        }
    }

    public static class world {

        public static boolean hasWorld() {
            return mc.theWorld != null;
        }

        public static void tickEntity(Entity entity) {
            final net.minecraft.entity.Entity entityIn = entity.entity;

            entityIn.lastTickPosX = entityIn.posX;
            entityIn.lastTickPosY = entityIn.posY;
            entityIn.lastTickPosZ = entityIn.posZ;
            entityIn.prevRotationYaw = entityIn.rotationYaw;
            entityIn.prevRotationPitch = entityIn.rotationPitch;
            entityIn.ticksExisted++;
            if (entityIn.ridingEntity != null) {
                entityIn.updateRidden();
            } else {
                entityIn.onUpdate();
            }

            if (Double.isNaN(entityIn.posX) || Double.isInfinite(entityIn.posX)) {
                entityIn.posX = entityIn.lastTickPosX;
            }
            if (Double.isNaN(entityIn.posY) || Double.isInfinite(entityIn.posY)) {
                entityIn.posY = entityIn.lastTickPosY;
            }
            if (Double.isNaN(entityIn.posZ) || Double.isInfinite(entityIn.posZ)) {
                entityIn.posZ = entityIn.lastTickPosZ;
            }
            if (Double.isNaN((double) entityIn.rotationPitch) || Double.isInfinite((double) entityIn.rotationPitch)) {
                entityIn.rotationPitch = entityIn.prevRotationPitch;
            }
            if (Double.isNaN((double) entityIn.rotationYaw) || Double.isInfinite((double) entityIn.rotationYaw)) {
                entityIn.rotationYaw = entityIn.prevRotationYaw;
            }
        }

        public static Block getBlockAt(int x, int y, int z) {
            IBlockState state = mc.theWorld.getBlockState(new BlockPos(x, y, z));
            return new Block(state, new BlockPos(x, y, z));
        }

        public static Block getBlockAt(Vec3 pos) {
            return getBlockAt((int) pos.x, (int) pos.y, (int) pos.z);
        }

        public static boolean isAir(int x, int y, int z) {
            return mc.theWorld.isAirBlock(new BlockPos(x, y, z));
        }

        public static boolean isAir(double x, double y, double z) {
            return mc.theWorld.isAirBlock(new BlockPos(x, y, z));
        }

        public static String getDimension() {
            if (mc.theWorld == null) {
                return "";
            }
            return mc.theWorld.provider.getDimensionName();
        }

        public static List<Entity> getEntities() {
            List<Entity> entities = new ArrayList<>();
            if (mc.theWorld == null) {
                return entities;
            }
            for (net.minecraft.entity.Entity entity : mc.theWorld.getLoadedEntityList()) {
                entities.add(Entity.convert(entity));
            }
            return entities;
        }

        public static Entity getEntityById(int entityId) {
            if (mc.theWorld == null) {
                return null;
            }
            return Entity.convert(mc.theWorld.getEntityByID(entityId));
        }

        public static List<NetworkPlayer> getNetworkPlayers() {
            List<NetworkPlayer> entities = new ArrayList<>();
            if (mc.getNetHandler() == null) {
                return entities;
            }
            for (NetworkPlayerInfo networkPlayerInfo : mc.getNetHandler().getPlayerInfoMap()) {
                entities.add(NetworkPlayer.convert(networkPlayerInfo));
            }
            return entities;
        }

        public static List<Entity> getPlayerEntities() {
            List<Entity> entities = new ArrayList<>();
            if (mc.theWorld == null) {
                return entities;
            }
            for (net.minecraft.entity.Entity entity : mc.theWorld.getPlayerEntities()) {
                entities.add(Entity.convert(entity));
            }
            return entities;
        }

        public static List<String> getScoreboard() {
            if (mc.theWorld == null || mc.theWorld.getScoreboard() == null) {
                return null;
            }
            return null;
        }

        public static Map<String, List<String>> getTeams() {
            Map<String, List<String>> teams = new HashMap<>();
            if (mc.theWorld == null) {
                return teams;
            }
            for (Team team : mc.theWorld.getScoreboard().getTeams()) {
                List<String> members = new ArrayList<>(team.getMembershipCollection());
                teams.put(team.getRegisteredName(), members);
            }
            return teams;
        }

        public static List<TileEntity> getTileEntities() {
            List<TileEntity> tileEntities = new ArrayList<>();
            if (mc.theWorld == null) {
                return tileEntities;
            }
            for (net.minecraft.tileentity.TileEntity entity : mc.theWorld.getLoadedTileEntityList()) {
                tileEntities.add(new TileEntity(entity));
            }
            return tileEntities;
        }
    }

    public static class extra {

        public static boolean isDiagonal() {
            float yaw = ((mc.thePlayer.rotationYaw % 360) + 360) % 360;
            yaw = yaw > 180 ? yaw - 360 : yaw;
            return Math.abs(yaw) < 170 && Math.abs(yaw) > 10 && !(Math.abs(yaw) > 80 && Math.abs(yaw) < 100);
        }
    }

    /**
     * The novoline.* script namespace - controls real Novoline modules by name. Unlike Raven's
     * myau.* (which drove Myau via chat commands since it had no direct API access), this talks
     * directly to Novoline's own ModuleManager, since scripts run inside this same client.
     */
    public static class novoline {

        public static boolean isEnabled(final String name) {
            AbstractModule module = Novoline.getInstance().getModuleManager().getByNameIgnoreCase(name);
            return module != null && module.isEnabled();
        }

        public static void toggle(final String name) {
            AbstractModule module = Novoline.getInstance().getModuleManager().getByNameIgnoreCase(name);
            if (module != null) {
                module.toggle();
            }
        }

        public static void setEnabled(final String name, final boolean state) {
            AbstractModule module = Novoline.getInstance().getModuleManager().getByNameIgnoreCase(name);
            if (module != null) {
                module.setEnabled(state);
            }
        }

        public static boolean isDiagonal() {
            return extra.isDiagonal();
        }
    }

    public static class modules {

        private final String superName;

        public modules(String superName) {
            this.superName = superName;
        }

        public void enable(String moduleName) {
            AbstractModule module = Novoline.getInstance().getModuleManager().getByNameIgnoreCase(moduleName);
            if (module != null) module.setEnabled(true);
        }

        public void disable(String moduleName) {
            AbstractModule module = Novoline.getInstance().getModuleManager().getByNameIgnoreCase(moduleName);
            if (module != null) module.setEnabled(false);
        }

        public boolean isEnabled(String moduleName) {
            AbstractModule module = Novoline.getInstance().getModuleManager().getByNameIgnoreCase(moduleName);
            return module != null && module.isEnabled();
        }

        public Map<String, List<String>> getCategories() {
            Map<String, List<String>> categories = new HashMap<>();
            for (EnumModuleType type : EnumModuleType.values()) {
                List<String> names = new ArrayList<>();
                for (AbstractModule module : Novoline.getInstance().getModuleManager().getModuleListByCategory(type)) {
                    names.add(module.getName());
                }
                categories.put(type.name(), names);
            }
            return categories;
        }

        public boolean isHidden(String moduleName) {
            AbstractModule module = Novoline.getInstance().getModuleManager().getByNameIgnoreCase(moduleName);
            return module != null && module.isHidden();
        }

        public void setCategory(dev.tenacity.module.Category category) {
            // Script "modules" don't participate in category assignment the way Raven's did -
            // a script is registered under EnumModuleType.SCRIPTS at load time (see ScriptModule).
        }

        public void registerButton(String name, Runnable action) {
            ScriptModule module = ScriptManager.getInstance().getModuleFor(this.superName);
            if (module == null) return;
            cc.novoline.gui.screen.setting.Manager.put(new Setting(name, name, SettingType.BUTTON, module, action));
        }
    }

    public static class gl {

        public static void alpha(boolean alpha) {
            if (alpha) GlStateManager.enableAlpha(); else GlStateManager.disableAlpha();
        }

        public static void begin(int mode) {
            GL11.glBegin(mode);
        }

        public static void blend(boolean blend) {
            if (blend) GlStateManager.enableBlend(); else GlStateManager.disableBlend();
        }

        public static void color(float r, float g, float b, float a) {
            GlStateManager.color(r, g, b, a);
        }

        public static void cull(boolean cull) {
            if (cull) GlStateManager.enableCull(); else GlStateManager.disableCull();
        }

        public static void depth(boolean depth) {
            if (depth) GlStateManager.enableDepth(); else GlStateManager.disableDepth();
        }

        public static void depthMask(boolean depthMask) {
            GlStateManager.depthMask(depthMask);
        }

        public static void disable(int cap) {
            GL11.glDisable(cap);
        }

        public static void disableItemLighting() {
            RenderHelper.disableStandardItemLighting();
        }

        public static void enable(int cap) {
            GL11.glEnable(cap);
        }

        public static void enableItemLighting(boolean gui) {
            if (gui) RenderHelper.enableGUIStandardItemLighting(); else RenderHelper.enableStandardItemLighting();
        }

        public static void end() {
            GL11.glEnd();
        }

        public static void lighting(boolean lighting) {
            if (lighting) GlStateManager.enableLighting(); else GlStateManager.disableLighting();
        }

        public static void lineSmooth(boolean lineSmooth) {
            setGLEnable(GL11.GL_LINE_SMOOTH, lineSmooth);
        }

        public static void lineWidth(float width) {
            GL11.glLineWidth(width);
        }

        public static void normal(float x, float y, float z) {
            GL11.glNormal3f(x, y, z);
        }

        public static void pop() {
            GL11.glPopMatrix();
        }

        public static void push() {
            GL11.glPushMatrix();
        }

        public static void rotate(float angle, float x, float y, float z) {
            GL11.glRotatef(angle, x, y, z);
        }

        public static void scale(float x, float y, float z) {
            GL11.glScalef(x, y, z);
        }

        public static void scissor(int x, int y, int width, int height) {
            GL11.glScissor(x, y, width, height);
        }

        public static void scissor(boolean scissor) {
            setGLEnable(GL11.GL_SCISSOR_TEST, scissor);
        }

        public static void texture2d(boolean texture2d) {
            if (texture2d) GlStateManager.enableTexture2D(); else GlStateManager.disableTexture2D();
        }

        public static void translate(float x, float y, float z) {
            GL11.glTranslatef(x, y, z);
        }

        public static void vertex2(float x, float y) {
            GL11.glVertex2f(x, y);
        }

        public static void vertex3(float x, float y, float z) {
            GL11.glVertex3f(x, y, z);
        }

        private static void setGLEnable(int cap, boolean enable) {
            if (enable) GL11.glEnable(cap); else GL11.glDisable(cap);
        }
    }

    public static class config {

        private static final String CONFIG_DIR = mc.mcDataDir + File.separator + "Tenacity" + File.separator + "script_config.txt";
        private static final String SEPARATOR = ":";
        private static final String SEPARATOR_FULL = SEPARATOR + " ";

        private static void ensureConfigFileExists() throws java.io.IOException {
            final java.nio.file.Path configPath = java.nio.file.Paths.get(CONFIG_DIR);
            if (java.nio.file.Files.notExists(configPath)) {
                java.nio.file.Files.createDirectories(configPath.getParent());
                java.nio.file.Files.createFile(configPath);
            }
        }

        public static boolean set(String key, final String value) {
            if (key == null || key.isEmpty()) {
                return false;
            }
            key = key.replace(SEPARATOR, "");
            final String entry = key + SEPARATOR_FULL + value;
            try {
                ensureConfigFileExists();
                final java.nio.file.Path configPath = new File(CONFIG_DIR).toPath();
                final List<String> lines = new ArrayList<>(java.nio.file.Files.readAllLines(configPath));
                boolean keyExists = false;
                for (int i = 0; i < lines.size(); ++i) {
                    final String line = lines.get(i);
                    if (line.startsWith(key + SEPARATOR_FULL)) {
                        lines.set(i, entry);
                        keyExists = true;
                        break;
                    }
                }
                if (!keyExists) {
                    lines.add(entry);
                }
                java.nio.file.Files.write(configPath, lines);
                return true;
            } catch (java.io.IOException ex) {
                return false;
            }
        }

        public static String get(final String key) {
            if (key == null || key.isEmpty()) {
                return null;
            }
            try {
                ensureConfigFileExists();
                final java.nio.file.Path configPath = new File(CONFIG_DIR).toPath();
                final List<String> lines = java.nio.file.Files.readAllLines(configPath);
                for (final String line : lines) {
                    if (line.startsWith(key + SEPARATOR_FULL)) {
                        return line.substring((key + SEPARATOR_FULL).length());
                    }
                }
            } catch (java.io.IOException ignored) {
            }
            return null;
        }
    }

    public static class render {

        private static final IntBuffer VIEWPORT = GLAllocation.createDirectIntBuffer(16);
        private static final FloatBuffer MODELVIEW = GLAllocation.createDirectFloatBuffer(16);
        private static final FloatBuffer PROJECTION = GLAllocation.createDirectFloatBuffer(16);
        private static final FloatBuffer SCREEN_COORDS = GLAllocation.createDirectFloatBuffer(3);

        public static void block(Vec3 position, int color, boolean outline, boolean shade) {
            BlockPos pos = new BlockPos(position.x, position.y, position.z);
            if (outline) {
                RenderUtils.drawOutlinedBoundingBox(net.minecraft.util.AxisAlignedBB.fromBounds(pos.getX(), pos.getY(), pos.getZ(), pos.getX() + 1, pos.getY() + 1, pos.getZ() + 1));
            }
            if (shade) {
                RenderUtils.drawSolidBlockESP(pos, color);
            }
        }

        public static void block(int x, int y, int z, int color, boolean outline, boolean shade) {
            block(new Vec3(x, y, z), color, outline, shade);
        }

        public static void entity(Entity en, int color, float partialTicks, boolean outline, boolean shade) {
            net.minecraft.entity.Entity e = en.entity;
            double x = e.lastTickPosX + (e.posX - e.lastTickPosX) * partialTicks - mc.getRenderManager().viewerPosX;
            double y = e.lastTickPosY + (e.posY - e.lastTickPosY) * partialTicks - mc.getRenderManager().viewerPosY;
            double z = e.lastTickPosZ + (e.posZ - e.lastTickPosZ) * partialTicks - mc.getRenderManager().viewerPosZ;
            AxisAlignedBB bbox = e.getEntityBoundingBox().expand(0.1, 0.1, 0.1);
            AxisAlignedBB axis = new AxisAlignedBB(bbox.minX - e.posX + x, bbox.minY - e.posY + y, bbox.minZ - e.posZ + z, bbox.maxX - e.posX + x, bbox.maxY - e.posY + y, bbox.maxZ - e.posZ + z);
            GL11.glPushMatrix();
            GL11.glBlendFunc(770, 771);
            GL11.glEnable(3042);
            GL11.glDisable(3553);
            GL11.glDisable(2929);
            GL11.glDepthMask(false);
            GL11.glLineWidth(2.0f);
            float a = (color >> 24 & 0xFF) / 255.0f;
            float r = (color >> 16 & 0xFF) / 255.0f;
            float g = (color >> 8 & 0xFF) / 255.0f;
            float b = (color & 0xFF) / 255.0f;
            GL11.glColor4f(r, g, b, a);
            if (outline) {
                RenderUtils.drawOutlinedBoundingBox(axis);
            }
            if (shade) {
                RenderUtils.drawFilledBox(axis);
            }
            GL11.glEnable(3553);
            GL11.glEnable(2929);
            GL11.glDepthMask(true);
            GL11.glDisable(3042);
            GL11.glPopMatrix();
        }

        public static void entityGui(Entity en, int x, int y, float mouseX, float mouseY, int scale) {
            if (!en.isLiving) {
                return;
            }
            GL11.glPushMatrix();
            GuiInventory.drawEntityOnScreen(x, y, scale, mouseX, mouseY, (EntityLivingBase) en.entity);
            GL11.glPopMatrix();
        }

        public static void resetEquippedProgress() {
            mc.getItemRenderer().resetEquippedProgress();
        }

        public static void tracer(Entity entity, float lineWidth, int color, float partialTicks) {
            java.awt.Color awtColor = new java.awt.Color(color, true);
            GlStateManager.color(awtColor.getRed() / 255f, awtColor.getGreen() / 255f, awtColor.getBlue() / 255f, awtColor.getAlpha() / 255f);
            GL11.glLineWidth(lineWidth);
        }

        public static void showGui() {
            mc.displayGuiScreen(new EmptyGuiScreen());
        }

        private static class EmptyGuiScreen extends GuiScreen {
        }

        public static void item(dev.tenacity.utils.client.addons.api.objects.ItemStack item, float x, float y, float scale) {
            mc.entityRenderer.setupOverlayRendering();
            GlStateManager.pushMatrix();
            if (scale != 1.0f) {
                GlStateManager.scale(scale, scale, scale);
            }
            RenderHelper.enableGUIStandardItemLighting();
            GlStateManager.disableBlend();
            GlStateManager.translate(x / scale, y / scale, 0);
            mc.getRenderItem().renderItemIntoGUI(item.itemStack, 0, 0);
            GlStateManager.enableBlend();
            RenderHelper.disableStandardItemLighting();
            if (scale != 1.0f) {
                GlStateManager.scale(scale, scale, scale);
            }
            GlStateManager.popMatrix();
        }

        public static void image(Image image, float x, float y, float width, float height) {
            if (image == null || !image.isLoaded()) {
                return;
            }
            if (image.textureId == -1) {
                final DynamicTexture dynamicTexture = new DynamicTexture(image.bufferedImage);
                GL11.glTexParameteri(3553, 10240, 9728);
                dynamicTexture.updateDynamicTexture();
                image.textureId = dynamicTexture.getGlTextureId();
            }
            GlStateManager.pushMatrix();
            GlStateManager.enableTexture2D();
            GlStateManager.bindTexture(image.textureId);
            GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
            GL11.glTexParameteri(3553, 10240, 9728);
            Tessellator tessellator = Tessellator.getInstance();
            WorldRenderer worldrenderer = tessellator.getWorldRenderer();
            worldrenderer.begin(7, DefaultVertexFormats.POSITION_TEX_COLOR);
            worldrenderer.pos(x, y + height, 0.0).tex(0.0, 1.0).color(255, 255, 255, 255).endVertex();
            worldrenderer.pos(x + width, y + height, 0.0).tex(1.0, 1.0).color(255, 255, 255, 255).endVertex();
            worldrenderer.pos(x + width, y, 0.0).tex(1.0, 0.0).color(255, 255, 255, 255).endVertex();
            worldrenderer.pos(x, y, 0.0).tex(0.0, 0.0).color(255, 255, 255, 255).endVertex();
            tessellator.draw();
            GlStateManager.popMatrix();
        }

        public static Vec3 worldToScreen(double x, double y, double z, int scaleFactor, float partialTicks) {
            x -= mc.getRenderManager().viewerPosX;
            y -= mc.getRenderManager().viewerPosY;
            z -= mc.getRenderManager().viewerPosZ;
            GL11.glGetFloat(GL11.GL_MODELVIEW_MATRIX, MODELVIEW);
            GL11.glGetFloat(GL11.GL_PROJECTION_MATRIX, PROJECTION);
            GL11.glGetInteger(GL11.GL_VIEWPORT, VIEWPORT);
            if (GLU.gluProject((float) x, (float) y, (float) z, MODELVIEW, PROJECTION, VIEWPORT, SCREEN_COORDS)) {
                return new Vec3(SCREEN_COORDS.get(0) / scaleFactor, (Display.getHeight() - SCREEN_COORDS.get(1)) / scaleFactor, SCREEN_COORDS.get(2));
            }
            return null;
        }

        public static void roundedRect(float startX, float startY, float endX, float endY, float radius, int color) {
            RenderUtils.drawRoundedRect(startX, startY, Math.abs(endX - startX), Math.abs(endY - startY), radius, color);
        }

        public static void gradientRect(float startX, float startY, float endX, float endY, int leftColor, int rightColor) {
            RenderUtils.drawGradientRectH(startX, startY, endX, endY, leftColor, rightColor);
        }

        public static double[] getRotations() {
            return new double[]{mc.getRenderManager().playerViewY, mc.getRenderManager().playerViewX};
        }

        public static int getFontWidth(String text) {
            return mc.fontRendererObj.getStringWidth(text);
        }

        public static int getFontHeight() {
            return mc.fontRendererObj.FONT_HEIGHT;
        }

        public static Vec3 getPosition() {
            double px = mc.thePlayer.prevPosX + (mc.thePlayer.posX - mc.thePlayer.prevPosX) * mc.timer.renderPartialTicks;
            double py = mc.thePlayer.prevPosY + (mc.thePlayer.posY - mc.thePlayer.prevPosY) * mc.timer.renderPartialTicks;
            double pz = mc.thePlayer.prevPosZ + (mc.thePlayer.posZ - mc.thePlayer.prevPosZ) * mc.timer.renderPartialTicks;
            return new Vec3(px, py, pz);
        }

        public static void text2d(String text, float x, float y, float scale, int color, boolean shadow) {
            GlStateManager.pushMatrix();
            if (scale != 1.0f) {
                GlStateManager.scale(scale, scale, scale);
            }
            GlStateManager.enableBlend();
            GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
            mc.fontRendererObj.drawString(text, x / scale, y / scale, color, shadow);
            GlStateManager.disableBlend();
            if (scale != 1.0f) {
                GlStateManager.scale(1.0f, 1.0f, 1.0f);
            }
            GlStateManager.popMatrix();
        }

        public static void text3d(String text, Vec3 position, float scale, boolean shadow, boolean depth, boolean background, int color) {
            GlStateManager.pushMatrix();
            float partialTicks = mc.timer.renderPartialTicks;
            double px = mc.thePlayer.prevPosX + (mc.thePlayer.posX - mc.thePlayer.prevPosX) * partialTicks;
            double py = mc.thePlayer.prevPosY + (mc.thePlayer.posY - mc.thePlayer.prevPosY) * partialTicks;
            double pz = mc.thePlayer.prevPosZ + (mc.thePlayer.posZ - mc.thePlayer.prevPosZ) * partialTicks;
            GlStateManager.translate((float) position.x - px, (float) position.y - py, (float) position.z - pz);
            GL11.glNormal3f(0.0F, 1.0F, 0.0F);
            GlStateManager.rotate(-mc.getRenderManager().playerViewY, 0.0F, 1.0F, 0.0F);
            GlStateManager.rotate(mc.getRenderManager().playerViewX, 1.0f, 0.0f, 0.0f);
            float f1 = 0.02666667F;
            GlStateManager.scale(-f1, -f1, f1);
            if (depth) {
                GlStateManager.depthMask(false);
                GlStateManager.disableDepth();
            }
            GlStateManager.enableBlend();
            GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
            if (background) {
                GlStateManager.disableTexture2D();
                int width = mc.fontRendererObj.getStringWidth(text);
                Tessellator tessellator = Tessellator.getInstance();
                WorldRenderer worldrenderer = tessellator.getWorldRenderer();
                worldrenderer.begin(7, DefaultVertexFormats.POSITION_COLOR);
                worldrenderer.pos(-1, -1.0, 0.0).color(0.0f, 0.0f, 0.0f, 0.25f).endVertex();
                worldrenderer.pos(-1, 8.0, 0.0).color(0.0f, 0.0f, 0.0f, 0.25f).endVertex();
                worldrenderer.pos(width + 1, 8.0, 0.0).color(0.0f, 0.0f, 0.0f, 0.25f).endVertex();
                worldrenderer.pos(width + 1, -1.0, 0.0).color(0.0f, 0.0f, 0.0f, 0.25f).endVertex();
                tessellator.draw();
                GlStateManager.enableTexture2D();
            }
            if (scale != 1) {
                GlStateManager.scale(scale, scale, scale);
            }
            mc.fontRendererObj.drawString(text, 0, 0, color, shadow);
            if (scale != 1) {
                GlStateManager.scale(1, 1, 1);
            }
            if (depth) {
                GlStateManager.enableDepth();
                GlStateManager.depthMask(true);
            }
            GlStateManager.disableBlend();
            GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
            GlStateManager.popMatrix();
        }

        public static void rect(float startX, float startY, float endX, float endY, final int color) {
            RenderUtils.drawRect(Math.min(startX, endX), Math.min(startY, endY), Math.max(startX, endX), Math.max(startY, endY), color);
        }

        public static void line2D(double startX, double startY, double endX, double endY, float lineWidth, int color) {
            GL11.glPushMatrix();
            GL11.glEnable(GL11.GL_LINE_SMOOTH);
            GL11.glDisable(GL11.GL_TEXTURE_2D);
            GL11.glEnable(GL11.GL_BLEND);
            RenderUtils.glColor(color);
            GL11.glLineWidth(lineWidth);
            GL11.glBegin(GL11.GL_LINES);
            GL11.glVertex2d(startX, startY);
            GL11.glVertex2d(endX, endY);
            GL11.glEnd();
            GL11.glDisable(GL11.GL_BLEND);
            GL11.glEnable(GL11.GL_TEXTURE_2D);
            GL11.glDisable(GL11.GL_LINE_SMOOTH);
            GL11.glPopMatrix();
        }

        public static void line3D(Vec3 pos1, Vec3 pos2, float lineWidth, int color) {
            line3D(pos1.x, pos1.y, pos1.z, pos2.x, pos2.y, pos2.z, lineWidth, color);
        }

        public static void line3D(final double startX, final double startY, final double startZ, double endX, double endY, double endZ, final float lineWidth, final int color) {
            endX -= mc.getRenderManager().viewerPosX;
            endY -= mc.getRenderManager().viewerPosY;
            endZ -= mc.getRenderManager().viewerPosZ;
            final float a = (color >> 24 & 0xFF) / 255.0f;
            final float r = (color >> 16 & 0xFF) / 255.0f;
            final float g = (color >> 8 & 0xFF) / 255.0f;
            final float b = (color & 0xFF) / 255.0f;
            GL11.glPushMatrix();
            GL11.glEnable(3042);
            GL11.glEnable(2848);
            GL11.glDisable(2929);
            GL11.glDisable(3553);
            GL11.glBlendFunc(770, 771);
            GL11.glLineWidth(lineWidth);
            GlStateManager.color(r, g, b, a);
            GL11.glBegin(2);
            GL11.glVertex3d(startX - mc.thePlayer.posX, startY - mc.thePlayer.posY, startZ - mc.thePlayer.posZ);
            GL11.glVertex3d(endX, endY, endZ);
            GL11.glEnd();
            GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
            GL11.glEnable(3553);
            GL11.glEnable(2929);
            GL11.glDisable(2848);
            GL11.glDisable(3042);
            GL11.glPopMatrix();
        }

        public static boolean isInView(Entity en) {
            return RenderUtils.isInViewFrustrum(en.entity);
        }

        public static class blur {
            public static void prepare() {
            }

            public static void apply(final int passes, final float radius) {
            }
        }

        public static class bloom {
            public static void prepare() {
            }

            public static void apply(final int passes, final float radius) {
            }
        }
    }

    public static class inventory {

        public static int getSlot() {
            return mc.thePlayer.inventory.currentItem;
        }

        public static void setSlot(int slot) {
            mc.thePlayer.inventory.currentItem = slot;
        }

        public static void click(int slot, int button, int mode) {
            mc.playerController.windowClick(mc.thePlayer.openContainer.windowId, slot, button, mode, mc.thePlayer);
        }

        public static List<String> getBookContents() {
            return null;
        }

        public static String getChest() {
            if (mc.thePlayer.openContainer instanceof ContainerChest) {
                ContainerChest chest = (ContainerChest) mc.thePlayer.openContainer;
                return chest.getLowerChestInventory().getDisplayName().getUnformattedText();
            }
            return "";
        }

        public static String getContainer() {
            if (mc.currentScreen instanceof GuiContainerCreative) {
                CreativeTabs creativetabs = CreativeTabs.creativeTabArray[((GuiContainerCreative) mc.currentScreen).getSelectedTabIndex()];
                if (creativetabs != null) {
                    return I18n.format(creativetabs.getTranslatedTabLabel());
                }
            }
            return "";
        }

        public static int getSize() {
            return mc.thePlayer.inventory.getSizeInventory();
        }

        public static int getChestSize() {
            if (mc.thePlayer.openContainer instanceof ContainerChest) {
                ContainerChest chest = (ContainerChest) mc.thePlayer.openContainer;
                return chest.getLowerChestInventory().getSizeInventory();
            }
            return -1;
        }

        public static dev.tenacity.utils.client.addons.api.objects.ItemStack getStackInSlot(int slot) {
            return dev.tenacity.utils.client.addons.api.objects.ItemStack.convert(mc.thePlayer.inventory.getStackInSlot(slot));
        }

        public static dev.tenacity.utils.client.addons.api.objects.ItemStack getStackInChestSlot(int slot) {
            if (mc.thePlayer.openContainer instanceof ContainerChest) {
                ContainerChest chest = (ContainerChest) mc.thePlayer.openContainer;
                return dev.tenacity.utils.client.addons.api.objects.ItemStack.convert(chest.getLowerChestInventory().getStackInSlot(slot));
            }
            return null;
        }

        public static void open() {
            KeyBinding inventoryKey = mc.gameSettings.keyBindInventory;
            int originalKeyCode = inventoryKey.getKeyCode();

            if (originalKeyCode == 0) {
                inventoryKey.setKeyCode(13);
                KeyBinding.resetKeyBindingArrayAndHash();
            }

            KeyBinding.setKeyBindState(inventoryKey.getKeyCode(), true);
            KeyBinding.onTick(inventoryKey.getKeyCode());
            KeyBinding.setKeyBindState(inventoryKey.getKeyCode(), false);

            if (originalKeyCode == 0) {
                inventoryKey.setKeyCode(0);
                KeyBinding.resetKeyBindingArrayAndHash();
            }
        }
    }

    public static class keybinds {

        public static int[] getMousePosition() {
            return new int[]{Mouse.getX(), Mouse.getY()};
        }

        public static int getKeyIndex(String key) {
            return Keyboard.getKeyIndex(key);
        }

        public static boolean isMouseDown(int mouseButton) {
            return Mouse.isButtonDown(mouseButton);
        }

        public static boolean isKeyDown(int key) {
            return Keyboard.isKeyDown(key);
        }

        public static int getScroll() {
            return Mouse.getDWheel();
        }
    }

    public static class util {

        public static final String colorSymbol = "§";

        public static String color(String message) {
            return message.replace('&', '§');
        }

        public static String strip(String string) {
            return string.replaceAll("(?i)§[0-9A-FK-OR]", "");
        }

        public static double round(double value, int decimals) {
            double factor = Math.pow(10, decimals);
            return Math.round(value * factor) / factor;
        }

        public static int randomInt(int min, int max) {
            return min + (int) (Math.random() * (max - min + 1));
        }

        public static double randomDouble(double min, double max) {
            return min + Math.random() * (max - min);
        }
    }

    public static class netty {

        public static boolean isPlayingPacket(SPacket packet) {
            return EnumConnectionState.PLAY.getPacketId(EnumPacketDirection.CLIENTBOUND, packet.packet) != null;
        }

        public static boolean isPlayingPacket(CPacket packet) {
            return EnumConnectionState.PLAY.getPacketId(EnumPacketDirection.SERVERBOUND, packet.packet) != null;
        }
    }

    public static class entities {

        public static Entity createFakePlayer(String name) {
            return new Entity(new net.minecraft.client.entity.EntityOtherPlayerMP(mc.theWorld,
                    new com.mojang.authlib.GameProfile(UUID.randomUUID(), name)));
        }
    }

    /**
     * Per-script settings bridge, mirrors Raven's {@code modules(String)} constructor -
     * {@code Script.setCode()} instantiates one of these per script with the script's own name.
     */
    public static final class ScriptModuleSettings extends modules {
        public ScriptModuleSettings(String superName) {
            super(superName);
        }
    }
}
