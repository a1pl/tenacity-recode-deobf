package a.core.render.effects;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;
import net.minecraft.client.gui.ScaledResolution;

/**
 * Particle effect renderer that manages and renders floating particles
 * with different sizes (BIG and SMALL) across the screen.
 */
public class C391 implements C387 {
    
    // ============ CONSTANTS ============
    private static final int MAX_SMALL_PARTICLES = 4;
    private static final int MAX_BIG_PARTICLES = 2;
    private static final int MIN_PARTICLES_ON_SCREEN = 6;
    private static final float HORIZONTAL_DRIFT_SPEED = 20.0F;
    private static final float GRAVITY_DIVISOR = 7.0F;
    private static final float TICK_INCREMENT = 0.03F;
    
    // ============ FIELDS ============
    // All available particle types with their dimensions
    private final List<C351> availableParticles = new ArrayList<>();
    
    // Counter: [first=small particles count, second=big particles count]
    private C357<Integer, Integer> particleCounter = C357.of(0, 0);
    
    // Particles currently being rendered on screen
    private final List<C177> activeParticles = new ArrayList<>();
    
    // Particles that have gone off-screen and need removal
    private final List<C177> expiredParticles = new ArrayList<>();
    
    // ============ CONSTRUCTOR ============
    public C391() {
        initializeParticles();
    }
    
    private void initializeParticles() {
        availableParticles.add(new C351(1, C179.of(297, 301)));
        availableParticles.add(new C351(2, C179.of(303, 310)));
        availableParticles.add(new C351(3, C179.of(748, 781)));
        availableParticles.add(new C351(4, C179.of(227, 283)));
        availableParticles.add(new C351(5, C179.of(251, 302)));
        availableParticles.add(new C351(6, C179.of(253, 228)));
        availableParticles.add(new C351(7, C179.of(419, 476)));
        availableParticles.add(new C351(8, C179.of(564, 626)));
    }
    
    // ============ MAIN RENDER METHOD ============
    @Override
    public void render() {
        ScaledResolution resolution = new ScaledResolution(mc);
        
        // Spawn new particles if we don't have enough on screen
        if (activeParticles.size() < MIN_PARTICLES_ON_SCREEN) {
            activeParticles.add(new C177(resolution, selectParticleImage()));
        }
        
        // Sort particles by size (largest first) for proper rendering order
        sortParticlesBySizeDescending();
        
        // Update and render each active particle
        for (C177 particle : activeParticles) {
            updateParticlePosition(particle);
            particle.draw();
            
            // Check if particle has moved off-screen
            if (isParticleOffScreen(particle, resolution)) {
                handleParticleExpiration(particle);
            }
            
            particle.setTicks(particle.getTicks() + TICK_INCREMENT);
        }
        
        // Clean up expired particles
        cleanupExpiredParticles();
    }
    
    // ============ PARTICLE POSITION UPDATES ============
    private void updateParticlePosition(C177 particle) {
        // Horizontal movement: drifts to the left
        float horizontalDrift = particle.getTicks() * HORIZONTAL_DRIFT_SPEED;
        particle.setX(particle.getInitialX() - horizontalDrift);
        
        // Vertical movement: accelerates downward (simulates gravity)
        float verticalFall = particle.getTicks() * (particle.getTicks() * particle.getSpeed() / GRAVITY_DIVISOR);
        particle.setY(particle.getInitialY() + verticalFall);
    }
    
    private boolean isParticleOffScreen(C177 particle, ScaledResolution resolution) {
        float halfWidth = particle.getParticleImage().getDimensions().getFirst().intValue() / 2.0F;
        float halfHeight = particle.getParticleImage().getDimensions().getSecond().intValue() / 2.0F;
        
        return particle.getX() + halfWidth < 0.0F ||          // Left edge
               particle.getY() > resolution.getScaledHeight() || // Bottom edge
               particle.getX() > resolution.getScaledWidth();    // Right edge
    }
    
    // ============ PARTICLE LIFECYCLE MANAGEMENT ============
    private void handleParticleExpiration(C177 particle) {
        expiredParticles.add(particle);
        
        // Update the counter when a particle expires
        if (particle.getParticleImage().getParticleType().equals(C219.BIG)) {
            particleCounter.computeSecond(value -> Math.max(0, value - 1));
        } else {
            particleCounter.computeFirst(value -> Math.max(0, value - 1));
        }
    }
    
    private void cleanupExpiredParticles() {
        if (!expiredParticles.isEmpty()) {
            activeParticles.removeAll(expiredParticles);
            expiredParticles.clear();
        }
    }
    
    private void sortParticlesBySizeDescending() {
        activeParticles.sort(Comparator.<C177>comparingDouble(particle -> {
            C351 particleImage = particle.getParticleImage();
            return particleImage.getDimensions().getFirst() + particleImage.getDimensions().getSecond();
        }).reversed());
    }
    
    // ============ PARTICLE SELECTION ============
    /**
     * Selects a random particle image from the available list,
     * matching the required size (BIG or SMALL).
     */
    private C351 selectParticleImage() {
        C219 requiredSize = determineParticleSize();
        
        List<C351> matchingParticles = availableParticles.stream()
            .filter(particle -> particle.getParticleType().equals(requiredSize))
            .collect(Collectors.toList());
        
        Random random = new Random();
        return matchingParticles.get(random.nextInt(matchingParticles.size()));
    }
    
    /**
     * Determines which size particle to spawn next.
     * Maintains the configured limits for BIG and SMALL particles.
     */
    private C219 determineParticleSize() {
        // If no particles exist, start with a BIG one
        if (particleCounter.getFirst() == 0 && particleCounter.getSecond() == 0) {
            particleCounter.computeSecond(value -> value + 1);
            return C219.BIG;
        }
        
        // Prioritize SMALL particles up to the maximum limit
        if (particleCounter.getFirst() < MAX_SMALL_PARTICLES) {
            particleCounter.computeFirst(value -> value + 1);
            return C219.SMALL;
        }
        
        // Then add BIG particles up to the maximum limit
        if (particleCounter.getSecond() < MAX_BIG_PARTICLES) {
            particleCounter.computeSecond(value -> value + 1);
            return C219.BIG;
        }
        
        // This should never happen if limits are configured correctly
        // Original code threw "pranked gg." - keeping for compatibility but with clearer message
        System.out.println(particleCounter);
        throw new RuntimeException("Particle size limits exceeded - check MAX_SMALL_PARTICLES and MAX_BIG_PARTICLES constants");
    }
}