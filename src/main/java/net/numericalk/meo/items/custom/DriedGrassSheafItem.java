package net.numericalk.meo.items.custom;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.numericalk.meo.items.MEOItems;

public class DriedGrassSheafItem extends Item {
    public DriedGrassSheafItem(Properties properties) {
        super(properties);
    }


    @Override
    public ItemStack finishUsingItem(ItemStack stack, Level level, LivingEntity entity) {
        if (entity instanceof Player player && level instanceof ServerLevel serverLevel) {
            player.spawnAtLocation(serverLevel, MEOItems.TWINE.getDefaultInstance());
            return stack.consumeAndReturn(stack.getCount() - 1, player);
        } else return stack;
    }
}
