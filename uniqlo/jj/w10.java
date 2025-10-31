package jj;

import com.uniqlo.ja.catalogue.view.mobile.login.NewWebLoginActivity;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class w10 implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f20057a;

    /* renamed from: b, reason: collision with root package name */
    public final d60 f20058b;

    public w10(t9 t9Var, d60 d60Var) {
        this.f20057a = t9Var;
        this.f20058b = d60Var;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        qj.a aVar = (qj.a) obj;
        NewWebLoginActivity newWebLoginActivity = this.f20058b.f18306a;
        t9 t9Var = this.f20057a;
        aVar.f28495f0 = new fn.a(newWebLoginActivity, t9.c(t9Var), t9Var.I.get(), t9Var.D.get(), t9Var.H.get(), t9Var.Q0.get());
        aVar.g0 = t9.d(t9Var);
        aVar.f28496h0 = t9Var.I.get();
        aVar.f28497i0 = t9Var.K.get();
    }
}
