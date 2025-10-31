package qg;

import ac.g;
import ba.i;
import fe.f;

/* compiled from: FirebasePerformanceModule_ProvidesFirebaseAppFactory.java */
/* loaded from: classes2.dex */
public final class c implements lp.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28487a;

    /* renamed from: b, reason: collision with root package name */
    public final a f28488b;

    public /* synthetic */ c(a aVar, int i10) {
        this.f28487a = i10;
        this.f28488b = aVar;
    }

    @Override // wr.a
    public final Object get() {
        int i10 = this.f28487a;
        a aVar = this.f28488b;
        switch (i10) {
            case 0:
                f fVar = aVar.f28481a;
                g.f(fVar);
                return fVar;
            default:
                fg.b<i> bVar = aVar.f28484d;
                g.f(bVar);
                return bVar;
        }
    }
}
