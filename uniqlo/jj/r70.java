package jj;

import com.uniqlo.ja.catalogue.view.mobile.personalization.personalizedstore.PersonalizedStoreActivity;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class r70 implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19492a;

    /* renamed from: b, reason: collision with root package name */
    public final m90 f19493b;

    public r70(t9 t9Var, m90 m90Var) {
        this.f19492a = t9Var;
        this.f19493b = m90Var;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        ko.w wVar = (ko.w) obj;
        PersonalizedStoreActivity personalizedStoreActivity = this.f19493b.f19058a;
        t9 t9Var = this.f19492a;
        wVar.f34826f0 = new fn.a(personalizedStoreActivity, t9.c(t9Var), t9Var.I.get(), t9Var.D.get(), t9Var.H.get(), t9Var.Q0.get());
        wVar.g0 = t9Var.I.get();
        wVar.f34827h0 = t9Var.J.get();
        wVar.f34830k0 = t9.d(t9Var);
        wVar.f21751s0 = t9Var.K.get();
        wVar.f21752t0 = t9Var.H.get();
        wVar.f21753u0 = t9Var.S.get();
        wVar.f21754v0 = t9Var.P2.get();
    }
}
