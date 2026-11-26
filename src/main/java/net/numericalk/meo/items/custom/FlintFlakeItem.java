package net.numericalk.meo.items.custom;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.numericalk.meo.blocks.MEOBlocks;
import net.numericalk.meo.items.MEOItems;

public class FlintFlakeItem extends Item {
    public FlintFlakeItem(Properties properties) {
        super(properties);
    }

    @Override
    public ItemStack finishUsingItem(ItemStack stack, Level level, LivingEntity entity) {
        if (entity instanceof Player player) {
            if (player.getMainHandItem().is(this) && player.getOffhandItem().is(MEOBlocks.FLINT_NODULE.asItem())){
                player.getOffhandItem().consume(1, player);
                return MEOItems.FLINT_SCRAPER.getDefaultInstance();
            } else return stack;
        } else return stack;
    }
}
