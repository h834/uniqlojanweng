package qg;

import ac.g;
import com.google.firebase.perf.session.SessionManager;

/* compiled from: FirebasePerformanceModule_ProvidesConfigResolverFactory.java */
/* loaded from: classes2.dex */
public final class b implements lp.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28485a;

    /* renamed from: b, reason: collision with root package name */
    public final a f28486b;

    public /* synthetic */ b(a aVar, int i10) {
        this.f28485a = i10;
        this.f28486b = aVar;
    }

    @Override // wr.a
    public final Object get() {
        int i10 = this.f28485a;
        a aVar = this.f28486b;
        switch (i10) {
            case 0:
                aVar.getClass();
                pg.a e10 = pg.a.e();
                g.f(e10);
                return e10;
            default:
                aVar.getClass();
                SessionManager sessionManager = SessionManager.getInstance();
                g.f(sessionManager);
                return sessionManager;
        }
    }
}
