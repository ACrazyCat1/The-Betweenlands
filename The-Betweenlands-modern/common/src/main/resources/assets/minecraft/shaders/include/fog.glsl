#version 150

uniform float BetweenlandsFogDensity;

vec4 linear_fog(vec4 inColor, float vertexDistance, float fogStart, float fogEnd, vec4 fogColor) {
    if (BetweenlandsFogDensity > 0.0) {
        float fogValue = 1.0 - exp(-BetweenlandsFogDensity * max(vertexDistance, 0.0));
        return vec4(mix(inColor.rgb, fogColor.rgb, fogValue * fogColor.a), inColor.a);
    }
    if (vertexDistance <= fogStart) {
        return inColor;
    }

    float fogValue = vertexDistance < fogEnd ? smoothstep(fogStart, fogEnd, vertexDistance) : 1.0;
    return vec4(mix(inColor.rgb, fogColor.rgb, fogValue * fogColor.a), inColor.a);
}

float linear_fog_fade(float vertexDistance, float fogStart, float fogEnd) {
    if (BetweenlandsFogDensity > 0.0) {
        return exp(-BetweenlandsFogDensity * max(vertexDistance, 0.0));
    }
    if (vertexDistance <= fogStart) {
        return 1.0;
    } else if (vertexDistance >= fogEnd) {
        return 0.0;
    }

    return smoothstep(fogEnd, fogStart, vertexDistance);
}

float vanilla_fog_distance(vec3 pos, int shape) {
    if (shape == 0) {
        return length(pos);
    } else {
        float distXZ = length(pos.xz);
        float distY = abs(pos.y);
        return max(distXZ, distY);
    }
}

// Vanilla vertex shaders pass positions before the model-view transform.
#define fog_distance(pos, shape) (BetweenlandsFogDensity > 0.0 ? -(ModelViewMat * vec4(pos, 1.0)).z : vanilla_fog_distance(pos, shape))
