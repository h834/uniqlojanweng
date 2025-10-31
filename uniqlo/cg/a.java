package cg;

import ag.j0;
import aj.t;
import android.app.Application;
import bq.m;
import java.util.concurrent.Executor;
import lq.u;
import lq.v;

/* compiled from: AnalyticsEventsModule_ProvidesAnalyticsConnectorEventsFactory.java */
/* loaded from: classes2.dex */
public final class a implements rf.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7384a;

    /* renamed from: b, reason: collision with root package name */
    public final wr.a f7385b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f7386c;

    public /* synthetic */ a(Object obj, wr.a aVar, int i10) {
        this.f7384a = i10;
        this.f7386c = obj;
        this.f7385b = aVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v5, types: [lq.s] */
    /* JADX WARN: Type inference failed for: r2v8, types: [lq.u] */
    /* JADX WARN: Type inference failed for: r2v9, types: [lq.t] */
    /* JADX WARN: Type inference failed for: r3v8, types: [lq.r] */
    public final eq.a a() {
        lq.n nVar;
        int i10 = this.f7384a;
        wr.a aVar = this.f7385b;
        Object obj = this.f7386c;
        switch (i10) {
            case 0:
                ag.b bVar = (ag.b) aVar.get();
                ((t) obj).getClass();
                v vVar = bVar.f852b;
                t.x(vVar);
                return vVar;
            default:
                Application application = (Application) aVar.get();
                ((o) obj).getClass();
                ag.o oVar = new ag.o();
                bq.a aVar2 = bq.a.BUFFER;
                vr.a<String> aVar3 = oVar.f936e;
                aVar3.getClass();
                lq.n nVar2 = new lq.n(aVar3);
                int i11 = m.a.f6944a[aVar2.ordinal()];
                if (i11 != 1) {
                    if (i11 != 2) {
                        if (i11 != 3) {
                            if (i11 != 4) {
                                int i12 = bq.e.f6943a;
                                t.g0(i12, "bufferSize");
                                nVar2 = new lq.r(nVar2, i12);
                            } else {
                                nVar = new lq.t(nVar2);
                            }
                        }
                        v c10 = nVar2.c();
                        c10.f(new tq.c());
                        application.registerActivityLifecycleCallbacks(oVar);
                        return c10;
                    }
                    nVar = new u(nVar2);
                } else {
                    nVar = new lq.s(nVar2);
                }
                nVar2 = nVar;
                v c102 = nVar2.c();
                c102.f(new tq.c());
                application.registerActivityLifecycleCallbacks(oVar);
                return c102;
        }
    }

    @Override // wr.a
    public final Object get() {
        int i10 = this.f7384a;
        wr.a aVar = this.f7385b;
        Object obj = this.f7386c;
        switch (i10) {
            case 0:
                return a();
            case 1:
                Executor executor = (Executor) aVar.get();
                ((l) obj).getClass();
                return new ag.i(executor);
            case 2:
                return a();
            default:
                Application application = (Application) aVar.get();
                ((rg.b) obj).getClass();
                return new j0(application, "fiam_eligible_campaigns_cache_file");
        }
    }
}
