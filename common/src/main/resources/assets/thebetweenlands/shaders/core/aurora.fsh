#version 150

uniform sampler2D Sampler0;
in vec2 texCoord0;
in vec4 vertexColor;
out vec4 fragColor;

void main() {
    // The faint outer bands and the 500-tick fade must survive below vanilla's alpha cutoff.
    fragColor = texture(Sampler0, texCoord0) * vertexColor;
}
