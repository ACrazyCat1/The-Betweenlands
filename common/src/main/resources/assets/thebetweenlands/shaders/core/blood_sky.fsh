#version 150

uniform sampler2D Sampler0;
uniform mat4 InverseViewProjection;
uniform int MaskPass;
uniform vec2 RayPosition;
uniform vec3 RayParams;
in vec2 texCoord0;
out vec4 fragColor;

void main() {
    if (MaskPass == 1) {
        float depth = texture(Sampler0, texCoord0).r;
        // The original flat clip plane is 90 blocks above the camera after its X rotation.
        vec4 p = InverseViewProjection * vec4(vec3(texCoord0, depth) * 2.0 - 1.0, 1.0);
        bool clear = depth >= 1.0 || (p.y >= 90.0 * p.w && max(abs(p.x), abs(p.z)) <= p.y * 100.0);
        fragColor = vec4(vec3(clear ? 1.0 : 0.0), 1.0);
        return;
    }

    vec2 uv = texCoord0;
    vec2 delta = (uv - RayPosition) * (RayParams.x / 60.0);
    float illumination = 0.44 * 1.25 * RayParams.y;
    float weight = 0.12 * 0.8 * RayParams.y;
    float decay = 0.96 * 1.01 * RayParams.y;
    float light = texture(Sampler0, uv).r;
    float alpha = 1.0;
    for (int i = 0; i < 60; ++i) {
        uv -= delta;
        float contribution = illumination * weight;
        light += texture(Sampler0, uv).r * contribution;
        alpha += contribution;
        illumination *= decay;
    }
    // Clamp before tinting as in the original intermediate color buffer.
    fragColor = vec4(vec3(0.7, 0.1, 0.0) * min(1.0, light * 0.8), min(1.0, alpha * 0.8) * RayParams.z);
}
