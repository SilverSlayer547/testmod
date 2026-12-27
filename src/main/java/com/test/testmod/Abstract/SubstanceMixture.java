package com.test.testmod.Abstract;

import java.util.ArrayList;
import java.util.List;

public class SubstanceMixture {
    private final List<SubstanceStack> contents;

    public SubstanceMixture() {
        this.contents = List.of();
    }

    public SubstanceMixture(List<SubstanceStack> contents) {
        this.contents = List.copyOf(contents);
    }

    public List<SubstanceStack> getContents() {
        return contents;
    }

    public float getTotalAmount() {
        float total = 0.0f;
        for (SubstanceStack stack : contents) {
            total += stack.getAmount();
        }

        return total;
    }

    public SubstanceStack getSubstance(Substance substance) {
        for (int i = 0; i < contents.size(); i++) {
            SubstanceStack existing = contents.get(i);
            
            if (existing.substance.value().equals(substance)) {
                return existing;
            }
        }

        return null;
    }

    public boolean containsSubstance(Substance substance) {
        return getSubstance(substance) != null;
    }

    public boolean isEmpty() {
        return contents.isEmpty();
    }

    public SubstanceMixture addSubstance(SubstanceStack stack) {
        List<SubstanceStack> newContents = new ArrayList<>(contents);
        
        // Loop over existing contents
        for (int i = 0; i < newContents.size(); i++) {
            SubstanceStack existing = newContents.get(i);

            // If a match is found, combine and return
            if (existing.equals(stack)) {
                newContents.set(i, existing.copyWithAmount(existing.getAmount() + stack.getAmount()));
                return new SubstanceMixture(newContents);
            }
        }

        // Otherwise add as a new substance to the list and return
        newContents.add(stack);
        return new SubstanceMixture(newContents);
    }

    // Remove an entire substance stack. Amount does not matter here.
    public SubstanceMixture removeSubstance(SubstanceStack stack) {
        List<SubstanceStack> newContents = new ArrayList<>(contents);

        for (int i = 0; i < newContents.size(); i++) {
            SubstanceStack existing = newContents.get(i);

            if (existing.equals(stack)) {
                newContents.remove(i);
                return new SubstanceMixture(newContents);
            }
        }

        return this;
    }

    public SubstanceMixture removeSubstance(SubstanceStack stack, float amount) {
        List<SubstanceStack> newContents = new ArrayList<>(contents);

        for (int i = 0; i < newContents.size(); i++) {
            SubstanceStack existing = newContents.get(i);

            if (existing.equals(stack)) {
                if (existing.getAmount() < amount) {
                    newContents.remove(i);
                } else {
                    newContents.set(i, existing.copyWithAmount(existing.getAmount() - amount));
                }
                return new SubstanceMixture(newContents);
            }
        }

        return this;
    }
}