package yungando.splashsharp.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.mojang.renderpearl.api.textures.FilterMode;
import net.minecraft.client.gui.GuiPipeline;
import net.minecraft.client.renderer.state.gui.GlyphRenderState;
import org.joml.Matrix3x2fc;
import org.objectweb.asm.Opcodes;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import yungando.splashsharp.SplashMatrix;
import yungando.splashsharp.SplashPipelines;

@Mixin(GlyphRenderState.class)
public abstract class GlyphRenderStateMixin {
  @Shadow @Final
  private Matrix3x2fc pose;

  @ModifyExpressionValue(method = "textureSetup", at = @At(value = "FIELD", target = "Lcom/mojang/renderpearl/api/textures/FilterMode;NEAREST:Lcom/mojang/renderpearl/api/textures/FilterMode;", opcode = Opcodes.GETSTATIC))
  private FilterMode smoothSplashText(FilterMode original) {
    return this.pose instanceof SplashMatrix ? FilterMode.LINEAR : original;
  }

  @ModifyReturnValue(method = "pipeline", at = @At("RETURN"))
  private GuiPipeline overrideSplashPipeline(GuiPipeline original) {
    if (!(this.pose instanceof SplashMatrix)) {
      return original;
    }

    if (original == GuiPipeline.TEXT_GRAYSCALE) {
      return SplashPipelines.TEXT_GRAYSCALE;
    }

    return original == GuiPipeline.TEXT
      ? SplashPipelines.TEXT
      : original;
  }
}