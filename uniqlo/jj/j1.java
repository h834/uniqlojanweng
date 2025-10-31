package jj;

import com.uniqlo.ja.catalogue.view.mobile.login.AccountRegistrationActivity;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class j1 implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18834a;

    /* renamed from: b, reason: collision with root package name */
    public final s8 f18835b;

    public j1(t9 t9Var, s8 s8Var) {
        this.f18834a = t9Var;
        this.f18835b = s8Var;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        sn.j jVar = (sn.j) obj;
        AccountRegistrationActivity accountRegistrationActivity = this.f18835b.f19570a;
        t9 t9Var = this.f18834a;
        jVar.f34826f0 = new fn.a(accountRegistrationActivity, t9.c(t9Var), t9Var.I.get(), t9Var.D.get(), t9Var.H.get(), t9Var.Q0.get());
        jVar.g0 = t9Var.I.get();
        jVar.f34827h0 = t9Var.J.get();
        jVar.f34830k0 = t9.d(t9Var);
        jVar.f31189s0 = t9Var.S.get();
        jVar.f31190t0 = t9Var.K.get();
        jVar.f31191u0 = new an.r();
        t9Var.f19823u5.get();
        jVar.f31192v0 = t9Var.H.get();
    }
}
