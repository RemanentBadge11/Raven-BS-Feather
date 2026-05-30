package keystrokesmod.mixin.impl.accessor;

import net.minecraft.client.renderer.ItemRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(value = ItemRenderer.class, priority = 500)
public interface IAccessorItemRenderer {
    @Accessor("equippedProgress")
    float getEquippedProgress();
}
