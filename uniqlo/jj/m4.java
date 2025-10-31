package jj;

import com.uniqlo.ja.catalogue.view.mobile.login.AccountRegistrationActivity;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class m4 implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19045a;

    /* renamed from: b, reason: collision with root package name */
    public final s8 f19046b;

    public m4(t9 t9Var, s8 s8Var) {
        this.f19045a = t9Var;
        this.f19046b = s8Var;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        bp.g gVar = (bp.g) obj;
        AccountRegistrationActivity accountRegistrationActivity = this.f19046b.f19570a;
        t9 t9Var = this.f19045a;
        gVar.f6892f0 = new fn.a(accountRegistrationActivity, t9.c(t9Var), t9Var.I.get(), t9Var.D.get(), t9Var.H.get(), t9Var.Q0.get());
        gVar.g0 = t9.d(t9Var);
        gVar.f6893h0 = t9Var.I.get();
        gVar.f6894i0 = t9Var.J.get();
        gVar.f6895j0 = t9Var.K.get();
    }
}
