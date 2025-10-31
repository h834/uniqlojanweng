package jj;

import com.uniqlo.ja.catalogue.view.mobile.login.NewWebLoginActivity;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class gy implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18685a;

    /* renamed from: b, reason: collision with root package name */
    public final d60 f18686b;

    public gy(t9 t9Var, d60 d60Var) {
        this.f18685a = t9Var;
        this.f18686b = d60Var;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        xn.c cVar = (xn.c) obj;
        NewWebLoginActivity newWebLoginActivity = this.f18686b.f18306a;
        t9 t9Var = this.f18685a;
        cVar.f34826f0 = new fn.a(newWebLoginActivity, t9.c(t9Var), t9Var.I.get(), t9Var.D.get(), t9Var.H.get(), t9Var.Q0.get());
        cVar.g0 = t9Var.I.get();
        cVar.f34827h0 = t9Var.J.get();
        cVar.f34830k0 = t9.d(t9Var);
        cVar.f36274s0 = t9Var.S.get();
        cVar.f36275t0 = t9Var.K.get();
        cVar.f36276u0 = new an.r();
        cVar.f36277v0 = t9Var.H.get();
    }
}
