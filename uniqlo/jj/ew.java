package jj;

import com.uniqlo.ja.catalogue.view.mobile.login.NewWebLoginActivity;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class ew implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18513a;

    /* renamed from: b, reason: collision with root package name */
    public final d60 f18514b;

    public ew(t9 t9Var, d60 d60Var) {
        this.f18513a = t9Var;
        this.f18514b = d60Var;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        jn.a aVar = (jn.a) obj;
        NewWebLoginActivity newWebLoginActivity = this.f18514b.f18306a;
        t9 t9Var = this.f18513a;
        aVar.f20451f0 = new fn.a(newWebLoginActivity, t9.c(t9Var), t9Var.I.get(), t9Var.D.get(), t9Var.H.get(), t9Var.Q0.get());
        aVar.g0 = t9.d(t9Var);
        aVar.f20452h0 = t9Var.I.get();
        aVar.f20453i0 = t9Var.K.get();
    }
}
