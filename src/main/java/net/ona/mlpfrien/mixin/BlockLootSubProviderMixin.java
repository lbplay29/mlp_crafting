package net.ona.mlpfrien.mixin;

import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.storage.loot.LootTable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(BlockLootSubProvider.class)
public abstract class BlockLootSubProviderMixin {
    @Shadow
    protected abstract LootTable.Builder createLeavesDrops(Block leavesBlock, Block saplingBlock, float... chances);

    @Inject(method = "createOakLeavesDrops",at = @At("RETURN"),cancellable = true)
    protected void newOakLeavesDrop(Block oakLeavesBlock, Block saplingBlock, float[] chances, CallbackInfoReturnable<LootTable.Builder> cir) {
        cir.setReturnValue(this.createLeavesDrops(oakLeavesBlock, saplingBlock, chances));
    }
}
