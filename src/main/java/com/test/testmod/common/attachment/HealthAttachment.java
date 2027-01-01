package com.test.testmod.common.attachment;

import java.util.ArrayList;
import java.util.List;

import com.test.testmod.health.Wound;

public class HealthAttachment {
    public List<Wound> wounds;

    public HealthAttachment() {
        wounds = new ArrayList<>();
    }

    public void addWound(Wound wound) {
        wounds.add(wound);
        System.out.println("New wound!");
    }
}
