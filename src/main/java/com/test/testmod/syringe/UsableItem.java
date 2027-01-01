package com.test.testmod.syringe;

import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class UsableItem extends Item {
    public UsableItem(Item.Properties props) {
        super(props);
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand usedHand) {
        if (!level.isClientSide()) {
            return InteractionResultHolder.pass(player.getItemInHand(usedHand));
        }
        player.sendSystemMessage(Component.literal("CLICKED!"));
        return InteractionResultHolder.success(player.getItemInHand(usedHand));
    }
}