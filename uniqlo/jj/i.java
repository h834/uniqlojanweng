package jj;

import com.uniqlo.ja.catalogue.view.mobile.login.AccountRegistrationActivity;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class i implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18762a;

    /* renamed from: b, reason: collision with root package name */
    public final s8 f18763b;

    public i(t9 t9Var, s8 s8Var) {
        this.f18762a = t9Var;
        this.f18763b = s8Var;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        qo.a aVar = (qo.a) obj;
        AccountRegistrationActivity accountRegistrationActivity = this.f18763b.f19570a;
        t9 t9Var = this.f18762a;
        aVar.f28622v0 = new fn.a(accountRegistrationActivity, t9.c(t9Var), t9Var.I.get(), t9Var.D.get(), t9Var.H.get(), t9Var.Q0.get());
        aVar.f28623w0 = t9.d(t9Var);
        aVar.f28624x0 = t9Var.F.get();
        aVar.f28625y0 = t9Var.K.get();
        aVar.f28626z0 = t9Var.J.get();
        aVar.A0 = t9Var.H.get();
    }
}
