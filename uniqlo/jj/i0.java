package jj;

import com.uniqlo.ja.catalogue.view.mobile.login.AccountRegistrationActivity;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class i0 implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18764a;

    /* renamed from: b, reason: collision with root package name */
    public final s8 f18765b;

    public i0(t9 t9Var, s8 s8Var) {
        this.f18764a = t9Var;
        this.f18765b = s8Var;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        ho.d dVar = (ho.d) obj;
        AccountRegistrationActivity accountRegistrationActivity = this.f18765b.f19570a;
        t9 t9Var = this.f18764a;
        dVar.f16100v0 = new fn.a(accountRegistrationActivity, t9.c(t9Var), t9Var.I.get(), t9Var.D.get(), t9Var.H.get(), t9Var.Q0.get());
        dVar.f16101w0 = t9.d(t9Var);
        dVar.f16102x0 = new an.r();
    }
}
