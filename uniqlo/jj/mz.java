package jj;

import com.uniqlo.ja.catalogue.view.mobile.login.NewWebLoginActivity;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class mz implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19159a;

    /* renamed from: b, reason: collision with root package name */
    public final d60 f19160b;

    public mz(t9 t9Var, d60 d60Var) {
        this.f19159a = t9Var;
        this.f19160b = d60Var;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        ho.e eVar = (ho.e) obj;
        NewWebLoginActivity newWebLoginActivity = this.f19160b.f18306a;
        t9 t9Var = this.f19159a;
        eVar.f16107v0 = new fn.a(newWebLoginActivity, t9.c(t9Var), t9Var.I.get(), t9Var.D.get(), t9Var.H.get(), t9Var.Q0.get());
        eVar.f16108w0 = t9.d(t9Var);
        eVar.f16109x0 = new an.r();
    }
}
