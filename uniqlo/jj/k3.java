package jj;

import com.uniqlo.ja.catalogue.view.mobile.login.AccountRegistrationActivity;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class k3 implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18909a;

    /* renamed from: b, reason: collision with root package name */
    public final s8 f18910b;

    public k3(t9 t9Var, s8 s8Var) {
        this.f18909a = t9Var;
        this.f18910b = s8Var;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        ko.p0 p0Var = (ko.p0) obj;
        AccountRegistrationActivity accountRegistrationActivity = this.f18910b.f19570a;
        t9 t9Var = this.f18909a;
        p0Var.f34826f0 = new fn.a(accountRegistrationActivity, t9.c(t9Var), t9Var.I.get(), t9Var.D.get(), t9Var.H.get(), t9Var.Q0.get());
        p0Var.g0 = t9Var.I.get();
        p0Var.f34827h0 = t9Var.J.get();
        p0Var.f34830k0 = t9.d(t9Var);
    }
}
