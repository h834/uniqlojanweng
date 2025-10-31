package np;

import io.grpc.l;
import java.util.List;
import java.util.Map;
import np.v2;

/* compiled from: ScParser.java */
/* loaded from: classes2.dex */
public final class s2 extends l.f {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f25262a;

    /* renamed from: b, reason: collision with root package name */
    public final int f25263b;

    /* renamed from: c, reason: collision with root package name */
    public final int f25264c;

    /* renamed from: d, reason: collision with root package name */
    public final i f25265d;

    public s2(boolean z10, int i10, int i11, i iVar) {
        this.f25262a = z10;
        this.f25263b = i10;
        this.f25264c = i11;
        this.f25265d = iVar;
    }

    @Override // io.grpc.l.f
    public final l.b a(Map<String, ?> map) {
        List<v2.a> d5;
        l.b bVar;
        try {
            i iVar = this.f25265d;
            iVar.getClass();
            Object obj = null;
            if (map != null) {
                try {
                    d5 = v2.d(v2.b(map));
                } catch (RuntimeException e10) {
                    bVar = new l.b(mp.l0.f23502g.h("can't parse load balancer configuration").g(e10));
                }
            } else {
                d5 = null;
            }
            if (d5 != null && !d5.isEmpty()) {
                bVar = v2.c(d5, iVar.f24908a);
            } else {
                bVar = null;
            }
            if (bVar != null) {
                mp.l0 l0Var = bVar.f17248a;
                if (l0Var != null) {
                    return new l.b(l0Var);
                }
                obj = bVar.f17249b;
            }
            return new l.b(x1.a(map, this.f25262a, this.f25263b, this.f25264c, obj));
        } catch (RuntimeException e11) {
            return new l.b(mp.l0.f23502g.h("failed to parse service config").g(e11));
        }
    }
}
