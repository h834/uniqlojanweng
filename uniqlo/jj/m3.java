package jj;

import com.uniqlo.ja.catalogue.view.mobile.login.AccountRegistrationActivity;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class m3 implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19042a;

    /* renamed from: b, reason: collision with root package name */
    public final s8 f19043b;

    public m3(t9 t9Var, s8 s8Var) {
        this.f19042a = t9Var;
        this.f19043b = s8Var;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        ko.f0 f0Var = (ko.f0) obj;
        AccountRegistrationActivity accountRegistrationActivity = this.f19043b.f19570a;
        t9 t9Var = this.f19042a;
        f0Var.f34826f0 = new fn.a(accountRegistrationActivity, t9.c(t9Var), t9Var.I.get(), t9Var.D.get(), t9Var.H.get(), t9Var.Q0.get());
        f0Var.g0 = t9Var.I.get();
        f0Var.f34827h0 = t9Var.J.get();
        f0Var.f34830k0 = t9.d(t9Var);
        f0Var.f21558s0 = t9Var.K.get();
    }
}
