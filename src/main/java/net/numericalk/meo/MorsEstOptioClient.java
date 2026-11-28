package net.numericalk.meo;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderers;
import net.numericalk.meo.blocks.MEOBlockEntities;
import net.numericalk.meo.blocks.be.renderers.CampfireBlockEntityRenderer;
import net.numericalk.meo.blocks.be.renderers.DryingTrayBlockEntityRenderer;
import net.numericalk.meo.client.KeyHandler;
import net.numericalk.meo.client.animation.PlayerAnimationRegistry;
import net.numericalk.meo.network.payload.SeasonDataPayload;
import net.numericalk.meo.client.screen.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;

import net.numericalk.meo.network.ClientEnvironmentData;
import net.numericalk.meo.network.payload.WindDataPayload;

public class MorsEstOptioClient implements ClientModInitializer {
	public static final String MOD_ID = "mors-est-optio";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitializeClient() {
		LOGGER.info("The world is waiting for you");

		HudElementRegistry.addFirst(MorsEstOptio.id("temp_bar"), MEOTempBarGUI.hudLayer());
		HudElementRegistry.addFirst(MorsEstOptio.id("effect_overlay"), MEOEffectGUI.hudLayer());
		HudElementRegistry.addFirst(MorsEstOptio.id("nutrition"), MEONutritionGUI.hudLayer());
		HudElementRegistry.addFirst(MorsEstOptio.id("hydration"), MEOHydrationGUI.hudLayer());

		HudElementRegistry.addFirst(MorsEstOptio.id("stamina"), MEOStaminaGUI.hudLayer());
		HudElementRegistry.addFirst(MorsEstOptio.id("fatigue"), MEOFatigueGUI.hudLayer());

		HudElementRegistry.addFirst(MorsEstOptio.id("injury"), MEOInjuryGUI.hudLayer());

		HudElementRegistry.addFirst(MorsEstOptio.id("open_attributes"), MEOAttributesGUI.hudLayer());

		HudElementRegistry.addLast(MorsEstOptio.id("knapping"), MEOKnappingGUI.hudLayer());

		BlockEntityRenderers.register(MEOBlockEntities.CAMPFIRE_BLOCK_ENTITY, CampfireBlockEntityRenderer::new);
		BlockEntityRenderers.register(MEOBlockEntities.DRYING_TRAY_BLOCK_ENTITY, DryingTrayBlockEntityRenderer::new);

		PlayerAnimationRegistry.register();

		ClientPlayNetworking.registerGlobalReceiver(WindDataPayload.TYPE,
				(payload, context) -> {
					context.client().execute(() ->
							ClientEnvironmentData.updateWind(
									payload.direction(),
									payload.strength()
							)
					);
				}
		);
		ClientPlayNetworking.registerGlobalReceiver(SeasonDataPayload.TYPE,
				(payload, context) -> {
					context.client().execute(() ->
							ClientEnvironmentData.updateSeason(payload.seasonId())
							);
				}
		);

		ClientPlayConnectionEvents.DISCONNECT.register(
				(handler, client) -> ClientEnvironmentData.reset()
		);

		KeyHandler.register();
	}
}
