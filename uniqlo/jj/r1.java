package jj;

import com.uniqlo.ja.catalogue.view.mobile.login.AccountRegistrationActivity;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class r1 implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19474a;

    /* renamed from: b, reason: collision with root package name */
    public final s8 f19475b;

    public r1(t9 t9Var, s8 s8Var) {
        this.f19474a = t9Var;
        this.f19475b = s8Var;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        xn.b bVar = (xn.b) obj;
        AccountRegistrationActivity accountRegistrationActivity = this.f19475b.f19570a;
        t9 t9Var = this.f19474a;
        bVar.f36259f0 = new fn.a(accountRegistrationActivity, t9.c(t9Var), t9Var.I.get(), t9Var.D.get(), t9Var.H.get(), t9Var.Q0.get());
        bVar.g0 = t9Var.I.get();
        bVar.f36260h0 = t9.d(t9Var);
        bVar.f36261i0 = t9Var.S.get();
        t9Var.K.get();
        bVar.f36262j0 = new an.r();
        bVar.f36263k0 = t9Var.H.get();
    }
}
