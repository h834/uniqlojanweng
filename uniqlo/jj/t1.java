package jj;

import com.uniqlo.ja.catalogue.view.mobile.login.AccountRegistrationActivity;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class t1 implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19667a;

    /* renamed from: b, reason: collision with root package name */
    public final s8 f19668b;

    public t1(t9 t9Var, s8 s8Var) {
        this.f19667a = t9Var;
        this.f19668b = s8Var;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        xn.c cVar = (xn.c) obj;
        AccountRegistrationActivity accountRegistrationActivity = this.f19668b.f19570a;
        t9 t9Var = this.f19667a;
        cVar.f34826f0 = new fn.a(accountRegistrationActivity, t9.c(t9Var), t9Var.I.get(), t9Var.D.get(), t9Var.H.get(), t9Var.Q0.get());
        cVar.g0 = t9Var.I.get();
        cVar.f34827h0 = t9Var.J.get();
        cVar.f34830k0 = t9.d(t9Var);
        cVar.f36274s0 = t9Var.S.get();
        cVar.f36275t0 = t9Var.K.get();
        cVar.f36276u0 = new an.r();
        cVar.f36277v0 = t9Var.H.get();
    }
}
