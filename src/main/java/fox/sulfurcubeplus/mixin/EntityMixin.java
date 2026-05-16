package fox.sulfurcubeplus.mixin;

import fox.sulfurcubeplus.Sulfurcubeplus;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Entity.class)
public abstract class EntityMixin {
    @Shadow
    public abstract Level level();

    @Shadow
    public abstract EntityType<?> getType();

    @Shadow
    public BlockPos blockPosition;

    @Inject(method = "discard",at = @At("HEAD"))
    private void updateOnDiscard(CallbackInfo ci){
        if (this.getType() == EntityTypes.SULFUR_CUBE && this.level() instanceof ServerLevel && ((LivingEntityAccessInterface) this).scp$getItemBySlot(EquipmentSlot.BODY).getItem() == Items.REDSTONE_BLOCK){
            Sulfurcubeplus.cubePositions.remove(blockPosition);
            Sulfurcubeplus.deferredUpdates.add(blockPosition);
            //Sulfurcubeplus.LOGGER.info("Discarded");
        }
    }
}
