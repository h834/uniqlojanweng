package jj;

import com.uniqlo.ja.catalogue.view.mobile.personalization.personalizedstore.PersonalizedStoreActivity;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class z70 implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f20281a;

    /* renamed from: b, reason: collision with root package name */
    public final m90 f20282b;

    public z70(t9 t9Var, m90 m90Var) {
        this.f20281a = t9Var;
        this.f20282b = m90Var;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        ko.f0 f0Var = (ko.f0) obj;
        PersonalizedStoreActivity personalizedStoreActivity = this.f20282b.f19058a;
        t9 t9Var = this.f20281a;
        f0Var.f34826f0 = new fn.a(personalizedStoreActivity, t9.c(t9Var), t9Var.I.get(), t9Var.D.get(), t9Var.H.get(), t9Var.Q0.get());
        f0Var.g0 = t9Var.I.get();
        f0Var.f34827h0 = t9Var.J.get();
        f0Var.f34830k0 = t9.d(t9Var);
        f0Var.f21558s0 = t9Var.K.get();
    }
}
