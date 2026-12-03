import math, wave, struct, pathlib
out=pathlib.Path("app/src/main/res/raw")
out.mkdir(parents=True,exist_ok=True)
rate=22050
for name in ("vuvuzela","sirena","bocina","mezcla"):
    data=bytearray()
    phase=0
    for i in range(rate*6):
        t=i/rate
        phase+=2*math.pi*(650+250*math.sin(2*math.pi*t/3))/rate
        v=math.sin(2*math.pi*235*t)+0.5*math.sin(2*math.pi*470*t)
        s=math.sin(phase)
        b=math.sin(2*math.pi*180*t)*(1 if t%1.5<1 else 0)
        x={"vuvuzela":v,"sirena":s,"bocina":b,"mezcla":(v+s+b)/3}[name]
        sample=int(18000*math.tanh(3*x))
        data.extend(struct.pack("<h",sample))
    with wave.open(str(out/(name+".wav")),"wb") as f:
        f.setparams((1,2,rate,0,"NONE","not compressed"))
        f.writeframes(data)
