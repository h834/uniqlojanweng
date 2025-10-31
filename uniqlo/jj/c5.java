package jj;

import com.uniqlo.ja.catalogue.view.mobile.login.AccountRegistrationActivity;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class c5 implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18232a;

    /* renamed from: b, reason: collision with root package name */
    public final s8 f18233b;

    public c5(t9 t9Var, s8 s8Var) {
        this.f18232a = t9Var;
        this.f18233b = s8Var;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        ap.g gVar = (ap.g) obj;
        AccountRegistrationActivity accountRegistrationActivity = this.f18233b.f19570a;
        t9 t9Var = this.f18232a;
        gVar.f6165f0 = new fn.a(accountRegistrationActivity, t9.c(t9Var), t9Var.I.get(), t9Var.D.get(), t9Var.H.get(), t9Var.Q0.get());
        gVar.g0 = t9.d(t9Var);
        t9Var.I.get();
        t9Var.J.get();
        t9Var.H.get();
        gVar.f6166h0 = t9Var.K.get();
        gVar.f6167i0 = new an.r();
    }
}
