package com.test.testmod.health;

public class BodySubstance {
    private final float absorptionRate;
    private final float eliminationRate;
    
    private float stored;
    private float circulating;
    private float eliminated;

    public BodySubstance(float stored, float circulating, float eliminated, float absorptionRate, float eliminationRate) {
        this.stored = stored;
        this.circulating = circulating;
        this.eliminated = eliminated;

        this.absorptionRate = absorptionRate;
        this.eliminationRate = eliminationRate;
    }

    public BodySubstance(float stored, float absorptionRate, float eliminationRate) {
        this.stored = stored;
        this.circulating = 0.0f;
        this.eliminated = 0.0f;

        this.absorptionRate = absorptionRate;
        this.eliminationRate = eliminationRate;
    }

    public float getAbsorptionRate() {
        return absorptionRate;
    }

    public float getEliminationRate() {
        return eliminationRate;
    }

    public float getStored() {
        return stored;
    }

    public float getAbsorbed() {
        return circulating;
    }

    public float getEliminated() {
        return eliminated;
    }

    public void runTick() {
        float storedToCirculating = Math.min(stored, absorptionRate);
        stored -= storedToCirculating;
        circulating += storedToCirculating;

        float circulatingToEliminated = Math.min(circulating, eliminationRate);
        circulating -= circulatingToEliminated;
        eliminated += circulatingToEliminated;
    }
}
