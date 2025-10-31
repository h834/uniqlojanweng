package jj;

import com.uniqlo.ja.catalogue.view.mobile.login.AccountRegistrationActivity;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class w4 implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f20064a;

    /* renamed from: b, reason: collision with root package name */
    public final s8 f20065b;

    public w4(t9 t9Var, s8 s8Var) {
        this.f20064a = t9Var;
        this.f20065b = s8Var;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        co.n nVar = (co.n) obj;
        AccountRegistrationActivity accountRegistrationActivity = this.f20065b.f19570a;
        t9 t9Var = this.f20064a;
        nVar.f7600f0 = new fn.a(accountRegistrationActivity, t9.c(t9Var), t9Var.I.get(), t9Var.D.get(), t9Var.H.get(), t9Var.Q0.get());
        t9Var.I.get();
        nVar.g0 = t9Var.J.get();
        nVar.f7601h0 = t9.d(t9Var);
        nVar.f7602i0 = t9Var.K.get();
        nVar.f7603j0 = new an.r();
        nVar.f7604k0 = t9Var.Q0.get();
        nVar.f7605l0 = t9Var.H.get();
    }
}
