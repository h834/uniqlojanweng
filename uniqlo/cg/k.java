package cg;

import ag.h0;
import ag.l0;
import aj.t;
import java.util.concurrent.Executor;

/* compiled from: AppMeasurementModule_ProvidesAnalyticsConnectorFactory.java */
/* loaded from: classes2.dex */
public final class k implements rf.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7411a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f7412b;

    public /* synthetic */ k(Object obj, int i10) {
        this.f7411a = i10;
        this.f7412b = obj;
    }

    @Override // wr.a
    public final Object get() {
        int i10 = this.f7411a;
        Object obj = this.f7412b;
        switch (i10) {
            case 0:
                l0 l0Var = ((j) obj).f7409a;
                t.x(l0Var);
                return l0Var;
            case 1:
                Executor executor = ((m) obj).f7415b;
                t.x(executor);
                return executor;
            case 2:
                ((o1.d) obj).getClass();
                return "firebaseinappmessaging.googleapis.com";
            default:
                h0 h0Var = ((r) obj).f7423a;
                t.x(h0Var);
                return h0Var;
        }
    }
}
