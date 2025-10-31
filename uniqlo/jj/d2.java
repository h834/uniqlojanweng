package jj;

import com.uniqlo.ja.catalogue.view.mobile.login.AccountRegistrationActivity;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class d2 implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18294a;

    /* renamed from: b, reason: collision with root package name */
    public final s8 f18295b;

    public d2(t9 t9Var, s8 s8Var) {
        this.f18294a = t9Var;
        this.f18295b = s8Var;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        ao.m mVar = (ao.m) obj;
        mVar.f6136j0 = new an.r();
        AccountRegistrationActivity accountRegistrationActivity = this.f18295b.f19570a;
        t9 t9Var = this.f18294a;
        mVar.f6137k0 = new fn.a(accountRegistrationActivity, t9.c(t9Var), t9Var.I.get(), t9Var.D.get(), t9Var.H.get(), t9Var.Q0.get());
        mVar.f6138l0 = t9.d(t9Var);
        mVar.f6139m0 = t9Var.H.get();
        t9Var.J.get();
    }
}
