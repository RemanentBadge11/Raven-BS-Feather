package keystrokesmod.mixin.impl.accessor;

import net.minecraft.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(value = Entity.class, priority = 500)
public interface IAccessorEntity {
    @Accessor("fire")
    int getFire();

    @Accessor("nextStepDistance")
    int getNextStepDistance();

    @Accessor("isInWeb")
    boolean getIsInWeb();
}
