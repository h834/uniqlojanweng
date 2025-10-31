package jj;

import com.uniqlo.ja.catalogue.view.mobile.login.AccountRegistrationActivity;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class a1 implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18079a;

    /* renamed from: b, reason: collision with root package name */
    public final s8 f18080b;

    public a1(t9 t9Var, s8 s8Var) {
        this.f18079a = t9Var;
        this.f18080b = s8Var;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        on.a aVar = (on.a) obj;
        AccountRegistrationActivity accountRegistrationActivity = this.f18080b.f19570a;
        t9 t9Var = this.f18079a;
        aVar.f34826f0 = new fn.a(accountRegistrationActivity, t9.c(t9Var), t9Var.I.get(), t9Var.D.get(), t9Var.H.get(), t9Var.Q0.get());
        aVar.g0 = t9Var.I.get();
        aVar.f34827h0 = t9Var.J.get();
        aVar.f34830k0 = t9.d(t9Var);
    }
}
