package jj;

import com.uniqlo.ja.catalogue.view.mobile.personalization.personalizedstore.PersonalizedStoreActivity;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class x70 implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f20140a;

    /* renamed from: b, reason: collision with root package name */
    public final m90 f20141b;

    public x70(t9 t9Var, m90 m90Var) {
        this.f20140a = t9Var;
        this.f20141b = m90Var;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        ko.p0 p0Var = (ko.p0) obj;
        PersonalizedStoreActivity personalizedStoreActivity = this.f20141b.f19058a;
        t9 t9Var = this.f20140a;
        p0Var.f34826f0 = new fn.a(personalizedStoreActivity, t9.c(t9Var), t9Var.I.get(), t9Var.D.get(), t9Var.H.get(), t9Var.Q0.get());
        p0Var.g0 = t9Var.I.get();
        p0Var.f34827h0 = t9Var.J.get();
        p0Var.f34830k0 = t9.d(t9Var);
    }
}
