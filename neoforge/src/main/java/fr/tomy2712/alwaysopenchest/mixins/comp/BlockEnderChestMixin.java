package fr.tomy2712.alwaysopenchest.mixins.comp;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;
import shetiphian.enderchests.common.block.BlockEnderChest;

@Mixin(value = BlockEnderChest.class, remap = false)
public abstract class BlockEnderChestMixin {

    @Redirect(
            method = "onBlockActivated",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/level/block/state/BlockState;isRedstoneConductor(Lnet/minecraft/world/level/BlockGetter;Lnet/minecraft/core/BlockPos;)Z"
            )
    )
    private boolean alwaysOpenEnderChest(BlockState state, BlockGetter level, BlockPos pos) {
        return false;
    }
}