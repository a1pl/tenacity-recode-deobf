package a.core.render.effects;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.ScaledResolution;

/**
 * Main GUI screen for the particle/effect system.
 * Handles rendering, animations, and user interactions for the effect overlay.
 */
public class C224 extends GuiScreen {
    
    // ============ FIELDS ============
    
    /**
     * Animation controller pair:
     * - First: controls the main GUI animation (opening/closing)
     * - Second: controls the scaling/zoom animation
     */
    private final C179<C148, C148> animationControllers = C179.of(
        new C43(400, 1.0, 2.0F),   // Main animation: 400 ticks, starts at 1.0, speed 2.0
        new C43(400, 0.4F, 2.0F)   // Scale animation: 400 ticks, starts at 0.4, speed 2.0
    );
    
    /** List of particle/effect renderers */
    private List<C458> effectRenderers;
    
    /** Whether a binding operation is currently in progress (e.g., key binding) */
    public boolean binding;
    
    /** Whether gradient rendering is enabled */
    public static boolean gradient;

    // ============ DRAG HANDLING ============
    
    @Override
    public void onDrag(int mouseX, int mouseY) {
        // Forward drag events to all effect renderers
        for (C458 renderer : effectRenderers) {
            renderer.onDrag(mouseX, mouseY);
        }
        
        // Also forward to side GUI
        C359.INSTANCE.getSideGui().onDrag(mouseX, mouseY);
    }

    // ============ INITIALIZATION ============
    
    @Override
    public void initGui() {
        // Set both animations to play forwards (opening animation)
        animationControllers.use((mainAnim, scaleAnim) -> {
            mainAnim.setDirection(C155.FORWARDS);
            scaleAnim.setDirection(C155.FORWARDS);
        });
        
        // Initialize effect renderers if they don't exist yet
        if (effectRenderers == null) {
            effectRenderers = new ArrayList<>();
            
            // Create a renderer for each available effect type
            for (C16 effectType : C16.values()) {
                effectRenderers.add(new C458(effectType, animationControllers));
            }
        }
        
        // Initialize child components
        C359.INSTANCE.getSideGui().initGui();
        C359.INSTANCE.getSearchBar().initGui();
        
        // Initialize each effect renderer
        for (C458 renderer : effectRenderers) {
            renderer.initGui();
        }
    }

    // ============ KEYBOARD INPUT ============
    
    @Override
    protected void keyTyped(char typedChar, int keyCode) {
        // Handle ESC key (keyCode 1) - close menus/overlays
        if (keyCode == 1 && !binding) {
            // If search bar is focused, clear it and unfocus
            if (C359.INSTANCE.getSearchBar().isFocused()) {
                C359.INSTANCE.getSearchBar().getSearchField().setText("");
                C359.INSTANCE.getSearchBar().getSearchField().setFocused(false);
                return;
            }
            
            // If side GUI is focused, unfocus it
            if (C359.INSTANCE.getSideGui().isFocused()) {
                C359.INSTANCE.getSideGui().setFocused(false);
                return;
            }
            
            // Otherwise, close the entire GUI with animations
            C359.INSTANCE.getSearchBar().getOpenAnimation().setDirection(C155.BACKWARDS);
            animationControllers.use((mainAnim, scaleAnim) -> {
                mainAnim.setDirection(C155.BACKWARDS);
                scaleAnim.setDirection(C155.BACKWARDS);
            });
        }
        
        // Forward key events to all child components
        C359.INSTANCE.getSideGui().keyTyped(typedChar, keyCode);
        C359.INSTANCE.getSearchBar().keyTyped(typedChar, keyCode);
        effectRenderers.forEach(renderer -> renderer.keyTyped(typedChar, keyCode));
    }

    // ============ GUI BEHAVIOR ============
    
    @Override
    public boolean doesGuiPauseGame() {
        return false; // Don't pause the game when this GUI is open
    }

    // ============ RENDERING ============
    
