package jj;

import com.uniqlo.ja.catalogue.view.mobile.login.NewWebLoginActivity;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class g00 implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18599a;

    /* renamed from: b, reason: collision with root package name */
    public final d60 f18600b;

    public g00(t9 t9Var, d60 d60Var) {
        this.f18599a = t9Var;
        this.f18600b = d60Var;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        bp.b bVar = (bp.b) obj;
        NewWebLoginActivity newWebLoginActivity = this.f18600b.f18306a;
        t9 t9Var = this.f18599a;
        bVar.f6870f0 = new fn.a(newWebLoginActivity, t9.c(t9Var), t9Var.I.get(), t9Var.D.get(), t9Var.H.get(), t9Var.Q0.get());
        bVar.g0 = t9.d(t9Var);
        bVar.f6871h0 = t9Var.I.get();
        bVar.f6872i0 = t9Var.J.get();
    }
}
