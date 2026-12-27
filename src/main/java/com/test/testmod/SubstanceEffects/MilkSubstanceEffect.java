package com.test.testmod.SubstanceEffects;

import com.test.testmod.Abstract.InjectionContext;
import com.test.testmod.Abstract.SubstanceEffect;

import net.minecraft.world.entity.player.Player;

public class MilkSubstanceEffect extends SubstanceEffect {
    private static final float DOSAGE_PER_TICK = 12.5f;
    
    public boolean apply(InjectionContext context) {
        if (!(context.getEntity() instanceof Player)) return false;
        
        Player player = (Player)context.getEntity();
        int newEvents = context.newEvents(DOSAGE_PER_TICK);
        
        for (int i = 0; i < newEvents; i++) {
            player.getFoodData().eat(1, 0.0f);
        }

        return newEvents > 0;
    }
}
