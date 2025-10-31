package jj;

import com.uniqlo.ja.catalogue.view.mobile.login.AccountRegistrationActivity;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class c1 implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18222a;

    /* renamed from: b, reason: collision with root package name */
    public final s8 f18223b;

    public c1(t9 t9Var, s8 s8Var) {
        this.f18222a = t9Var;
        this.f18223b = s8Var;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        on.d dVar = (on.d) obj;
        AccountRegistrationActivity accountRegistrationActivity = this.f18223b.f19570a;
        t9 t9Var = this.f18222a;
        dVar.f26721f0 = new fn.a(accountRegistrationActivity, t9.c(t9Var), t9Var.I.get(), t9Var.D.get(), t9Var.H.get(), t9Var.Q0.get());
        dVar.g0 = t9.d(t9Var);
        dVar.f26722h0 = t9Var.I.get();
        dVar.f26723i0 = t9Var.J.get();
        dVar.f26724j0 = t9Var.K.get();
        dVar.f26725k0 = new an.r();
    }
}
