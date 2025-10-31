package cg;

import aj.t;

/* compiled from: ApiClientModule_ProvidesFirebaseInstallationsFactory.java */
/* loaded from: classes2.dex */
public final class g implements rf.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7402a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f7403b;

    public /* synthetic */ g(Object obj, int i10) {
        this.f7402a = i10;
        this.f7403b = obj;
    }

    @Override // wr.a
    public final Object get() {
        int i10 = this.f7402a;
        Object obj = this.f7403b;
        switch (i10) {
            case 0:
                gg.c cVar = ((c) obj).f7391b;
                t.x(cVar);
                return cVar;
            default:
                ((rg.b) obj).getClass();
                bq.p pVar = ur.a.f32785a;
                t.x(pVar);
                return pVar;
        }
    }
}
