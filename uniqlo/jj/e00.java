package jj;

import com.uniqlo.ja.catalogue.view.mobile.login.NewWebLoginActivity;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class e00 implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18451a;

    /* renamed from: b, reason: collision with root package name */
    public final d60 f18452b;

    public e00(t9 t9Var, d60 d60Var) {
        this.f18451a = t9Var;
        this.f18452b = d60Var;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        ko.o0 o0Var = (ko.o0) obj;
        NewWebLoginActivity newWebLoginActivity = this.f18452b.f18306a;
        t9 t9Var = this.f18451a;
        o0Var.f34826f0 = new fn.a(newWebLoginActivity, t9.c(t9Var), t9Var.I.get(), t9Var.D.get(), t9Var.H.get(), t9Var.Q0.get());
        o0Var.g0 = t9Var.I.get();
        o0Var.f34827h0 = t9Var.J.get();
        o0Var.f34830k0 = t9.d(t9Var);
        o0Var.f21694s0 = t9Var.K.get();
    }
}
