package jj;

import com.uniqlo.ja.catalogue.view.mobile.login.NewWebLoginActivity;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class wz implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f20117a;

    /* renamed from: b, reason: collision with root package name */
    public final d60 f20118b;

    public wz(t9 t9Var, d60 d60Var) {
        this.f20117a = t9Var;
        this.f20118b = d60Var;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        ko.d0 d0Var = (ko.d0) obj;
        NewWebLoginActivity newWebLoginActivity = this.f20118b.f18306a;
        t9 t9Var = this.f20117a;
        d0Var.f21517f0 = new fn.a(newWebLoginActivity, t9.c(t9Var), t9Var.I.get(), t9Var.D.get(), t9Var.H.get(), t9Var.Q0.get());
        d0Var.g0 = t9.d(t9Var);
        d0Var.f21518h0 = t9Var.I.get();
        d0Var.f21519i0 = new an.r();
    }
}
