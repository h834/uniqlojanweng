package h5;

import androidx.annotation.NonNull;
import g5.p;

/* compiled from: OperationImpl.java */
/* loaded from: classes.dex */
public final class o implements g5.p {

    /* renamed from: c, reason: collision with root package name */
    public final androidx.lifecycle.x<p.a> f15504c = new androidx.lifecycle.x<>();

    /* renamed from: d, reason: collision with root package name */
    public final r5.c<p.a.c> f15505d = new r5.c<>();

    public o() {
        a(g5.p.f14618b);
    }

    public final void a(@NonNull p.a aVar) {
        this.f15504c.i(aVar);
        boolean z10 = aVar instanceof p.a.c;
        r5.c<p.a.c> cVar = this.f15505d;
        if (z10) {
            cVar.i((p.a.c) aVar);
        } else if (aVar instanceof p.a.C0194a) {
            cVar.j(((p.a.C0194a) aVar).f14619a);
        }
    }
}
