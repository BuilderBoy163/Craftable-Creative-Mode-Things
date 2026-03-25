package com.kova.craftablespawneggs;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.registry.FabricBrewingRecipeRegistryBuilder;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.item.Items;
import net.minecraft.potion.Potion;
import net.minecraft.potion.Potions;
import net.minecraft.recipe.Ingredient;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class CraftableSpawnEggs implements ModInitializer {
    public static final String MOD_ID = "craftable_spawn_eggs";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    public static final Potion STRONG_LUCK = new Potion(
        "strong_luck",
        new StatusEffectInstance(StatusEffects.LUCK, 9600, 9)
    );

    @Override
    public void onInitialize() {
        LOGGER.info("Craftable Spawn Eggs initialized!");

        RegistryEntry<Potion> strongLuckEntry = Registry.registerReference(
            Registries.POTION,
            Identifier.of(MOD_ID, "strong_luck"),
            STRONG_LUCK
        );

        FabricBrewingRecipeRegistryBuilder.BUILD.register(builder -> {
            // Awkward + Apple = Luck potion
            builder.registerPotionRecipe(
                Potions.AWKWARD,
                Ingredient.ofItems(Items.APPLE),
                Potions.LUCK
            );
            // Luck + Glowstone = Strong Luck (level 10)
            builder.registerPotionRecipe(
                Potions.LUCK,
                Ingredient.ofItems(Items.GLOWSTONE_DUST),
                strongLuckEntry
            );
        });
    }
}