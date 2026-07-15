package a.core.render.colors;

import java.awt.Color;
import java.util.HashMap;
import java.util.List;
import net.minecraft.client.gui.Gui;

/**
 * Module/effect category GUI renderer.
 * Displays and manages module rects within a scrollable category view.
 */
public class C20 implements C292 {
    
    // ============ POSITION AND SIZE ============
    public float x;
    public float y;
    public float rectWidth;
    public float rectHeight;
    
    // ============ STATE ============
    public C16 currentCat;
    public List<C147> moduleRects;
    private HashMap<C16, C431> scrollControllers;
    private boolean isDraggingScroll;
    public boolean typing;

    // ============ INITIALIZATION ============
    
    @Override
    public void initGui() {
        scrollControllers = new HashMap<>();

        // Create a scroll controller for each category
        for (C16 category : C16.values()) {
            scrollControllers.put(category, new C431());
        }

        // Also add a null category (for modules without a category)
        scrollControllers.put(null, new C431());
    }

    // ============ INPUT HANDLING ============
    
    @Override
    public void keyTyped(char typedChar, int keyCode) {
        // Forward key events to all module rects
        moduleRects.forEach(module -> module.keyTyped(typedChar, keyCode));
    }

    // ============ RENDERING ============
    
    @Override
    public void drawScreen(int mouseX, int mouseY) {
        typing = false;
        
        // Reload modules if requested
        if (C342.reloadModules) {
            initGui();
            C342.reloadModules = false;
            return;
        }
        
        // Get scroll controller for current category
        C431 scrollController = scrollControllers.get(currentCat);
        
        // Auto-scroll if side GUI is not focused
        if (!C359.INSTANCE.getSideGui().isFocused()) {
            scrollController.onScroll(35);
        }
        
        // Layout and render each module rect
        int moduleIndex = 0;
        float leftColumnHeight = 0.0F;
        float rightColumnHeight = 0.0F;
        float scrollBarHeight = rectHeight - 10.0F;
        float scrollOffset = scrollController.getScroll();
        
        for (C147 moduleRect : moduleRects) {
            boolean isRightColumn = moduleIndex % 2 == 1;
            
            // Calculate dimensions and position
            moduleRect.rectWidth = (rectWidth - 130.0F) / 2.0F;
            moduleRect.width = rectWidth;
            moduleRect.height = rectHeight;
            moduleRect.x = x + 100.0F + (isRightColumn ? moduleRect.rectWidth + 10.0F : 0.0F);
            moduleRect.y = (float)(y + 10.0F + (isRightColumn ? rightColumnHeight : leftColumnHeight) 
                + C42.roundToHalf(scrollOffset));
            
            // Render the module
            moduleRect.drawScreen(mouseX, mouseY);
            
            // Track typing state
            if (!typing) {
                typing = moduleRect.typing;
            }
            
            // Update column heights
            if (isRightColumn) {
                rightColumnHeight += moduleRect.rectHeight + 30.0F;
            } else {
                leftColumnHeight += moduleRect.rectHeight + 30.0F;
            }
            
            moduleIndex++;
        }
        
        // Update scroll limits
        float maxScroll = Math.max(0.0F, Math.max(leftColumnHeight, rightColumnHeight) - 100.0F);
        scrollController.setMaxScroll(maxScroll);
        
        // Draw scroll bar
        drawScrollBar(mouseX, mouseY, scrollController, scrollBarHeight);
    }
    
    /**
     * Draws the custom scroll bar for the module list.
     */
    private void drawScrollBar(int mouseX, int mouseY, C431 scrollController, float scrollBarHeight) {
        float maxScroll = scrollController.getMaxScroll();
        float currentScroll = scrollController.getScroll();
        
        // Calculate scroll thumb size and position
        float thumbHeight = scrollBarHeight * (rectHeight / maxScroll);
        thumbHeight = Math.min(rectHeight - 10.0F, thumbHeight);
        float thumbY = -currentScroll / maxScroll * (scrollBarHeight - thumbHeight);
        
        // Check if mouse is hovering over the scroll thumb
        boolean isHoveringThumb = C424.isHovering(
            x + rectWidth - 10.0F, 
            y + 5.0F + thumbY, 
            5.0F, 
            thumbHeight, 
            mouseX, 
            mouseY
        );
        
        // Draw scroll bar background
        C438.drawRound(
            x + rectWidth - 10.0F, 
            y + 5.0F, 
            5.0F, 
            scrollBarHeight, 
            2.0F, 
            new Color(32, 32, 32)
        );
        
        // Draw scroll thumb
        Color thumbColor = new Color(41, 43, 47);
        if (isHoveringThumb || isDraggingScroll) {
            thumbColor = C132.brighter(thumbColor, 0.8F);
        }
        C438.drawRound(
            x + rectWidth - 10.0F, 
            y + 5.0F + thumbY, 
            5.0F, 
            thumbHeight, 
            2.0F, 
            thumbColor
        );
        
        // Draw decorative dots on scroll bar
        float thumbCenterY = y + 5.0F + thumbY + thumbHeight / 2.0F;
        Color dotColor = new Color(64, 68, 75);
        Gui.drawRect2(x + rectWidth - 9.0F, thumbCenterY - 2.0F, 3.0, 0.5, dotColor.getRGB());
        Gui.drawRect2(x + rectWidth - 9.0F, thumbCenterY - 0.5F, 3.0, 0.5, dotColor.getRGB());
        Gui.drawRect2(x + rectWidth - 9.0F, thumbCenterY + 1.0F, 3.0, 0.5, dotColor.getRGB());
        
        // Handle scroll dragging
        if (isDraggingScroll) {
            float dragProgress = (y + 5.0F - mouseY) / scrollBarHeight;
            scrollController.setRawScroll(Math.max(Math.min(0.0F, maxScroll * dragProgress), -maxScroll));
        }
    }

    /**
     * Draws tooltips for all module rects.
     */
    public void drawTooltips(int mouseX, int mouseY) {
        moduleRects.forEach(module -> module.tooltipObject.drawScreen(mouseX, mouseY));
    }

    // ============ MOUSE EVENTS ============
    
    @Override
    public void mouseClicked(int mouseX, int mouseY, int mouseButton) {
        // Check if scroll thumb was clicked
        C431 scrollController = scrollControllers.get(currentCat);
        float scrollBarHeight = rectHeight - 10.0F;
        float thumbHeight = scrollBarHeight * (rectHeight / scrollController.getMaxScroll());
        thumbHeight = Math.min(rectHeight - 10.0F, thumbHeight);
        float thumbY = -scrollController.getScroll() / scrollController.getMaxScroll() * (scrollBarHeight - thumbHeight);
        
        boolean isHoveringThumb = C424.isHovering(
            x + rectWidth - 10.0F, 
            y + 5.0F + thumbY, 
            5.0F, 
            thumbHeight, 
            mouseX, 
            mouseY
        );
        
        // Start scroll dragging if clicking the thumb
        if (isHoveringThumb && mouseButton == 0) {
            isDraggingScroll = true;
        }
        
        // Forward click to module rects
        moduleRects.forEach(module -> module.mouseClicked(mouseX, mouseY, mouseButton));
    }

    @Override
    public void mouseReleased(int mouseX, int mouseY, int mouseButton) {
        // Stop scroll dragging
        if (isDraggingScroll) {
            isDraggingScroll = false;
        }
        
        // Forward release to module rects
        moduleRects.forEach(module -> module.mouseReleased(mouseX, mouseY, mouseButton));
    }
}