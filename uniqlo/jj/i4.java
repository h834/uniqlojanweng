package jj;

import com.uniqlo.ja.catalogue.view.mobile.login.AccountRegistrationActivity;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class i4 implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18777a;

    /* renamed from: b, reason: collision with root package name */
    public final s8 f18778b;

    public i4(t9 t9Var, s8 s8Var) {
        this.f18777a = t9Var;
        this.f18778b = s8Var;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        bp.m mVar = (bp.m) obj;
        AccountRegistrationActivity accountRegistrationActivity = this.f18778b.f19570a;
        t9 t9Var = this.f18777a;
        mVar.f34826f0 = new fn.a(accountRegistrationActivity, t9.c(t9Var), t9Var.I.get(), t9Var.D.get(), t9Var.H.get(), t9Var.Q0.get());
        mVar.g0 = t9Var.I.get();
        mVar.f34827h0 = t9Var.J.get();
        mVar.f34830k0 = t9.d(t9Var);
    }
}
