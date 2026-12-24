#version 150

in vec2 texCoord0;
out vec4 fragColor;

// Star Nest by Pablo Román Andrioli
// This content is under the MIT License.

//#define iterations 17
#define iterations 13
#define formuparam 0.51

//#define volsteps 20
#define volsteps 5
#define stepsize 0.25

#define tile   0.850

#define brightness 0.0015
#define darkmatter 0.300
#define distfading 0.730
#define saturation 0.850

uniform float u_msTime;
const float u_timeScale = 5e-11;
const float u_zoom = 4.8;
uniform float u_offsetX;
const float u_offsetY = 0.0;
const float u_offsetZ = 0.0;

void main(){


    vec2 uv = texCoord0;
    vec3 dir = vec3(uv*u_zoom, 1.0);
    float time = u_msTime * u_timeScale + 0.25;


    vec3 from = vec3(1.0,0.5,0.5);
    from += vec3(time*2.0,time,-2.0);
    from += vec3(u_offsetX, u_offsetY, u_offsetZ);

    //volumetric rendering
    float s = 0.1;
    float fade = 1.0;
    vec3 v=vec3(0.0);
    for (int r = 0; r < volsteps; r++) {
        vec3 p = from + s * dir * 0.5;
        p = abs(vec3(tile) - mod(p, vec3(tile*2.0))); // tiling fold
        float pa = 0.0, a = 0.0;
        for (int i = 0; i < iterations; i++) {
            p = abs(p) / dot(p, p) - formuparam; // the magic formula
            a += abs(length(p) - pa); // absolute sum of average change
            pa = length(p);
        }
        float dm = max(0.0, darkmatter - a * a * 0.001); //dark matter
        a *= a * a; // add contrast
        if (r > 6) fade *= 1.0 -dm ; // dark matter, don't render near
        //v+=vec3(dm,dm*.5,0.);
        v += fade;
        v += vec3(s, s*s, s*s*s*s) * a * brightness * fade; // coloring based on distance
        fade *= distfading; // distance fading
        s += stepsize;
    }
    v = mix(vec3(length(v)), v, saturation); //color adjust

    fragColor = vec4(v * 0.01 * vec3(0.4, 1.0, 1.0), 1.0);
}
