package jj;

import com.uniqlo.ja.catalogue.view.mobile.login.NewWebLoginActivity;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class k10 implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18905a;

    /* renamed from: b, reason: collision with root package name */
    public final d60 f18906b;

    public k10(t9 t9Var, d60 d60Var) {
        this.f18905a = t9Var;
        this.f18906b = d60Var;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        co.n nVar = (co.n) obj;
        NewWebLoginActivity newWebLoginActivity = this.f18906b.f18306a;
        t9 t9Var = this.f18905a;
        nVar.f7600f0 = new fn.a(newWebLoginActivity, t9.c(t9Var), t9Var.I.get(), t9Var.D.get(), t9Var.H.get(), t9Var.Q0.get());
        t9Var.I.get();
        nVar.g0 = t9Var.J.get();
        nVar.f7601h0 = t9.d(t9Var);
        nVar.f7602i0 = t9Var.K.get();
        nVar.f7603j0 = new an.r();
        nVar.f7604k0 = t9Var.Q0.get();
        nVar.f7605l0 = t9Var.H.get();
    }
}
