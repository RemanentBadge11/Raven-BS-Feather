package keystrokesmod.mixin.impl.accessor;

import net.minecraft.entity.projectile.EntityArrow;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(value = EntityArrow.class, priority = 500)
public interface IAccessorEntityArrow {
    @Accessor("inGround")
    boolean getInGround();
}
