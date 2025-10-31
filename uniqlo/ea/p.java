package ea;

import java.util.HashMap;
import mf.g;

/* compiled from: ProtoEncoderDoNotUse.java */
/* loaded from: classes.dex */
public abstract class p {

    /* renamed from: a, reason: collision with root package name */
    public static final mf.g f12684a;

    static {
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        lf.a aVar = g.a.f23192a;
        hashMap.put(p.class, e.f12637a);
        hashMap2.remove(p.class);
        hashMap.put(ha.a.class, a.f12624a);
        hashMap2.remove(ha.a.class);
        hashMap.put(ha.f.class, g.f12642a);
        hashMap2.remove(ha.f.class);
        hashMap.put(ha.d.class, d.f12634a);
        hashMap2.remove(ha.d.class);
        hashMap.put(ha.c.class, c.f12631a);
        hashMap2.remove(ha.c.class);
        hashMap.put(ha.b.class, b.f12629a);
        hashMap2.remove(ha.b.class);
        hashMap.put(ha.e.class, f.f12639a);
        hashMap2.remove(ha.e.class);
        f12684a = new mf.g(new HashMap(hashMap), new HashMap(hashMap2), aVar);
    }

    public abstract ha.a a();
}
