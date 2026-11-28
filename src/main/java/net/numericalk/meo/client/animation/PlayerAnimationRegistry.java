package net.numericalk.meo.client.animation;

import com.zigythebird.playeranim.animation.PlayerAnimationController;
import com.zigythebird.playeranim.api.PlayerAnimationFactory;
import com.zigythebird.playeranimcore.api.firstPerson.FirstPersonConfiguration;
import com.zigythebird.playeranimcore.api.firstPerson.FirstPersonMode;
import com.zigythebird.playeranimcore.enums.PlayState;
import net.minecraft.resources.Identifier;

public final class PlayerAnimationRegistry {

    public static final Identifier ANIMATION_LAYER_ID =
            Identifier.fromNamespaceAndPath(
                    "mors-est-optio",
                    "interactions"
            );

    private PlayerAnimationRegistry() {}

    public static void register() {
        PlayerAnimationFactory.ANIMATION_DATA_FACTORY.registerFactory(
                ANIMATION_LAYER_ID,
                1500,
                player -> {
                    PlayerAnimationController controller =
                            new PlayerAnimationController(
                                    player,
                                    (ctrl, state, setter) -> PlayState.STOP
                            );

                    controller.setFirstPersonMode(
                            FirstPersonMode.THIRD_PERSON_MODEL
                    );

                    controller.setFirstPersonConfiguration(
                            new FirstPersonConfiguration()
                                    .setShowRightArm(true)
                                    .setShowLeftArm(true)
                                    .setShowRightItem(true)
                                    .setShowLeftItem(true)
                                    .setShowArmor(false)
                    );

                    controller.setFirstPersonFollowsCamera(true);

                    controller.setFirstPersonTransitionLength(4);

                    return controller;
                }
        );
    }
}