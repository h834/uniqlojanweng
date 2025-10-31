package jj;

import com.uniqlo.ja.catalogue.view.mobile.login.AccountRegistrationActivity;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class s3 implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19558a;

    /* renamed from: b, reason: collision with root package name */
    public final s8 f19559b;

    public s3(t9 t9Var, s8 s8Var) {
        this.f19558a = t9Var;
        this.f19559b = s8Var;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        bp.b bVar = (bp.b) obj;
        AccountRegistrationActivity accountRegistrationActivity = this.f19559b.f19570a;
        t9 t9Var = this.f19558a;
        bVar.f6870f0 = new fn.a(accountRegistrationActivity, t9.c(t9Var), t9Var.I.get(), t9Var.D.get(), t9Var.H.get(), t9Var.Q0.get());
        bVar.g0 = t9.d(t9Var);
        bVar.f6871h0 = t9Var.I.get();
        bVar.f6872i0 = t9Var.J.get();
    }
}
