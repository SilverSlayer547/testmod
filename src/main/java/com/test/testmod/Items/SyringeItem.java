package com.test.testmod.Items;

import com.test.testmod.TestMod;
import com.test.testmod.Registers.DataComponents;

import net.minecraft.network.chat.Component;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.UseAnim;
import net.minecraft.world.level.Level;

public class SyringeItem extends Item {
    // Time in ticks to inject a full syringe
    public static final Integer MAX_USE_TIME = 100;
    // Color lifted from bundle
    public static final Integer BAR_COLOR = Mth.color(0.4F, 0.4F, 1.0F);

    public SyringeItem(Item.Properties properties) {
        super(properties);
    }

    // Helpers
    public static float getFluidAmount(ItemStack stack) {
        return (float)stack.getOrDefault(DataComponents.FLUID_AMOUNT.get(), 0.0f);
    }

    public static float getFluidCapacity(ItemStack stack) {
        return (float)stack.getOrDefault(DataComponents.FLUID_CAPACITY.get(), 250.0f);
    }

    public static boolean isEmpty(ItemStack stack) {
        return getFluidAmount(stack) <= 0.0f;
    }
    
    public static boolean canInject(ItemStack stack) {
        return !isEmpty(stack);
    }

    protected static float amountRemovedPerTick(ItemStack stack) {
        return getFluidCapacity(stack) / MAX_USE_TIME;
    }

    public static void setAmountClamped(ItemStack stack, float newAmount) {
        stack.set(DataComponents.FLUID_AMOUNT.get(), Mth.clamp(newAmount, 0.0f, getFluidCapacity(stack)));
    }

    // Methods

    @Override
    public Component getName(ItemStack stack) {
        if (isEmpty(stack))
            return Component.translatable("item." + TestMod.MOD_ID + ".empty_syringe");
        else
            return Component.translatable("item." + TestMod.MOD_ID + ".syringe");
    }

    @Override
    public boolean isBarVisible(ItemStack stack) {
        return !isEmpty(stack);
    }

    @Override
    public int getBarColor(ItemStack stack) {
        return BAR_COLOR;
    }

    @Override
    public int getBarWidth(ItemStack stack) {
        return (int)(13 * (getFluidAmount(stack) / getFluidCapacity(stack)));
    }

    @Override
    public int getMaxStackSize(ItemStack stack) {
        if (isEmpty(stack))
            return 64;
        else
            return 1;
    }

    
    
    // Usage methods
    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand usedHand) {
        // Early return if the syringe is empty
        if (!canInject(player.getItemInHand(usedHand))) return InteractionResultHolder.fail(player.getItemInHand(usedHand));

        player.startUsingItem(usedHand);
        return InteractionResultHolder.consume(player.getItemInHand(usedHand));
    }

    @Override
    public int getUseDuration(ItemStack stack, LivingEntity entity) {
        return 72000;
    }

    // TODO: This is temporary until a proper animation is made for every stage
    @Override
    public UseAnim getUseAnimation(ItemStack stack) {
        return UseAnim.BOW;
    }

    @Override
    public void onUseTick(Level level, LivingEntity livingEntity, ItemStack stack, int remainingUseDuration) {
        // Early return so only the server runs this method
        if (level.isClientSide()) return;

        //livingEntity.sendSystemMessage(Component.literal("SHCK!"));
        float amountLeft = getFluidAmount(stack); // If the component doesn't exist, fallback to 0
        setAmountClamped(stack, amountLeft - amountRemovedPerTick(stack));

        livingEntity.sendSystemMessage(Component.literal((amountLeft / getFluidCapacity(stack) * 100.0f) + "%"));

        if (!canInject(stack)) {
            livingEntity.stopUsingItem();
        }
    }
}