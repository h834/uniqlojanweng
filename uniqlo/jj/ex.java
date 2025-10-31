package jj;

import com.uniqlo.ja.catalogue.view.mobile.login.NewWebLoginActivity;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class ex implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18515a;

    /* renamed from: b, reason: collision with root package name */
    public final d60 f18516b;

    public ex(t9 t9Var, d60 d60Var) {
        this.f18515a = t9Var;
        this.f18516b = d60Var;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        ln.a aVar = (ln.a) obj;
        NewWebLoginActivity newWebLoginActivity = this.f18516b.f18306a;
        t9 t9Var = this.f18515a;
        aVar.f34826f0 = new fn.a(newWebLoginActivity, t9.c(t9Var), t9Var.I.get(), t9Var.D.get(), t9Var.H.get(), t9Var.Q0.get());
        aVar.g0 = t9Var.I.get();
        aVar.f34827h0 = t9Var.J.get();
        aVar.f34830k0 = t9.d(t9Var);
        t9Var.K.get();
    }
}
