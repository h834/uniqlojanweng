package jj;

import com.uniqlo.ja.catalogue.view.mobile.login.NewWebLoginActivity;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class sy implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19658a;

    /* renamed from: b, reason: collision with root package name */
    public final d60 f19659b;

    public sy(t9 t9Var, d60 d60Var) {
        this.f19658a = t9Var;
        this.f19659b = d60Var;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        bo.a aVar = (bo.a) obj;
        NewWebLoginActivity newWebLoginActivity = this.f19659b.f18306a;
        t9 t9Var = this.f19658a;
        aVar.f6859v0 = new fn.a(newWebLoginActivity, t9.c(t9Var), t9Var.I.get(), t9Var.D.get(), t9Var.H.get(), t9Var.Q0.get());
        aVar.f6860w0 = t9.d(t9Var);
        aVar.f6861x0 = new an.r();
        aVar.f6862y0 = t9Var.J.get();
    }
}
