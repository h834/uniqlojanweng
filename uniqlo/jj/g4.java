package jj;

import com.uniqlo.ja.catalogue.view.mobile.login.AccountRegistrationActivity;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class g4 implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18614a;

    /* renamed from: b, reason: collision with root package name */
    public final s8 f18615b;

    public g4(t9 t9Var, s8 s8Var) {
        this.f18614a = t9Var;
        this.f18615b = s8Var;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        vo.a aVar = (vo.a) obj;
        AccountRegistrationActivity accountRegistrationActivity = this.f18615b.f19570a;
        t9 t9Var = this.f18614a;
        aVar.f34826f0 = new fn.a(accountRegistrationActivity, t9.c(t9Var), t9Var.I.get(), t9Var.D.get(), t9Var.H.get(), t9Var.Q0.get());
        aVar.g0 = t9Var.I.get();
        aVar.f34827h0 = t9Var.J.get();
        aVar.f34830k0 = t9.d(t9Var);
        t9Var.K.get();
        aVar.f33607z0 = t9Var.N0.get();
    }
}
