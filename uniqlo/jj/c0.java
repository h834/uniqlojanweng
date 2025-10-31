package jj;

import com.uniqlo.ja.catalogue.view.mobile.login.AccountRegistrationActivity;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class c0 implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18218a;

    /* renamed from: b, reason: collision with root package name */
    public final s8 f18219b;

    public c0(t9 t9Var, s8 s8Var) {
        this.f18218a = t9Var;
        this.f18219b = s8Var;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        jn.e eVar = (jn.e) obj;
        AccountRegistrationActivity accountRegistrationActivity = this.f18219b.f19570a;
        t9 t9Var = this.f18218a;
        eVar.f34826f0 = new fn.a(accountRegistrationActivity, t9.c(t9Var), t9Var.I.get(), t9Var.D.get(), t9Var.H.get(), t9Var.Q0.get());
        eVar.g0 = t9Var.I.get();
        eVar.f34827h0 = t9Var.J.get();
        eVar.f34830k0 = t9.d(t9Var);
        eVar.f20465s0 = t9Var.K.get();
        eVar.f20466t0 = new an.r();
    }
}
