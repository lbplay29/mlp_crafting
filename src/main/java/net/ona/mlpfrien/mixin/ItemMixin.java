package net.ona.mlpfrien.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.ona.mlpfrien.data.PonyAttachments;
import net.ona.mlpfrien.data.UnicornData;
import net.ona.mlpfrien.magic.UnicornSpell;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(Item.class)
public class ItemMixin {
    @ModifyReturnValue(method = "use", at = @At("RETURN"))
    private static InteractionResultHolder<ItemStack> newUse(InteractionResultHolder<ItemStack> original, Level level, Player player, InteractionHand usedHand) {
        if (!player.getData(PonyAttachments.PONY_DATA).race().canUseMagic()) return original;
        ItemStack itemstack = player.getItemInHand(usedHand);
        UnicornData data = player.getData(PonyAttachments.UNICORN_DATA);
        if (data.mana() < data.max_mana()) {
            if (!player.isUsingItem()) {
                player.startUsingItem(usedHand);
            }
            return InteractionResultHolder.consume(itemstack);
        }
        return original;
    }
}
