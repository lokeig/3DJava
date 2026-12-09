#version 330 core

layout(location = 0) in vec3 position;
layout(location = 1) in vec3 vertexColor;
layout(location = 2) in vec3 normal;
layout(location = 3) in vec2 UV;
layout(location = 4) in vec3 tangent;

uniform mat4 modelTransformation;
uniform mat4 cameraProjection;
uniform mat4 cameraView;

uniform mat4 normalMatrix;

out vec3 FragPos;
out vec3 Normal;
out vec3 FragColor;
out vec2 TexCoord;
out vec3 Tangent;

void main() {
    vec4 worldPosition = modelTransformation * vec4(position, 1.0);
    gl_Position = cameraProjection * cameraView * worldPosition;

    FragColor = vertexColor;
    FragPos = vec3(modelTransformation * vec4(position, 1.0));
    Normal = normalize(mat3(normalMatrix) * normal);
    TexCoord = UV;
    Tangent = tangent;
}