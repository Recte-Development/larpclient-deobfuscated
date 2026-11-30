// Wet Ground and Snow Ground for Sodium 0.9 chunk terrain. SodiumTerrain inserts this ahead of
// Sodium's own fragment main(), renamed larp_sodium_main(), and routes Sodium's unfogged color
// through larp_wet(). It is never compiled on its own.
layout(std140) uniform LarpMaterial {
    vec4 WindTime;
    vec4 Water;
    vec4 WaterFlags;
    vec4 Wet;
    vec4 Modes;
    vec4 Sun;
    vec4 Sky;
    vec4 Camera;
    vec4 Snow;
    mat4 ViewProjection;
    mat4 InverseViewProjection;
    vec4 SnowTrailInfo;
    vec4 SnowTrailBounds;
    vec4 SnowTracks[48];
    vec4 CameraWorld;
};

#moj_import <larp-client:snow.glsl>
#moj_import <larp-client:snow_surface.glsl>
#moj_import <larp-client:wet_ground.glsl>

in vec3 larp_position;
in vec3 larp_base;
in float larp_sky;
in vec3 larp_light;
in float larp_snow_cap;
in float larp_snow_eligible;
float larp_mirror = 0.0;

vec4 larp_wet(vec4 color) {
    vec3 world = larp_position + CameraWorld.xyz;
    larp_mirror = wetSurface(color, larp_position, world, larp_sky, v_Color,
        u_FogColor.rgb, u_RenderFog, v_FragDistance.x);
    // Snow covers the wet mirror mask, as in the vanilla terrain material.
    if (Snow.x > 0.0 && larp_snow_eligible > .5) {
        vec3 face = normalize(cross(dFdx(larp_position), dFdy(larp_position)));
        if (dot(face, larp_position) > 0.0) face = -face;
        larp_mirror *= 1.0 - snowShade(color, face, larp_position, larp_base, world, larp_sky,
            larp_snow_cap, larp_light);
    }
    return color;
}

void larp_sodium_main();

void main() {
    larp_sodium_main();
    if (Modes.y > .5 && larp_mirror > .02) fragColor.a = .25 + .2 * (1.0 - clamp(larp_mirror, 0.0, 1.0));
}
