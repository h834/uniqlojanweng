package jj;

import com.uniqlo.ja.catalogue.view.mobile.login.NewWebLoginActivity;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class cz implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18285a;

    /* renamed from: b, reason: collision with root package name */
    public final d60 f18286b;

    public cz(t9 t9Var, d60 d60Var) {
        this.f18285a = t9Var;
        this.f18286b = d60Var;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        ko.w wVar = (ko.w) obj;
        NewWebLoginActivity newWebLoginActivity = this.f18286b.f18306a;
        t9 t9Var = this.f18285a;
        wVar.f34826f0 = new fn.a(newWebLoginActivity, t9.c(t9Var), t9Var.I.get(), t9Var.D.get(), t9Var.H.get(), t9Var.Q0.get());
        wVar.g0 = t9Var.I.get();
        wVar.f34827h0 = t9Var.J.get();
        wVar.f34830k0 = t9.d(t9Var);
        wVar.f21751s0 = t9Var.K.get();
        wVar.f21752t0 = t9Var.H.get();
        wVar.f21753u0 = t9Var.S.get();
        wVar.f21754v0 = t9Var.P2.get();
    }
}
