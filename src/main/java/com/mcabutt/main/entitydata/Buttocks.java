package com.mcabutt.main.entitydata;

/**
 * Runtime data for buttocks appearance / physics on an MCA villager.
 * Mirrors the structure of mcabp's Breasts class.
 *
 * Values are typically driven by MCA Genetics genes that this mod injects.
 */
public final class Buttocks {

    private float size = 1.0f;          // overall scale (0.5 – 2.0)
    private float separation = 0.0f;    // left/right gap
    private float height = 0.0f;        // vertical offset
    private float depth = 0.0f;         // forward projection
    private float rotation = 0.0f;      // tilt
    private boolean physicsEnabled = true;
    private float bounceStrength = 1.0f;
    private float momentum = 0.5f;

    public Buttocks() {}

    // ---------- size ----------
    public float getSize() {
        return size;
    }

    public boolean updateSize(float value) {
        float clamped = clamp(value, 0.3f, 2.5f);
        if (this.size == clamped) return false;
        this.size = clamped;
        return true;
    }

    // ---------- separation ----------
    public float getSeparation() {
        return separation;
    }

    public boolean updateSeparation(float value) {
        float clamped = clamp(value, -0.5f, 0.5f);
        if (this.separation == clamped) return false;
        this.separation = clamped;
        return true;
    }

    // ---------- height ----------
    public float getHeight() {
        return height;
    }

    public boolean updateHeight(float value) {
        float clamped = clamp(value, -0.5f, 0.5f);
        if (this.height == clamped) return false;
        this.height = clamped;
        return true;
    }

    // ---------- depth ----------
    public float getDepth() {
        return depth;
    }

    public boolean updateDepth(float value) {
        float clamped = clamp(value, -0.3f, 1.0f);
        if (this.depth == clamped) return false;
        this.depth = clamped;
        return true;
    }

    // ---------- rotation ----------
    public float getRotation() {
        return rotation;
    }

    public boolean updateRotation(float value) {
        float clamped = clamp(value, -45f, 45f);
        if (this.rotation == clamped) return false;
        this.rotation = clamped;
        return true;
    }

    // ---------- physics ----------
    public boolean isPhysicsEnabled() {
        return physicsEnabled;
    }

    public boolean updatePhysicsEnabled(boolean value) {
        if (this.physicsEnabled == value) return false;
        this.physicsEnabled = value;
        return true;
    }

    public float getBounceStrength() {
        return bounceStrength;
    }

    public boolean updateBounceStrength(float value) {
        float clamped = clamp(value, 0f, 3f);
        if (this.bounceStrength == clamped) return false;
        this.bounceStrength = clamped;
        return true;
    }

    public float getMomentum() {
        return momentum;
    }

    public boolean updateMomentum(float value) {
        float clamped = clamp(value, 0f, 1f);
        if (this.momentum == clamped) return false;
        this.momentum = clamped;
        return true;
    }

    /** Copy values from another instance. */
    public void updateFrom(Buttocks other) {
        this.size = other.size;
        this.separation = other.separation;
        this.height = other.height;
        this.depth = other.depth;
        this.rotation = other.rotation;
        this.physicsEnabled = other.physicsEnabled;
        this.bounceStrength = other.bounceStrength;
        this.momentum = other.momentum;
    }

    private static float clamp(float v, float min, float max) {
        return Math.max(min, Math.min(max, v));
    }
}
