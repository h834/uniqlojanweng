package jj;

import com.uniqlo.ja.catalogue.view.mobile.login.NewWebLoginActivity;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class sw implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19654a;

    /* renamed from: b, reason: collision with root package name */
    public final d60 f19655b;

    public sw(t9 t9Var, d60 d60Var) {
        this.f19654a = t9Var;
        this.f19655b = d60Var;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        ho.d dVar = (ho.d) obj;
        NewWebLoginActivity newWebLoginActivity = this.f19655b.f18306a;
        t9 t9Var = this.f19654a;
        dVar.f16100v0 = new fn.a(newWebLoginActivity, t9.c(t9Var), t9Var.I.get(), t9Var.D.get(), t9Var.H.get(), t9Var.Q0.get());
        dVar.f16101w0 = t9.d(t9Var);
        dVar.f16102x0 = new an.r();
    }
}
