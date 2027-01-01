package com.test.testmod.Health;

import com.test.testmod.Health.WoundTypes.WoundType;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.level.Level;

public class Wound {
    // Bandages and medication will stop immediate effects, like blood loss
    // Severity represents the initial severity of the wound

    public final WoundType woundType;
    public final long timeInflicted;
    public final float severity;
    public final CompoundTag data;

    public Wound(WoundType woundType, long time, float severity) {
        this.woundType = woundType;
        this.timeInflicted = time;
        this.severity = severity;
        this.data = new CompoundTag();
    }

    public Wound(WoundType woundType, long time, float severity, CompoundTag data) {
        this.woundType = woundType;
        this.timeInflicted = time;
        this.severity = severity;
        this.data = data;
    }

    public WoundType getWoundType() {
        return woundType;
    }

    public long getTimeInflicted() {
        return timeInflicted;
    }

    public long getTimeSinceInfliction(Level level) {
        return level.getGameTime() - timeInflicted;
    }

    public float getSeverity() {
        return severity;
    }
}
