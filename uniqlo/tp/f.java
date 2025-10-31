package tp;

import aj.t;
import io.grpc.h;

/* compiled from: GracefulSwitchLoadBalancer.java */
/* loaded from: classes2.dex */
public final class f extends c {

    /* renamed from: a, reason: collision with root package name */
    public io.grpc.h f31823a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ e f31824b;

    public f(e eVar) {
        this.f31824b = eVar;
    }

    @Override // tp.c, io.grpc.h.e
    public final void f(mp.l lVar, h.j jVar) {
        boolean z10;
        io.grpc.h hVar = this.f31823a;
        e eVar = this.f31824b;
        io.grpc.h hVar2 = eVar.f31818k;
        if (hVar == hVar2) {
            t.D("there's pending lb while current lb has been out of READY", eVar.f31821n);
            eVar.f31819l = lVar;
            eVar.f31820m = jVar;
            if (lVar == mp.l.READY) {
                eVar.h();
                return;
            }
            return;
        }
        if (hVar == eVar.f31816i) {
            if (lVar == mp.l.READY) {
                z10 = true;
            } else {
                z10 = false;
            }
            eVar.f31821n = z10;
            if (!z10 && hVar2 != eVar.f31814f) {
                eVar.h();
            } else {
                eVar.f31815g.f(lVar, jVar);
            }
        }
    }

    @Override // tp.c
    public final h.e g() {
        return this.f31824b.f31815g;
    }
}
