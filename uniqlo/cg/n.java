package cg;

import aj.t;
import java.util.concurrent.Executor;
import lq.v;

/* compiled from: ExecutorsModule_ProvidesBackgroundExecutorFactory.java */
/* loaded from: classes2.dex */
public final class n implements rf.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7417a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f7418b;

    public /* synthetic */ n(Object obj, int i10) {
        this.f7417a = i10;
        this.f7418b = obj;
    }

    @Override // wr.a
    public final Object get() {
        int i10 = this.f7417a;
        Object obj = this.f7418b;
        switch (i10) {
            case 0:
                Executor executor = ((m) obj).f7414a;
                t.x(executor);
                return executor;
            case 1:
                r rVar = (r) obj;
                rVar.getClass();
                a1.b bVar = new a1.b(rVar, 11);
                bq.a aVar = bq.a.BUFFER;
                int i11 = bq.e.f6943a;
                if (aVar != null) {
                    v c10 = new lq.c(bVar, aVar).c();
                    c10.f(new tq.c());
                    return c10;
                }
                throw new NullPointerException("mode is null");
            default:
                ((rg.b) obj).getClass();
                cq.b bVar2 = cq.a.f11238a;
                if (bVar2 != null) {
                    return bVar2;
                }
                throw new NullPointerException("scheduler == null");
        }
    }
}
