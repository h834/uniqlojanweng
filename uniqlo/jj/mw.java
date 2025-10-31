package jj;

import com.uniqlo.ja.catalogue.view.mobile.login.NewWebLoginActivity;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class mw implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19153a;

    /* renamed from: b, reason: collision with root package name */
    public final d60 f19154b;

    public mw(t9 t9Var, d60 d60Var) {
        this.f19153a = t9Var;
        this.f19154b = d60Var;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        jn.e eVar = (jn.e) obj;
        NewWebLoginActivity newWebLoginActivity = this.f19154b.f18306a;
        t9 t9Var = this.f19153a;
        eVar.f34826f0 = new fn.a(newWebLoginActivity, t9.c(t9Var), t9Var.I.get(), t9Var.D.get(), t9Var.H.get(), t9Var.Q0.get());
        eVar.g0 = t9Var.I.get();
        eVar.f34827h0 = t9Var.J.get();
        eVar.f34830k0 = t9.d(t9Var);
        eVar.f20465s0 = t9Var.K.get();
        eVar.f20466t0 = new an.r();
    }
}
