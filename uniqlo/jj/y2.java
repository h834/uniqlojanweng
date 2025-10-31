package jj;

import com.uniqlo.ja.catalogue.view.mobile.login.AccountRegistrationActivity;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class y2 implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f20193a;

    /* renamed from: b, reason: collision with root package name */
    public final s8 f20194b;

    public y2(t9 t9Var, s8 s8Var) {
        this.f20193a = t9Var;
        this.f20194b = s8Var;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        ho.e eVar = (ho.e) obj;
        AccountRegistrationActivity accountRegistrationActivity = this.f20194b.f19570a;
        t9 t9Var = this.f20193a;
        eVar.f16107v0 = new fn.a(accountRegistrationActivity, t9.c(t9Var), t9Var.I.get(), t9Var.D.get(), t9Var.H.get(), t9Var.Q0.get());
        eVar.f16108w0 = t9.d(t9Var);
        eVar.f16109x0 = new an.r();
    }
}
