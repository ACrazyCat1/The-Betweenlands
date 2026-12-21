#version 150

uniform sampler2D Sampler0;
uniform vec4 ColorModulator;
uniform vec4 FogColor;
uniform float FogDensity;

in float viewDepth;
in vec2 texCoord0;

out vec4 fragColor;

void main() {
    vec4 color = texture(Sampler0, texCoord0) * ColorModulator;
    // The legacy 80-block dome uses half its radius for fog start and twice its radius for fog end.
    float fog = FogDensity > 0.0
        ? 1.0 - exp(-FogDensity * max(viewDepth, 0.0))
        : clamp((viewDepth - 40.0) / (160.0 - 40.0), 0.0, 1.0);
    fragColor = vec4(mix(color.rgb, FogColor.rgb, fog), color.a);
}
