package jj;

import com.uniqlo.ja.catalogue.view.mobile.login.NewWebLoginActivity;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class tx implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19898a;

    /* renamed from: b, reason: collision with root package name */
    public final d60 f19899b;

    public tx(t9 t9Var, d60 d60Var) {
        this.f19898a = t9Var;
        this.f19899b = d60Var;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        sn.j jVar = (sn.j) obj;
        NewWebLoginActivity newWebLoginActivity = this.f19899b.f18306a;
        t9 t9Var = this.f19898a;
        jVar.f34826f0 = new fn.a(newWebLoginActivity, t9.c(t9Var), t9Var.I.get(), t9Var.D.get(), t9Var.H.get(), t9Var.Q0.get());
        jVar.g0 = t9Var.I.get();
        jVar.f34827h0 = t9Var.J.get();
        jVar.f34830k0 = t9.d(t9Var);
        jVar.f31189s0 = t9Var.S.get();
        jVar.f31190t0 = t9Var.K.get();
        jVar.f31191u0 = new an.r();
        t9Var.f19823u5.get();
        jVar.f31192v0 = t9Var.H.get();
    }
}
