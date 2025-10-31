package jj;

import com.uniqlo.ja.catalogue.view.mobile.login.NewWebLoginActivity;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class yz implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f20257a;

    /* renamed from: b, reason: collision with root package name */
    public final d60 f20258b;

    public yz(t9 t9Var, d60 d60Var) {
        this.f20257a = t9Var;
        this.f20258b = d60Var;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        ko.p0 p0Var = (ko.p0) obj;
        NewWebLoginActivity newWebLoginActivity = this.f20258b.f18306a;
        t9 t9Var = this.f20257a;
        p0Var.f34826f0 = new fn.a(newWebLoginActivity, t9.c(t9Var), t9Var.I.get(), t9Var.D.get(), t9Var.H.get(), t9Var.Q0.get());
        p0Var.g0 = t9Var.I.get();
        p0Var.f34827h0 = t9Var.J.get();
        p0Var.f34830k0 = t9.d(t9Var);
    }
}
