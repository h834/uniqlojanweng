package jj;

import com.uniqlo.ja.catalogue.view.mobile.login.NewWebLoginActivity;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class o00 implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19233a;

    /* renamed from: b, reason: collision with root package name */
    public final d60 f19234b;

    public o00(t9 t9Var, d60 d60Var) {
        this.f19233a = t9Var;
        this.f19234b = d60Var;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        xo.c cVar = (xo.c) obj;
        NewWebLoginActivity newWebLoginActivity = this.f19234b.f18306a;
        t9 t9Var = this.f19233a;
        cVar.g0 = new fn.a(newWebLoginActivity, t9.c(t9Var), t9Var.I.get(), t9Var.D.get(), t9Var.H.get(), t9Var.Q0.get());
        cVar.f36326h0 = t9.d(t9Var);
        cVar.f36327i0 = t9Var.H.get();
        cVar.f36328j0 = t9Var.K.get();
        cVar.f36329k0 = new an.r();
    }
}
