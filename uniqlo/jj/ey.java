package jj;

import com.uniqlo.ja.catalogue.view.mobile.login.NewWebLoginActivity;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class ey implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18517a;

    /* renamed from: b, reason: collision with root package name */
    public final d60 f18518b;

    public ey(t9 t9Var, d60 d60Var) {
        this.f18517a = t9Var;
        this.f18518b = d60Var;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        xn.b bVar = (xn.b) obj;
        NewWebLoginActivity newWebLoginActivity = this.f18518b.f18306a;
        t9 t9Var = this.f18517a;
        bVar.f36259f0 = new fn.a(newWebLoginActivity, t9.c(t9Var), t9Var.I.get(), t9Var.D.get(), t9Var.H.get(), t9Var.Q0.get());
        bVar.g0 = t9Var.I.get();
        bVar.f36260h0 = t9.d(t9Var);
        bVar.f36261i0 = t9Var.S.get();
        t9Var.K.get();
        bVar.f36262j0 = new an.r();
        bVar.f36263k0 = t9Var.H.get();
    }
}
