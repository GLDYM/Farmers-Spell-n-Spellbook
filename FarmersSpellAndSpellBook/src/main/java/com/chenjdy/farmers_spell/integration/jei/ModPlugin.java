package com.chenjdy.farmers_spell.integration.jei;

import com.chenjdy.farmers_spell.FARMERSSPELL;
import com.chenjdy.farmers_spell.block.entity.container.AlchemistPotMenu;
import com.chenjdy.farmers_spell.client.screen.AlchemistPotScreen;
import com.chenjdy.farmers_spell.init.*;
import com.chenjdy.farmers_spell.crafting.AlchemistCookingRecipe;
import mezz.jei.api.IModPlugin;
import mezz.jei.api.JeiPlugin;
import mezz.jei.api.constants.RecipeTypes;
import mezz.jei.api.constants.VanillaTypes;
import mezz.jei.api.registration.*;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import vectorwing.farmersdelight.integration.jei.FDRecipeTypes;
import java.util.List;

@JeiPlugin
public class ModPlugin implements IModPlugin {

    private static final ResourceLocation PLUGIN_ID = ResourceLocation.fromNamespaceAndPath(FARMERSSPELL.MODID, "jei_plugin");

    @Override
    public ResourceLocation getPluginUid() {
        return PLUGIN_ID;
    }

    @Override
    public void registerCategories(IRecipeCategoryRegistration registration) {
        registration.addRecipeCategories(new AlchemistPotRecipeCategory(registration.getJeiHelpers().getGuiHelper()));
    }

    @Override
    public void registerRecipes(IRecipeRegistration registration) {
        List<AlchemistCookingRecipe> recipes = getRecipes();
        registration.addRecipes(AlchemistPotRecipeCategory.RECIPE_TYPE, recipes);
        registration.addRecipes(RecipeTypes.ANVIL, VanillaAnvilRecipeMaker.getAnvilRepairRecipes(registration.getVanillaRecipeFactory()));

        addIngredientInfo(registration, ModItems.FOODGEIST_SEASONING.get(), "jei.item.farmers_spell.foodgeist_seasoning.info");
        addIngredientInfo(registration, ModItems.FOODGEIST_CHEESE.get(), "jei.item.farmers_spell.foodgeist_cheese.info");
        addIngredientInfo(registration, ModItems.CINDEROUS_HAM.get(), "jei.item.farmers_spell.cinderoous_ham.info");
        addIngredientInfo(registration, ModItems.AMETHYST_BEETROOT_SEEDS.get(), "jei.item.farmers_spell.amethyst_beetroot_seeds.info");
        addIngredientInfo(registration, ModItems.ICY_EGG.get(), "jei.item.farmers_spell.icy_egg.info");
        addIngredientInfo(registration, ModItems.DECREPIT_SCRAP.get(), "jei.item.farmers_spell.decrepit_scrap.info");
        addIngredientInfo(registration, ModItems.MITHRIL_KNIFE.get(), "jei.farmersdelight.info.knife");
    }

    private static void addIngredientInfo(IRecipeRegistration registration, Item item, String langKey) {
        registration.addIngredientInfo(new ItemStack(item), VanillaTypes.ITEM_STACK, Component.translatable(langKey));
    }

    private static List<AlchemistCookingRecipe> getRecipes() {
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft.level == null) {
            return List.of();
        }
        return minecraft.level.getRecipeManager().getAllRecipesFor(ModRecipeTypes.ALCHEMIST_COOKING.get());
    }

    @Override
    public void registerRecipeCatalysts(IRecipeCatalystRegistration registration) {
        ItemStack catalyst = new ItemStack(ModBlocks.ALCHEMIST_POT.get());
        registration.addRecipeCatalyst(catalyst, FDRecipeTypes.COOKING);
        registration.addRecipeCatalyst(catalyst, AlchemistPotRecipeCategory.RECIPE_TYPE);
    }

    @Override
    public void registerGuiHandlers(IGuiHandlerRegistration registration) {
        registration.addRecipeClickArea(AlchemistPotScreen.class, 89, 25, 24, 17, AlchemistPotRecipeCategory.RECIPE_TYPE, FDRecipeTypes.COOKING);
    }

    @Override
    public void registerRecipeTransferHandlers(IRecipeTransferRegistration registration) {
        registration.addRecipeTransferHandler(
                AlchemistPotMenu.class,
                ModMenuTypes.ALCHEMIST_POT.get(),
                FDRecipeTypes.COOKING,
                0, 6,
                9, 36
        );
        registration.addRecipeTransferHandler(
                AlchemistPotMenu.class,
                ModMenuTypes.ALCHEMIST_POT.get(),
                AlchemistPotRecipeCategory.RECIPE_TYPE,
                0, 6,
                9, 36
        );
    }
}