    @Override
    public void drawScreen(int mouseX, int mouseY, float partialTicks) {
        // Update binding state - check if any component is actively typing/editing
        binding = effectRenderers.stream().anyMatch(C458::isTyping)
            || (C359.INSTANCE.getSideGui().isFocused() && C359.INSTANCE.getSideGui().typing)
            || C359.INSTANCE.getSearchBar().isTyping();
        
        // Update walk state if walk module is enabled and not binding
        if (C451.walk.isEnabled() && !binding) {
            C230.updateStates();
        }
        
        // Check if close animation is complete
        if (animationControllers.getSecond().finished(C155.BACKWARDS)) {
            mc.displayGuiScreen(null); // Close the GUI completely
            return;
        }
        
        // Update gradient state from theme or module
        gradient = C429.getCurrentTheme().isGradient() || C451.gradient.isEnabled();
        
        // Determine if we should intercept mouse input (when focused on a text field)
        boolean isInputFocused = C359.INSTANCE.getSideGui().isFocused() 
            || C359.INSTANCE.getSearchBar().isTyping();
        int effectiveMouseX = isInputFocused ? 0 : mouseX;
        int effectiveMouseY = isInputFocused ? 0 : mouseY;
        
        // Set up scaling for the effect rendering
        ScaledResolution resolution = new ScaledResolution(mc);
        float scaleAmount = animationControllers.getSecond().getOutput().floatValue() + 0.6F;
        C333.scaleStart(
            resolution.getScaledWidth() / 2.0F,
            resolution.getScaledHeight() / 2.0F,
            scaleAmount
        );
        
        // Render all effects
        for (C458 renderer : effectRenderers) {
            renderer.drawScreen(effectiveMouseX, effectiveMouseY);
        }
        
        C333.scaleEnd();
        
        // Draw tooltips for effects (outside the scaling)
        effectRenderers.forEach(renderer -> renderer.drawToolTips(effectiveMouseX, effectiveMouseY));
        
        // Render side GUI
        C165 sideGui = C359.INSTANCE.getSideGui();
        sideGui.getOpenAnimation().setDirection(animationControllers.getFirst().getDirection());
        sideGui.drawScreen(mouseX, mouseY);
        
        // Render search bar with alpha animation
        C4 searchBar = C359.INSTANCE.getSearchBar();
        float alpha = animationControllers.getFirst().getOutput().floatValue() 
            * (1.0F - sideGui.getClickAnimation().getOutput().floatValue());
        searchBar.setAlpha(alpha);
        searchBar.drawScreen(effectiveMouseX, effectiveMouseY);
    }

    /**
     * Renders effects with scaling applied.
     * Used for overlay/background effects.
     */
    public void renderEffects() {
        ScaledResolution resolution = new ScaledResolution(mc);
        float scaleAmount = animationControllers.getSecond().getOutput().floatValue() + 0.6F;
        
        C333.scaleStart(
            resolution.getScaledWidth() / 2.0F,
            resolution.getScaledHeight() / 2.0F,
            scaleAmount
        );
        
        for (C458 renderer : effectRenderers) {
            renderer.renderEffects();
        }
        
        C333.scaleEnd();
    }

    // ============ MOUSE INPUT ============
    
    @Override
    protected void mouseClicked(int mouseX, int mouseY, int mouseButton) {
        boolean wasSideGuiFocused = C359.INSTANCE.getSideGui().isFocused();
        
        // Forward click to side GUI and search bar first
        C359.INSTANCE.getSideGui().mouseClicked(mouseX, mouseY, mouseButton);
        C359.INSTANCE.getSearchBar().mouseClicked(mouseX, mouseY, mouseButton);
        
        // Only forward to effect renderers if side GUI wasn't focused
        // (prevents double-clicking issues)
        if (!wasSideGuiFocused) {
            effectRenderers.forEach(renderer -> renderer.mouseClicked(mouseX, mouseY, mouseButton));
        }
    }

    @Override
    protected void mouseReleased(int mouseX, int mouseY, int mouseButton) {
        boolean wasSideGuiFocused = C359.INSTANCE.getSideGui().isFocused();
        
        // Forward release to side GUI and search bar
        C359.INSTANCE.getSideGui().mouseReleased(mouseX, mouseY, mouseButton);
        C359.INSTANCE.getSearchBar().mouseReleased(mouseX, mouseY, mouseButton);
        
        // Only forward to effect renderers if side GUI wasn't focused
        if (!wasSideGuiFocused) {
            effectRenderers.forEach(renderer -> renderer.mouseReleased(mouseX, mouseY, mouseButton));
        }
    }

    // ============ CLEANUP ============
    
    @Override
    public void onGuiClosed() {
        // Restore GUI scale if rescale module is enabled
        if (C451.rescale.isEnabled()) {
            mc.gameSettings.guiScale = C451.prevGuiScale;
        }
    }
}