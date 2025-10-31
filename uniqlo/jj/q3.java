package jj;

import com.uniqlo.ja.catalogue.view.mobile.login.AccountRegistrationActivity;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class q3 implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19395a;

    /* renamed from: b, reason: collision with root package name */
    public final s8 f19396b;

    public q3(t9 t9Var, s8 s8Var) {
        this.f19395a = t9Var;
        this.f19396b = s8Var;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        ko.o0 o0Var = (ko.o0) obj;
        AccountRegistrationActivity accountRegistrationActivity = this.f19396b.f19570a;
        t9 t9Var = this.f19395a;
        o0Var.f34826f0 = new fn.a(accountRegistrationActivity, t9.c(t9Var), t9Var.I.get(), t9Var.D.get(), t9Var.H.get(), t9Var.Q0.get());
        o0Var.g0 = t9Var.I.get();
        o0Var.f34827h0 = t9Var.J.get();
        o0Var.f34830k0 = t9.d(t9Var);
        o0Var.f21694s0 = t9Var.K.get();
    }
}
