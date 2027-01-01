package com.test.testmod.Items;

import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.function.Consumer;

import javax.swing.text.html.parser.Entity;

import com.test.testmod.SyringeItemExtensions;
import com.test.testmod.SyringeRenderer;
import com.test.testmod.TestMod;
import com.test.testmod.Util;
import com.test.testmod.Abstract.InjectionContext;
import com.test.testmod.Abstract.SubstanceMixture;
import com.test.testmod.Abstract.SubstanceStack;
import com.test.testmod.Attachments.InjectionAttachment;
import com.test.testmod.Interfaces.Injectable;
import com.test.testmod.Network.InjectionTargetPayload;
import com.test.testmod.Registers.Attachments;
import com.test.testmod.Registers.DataComponents;
import com.test.testmod.Substances.PotionSubstance;

import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.ProjectileUtil;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.UseAnim;
import net.minecraft.world.item.alchemy.PotionContents;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.client.extensions.common.IClientItemExtensions;
import net.neoforged.neoforge.network.PacketDistributor;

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
    public static SubstanceMixture getMixture(ItemStack stack) {
        return stack.getOrDefault(
            DataComponents.CONTENTS.get(),
            SubstanceMixture.EMPTY
        );
    }

    public static void setMixture(ItemStack stack, SubstanceMixture newMixture) {
        // Edge-case to empty contents
        if (newMixture == null || newMixture == SubstanceMixture.EMPTY) {
            stack.remove(DataComponents.CONTENTS.get());
            return;
        }

        stack.set(DataComponents.CONTENTS.get(), newMixture);
    }

    public static float getTotalAmount(ItemStack stack) {
        return getMixture(stack).getTotalAmount();
    }

    public static float getCapacity(ItemStack stack) {
        return (float)stack.getOrDefault(DataComponents.FLUID_CAPACITY.get(), 250.0f);
    }

    public static boolean isEmpty(ItemStack stack) {
        return getMixture(stack).isEmpty();
    }
    
    public static boolean canInject(ItemStack stack) {
        return !isEmpty(stack);
    }

    protected static float amountInjectedPerTick(ItemStack stack) {
        return getCapacity(stack) / MAX_USE_TIME;
    }

    public static float getFillPercentage(ItemStack stack) {
        return getTotalAmount(stack) / getCapacity(stack);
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
        return getMixture(stack).getColor();
    }

    @Override
    public int getBarWidth(ItemStack stack) {
        return (int)(13 * (getTotalAmount(stack) / getCapacity(stack)) + 0.5);
    }

    @Override
    public int getMaxStackSize(ItemStack stack) {
        if (isEmpty(stack))
            return 64;
        else
            return 1;
    }

    
    public LivingEntity determineTarget(Level level, Player player, InteractionHand usedHand) {
        HitResult hitResult = Minecraft.getInstance().hitResult;
        LivingEntity injectionTarget = player; // Default to player
        if (
            !player.isShiftKeyDown()
            && hitResult != null
            && hitResult instanceof EntityHitResult
            && ((EntityHitResult)hitResult).getEntity() instanceof LivingEntity
        ) {
            injectionTarget = (LivingEntity)((EntityHitResult)hitResult).getEntity();
        }

        return injectionTarget;
    }

    // Usage methods
    @Override
    public void appendHoverText(ItemStack stack, Item.TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
        super.appendHoverText(stack, context, tooltip, flag);

        List<MobEffectInstance> effects = new ArrayList<>();
        List<SubstanceStack> substanceStacks = getMixture(stack).getContents();
        substanceStacks = substanceStacks.stream().sorted(Comparator.comparing(SubstanceStack::getAmount).reversed()).toList();

        MutableComponent finalText = Component.empty();

        for (int i = 0; i < substanceStacks.size(); i++) {
            SubstanceStack sStack = substanceStacks.get(i);
            if (sStack.getSubstance().value() instanceof PotionSubstance potionSubstance) {
                effects.add(potionSubstance.getProportionalEffect(sStack));
            }

            if (i > 0) {
                finalText.append(Component.literal(" "));
            }

            DecimalFormat amountFormatter = new DecimalFormat();
            
            if (sStack.getAmount() < 1.0f) {
                amountFormatter = new DecimalFormat("0.####");
            } else if (sStack.getAmount() < 10.0f) {
                amountFormatter = new DecimalFormat("0.###");
            } else if (sStack.getAmount() < 100.0f) {
                amountFormatter = new DecimalFormat("0.##");
            } else if (sStack.getAmount() < 1000.0f) {
                amountFormatter = new DecimalFormat("0.#");
            } else {
                amountFormatter = new DecimalFormat("0");
            }

            amountFormatter.setRoundingMode(RoundingMode.HALF_UP);

            finalText
                .append(sStack.getDisplayName().withColor(sStack.getColor()))
                .append(Component.literal(" (" + amountFormatter.format(sStack.getAmount()) + "mB)").withColor(sStack.getColor()));
        }

        DecimalFormat twoDecimal = new DecimalFormat("0.##");
        twoDecimal.setRoundingMode(RoundingMode.HALF_UP);

        tooltip.add(Component.literal(
            twoDecimal.format(getTotalAmount(stack))
            + "/"
            + twoDecimal.format(getCapacity(stack))
            + "mB ("
            + twoDecimal.format(getFillPercentage(stack) * 100.0f)
            + "%)"
        ).withStyle(ChatFormatting.DARK_GRAY));
        
        if (!isEmpty(stack)) tooltip.add(finalText);
        // If there are potion effects, display them
        if (effects.size() > 0) {
            tooltip.add(Component.empty()); 
            PotionContents.addPotionTooltip(effects, tooltip::add, 1, 20);
        }
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand usedHand) {
        // Early return if the syringe is empty
        if (!canInject(player.getItemInHand(usedHand))) return InteractionResultHolder.fail(player.getItemInHand(usedHand));
        
        // If running on client, find target
        if (level.isClientSide()) {
            LivingEntity target = determineTarget(level, player, usedHand);
            int id = -1; // -1 if self target
            if (!target.is(player)) {
                id = target.getId();
            }
            // player.sendSystemMessage(Component.literal("" + id));
            PacketDistributor.sendToServer(new InjectionTargetPayload(id));

            return InteractionResultHolder.pass(player.getItemInHand(usedHand));
        }

        // Running on server
        if (player.hasData(Attachments.INJECTOR) && player.getData(Attachments.INJECTOR).getTarget() != null) {
            beginInjection(player.getData(Attachments.INJECTOR).getTarget());
        } else {
            beginInjection(player);
        }
        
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

        if (livingEntity.hasData(Attachments.INJECTOR) && livingEntity.getData(Attachments.INJECTOR).getTarget() != null) {
            injectionTick(livingEntity.getData(Attachments.INJECTOR).getTarget(), stack);
        } else {
            injectionTick(livingEntity, stack);
        }

        
        // livingEntity.sendSystemMessage(Component.literal((getTotalAmount(stack) / getCapacity(stack) * 100.0f) + "%"));
        
        if (!canInject(stack)) {
            if (livingEntity.hasData(Attachments.INJECTOR) && livingEntity.getData(Attachments.INJECTOR).getTarget() != null) {
                finishInjection(livingEntity.getData(Attachments.INJECTOR).getTarget());
                livingEntity.removeData(Attachments.INJECTOR);
            } else {
                finishInjection(livingEntity);
            }

            livingEntity.stopUsingItem();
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

            SubstanceMixture injectionDosage = getMixture(stack).getProportionalAmount(injectionAmount);
            for (SubstanceStack sStack : injectionDosage.getContents()) {
                InjectionContext context = livingEntity.getData(Attachments.INJECTION).addDosage(livingEntity, sStack);

                sStack.getSubstance().value().applyEffect(context);
            }
            
            setMixture(stack, getMixture(stack).removeProportional(injectionAmount));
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

        if (livingEntity.hasData(Attachments.INJECTOR) && livingEntity.getData(Attachments.INJECTOR).getTarget() != null) {
            finishInjection(livingEntity.getData(Attachments.INJECTOR).getTarget());
            livingEntity.removeData(Attachments.INJECTOR);
        } else {
            finishInjection(livingEntity);
        }
        return stack;
    }

    public void releaseUsing(ItemStack stack, Level level, LivingEntity livingEntity, int timeCharged) {
        if (level.isClientSide()) return;

        if (livingEntity.hasData(Attachments.INJECTOR) && livingEntity.getData(Attachments.INJECTOR).getTarget() != null) {
            finishInjection(livingEntity.getData(Attachments.INJECTOR).getTarget());
            livingEntity.removeData(Attachments.INJECTOR);
        } else {
            finishInjection(livingEntity);
        }
    }
}