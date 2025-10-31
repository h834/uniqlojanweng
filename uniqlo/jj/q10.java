package jj;

import com.uniqlo.ja.catalogue.view.mobile.login.NewWebLoginActivity;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class q10 implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19390a;

    /* renamed from: b, reason: collision with root package name */
    public final d60 f19391b;

    public q10(t9 t9Var, d60 d60Var) {
        this.f19390a = t9Var;
        this.f19391b = d60Var;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        ap.g gVar = (ap.g) obj;
        NewWebLoginActivity newWebLoginActivity = this.f19391b.f18306a;
        t9 t9Var = this.f19390a;
        gVar.f6165f0 = new fn.a(newWebLoginActivity, t9.c(t9Var), t9Var.I.get(), t9Var.D.get(), t9Var.H.get(), t9Var.Q0.get());
        gVar.g0 = t9.d(t9Var);
        t9Var.I.get();
        t9Var.J.get();
        t9Var.H.get();
        gVar.f6166h0 = t9Var.K.get();
        gVar.f6167i0 = new an.r();
    }
}
