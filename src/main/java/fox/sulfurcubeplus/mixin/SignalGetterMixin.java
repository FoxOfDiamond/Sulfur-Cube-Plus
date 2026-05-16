package fox.sulfurcubeplus.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.sugar.Local;
import fox.sulfurcubeplus.Sulfurcubeplus;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.SignalGetter;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(SignalGetter.class)
public interface SignalGetterMixin {
    @ModifyReturnValue(method = "getSignal",at = @At("RETURN"))
    private int override(int original, @Local(argsOnly = true, name = "pos") BlockPos pos){
        return Sulfurcubeplus.hasRedstoneCube(pos)?15:original;
    }
}
