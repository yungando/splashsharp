package yungando.splashsharp.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.minecraft.client.gui.components.SplashRenderer;
import org.joml.Matrix3x2f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import yungando.splashsharp.SplashMatrix;

@Mixin(SplashRenderer.class)
public abstract class SplashRendererMixin {
  @ModifyExpressionValue(method = "extractRenderState", at = @At(value = "NEW", target = "org/joml/Matrix3x2f"))
  private Matrix3x2f markSplashMatrix(Matrix3x2f original) {
    return new SplashMatrix(original);
  }
}
