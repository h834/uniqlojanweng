package jj;

import com.uniqlo.ja.catalogue.view.mobile.login.AccountRegistrationActivity;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class i3 implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18774a;

    /* renamed from: b, reason: collision with root package name */
    public final s8 f18775b;

    public i3(t9 t9Var, s8 s8Var) {
        this.f18774a = t9Var;
        this.f18775b = s8Var;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        ko.d0 d0Var = (ko.d0) obj;
        AccountRegistrationActivity accountRegistrationActivity = this.f18775b.f19570a;
        t9 t9Var = this.f18774a;
        d0Var.f21517f0 = new fn.a(accountRegistrationActivity, t9.c(t9Var), t9Var.I.get(), t9Var.D.get(), t9Var.H.get(), t9Var.Q0.get());
        d0Var.g0 = t9.d(t9Var);
        d0Var.f21518h0 = t9Var.I.get();
        d0Var.f21519i0 = new an.r();
    }
}
