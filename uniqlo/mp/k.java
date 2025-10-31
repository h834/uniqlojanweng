package mp;

import java.util.concurrent.ConcurrentHashMap;
import mp.h;

/* compiled from: CompressorRegistry.java */
/* loaded from: classes2.dex */
public final class k {

    /* renamed from: b, reason: collision with root package name */
    public static final k f23497b = new k(new h.a(), h.b.f23495a);

    /* renamed from: a, reason: collision with root package name */
    public final ConcurrentHashMap f23498a = new ConcurrentHashMap();

    public k(j... jVarArr) {
        for (j jVar : jVarArr) {
            this.f23498a.put(jVar.a(), jVar);
        }
    }
}
