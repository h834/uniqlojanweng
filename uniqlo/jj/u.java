package jj;

import com.uniqlo.ja.catalogue.view.mobile.login.AccountRegistrationActivity;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class u implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19903a;

    /* renamed from: b, reason: collision with root package name */
    public final s8 f19904b;

    public u(t9 t9Var, s8 s8Var) {
        this.f19903a = t9Var;
        this.f19904b = s8Var;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        jn.a aVar = (jn.a) obj;
        AccountRegistrationActivity accountRegistrationActivity = this.f19904b.f19570a;
        t9 t9Var = this.f19903a;
        aVar.f20451f0 = new fn.a(accountRegistrationActivity, t9.c(t9Var), t9Var.I.get(), t9Var.D.get(), t9Var.H.get(), t9Var.Q0.get());
        aVar.g0 = t9.d(t9Var);
        aVar.f20452h0 = t9Var.I.get();
        aVar.f20453i0 = t9Var.K.get();
    }
}
