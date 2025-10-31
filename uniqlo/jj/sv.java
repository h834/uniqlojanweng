package jj;

import com.uniqlo.ja.catalogue.view.mobile.login.NewWebLoginActivity;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class sv implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19652a;

    /* renamed from: b, reason: collision with root package name */
    public final d60 f19653b;

    public sv(t9 t9Var, d60 d60Var) {
        this.f19652a = t9Var;
        this.f19653b = d60Var;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        qo.a aVar = (qo.a) obj;
        NewWebLoginActivity newWebLoginActivity = this.f19653b.f18306a;
        t9 t9Var = this.f19652a;
        aVar.f28622v0 = new fn.a(newWebLoginActivity, t9.c(t9Var), t9Var.I.get(), t9Var.D.get(), t9Var.H.get(), t9Var.Q0.get());
        aVar.f28623w0 = t9.d(t9Var);
        aVar.f28624x0 = t9Var.F.get();
        aVar.f28625y0 = t9Var.K.get();
        aVar.f28626z0 = t9Var.J.get();
        aVar.A0 = t9Var.H.get();
    }
}
