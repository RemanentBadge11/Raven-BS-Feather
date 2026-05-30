package keystrokesmod.mixin.impl.accessor;

import net.minecraft.network.play.server.S14PacketEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(value = S14PacketEntity.class, priority = 500)
public interface IAccessorS14PacketEntity {
    @Accessor("entityId")
    int getEntityId();
}
