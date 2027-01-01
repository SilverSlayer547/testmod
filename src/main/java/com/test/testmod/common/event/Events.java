package com.test.testmod.common.event;

import com.test.testmod.TestMod;
import com.test.testmod.health.Wound;
import com.test.testmod.health.wound.Bruise;
import com.test.testmod.registration.Attachments;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.monster.Zombie;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingDamageEvent;

@EventBusSubscriber(modid = TestMod.MOD_ID)
public class Events {
    @SubscribeEvent
    public static void entityDamaged(LivingDamageEvent.Post event) {
        if (event.getEntity().level().isClientSide()) return;
        if (!(event.getEntity() instanceof Player player)) return;
        
        Level level = event.getEntity().level();
        Entity damager = event.getSource().getEntity();

        // Zombie damage
        if (damager instanceof Zombie zombie) {
            ItemStack weapon = zombie.getMainHandItem();
            
            // Nothing in hand
            if (weapon.isEmpty()) {
                // 20% chance for wound to be applied
                if (level.getRandom().nextFloat() < 0.2f) {
                    player.getData(Attachments.HEALTH).addWound(new Wound(
                        new Bruise(),
                        level.getGameTime(),
                        2.0f + level.getRandom().nextFloat() // Random severity between 2 and 3
                    ));
                }
                
            }
        }
    }
}
