package fox.sulfurcubeplus.mixin;

import fox.sulfurcubeplus.Sulfurcubeplus;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.monster.cubemob.SulfurCube;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(SulfurCube.class)
public abstract class SulfurCubeMixin extends LivingEntity {
    @Unique
    private BlockPos lastPos;

    @Inject(at = @At("TAIL"), method = "tick")
    private void tick(CallbackInfo info) {
        if (this.level() instanceof ServerLevel && this.getItemBySlot(EquipmentSlot.BODY).getItem() == Items.REDSTONE_BLOCK){
            Sulfurcubeplus.cubePositions.add(blockPosition);
            //Sulfurcubeplus.LOGGER.info("Pos updated");
            if (!blockPosition.equals(lastPos)){
                //Sulfurcubeplus.LOGGER.info("Pos changed");
                Sulfurcubeplus.deferredUpdates.add(blockPosition);
                if (lastPos != null) Sulfurcubeplus.deferredUpdates.add(lastPos);
                lastPos = blockPosition;
            }
        }
    }

    protected SulfurCubeMixin(EntityType<? extends LivingEntity> type, Level level) {
        super(type, level);
    }
}