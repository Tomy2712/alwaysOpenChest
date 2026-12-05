package fr.tomy2712.alwaysopenchest.mixins.comp;

import com.progwml6.ironchest.common.block.regular.AbstractIronChestBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.LevelAccessor;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;

@Mixin(AbstractIronChestBlock.class)
public abstract class AbstractIronChestBlockMixin {

    /**
     * @author Tomy2712
     * @param levelAccessor the world accessor
     * @param blockPos the chest position
     * @return Always false to prevent blocking the chest
     */
    @Overwrite(remap = false)
    public static boolean isChestBlockedAt(LevelAccessor levelAccessor, BlockPos blockPos) {
        return false;
    }
}