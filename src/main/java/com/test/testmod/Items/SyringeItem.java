package com.test.testmod.Items;

import java.util.function.Consumer;

import com.test.testmod.SyringeItemExtensions;
import com.test.testmod.SyringeRenderer;
import com.test.testmod.TestMod;
import com.test.testmod.Abstract.Injectable;
import com.test.testmod.Abstract.InjectionAttachment;
import com.test.testmod.Abstract.InjectionContext;
import com.test.testmod.Abstract.SubstanceMixture;
import com.test.testmod.Abstract.SubstanceStack;
import com.test.testmod.Registers.Attachments;
import com.test.testmod.Registers.DataComponents;

import net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer;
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
import net.neoforged.neoforge.client.extensions.common.IClientItemExtensions;

public class SyringeItem extends Item implements Injectable {
    @Override
    public void initializeClient(Consumer<IClientItemExtensions> consumer) {
        consumer.accept(new SyringeItemExtensions());
    }

    // Time in ticks to inject a full syringe
    public static final Integer MAX_USE_TIME = 100;
    // Color lifted from bundle
    public static final Integer BAR_COLOR = Mth.color(0.4F, 0.4F, 1.0F);

    public SyringeItem(Item.Properties properties) {
        super(properties);
    }

    // Helpers
    public static SubstanceMixture getContents(ItemStack stack) {
        return stack.getOrDefault(
            DataComponents.CONTENTS.get(),
            SubstanceMixture.EMPTY
        );
    }

    public static void setContents(ItemStack stack, SubstanceMixture newContents) {
        // Edge-case to empty contents
        if (newContents == null || newContents == SubstanceMixture.EMPTY) {
            stack.remove(DataComponents.CONTENTS.get());
            return;
        }

        stack.set(DataComponents.CONTENTS.get(), newContents);
    }

    public static float getTotalAmount(ItemStack stack) {
        return getContents(stack).getTotalAmount();
    }

    public static float getCapacity(ItemStack stack) {
        return (float)stack.getOrDefault(DataComponents.FLUID_CAPACITY.get(), 250.0f);
    }

    public static boolean isEmpty(ItemStack stack) {
        return getContents(stack).isEmpty();
    }
    
    public static boolean canInject(ItemStack stack) {
        return !isEmpty(stack);
    }

    protected static float amountInjectedPerTick(ItemStack stack) {
        return getCapacity(stack) / MAX_USE_TIME;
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
        return getContents(stack).getColor();
    }

    @Override
    public int getBarWidth(ItemStack stack) {
        return (int)(13 * (getTotalAmount(stack) / getCapacity(stack)));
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

        beginInjection(player);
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

        injectionTick(livingEntity, stack);

        
        livingEntity.sendSystemMessage(Component.literal((getTotalAmount(stack) / getCapacity(stack) * 100.0f) + "%"));
        
        if (!canInject(stack)) {
            livingEntity.stopUsingItem();
            finishInjection(livingEntity);
        }
    }

    public void beginInjection(LivingEntity livingEntity) {
        if (!livingEntity.hasData(Attachments.INJECTION))
            livingEntity.setData(Attachments.INJECTION, new InjectionAttachment());

        livingEntity.getData(Attachments.INJECTION).addSource();
    }

    public void injectionTick(LivingEntity livingEntity, ItemStack stack) {
        if (livingEntity.hasData(Attachments.INJECTION)) {
            float injectionAmount = Math.min(amountInjectedPerTick(stack), getTotalAmount(stack));

            SubstanceMixture injectionDosage = getContents(stack).getProportionalAmount(injectionAmount);
            for (SubstanceStack sStack : injectionDosage.getContents()) {
                InjectionContext context = livingEntity.getData(Attachments.INJECTION).addDosage(livingEntity, sStack);

                sStack.getSubstance().value().applyEffect(context);
            }
            
            setContents(stack, getContents(stack).removeProportional(injectionAmount));
        }
    }

    public void finishInjection(LivingEntity livingEntity) {
        // Make sure it exists first
        if (!livingEntity.hasData(Attachments.INJECTION)) return;
        // If this was the last source, remove the attachment
        if (livingEntity.getData(Attachments.INJECTION).removeSource()) {
            livingEntity.removeData(Attachments.INJECTION);
        }
            
    }

    public ItemStack finishUsingItem(ItemStack stack, Level level, LivingEntity livingEntity) {
        if (level.isClientSide()) return stack;

        finishInjection(livingEntity);
        return stack;
    }

    public void releaseUsing(ItemStack stack, Level level, LivingEntity livingEntity, int timeCharged) {
        if (level.isClientSide()) return;

        finishInjection(livingEntity);
    }
}