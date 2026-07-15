#version 120

uniform sampler2D texture;
uniform sampler2D depthtex;
uniform mat4 modelViewInverse;
uniform mat4 projectionInverse;
uniform mat4 previousProjection;
uniform mat4 previousModelView;
uniform vec3 cameraPosition;
uniform vec3 previousCameraPosition;
uniform float strength;

varying vec4 texcoord;

void main() {
    vec3 color = texture2D(texture, texcoord.st).rgb;
    float depth = texture2D(depthtex, texcoord.st).x;
    vec4 clipPosition = vec4(texcoord.st, depth, 1.0) * 2.0 - 1.0;

    vec4 worldPosition = projectionInverse * clipPosition;
    worldPosition = modelViewInverse * worldPosition;
    worldPosition /= worldPosition.w;
    worldPosition.xyz += cameraPosition;

    vec4 previousPosition = worldPosition;
    previousPosition.xyz -= previousCameraPosition;
    previousPosition = previousModelView * previousPosition;
    previousPosition = previousProjection * previousPosition;
    previousPosition /= previousPosition.w;

    vec2 velocity = (clipPosition - previousPosition).st;
    velocity = velocity / (1.0 + length(velocity)) * strength * 0.01;
    vec2 coordinate = texcoord.st + velocity;

    float samples = 1.0;
    for (int i = 0; i < 30; ++i, coordinate += velocity) {
        if (coordinate.s > 1.0 || coordinate.t > 1.0 || coordinate.s < 0.0 || coordinate.t < 0.0) break;
        color += texture2D(texture, coordinate).rgb;
        samples += 1.0;
    }

    gl_FragColor = vec4(color / samples, 1.0);
}
