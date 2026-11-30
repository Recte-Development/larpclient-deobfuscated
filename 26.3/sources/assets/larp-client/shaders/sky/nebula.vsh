#version 330
#moj_import <minecraft:dynamictransforms.glsl>
#moj_import <minecraft:projection.glsl>
in vec3 Position;
out vec3 skyDirection;
void main() {
    skyDirection = Position;
    // Project a direction (w = 0): view bobbing multiplies a translation into ProjMat, which would shift
    // this unit cube by degrees. Bob and hurt rotations still apply. Pin to the reverse-depth far plane.
    vec4 clip = ProjMat * vec4(mat3(ModelViewMat) * Position, 0.0);
    gl_Position = vec4(clip.xy, 0.0, clip.w);
}
