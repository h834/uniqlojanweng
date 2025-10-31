package jj;

import com.uniqlo.ja.catalogue.view.mobile.login.NewWebLoginActivity;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class az implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18147a;

    /* renamed from: b, reason: collision with root package name */
    public final d60 f18148b;

    public az(t9 t9Var, d60 d60Var) {
        this.f18147a = t9Var;
        this.f18148b = d60Var;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        ko.j jVar = (ko.j) obj;
        NewWebLoginActivity newWebLoginActivity = this.f18148b.f18306a;
        t9 t9Var = this.f18147a;
        jVar.f21593f0 = new fn.a(newWebLoginActivity, t9.c(t9Var), t9Var.I.get(), t9Var.D.get(), t9Var.H.get(), t9Var.Q0.get());
        jVar.g0 = t9.d(t9Var);
        jVar.f21596h0 = t9Var.I.get();
        jVar.f21597i0 = t9Var.J.get();
        jVar.f21598j0 = new an.r();
        jVar.f21599k0 = t9Var.F.get();
        jVar.f21601m0 = t9Var.S.get();
        jVar.f21602n0 = t9Var.H.get();
        jVar.f21603o0 = t9Var.f19823u5.get();
        jVar.f21604p0 = t9Var.K.get();
    }
}
