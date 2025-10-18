package xxy.evolutioncraft.mixin;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.LeavesBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(BlockBehaviour.class)
public class BlockBehaviourMixin {
    @Inject(
            method = "entityInside",
            at = @At("HEAD"),
            cancellable = true,
            remap = true
    )
    public void onEntityInside(BlockState state, Level level, BlockPos pos, Entity entity, CallbackInfo ci) {

        // 只对树叶方块生效
        if (state.getBlock() instanceof LeavesBlock) {

            entity.makeStuckInBlock(state, new Vec3(0.25D, 0.05F, 0.25D));
            ci.cancel(); // 阻止原版逻辑执行

        }
    }
}
