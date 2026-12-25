package yungando.splashsharp;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.renderpearl.api.pipeline.BlendFunction;
import com.mojang.renderpearl.api.pipeline.ColorTargetState;
import com.mojang.renderpearl.api.pipeline.PrimitiveTopology;
import net.minecraft.client.gui.GuiPipeline;
import net.minecraft.client.renderer.BindGroupLayouts;
import net.minecraft.client.renderer.pipeline.RenderPipelines;
import net.minecraft.resources.Identifier;

import java.util.Optional;

public final class SplashPipelines {
  public static final GuiPipeline TEXT = GuiPipeline.of(() -> create(false));
  public static final GuiPipeline TEXT_GRAYSCALE = GuiPipeline.of(() -> create(true));

  private static RenderPipeline create(boolean grayscale) {
    RenderPipeline.Builder builder = RenderPipeline.builder(RenderPipelines.GLOBALS_SNIPPET)
      .withLocation(Identifier.fromNamespaceAndPath(
        "splashsharp",
        grayscale ? "pipeline/text_grayscale" : "pipeline/text"
      ))
      .withBindGroupLayout(BindGroupLayouts.PROJECTION)
      .withBindGroupLayout(BindGroupLayouts.DYNAMIC_TRANSFORMS)
      .withBindGroupLayout(BindGroupLayouts.SAMPLER0)
      .withVertexShader("core/text")
      .withFragmentShader(Identifier.fromNamespaceAndPath("splashsharp", "core/text"))
      .withPrimitiveTopology(PrimitiveTopology.QUADS)
      .withVertexBinding(0, DefaultVertexFormat.POSITION_TEX_COLOR)
      .withColorTargetState(new ColorTargetState(BlendFunction.TRANSLUCENT))
      .withDepthStencilState(Optional.empty());

    if (grayscale) {
      builder.withShaderDefine("IS_GRAYSCALE");
    }

    return builder.build();
  }
}