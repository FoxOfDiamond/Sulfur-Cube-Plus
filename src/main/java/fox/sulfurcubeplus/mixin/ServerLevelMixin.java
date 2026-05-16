package fox.sulfurcubeplus.mixin;

import com.llamalad7.mixinextras.sugar.Local;
import fox.sulfurcubeplus.Sulfurcubeplus;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.chunk.LevelChunk;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.HashSet;

@Mixin(ServerLevel.class)
public abstract class ServerLevelMixin {
    @Shadow
    public abstract void updateNeighborsAt(BlockPos pos, Block sourceBlock);

    @Inject(method = "tick",at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/entity/EntityTickList;forEach(Ljava/util/function/Consumer;)V"))
    private void clearPositions(CallbackInfo ci){
        Sulfurcubeplus.cubePositions = new HashSet<>();
        //Sulfurcubeplus.LOGGER.info("Pos reset");
    }
    @Inject(method = "tick",at = @At("TAIL"))
    private void runDeferredEvents(CallbackInfo ci, @Local(name = "runs") boolean runs){
        if (!runs) return;
        Sulfurcubeplus.deferredUpdates.forEach(pos -> {
            this.updateNeighborsAt(pos, Blocks.AIR);
            //Sulfurcubeplus.LOGGER.info("Defer update received");
        });
        Sulfurcubeplus.deferredUpdates = new HashSet<>();
    }
    @Inject(method = "tick",at = @At("HEAD"))
    private void start(CallbackInfo ci){
        //Sulfurcubeplus.LOGGER.info("Tick start");
    }
}
