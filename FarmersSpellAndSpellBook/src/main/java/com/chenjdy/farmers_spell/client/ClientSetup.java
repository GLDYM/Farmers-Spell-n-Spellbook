package com.chenjdy.farmers_spell.client;

import com.chenjdy.farmers_spell.FARMERSSPELL;
import com.chenjdy.farmers_spell.block.entity.CinderousStoveBlockEntity;
import com.chenjdy.farmers_spell.client.particle.GoldenSparkleProvider;
import com.chenjdy.farmers_spell.client.renderer.*;
import com.chenjdy.farmers_spell.client.screen.AlchemistPotScreen;
import com.chenjdy.farmers_spell.init.ModBlockEntities;
import com.chenjdy.farmers_spell.init.ModEntities;
import com.chenjdy.farmers_spell.init.ModItems;
import com.chenjdy.farmers_spell.init.ModMenuTypes;
import com.chenjdy.farmers_spell.init.ModParticles;
import io.redspace.ironsspellbooks.render.SpellBookCurioRenderer;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.client.renderer.entity.NoopRenderer;
import net.minecraft.client.renderer.entity.ThrownItemRenderer;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.client.event.RegisterParticleProvidersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber.Bus;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import top.theillusivec4.curios.api.client.CuriosRendererRegistry;
import vectorwing.farmersdelight.client.renderer.DefaultStoveRenderer;

@Mod.EventBusSubscriber(modid = FARMERSSPELL.MODID, bus = Bus.MOD, value = Dist.CLIENT)
public class ClientSetup {

    @SubscribeEvent
    public static void clientSetup(FMLClientSetupEvent event) {
        event.enqueueWork(() -> {
            MenuScreens.register(ModMenuTypes.ALCHEMIST_POT.get(), AlchemistPotScreen::new);

            CuriosRendererRegistry.register(ModItems.TIRAMISU.get(), SpellBookCurioRenderer::new);
            CuriosRendererRegistry.register(ModItems.LASAGNOWLEDGE.get(), SpellBookCurioRenderer::new);
            CuriosRendererRegistry.register(ModItems.WHEAT_BOOK.get(), SpellBookCurioRenderer::new);
        });
    }

    @SubscribeEvent
    public static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(ModEntities.BAD_APPLE_ENTITY.get(), BadAppleRender::new);
        event.registerEntityRenderer(ModEntities.CHAOS_SLASH_PROJECTILE.get(), ChaosSlashRender::new);
        event.registerEntityRenderer(ModEntities.BUTTER_PROJECTILE.get(), ThrownItemRenderer::new);
        event.registerEntityRenderer(ModEntities.PRESERVE_CIRCLE_AOE.get(), NoopRenderer::new);
        event.registerEntityRenderer(ModEntities.FOODGEIST.get(), FoodgeistRender::new);
        //event.registerEntityRenderer(ModEntities.PAN.get(), PanRenderer::new);

        event.registerBlockEntityRenderer(ModBlockEntities.CINDEROUS_STOVE.get(), DefaultStoveRenderer<CinderousStoveBlockEntity>::new);
        event.registerBlockEntityRenderer(ModBlockEntities.RED_VELVET_CAKE_GLOW.get(), context -> new GlowOverlayBlockRender(ModBlockEntities.RED_VELVET_CAKE_GLOW.get()));
        event.registerBlockEntityRenderer(ModBlockEntities.EDEN_APPLE_TART_GLOW.get(), context -> new GlowOverlayBlockRender(ModBlockEntities.EDEN_APPLE_TART_GLOW.get()));
    }

    @SubscribeEvent
    public static void registerParticleFactories(RegisterParticleProvidersEvent event) {
        event.registerSpriteSet(ModParticles.GOLDEN_SPARKLE.get(), GoldenSparkleProvider::new);
    }
}