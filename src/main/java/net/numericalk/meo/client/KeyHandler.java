package net.numericalk.meo.client;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.minecraft.client.KeyMapping;
import net.numericalk.meo.MorsEstOptio;
import net.numericalk.meo.client.animation.MEOPlayerAnimations;
import net.numericalk.meo.client.animation.PlayerAnimationManager;
import net.numericalk.meo.client.screen.*;
import net.numericalk.meo.interaction.KnappingInteraction;
import org.lwjgl.glfw.GLFW;

public class KeyHandler {
    public static void register(){
        KeyMapping.Category MEO_CATEGORY = KeyMapping.Category.register(
                MorsEstOptio.id("meo_category")
        );
        KeyMapping openInjuryKey = KeyMappingHelper.registerKeyMapping(
                new KeyMapping(
                        "key.mors-est-optio.open_injury",
                        InputConstants.Type.KEYSYM,
                        InputConstants.KEY_I,
                        MEO_CATEGORY
                ));
        KeyMapping switchHUDKey = KeyMappingHelper.registerKeyMapping(
                new KeyMapping(
                        "key.mors-est-optio.switch_hud",
                        InputConstants.Type.KEYSYM,
                        InputConstants.KEY_J,
                        MEO_CATEGORY
                ));
        KeyMapping openMEOAttributesKey = KeyMappingHelper.registerKeyMapping(
                new KeyMapping(
                        "key.mors-est-optio.open_meo_attributes_key",
                        InputConstants.Type.KEYSYM,
                        InputConstants.KEY_K,
                        MEO_CATEGORY
                ));
        KeyMapping knapping = KeyMappingHelper.registerKeyMapping(
                new KeyMapping(
                        "key.mors-est-optio.knapping",
                        InputConstants.Type.KEYSYM,
                        InputConstants.KEY_R,
                        MEO_CATEGORY
                ));
        KeyMapping strikeKnapping = KeyMappingHelper.registerKeyMapping(
                new KeyMapping(
                        "key.mors-est-optio.knapping_strike",
                        InputConstants.Type.MOUSE,
                        GLFW.GLFW_MOUSE_BUTTON_1,
                        MEO_CATEGORY
                ));

        ClientTickEvents.START_CLIENT_TICK.register(client -> {
            if (MEOKnappingGUI.visible) {
                client.options.keyUp.setDown(false);
                client.options.keyDown.setDown(false);
                client.options.keyLeft.setDown(false);
                client.options.keyRight.setDown(false);
                client.options.keyJump.setDown(false);
                client.options.keyShift.setDown(false);
                client.options.keySprint.setDown(false);
            }
        });

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (client.player == null) return;
            boolean clicked = strikeKnapping.consumeClick();
            if (clicked) KnappingInteraction.onClientKnapping(client);
            while (openInjuryKey.consumeClick()) {
                MEOInjuryGUI.visible = !MEOInjuryGUI.visible;
            }
            while (switchHUDKey.consumeClick()){
                MEOFatigueGUI.visible = !MEOFatigueGUI.visible;
                MEOStaminaGUI.visible = !MEOStaminaGUI.visible;
            }
            while (openMEOAttributesKey.consumeClick()) {
                MEOAttributesGUI.visible = !MEOAttributesGUI.visible;
            }
            while (knapping.consumeClick()){
                MEOKnappingGUI.visible = !MEOKnappingGUI.visible;
                if (MEOKnappingGUI.visible) PlayerAnimationManager.playAnimation(client.player, MEOPlayerAnimations.KNAPPING_KNEEL);
                else PlayerAnimationManager.playAnimation(client.player, MEOPlayerAnimations.KNAPPING_STAND);
            }
        });
    }
}
