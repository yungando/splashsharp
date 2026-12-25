#version 330
#extension GL_ARB_separate_shader_objects : require

#include <minecraft:dynamictransforms.glsl>

uniform sampler2D Sampler0;

layout(location = 2) in vec4 vertexColor;
layout(location = 3) in vec2 texCoord0;

layout(location = 0) out vec4 fragColor;

vec4 sampleSharpBilinear(vec2 uv) {
    vec2 size = vec2(textureSize(Sampler0, 0));
    vec2 pixel = uv * size;

    float width = clamp(length(dFdx(pixel)), 0.0001, 1.0);
    vec2 boundary = round(pixel);
    vec2 offset = clamp((pixel - boundary) / width, -0.5, 0.5);

    return texture(Sampler0, (boundary + offset) / size);
}

void main() {
    vec4 color = sampleSharpBilinear(texCoord0);

    #ifdef IS_GRAYSCALE
    color = color.rrrr;
    #endif

    color *= vertexColor * ColorModulator;

    if (color.a < 0.1) {
        discard;
    }

    fragColor = color;
}