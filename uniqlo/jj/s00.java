package jj;

import com.uniqlo.ja.catalogue.view.mobile.login.NewWebLoginActivity;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class s00 implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19550a;

    /* renamed from: b, reason: collision with root package name */
    public final d60 f19551b;

    public s00(t9 t9Var, d60 d60Var) {
        this.f19550a = t9Var;
        this.f19551b = d60Var;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        qo.h1 h1Var = (qo.h1) obj;
        NewWebLoginActivity newWebLoginActivity = this.f19551b.f18306a;
        t9 t9Var = this.f19550a;
        h1Var.f28685f0 = new fn.a(newWebLoginActivity, t9.c(t9Var), t9Var.I.get(), t9Var.D.get(), t9Var.H.get(), t9Var.Q0.get());
        h1Var.g0 = t9.d(t9Var);
        h1Var.f28686h0 = t9Var.F.get();
        t9Var.K.get();
    }
}
