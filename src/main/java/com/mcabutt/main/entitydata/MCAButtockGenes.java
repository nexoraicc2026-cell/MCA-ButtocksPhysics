package com.mcabutt.main.entitydata;

import com.mcabutt.main.MCAButtocks;

/**
 * Registers buttocks GeneTypes with MCA the same way mcabp registers breast genes:
 *   new Genetics.GeneType("ButtockSize") etc.
 *
 * Uses reflection so this project compiles without MCA on the classpath.
 * Call {@link #bootstrap()} during mod common setup.
 */
public final class MCAButtockGenes {

    public static Object SIZE;          // GeneType
    public static Object SEPARATION;
    public static Object HEIGHT;
    public static Object DEPTH;
    public static Object ROTATION;
    public static Object GROWTH;
    public static Object INITIALIZED;

    private static boolean done = false;

    private MCAButtockGenes() {}

    public static void bootstrap() {
        if (done) return;
        done = true;
        try {
            Class<?> geneType = Class.forName("forge.net.conczin.mca.entity.ai.Genetics$GeneType");
            var ctor = geneType.getConstructor(String.class);
            SIZE        = ctor.newInstance("ButtockSize");
            SEPARATION  = ctor.newInstance("ButtockSeparation");
            HEIGHT      = ctor.newInstance("ButtockHeight");
            DEPTH       = ctor.newInstance("ButtockDepth");
            ROTATION    = ctor.newInstance("ButtockRotation");
            GROWTH      = ctor.newInstance("ButtockGrowth");
            INITIALIZED = ctor.newInstance("ButtockInitialized");
            MCAButtocks.LOGGER.info("Registered MCA buttocks genes");
        } catch (Throwable t) {
            MCAButtocks.LOGGER.warn("Could not register buttocks genes (MCA missing?): {}", t.toString());
        }
    }
}
