package jj;

import com.uniqlo.ja.catalogue.view.mobile.login.NewWebLoginActivity;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class oz implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19306a;

    /* renamed from: b, reason: collision with root package name */
    public final d60 f19307b;

    public oz(t9 t9Var, d60 d60Var) {
        this.f19306a = t9Var;
        this.f19307b = d60Var;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        com.uniqlo.ja.catalogue.view.mobile.productsearch.a aVar = (com.uniqlo.ja.catalogue.view.mobile.productsearch.a) obj;
        NewWebLoginActivity newWebLoginActivity = this.f19307b.f18306a;
        t9 t9Var = this.f19306a;
        aVar.f34826f0 = new fn.a(newWebLoginActivity, t9.c(t9Var), t9Var.I.get(), t9Var.D.get(), t9Var.H.get(), t9Var.Q0.get());
        aVar.g0 = t9Var.I.get();
        aVar.f34827h0 = t9Var.J.get();
        aVar.f34830k0 = t9.d(t9Var);
        t9Var.K.get();
        aVar.f11037t0 = new an.r();
    }
}
