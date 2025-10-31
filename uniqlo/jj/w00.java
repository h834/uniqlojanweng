package jj;

import com.uniqlo.ja.catalogue.view.mobile.login.NewWebLoginActivity;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class w00 implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f20053a;

    /* renamed from: b, reason: collision with root package name */
    public final d60 f20054b;

    public w00(t9 t9Var, d60 d60Var) {
        this.f20053a = t9Var;
        this.f20054b = d60Var;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        bp.m mVar = (bp.m) obj;
        NewWebLoginActivity newWebLoginActivity = this.f20054b.f18306a;
        t9 t9Var = this.f20053a;
        mVar.f34826f0 = new fn.a(newWebLoginActivity, t9.c(t9Var), t9Var.I.get(), t9Var.D.get(), t9Var.H.get(), t9Var.Q0.get());
        mVar.g0 = t9Var.I.get();
        mVar.f34827h0 = t9Var.J.get();
        mVar.f34830k0 = t9.d(t9Var);
    }
}
