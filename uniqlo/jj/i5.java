package jj;

import com.uniqlo.ja.catalogue.view.mobile.login.AccountRegistrationActivity;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class i5 implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18780a;

    /* renamed from: b, reason: collision with root package name */
    public final s8 f18781b;

    public i5(t9 t9Var, s8 s8Var) {
        this.f18780a = t9Var;
        this.f18781b = s8Var;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        qj.a aVar = (qj.a) obj;
        AccountRegistrationActivity accountRegistrationActivity = this.f18781b.f19570a;
        t9 t9Var = this.f18780a;
        aVar.f28495f0 = new fn.a(accountRegistrationActivity, t9.c(t9Var), t9Var.I.get(), t9Var.D.get(), t9Var.H.get(), t9Var.Q0.get());
        aVar.g0 = t9.d(t9Var);
        aVar.f28496h0 = t9Var.I.get();
        aVar.f28497i0 = t9Var.K.get();
    }
}
