package com.mcabutt.main;

/**
 * Canonical names for the buttocks-related genes we inject into MCA Genetics.
 * These mirror the naming style used by mcabp for breasts
 * (gene.breastseparation, gene.breastheight, …).
 *
 * Actual GeneType registration must be done via Mixin / reflection against
 * MCA's GeneType registry (package forge.net.conczin.mca.entity.ai).
 */
public final class ButtockGenes {

    public static final String SIZE         = "buttocksize";
    public static final String SEPARATION   = "buttockseparation";
    public static final String HEIGHT       = "buttockheight";
    public static final String DEPTH        = "buttockdepth";
    public static final String ROTATION     = "buttockrotation";
    public static final String GROWTH       = "buttockgrowth";
    public static final String INITIALIZED  = "buttockinitialized";

    private ButtockGenes() {}
}
