#version 120

uniform sampler2D DiffuseSampler;
uniform sampler2D PrevSampler;
uniform float Weight;

varying vec2 texCoord;

void main() {
    vec4 current = texture2D(DiffuseSampler, texCoord);
    vec4 previous = texture2D(PrevSampler, texCoord);
    gl_FragColor = vec4(mix(previous.rgb, current.rgb, Weight), 1.0);
}
