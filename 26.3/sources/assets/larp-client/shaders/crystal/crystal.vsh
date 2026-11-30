#version 330 core
// Crystal View: camera-relative ENTITY vertices. UV1 and UV2 carry two full floats.
layout(std140) uniform DynamicTransforms {
    mat4 ModelViewMat; vec4 ColorModulator; vec3 ModelOffset; mat4 TextureMat;
};
layout(std140) uniform Projection { mat4 ProjMat; };
layout(std140) uniform CrystalParameters {
    vec4 CrystalA; vec4 CrystalB; vec4 CrystalRight; vec4 CrystalUp; vec4 CrystalBack;
};
in vec3 Position;
in vec4 Color;
in vec2 UV0;
in ivec2 UV1;
in ivec2 UV2;
in vec3 Normal;
out vec3 vPos;
out vec3 vView;
out vec2 vUV;
out vec4 vColor;
out vec2 vAux;
out vec3 vNormal;
void main() {
    vec4 view = ModelViewMat * vec4(Position, 1.0);
    gl_Position = ProjMat * view;
    vView = view.xyz;
    // Camera-relative world position, independent of how the pose and view matrices split the rotation.
    vPos = CrystalRight.xyz * view.x + CrystalUp.xyz * view.y + CrystalBack.xyz * view.z;
    vUV = UV0;
    vColor = Color;
    vNormal = Normal;
    vAux = vec2(uintBitsToFloat((uint(UV1.x) & 65535u) | ((uint(UV1.y) & 65535u) << 16)),
                uintBitsToFloat((uint(UV2.x) & 65535u) | ((uint(UV2.y) & 65535u) << 16)));
}
