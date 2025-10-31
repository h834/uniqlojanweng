package jj;

import com.uniqlo.ja.catalogue.view.mobile.login.AccountRegistrationActivity;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class y3 implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f20196a;

    /* renamed from: b, reason: collision with root package name */
    public final s8 f20197b;

    public y3(t9 t9Var, s8 s8Var) {
        this.f20196a = t9Var;
        this.f20197b = s8Var;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        po.p pVar = (po.p) obj;
        AccountRegistrationActivity accountRegistrationActivity = this.f20197b.f19570a;
        t9 t9Var = this.f20196a;
        pVar.g0 = new fn.a(accountRegistrationActivity, t9.c(t9Var), t9Var.I.get(), t9Var.D.get(), t9Var.H.get(), t9Var.Q0.get());
        pVar.f27810h0 = t9.d(t9Var);
        pVar.f27811i0 = t9Var.I.get();
        pVar.f27812j0 = t9Var.J.get();
        pVar.f27813k0 = t9Var.K.get();
        pVar.f27814l0 = new an.r();
        pVar.f27815m0 = t9Var.F.get();
        pVar.f27817o0 = t9Var.H.get();
        pVar.f27818p0 = t9Var.S.get();
    }
}
