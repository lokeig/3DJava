#version 330 core
struct Material {
    vec3 ambient;
    vec3 diffuse;
    vec3 specular;
    float shininess;
};

uniform Material material;

in vec3 FragColor;
in vec3 FragPos;
in vec3 Normal;

uniform vec3 viewPos;

out vec4 pixelColor;

void main() {
    vec3 lightColor = vec3(1.0);

    // AMBIENT LIGHT //
    vec3 ambient = material.ambient * lightColor;

    // DIFFUSE LIGHT //
    // vec3 lightPos = vec3(0.0);
    // vec3 lightDir = normalize(lightPos - FragPos);
    vec3 lightDir = normalize(vec3(0.5, 0.7, 1.0));
    float diff = max(dot(Normal, lightDir), 0.0);
    vec3 diffuse = lightColor * (diff * material.diffuse);

    // SPECULAR LIGHT //
    vec3 viewDir = normalize(viewPos - FragPos);
    vec3 reflectDir = reflect(-lightDir, Normal);
    float spec = pow(max(dot(viewDir, reflectDir), 0.0), material.shininess);
    vec3 specular = lightColor * (spec * material.specular);


    vec3 result = (ambient + diffuse + specular) * FragColor;
    pixelColor = vec4(result, 1.0);
}