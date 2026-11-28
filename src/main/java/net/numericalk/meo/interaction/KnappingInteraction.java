package net.numericalk.meo.interaction;

import net.minecraft.client.Minecraft;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.item.properties.select.MainHand;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.numericalk.meo.client.animation.MEOPlayerAnimations;
import net.numericalk.meo.client.animation.PlayerAnimationManager;
import net.numericalk.meo.client.screen.MEOKnappingGUI;
import net.numericalk.meo.network.payload.KnappingDataPayload;
import net.numericalk.meo.recipes.MEORecipes;
import net.numericalk.meo.recipes.meo.DryingRecipeInput;
import net.numericalk.meo.recipes.meo.KnappingRecipeInput;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public class KnappingInteraction {
    private static final Map<UUID, KnappingInteraction> INSTANCES = new ConcurrentHashMap<>();
    private static final long COOLDOWN = 500;
    private boolean strike;
    private int hitPosition;
    private long lastClickTime;

    public static KnappingInteraction forPlayer(Player player) {
        return INSTANCES.computeIfAbsent(player.getUUID(), ignored -> new KnappingInteraction());
    }

    public static void onClientKnapping(Minecraft client) {
        AbstractClientPlayer player = client.player;
        if (player == null) return;
        KnappingInteraction state = forPlayer(player);
        long now = System.currentTimeMillis();
        if (!MEOKnappingGUI.visible || now - state.lastClickTime < COOLDOWN) return;
        state.lastClickTime = now;
        state.strike = true;
        PlayerAnimationManager.playAnimation(player, MEOPlayerAnimations.KNAPPING);
        MEOKnappingGUI.processStrike(player);

        state.strike = false;
    }

    public int knappingProgress = 0;
    public void processServerStrike(ServerPlayer player, KnappingDataPayload payload) {
        if (!payload.isStroke() || payload.hitPosition() <= 0 || payload.hitPosition() >= 64) return;
        hitPosition = payload.hitPosition();
        strike = true;
        ServerLevel level = player.level();
        ItemStack mainHandItem = player.getMainHandItem();
        ItemStack offHandItem = player.getOffhandItem();

        var recipe = level.getServer().getRecipeManager().getRecipeFor(
                MEORecipes.KNAPPING_RECIPE_TYPE, new KnappingRecipeInput(mainHandItem, offHandItem), level);
        boolean hasRecipe = recipe.isPresent();

        if (hasRecipe) {
            int knappingPoint = (33 * hitPosition - 33) / 31;
            knappingProgress += knappingPoint;

            if (knappingProgress >= 100) {
                offHandItem.consume(1, player);
                ItemStack result = recipe.get().value().assemble(new KnappingRecipeInput(mainHandItem, offHandItem));
                player.drop(result, false);
                knappingProgress = 0;
            }
        }
    }
}
