// Snow Ground's powder surface, shared by the vanilla and Sodium terrain fragment stages. Import
// after the LarpMaterial block and snow.glsl. It reads screen-space derivatives, so unlike
// snow.glsl it belongs in fragment stages only.
// face: the geometric normal facing the camera; position: camera-relative after relief;
// base: camera-relative before relief; world: absolute; light: lightmap color.
float snowShade(inout vec4 color, vec3 face, vec3 position, vec3 base, vec3 world, float skyLight, float cap, vec3 light) {
    float exposed=smoothstep(.92,.99,skyLight);
    float top=smoothstep(.58,.93,face.y);
    float lip=smoothstep(.82,.99,cap)*smoothstep(-.6,-.2,face.y);
    float tracks=snowTrack(base,0.0);
    float amount=max(top,lip*.86)*exposed*snowCoverage(world.xz)*(1.0-tracks);
    if (amount<.001) return 0.0;
    float distance=length(position);
    vec2 p=world.xz;
    float drift=snowDrift(p);
    vec2 slope=vec2(0);
    float detail=1.0-smoothstep(18.0,65.0,distance);
    if (Snow.w>.5) {
        float h=snowDrift(p);
        slope=vec2(snowDrift(p+vec2(.12,0))-h,snowDrift(p+vec2(0,.12))-h)*Snow.y*1.5;
        float ripple=cos(dot(p,vec2(1.4,3.2))+snowNoise(p*.4)*3.0);
        slope+=vec2(1.4,3.2)*ripple*.009*Snow.y*detail;
    }
    vec3 normal=normalize(face+vec3(-slope.x,0,-slope.y)*top);
    vec3 sun=normalize(Sun.xyz), view=normalize(-position);
    float diffuse=max(dot(normal,sun),0.0)*Sun.w;
    float crease=mix(.76,1.0,smoothstep(.16,.8,drift));
    if (Snow.w>.5 && detail>0.0) {
        vec2 powder=p*18.0;
        float resolved=1.0-smoothstep(.25,1.0,max(length(dFdx(powder)),length(dFdy(powder))));
        crease*=1.0+(snowNoise(powder)-.5)*.12*resolved*detail;
    }
    vec3 shade=mix(vec3(.57,.67,.82),vec3(.96,.975,1.0),.42+.58*diffuse);
    crease += tracks*(1.0-tracks)*.24; // Soft raised-looking powder rim around the displaced trail.
    vec3 snow=shade*light*crease;
    // Broad forward scattering gives powder a soft rim without turning it into a mirror.
    snow+=vec3(.09,.10,.12)*pow(max(dot(-view,sun),0.0),4.0)*Sun.w*top*light;
    if (Snow.w>1.5 && Snow.z>0.0 && detail>0.0) {
        vec2 grain=p*72.0;
        float visibility=1.0-smoothstep(.18,.75,max(length(dFdx(grain)),length(dFdy(grain))));
        float crystal=smoothstep(.973,.998,snowRandom(floor(grain)));
        float glint=pow(max(dot(normal,normalize(sun+view)),0.0),28.0);
        snow+=vec3(1.0,.96,.86)*crystal*glint*visibility*detail*Snow.z*Sun.w*1.1*light;
    }
    color.rgb=mix(color.rgb,snow,amount);
    return amount;
}
