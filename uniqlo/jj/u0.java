package jj;

import com.uniqlo.ja.catalogue.view.mobile.login.AccountRegistrationActivity;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class u0 implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19905a;

    /* renamed from: b, reason: collision with root package name */
    public final s8 f19906b;

    public u0(t9 t9Var, s8 s8Var) {
        this.f19905a = t9Var;
        this.f19906b = s8Var;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        ln.a aVar = (ln.a) obj;
        AccountRegistrationActivity accountRegistrationActivity = this.f19906b.f19570a;
        t9 t9Var = this.f19905a;
        aVar.f34826f0 = new fn.a(accountRegistrationActivity, t9.c(t9Var), t9Var.I.get(), t9Var.D.get(), t9Var.H.get(), t9Var.Q0.get());
        aVar.g0 = t9Var.I.get();
        aVar.f34827h0 = t9Var.J.get();
        aVar.f34830k0 = t9.d(t9Var);
        t9Var.K.get();
    }
}
