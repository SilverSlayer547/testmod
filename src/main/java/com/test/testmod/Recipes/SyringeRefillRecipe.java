package com.test.testmod.Recipes;

import java.util.List;

import com.test.testmod.Abstract.RefillHandler;
import com.test.testmod.Abstract.SubstanceMixture;
import com.test.testmod.Abstract.SubstanceStack;
import com.test.testmod.Items.SyringeItem;
import com.test.testmod.Registers.Items;
import com.test.testmod.Registers.RecipeSerializers;

import net.minecraft.core.HolderLookup;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.CraftingBookCategory;
import net.minecraft.world.item.crafting.CraftingInput;
import net.minecraft.world.item.crafting.CraftingRecipe;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.level.Level;

// Just to be used for dummy items for testing
// Remove this file later in favor of a proper
// MixtureHolder recipe implementation

public class SyringeRefillRecipe implements CraftingRecipe {
    public record RefillEntry(Ingredient ingredient, RefillHandler handler) {}
    private final List<RefillEntry> refills;

    public SyringeRefillRecipe(List<RefillEntry> refills) {
        this.refills = refills;
    }

    public CraftingBookCategory category() {
        return CraftingBookCategory.MISC;
    } 

    public RecipeType<?> getType() {
        return RecipeType.CRAFTING;
    }

    public RecipeSerializer<?> getSerializer() {
        return RecipeSerializers.SYRINGE_REFILL.get();
    }

    public List<RefillEntry> getRefills() {
        return refills;
    }

    // This determines how big the crafting table needs to be to fit it
    // As long as 1 item can fit in there, we're cheefin
    @Override
    public boolean canCraftInDimensions(int width, int height) {
        return width * height >= 1;
    }

    @Override
    public boolean matches(CraftingInput input, Level level) {
        boolean foundSyringe = false;
        boolean foundIngredient = false;

        List<ItemStack> inputItems = input.items();

        for (int i = 0; i < inputItems.size(); i++) {
            ItemStack thisStack = inputItems.get(i);
            // Check if this item is a syringe
            if (thisStack.is(Items.SYRINGE.get())) {
                // If a syringe was already found, get it outta here (maybe make them balance out in the future)
                if (foundSyringe) return false;
                else foundSyringe = true;
            }
            // Check if this item is a valid refill ingredient
            else if (refills.stream().anyMatch(entry -> entry.ingredient().test(thisStack))) {
                foundIngredient = true;
            }
            else if (!thisStack.isEmpty()){
                System.out.println(thisStack);
                return false;
            }
        }

        // After loop completes
        return foundSyringe && foundIngredient;
    }

    @Override
    public ItemStack getResultItem(HolderLookup.Provider registries) {
        return new ItemStack(Items.SYRINGE.get());
    }

    @Override
    public ItemStack assemble(CraftingInput input, HolderLookup.Provider registries) {
        List<ItemStack> inputItems = input.items();
        
        ItemStack result = new ItemStack(Items.SYRINGE.get());
        // Step one: find syringe
        // Step two: add refills to it
        
        SubstanceMixture newSubstances = SubstanceMixture.EMPTY;

        for (int i = 0; i < inputItems.size(); i++) {
            ItemStack thisStack = inputItems.get(i);
            // Find syringe and copy for result
            if (thisStack.is(Items.SYRINGE.get())) result = thisStack.copyWithCount(1);

            // Accumulate substances
            for (RefillEntry entry : refills) {
                if (entry.ingredient().test(thisStack)) {
                    for (SubstanceStack stack : entry.handler().getSubstanceStacks(thisStack)) {
                        newSubstances = newSubstances.addSubstance(stack);
                    }
                    break;
                }
            }
        }

        // Scale new substances to remaining capacity if larger than remaining volume
        float volumeRemaining = SyringeItem.getCapacity(result) - SyringeItem.getTotalAmount(result);

        if (volumeRemaining < newSubstances.getTotalAmount()) {
            newSubstances = newSubstances.getProportionalAmount(volumeRemaining);
        }

        SyringeItem.setContents(result, SyringeItem.getContents(result).combine(newSubstances));

        return result;
    }
}
