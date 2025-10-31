package jj;

import com.uniqlo.ja.catalogue.view.mobile.login.NewWebLoginActivity;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class mx implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19155a;

    /* renamed from: b, reason: collision with root package name */
    public final d60 f19156b;

    public mx(t9 t9Var, d60 d60Var) {
        this.f19155a = t9Var;
        this.f19156b = d60Var;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        on.d dVar = (on.d) obj;
        NewWebLoginActivity newWebLoginActivity = this.f19156b.f18306a;
        t9 t9Var = this.f19155a;
        dVar.f26721f0 = new fn.a(newWebLoginActivity, t9.c(t9Var), t9Var.I.get(), t9Var.D.get(), t9Var.H.get(), t9Var.Q0.get());
        dVar.g0 = t9.d(t9Var);
        dVar.f26722h0 = t9Var.I.get();
        dVar.f26723i0 = t9Var.J.get();
        dVar.f26724j0 = t9Var.K.get();
        dVar.f26725k0 = new an.r();
    }
}
