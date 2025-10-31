package jj;

import com.uniqlo.ja.catalogue.view.mobile.login.NewWebLoginActivity;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class a00 implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18077a;

    /* renamed from: b, reason: collision with root package name */
    public final d60 f18078b;

    public a00(t9 t9Var, d60 d60Var) {
        this.f18077a = t9Var;
        this.f18078b = d60Var;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        ko.f0 f0Var = (ko.f0) obj;
        NewWebLoginActivity newWebLoginActivity = this.f18078b.f18306a;
        t9 t9Var = this.f18077a;
        f0Var.f34826f0 = new fn.a(newWebLoginActivity, t9.c(t9Var), t9Var.I.get(), t9Var.D.get(), t9Var.H.get(), t9Var.Q0.get());
        f0Var.g0 = t9Var.I.get();
        f0Var.f34827h0 = t9Var.J.get();
        f0Var.f34830k0 = t9.d(t9Var);
        f0Var.f21558s0 = t9Var.K.get();
    }
}
