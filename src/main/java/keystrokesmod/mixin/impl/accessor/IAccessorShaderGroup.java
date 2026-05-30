package keystrokesmod.mixin.impl.accessor;

import net.minecraft.client.shader.Shader;
import net.minecraft.client.shader.ShaderGroup;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

import java.util.List;

@SideOnly(Side.CLIENT)
@Mixin(value = ShaderGroup.class, priority = 500)
public interface IAccessorShaderGroup {
    @Accessor
    List<Shader> getListShaders();
}
