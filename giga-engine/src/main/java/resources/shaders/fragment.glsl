#version 330 core

#define NR_POINT_LIGHTS 4
#define NR_DIRECTIONAL_LIGHTS 4

struct MaterialNode {
    vec3 color;
    sampler2D image;
    bool usesImage;
};

struct Material {
    MaterialNode ambient;
    MaterialNode diffuse;
    MaterialNode specular;
    MaterialNode normal;
    float shininess;
};

struct DirectionalLight {
    vec3 color;
    vec3 direction;
    float intensity;
};

struct PointLight {
    vec3 color;
    vec3 position;
    float intensity;
    float range;
};

struct AmbientLight {
    vec3 color;
    float intensity;
};

uniform Material material;

uniform int numDirectionalLights;
uniform int numPointLights;

uniform DirectionalLight directionalLights[NR_DIRECTIONAL_LIGHTS];
uniform PointLight pointLights[NR_POINT_LIGHTS];

uniform AmbientLight ambientLight;

uniform vec3 viewPos;

in vec3 FragColor;
in vec3 FragPos;
in vec3 Normal;
in vec2 TexCoord;
in vec3 Tangent;

out vec4 pixelColor;


vec3 getMaterialValue(MaterialNode node) {
    if (node.usesImage) {
        return texture(node.image, TexCoord).rgb;
    }
    return node.color;
}

vec3 calculateDirectionalLight(DirectionalLight light, vec3 normal, vec3 viewDir) {
    vec3 lightDir = normalize(-light.direction);

    float diff = max(dot(normal, lightDir), 0.0);
    vec3 diffuse = light.color * (diff * getMaterialValue(material.diffuse)) * light.intensity;

    vec3 reflectDir = reflect(-lightDir, normal);
    float spec = pow(max(dot(viewDir, reflectDir), 0.0), material.shininess);
    vec3 specular = light.color * (spec * getMaterialValue(material.specular)) * light.intensity;

    return diffuse + specular;
}

vec3 calculatePointLight(PointLight light, vec3 normal, vec3 fragPos, vec3 viewDir) {
    vec3 lightOffset = light.position - fragPos;
    float distance = length(lightOffset);

    if (distance >= light.range) {
        return vec3(0.0);
    }
    vec3 lightDir = normalize(lightOffset);

    float diff = max(dot(normal, lightDir), 0.0);
    vec3 diffuse = light.color * (diff * getMaterialValue(material.diffuse)) * light.intensity;

    vec3 reflectDir = reflect(-lightDir, normal);
    float spec = pow(max(dot(viewDir, reflectDir), 0.0), material.shininess);
    vec3 specular = light.color * (spec * getMaterialValue(material.specular)) * light.intensity;

    float attenuation = 1.0 - (distance / light.range);
    attenuation *= attenuation;

    return (diffuse + specular) * attenuation;
}

void main() {
    vec3 normalTexture = getMaterialValue(material.normal) * 2.0 - 1.0;
    vec3 bitangent = normalize(cross(Normal, Tangent));
    mat3 TBN = mat3(Tangent, bitangent, Normal);

    vec3 normal = normalize(TBN * normalTexture);

    vec3 viewDir = normalize(viewPos - FragPos);

    vec3 ambient = getMaterialValue(material.ambient) * ambientLight.color * ambientLight.intensity;
    
    vec3 lighting = ambient;

    for (int i = 0; i < numDirectionalLights; i++) {
        lighting += calculateDirectionalLight(directionalLights[i], normal, viewDir);
    }
    for (int i = 0; i < numPointLights; i++) {
        lighting += calculatePointLight(pointLights[i], normal, FragPos, viewDir);
    }
    vec3 result = lighting * FragColor;

    pixelColor = vec4(result, 1.0);
}