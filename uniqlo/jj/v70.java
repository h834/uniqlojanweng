package jj;

import com.uniqlo.ja.catalogue.view.mobile.personalization.personalizedstore.PersonalizedStoreActivity;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class v70 implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f20002a;

    /* renamed from: b, reason: collision with root package name */
    public final m90 f20003b;

    public v70(t9 t9Var, m90 m90Var) {
        this.f20002a = t9Var;
        this.f20003b = m90Var;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        ko.d0 d0Var = (ko.d0) obj;
        PersonalizedStoreActivity personalizedStoreActivity = this.f20003b.f19058a;
        t9 t9Var = this.f20002a;
        d0Var.f21517f0 = new fn.a(personalizedStoreActivity, t9.c(t9Var), t9Var.I.get(), t9Var.D.get(), t9Var.H.get(), t9Var.Q0.get());
        d0Var.g0 = t9.d(t9Var);
        d0Var.f21518h0 = t9Var.I.get();
        d0Var.f21519i0 = new an.r();
    }
}
