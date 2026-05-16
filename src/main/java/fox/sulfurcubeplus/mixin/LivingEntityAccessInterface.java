package fox.sulfurcubeplus.mixin;

import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(LivingEntity.class)
public interface LivingEntityAccessInterface {
    @Invoker("getItemBySlot")
    ItemStack scp$getItemBySlot(EquipmentSlot slot);
}
