package jj;

import com.uniqlo.ja.catalogue.view.mobile.login.AccountRegistrationActivity;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class p1 implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19313a;

    /* renamed from: b, reason: collision with root package name */
    public final s8 f19314b;

    public p1(t9 t9Var, s8 s8Var) {
        this.f19313a = t9Var;
        this.f19314b = s8Var;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        vn.b bVar = (vn.b) obj;
        AccountRegistrationActivity accountRegistrationActivity = this.f19314b.f19570a;
        t9 t9Var = this.f19313a;
        bVar.f34826f0 = new fn.a(accountRegistrationActivity, t9.c(t9Var), t9Var.I.get(), t9Var.D.get(), t9Var.H.get(), t9Var.Q0.get());
        bVar.g0 = t9Var.I.get();
        bVar.f34827h0 = t9Var.J.get();
        bVar.f34830k0 = t9.d(t9Var);
        bVar.f33568t0 = t9Var.H.get();
        bVar.f33569u0 = t9Var.K.get();
        bVar.f33570v0 = new an.r();
        bVar.f33571w0 = t9Var.Q0.get();
        bVar.f33572x0 = t9Var.O0.get();
    }
}
