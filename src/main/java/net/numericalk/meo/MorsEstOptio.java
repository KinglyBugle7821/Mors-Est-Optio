package net.numericalk.meo;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.fabricmc.fabric.api.recipe.v1.sync.RecipeSynchronization;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.numericalk.meo.attachments.player.*;
import net.numericalk.meo.attachments.world.WorldSeasons;
import net.numericalk.meo.blocks.MEOBlockEntities;
import net.numericalk.meo.blocks.MEOBlocks;
import net.numericalk.meo.attachments.MEOAttachments;
import net.numericalk.meo.components.MEOComponents;
import net.numericalk.meo.datagen.world.MEOBiomeModifications;
import net.numericalk.meo.datagen.world.MEOFeature;
import net.numericalk.meo.entity.MEOEffects;
import net.numericalk.meo.event.*;
import net.numericalk.meo.interaction.KnappingInteraction;
import net.numericalk.meo.items.MEOItems;
import net.numericalk.meo.attachments.world.WorldWindDirection;
import net.numericalk.meo.attachments.world.WorldWindStrength;
import net.numericalk.meo.network.MEONetworking;
import net.numericalk.meo.network.payload.KnappingDataPayload;
import net.numericalk.meo.recipes.MEORecipes;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import static net.numericalk.meo.items.MEOItems.MEO_CREATIVE_TAB;
import static net.numericalk.meo.items.MEOItems.MEO_CREATIVE_TAB_KEY;

public class MorsEstOptio implements ModInitializer {
	public static final String MOD_ID = "mors-est-optio";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		MEONetworking.initialize();

		MEOFeature.initialize();
		MEOAttachments.initialize();
		MEOEffects.initialize();
		MEOItems.initialize();
		MEOBlocks.initialize();
		MEOBlockEntities.initialize();
		MEOComponents.initialize();
		MEORecipes.initialize();

		MEOSpoilageEvent.initialize();

		Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, MEO_CREATIVE_TAB_KEY, MEO_CREATIVE_TAB);
		RecipeSynchronization.synchronizeRecipeSerializer(MEORecipes.GRILLING_RECIPE_SERIALIZER);

		LOGGER.info("Get Ready For A Whole New Experience");

		ServerTickEvents.END_SERVER_TICK.register(minecraftServer -> {
			for (ServerPlayer player : minecraftServer.getPlayerList().getPlayers()) {
				PlayerTemperature.serverTick(player);
				PlayerNutrition.serverTick(player);
				PlayerInjury.serverTick(player);
				PlayerHydration.serverTick(player);
				PlayerStamina.serverTick(player);
				PlayerFatigue.serverTick(player);
				PlayerWetness.serverTick(player);
				PlayerExposure.serverTick(player);

				WorldWindDirection.serverTick(player);
				WorldWindStrength.serverTick(player);
				WorldSeasons.serverTick(player);

				MEOWindDriftingEvent.serverTick(player);
				MEOSpoilageEvent.serverTick(player);
			}
			for (ServerLevel level : minecraftServer.getAllLevels()) {
				if (level.getGameTime() % 1200 == 0) {
					MEOSpoilageEvent.tickLevel(level);
				}
			}
		});

		MEOTooltipEvent tooltipEvent = new MEOTooltipEvent();
		MEOWoodBreakingEvent woodBreakingEvent = new MEOWoodBreakingEvent();
		MEOStoneBreakingEvent stoneBreakingEvent = new MEOStoneBreakingEvent();

		ServerLivingEntityEvents.AFTER_DAMAGE.register(new PlayerInjury().afterDamage);

		MEOBiomeModifications biomeModifications = new MEOBiomeModifications();

		ServerPlayNetworking.registerGlobalReceiver(KnappingDataPayload.TYPE, (payload, context) ->
			context.server().execute(() -> KnappingInteraction.forPlayer(context.player()).processServerStrike(context.player(), payload)));
	}

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}
}
