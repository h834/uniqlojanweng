package cg;

import ag.u0;
import aj.t;
import android.app.Application;

/* compiled from: ApiClientModule_ProvidesSharedPreferencesUtilsFactory.java */
/* loaded from: classes2.dex */
public final class h implements rf.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7404a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f7405b;

    public /* synthetic */ h(Object obj, int i10) {
        this.f7404a = i10;
        this.f7405b = obj;
    }

    @Override // wr.a
    public final Object get() {
        int i10 = this.f7404a;
        Object obj = this.f7405b;
        switch (i10) {
            case 0:
                return new u0(((c) obj).f7390a);
            case 1:
                Application application = ((l) obj).f7413a;
                t.x(application);
                return application;
            default:
                ((rg.b) obj).getClass();
                bq.p pVar = ur.a.f32786b;
                t.x(pVar);
                return pVar;
        }
    }
}
