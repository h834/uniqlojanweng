package mp;

import java.nio.charset.Charset;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import mp.h;

/* compiled from: DecompressorRegistry.java */
/* loaded from: classes2.dex */
public final class q {

    /* renamed from: c, reason: collision with root package name */
    public static final wd.g f23544c = new wd.g(String.valueOf(','));

    /* renamed from: d, reason: collision with root package name */
    public static final q f23545d = new q(h.b.f23495a, false, new q(new h.a(), true, new q()));

    /* renamed from: a, reason: collision with root package name */
    public final Map<String, a> f23546a;

    /* renamed from: b, reason: collision with root package name */
    public final byte[] f23547b;

    /* compiled from: DecompressorRegistry.java */
    /* loaded from: classes2.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        public final p f23548a;

        /* renamed from: b, reason: collision with root package name */
        public final boolean f23549b;

        public a(p pVar, boolean z10) {
            aj.t.t(pVar, "decompressor");
            this.f23548a = pVar;
            this.f23549b = z10;
        }
    }

    public q(h hVar, boolean z10, q qVar) {
        String a10 = hVar.a();
        aj.t.n("Comma is currently not allowed in message encoding", !a10.contains(","));
        int size = qVar.f23546a.size();
        LinkedHashMap linkedHashMap = new LinkedHashMap(qVar.f23546a.containsKey(hVar.a()) ? size : size + 1);
        for (a aVar : qVar.f23546a.values()) {
            String a11 = aVar.f23548a.a();
            if (!a11.equals(a10)) {
                linkedHashMap.put(a11, new a(aVar.f23548a, aVar.f23549b));
            }
        }
        linkedHashMap.put(a10, new a(hVar, z10));
        Map<String, a> unmodifiableMap = Collections.unmodifiableMap(linkedHashMap);
        this.f23546a = unmodifiableMap;
        HashSet hashSet = new HashSet(unmodifiableMap.size());
        for (Map.Entry<String, a> entry : unmodifiableMap.entrySet()) {
            if (entry.getValue().f23549b) {
                hashSet.add(entry.getKey());
            }
        }
        Set unmodifiableSet = Collections.unmodifiableSet(hashSet);
        wd.g gVar = f23544c;
        gVar.getClass();
        Iterator it = unmodifiableSet.iterator();
        StringBuilder sb2 = new StringBuilder();
        gVar.a(sb2, it);
        this.f23547b = sb2.toString().getBytes(Charset.forName("US-ASCII"));
    }

    public q() {
        this.f23546a = new LinkedHashMap(0);
        this.f23547b = new byte[0];
    }
}
