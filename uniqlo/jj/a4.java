package jj;

import com.uniqlo.ja.catalogue.view.mobile.login.AccountRegistrationActivity;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class a4 implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18089a;

    /* renamed from: b, reason: collision with root package name */
    public final s8 f18090b;

    public a4(t9 t9Var, s8 s8Var) {
        this.f18089a = t9Var;
        this.f18090b = s8Var;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        xo.c cVar = (xo.c) obj;
        AccountRegistrationActivity accountRegistrationActivity = this.f18090b.f19570a;
        t9 t9Var = this.f18089a;
        cVar.g0 = new fn.a(accountRegistrationActivity, t9.c(t9Var), t9Var.I.get(), t9Var.D.get(), t9Var.H.get(), t9Var.Q0.get());
        cVar.f36326h0 = t9.d(t9Var);
        cVar.f36327i0 = t9Var.H.get();
        cVar.f36328j0 = t9Var.K.get();
        cVar.f36329k0 = new an.r();
    }
}
