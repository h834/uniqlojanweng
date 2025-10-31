package jj;

import com.uniqlo.ja.catalogue.view.mobile.login.AccountRegistrationActivity;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class e4 implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18460a;

    /* renamed from: b, reason: collision with root package name */
    public final s8 f18461b;

    public e4(t9 t9Var, s8 s8Var) {
        this.f18460a = t9Var;
        this.f18461b = s8Var;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        qo.h1 h1Var = (qo.h1) obj;
        AccountRegistrationActivity accountRegistrationActivity = this.f18461b.f19570a;
        t9 t9Var = this.f18460a;
        h1Var.f28685f0 = new fn.a(accountRegistrationActivity, t9.c(t9Var), t9Var.I.get(), t9Var.D.get(), t9Var.H.get(), t9Var.Q0.get());
        h1Var.g0 = t9.d(t9Var);
        h1Var.f28686h0 = t9Var.F.get();
        t9Var.K.get();
    }
}
