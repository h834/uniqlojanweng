package jj;

import com.uniqlo.ja.catalogue.view.mobile.personalization.personalizedstore.PersonalizedStoreActivity;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class n70 implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19182a;

    /* renamed from: b, reason: collision with root package name */
    public final m90 f19183b;

    public n70(t9 t9Var, m90 m90Var) {
        this.f19182a = t9Var;
        this.f19183b = m90Var;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        ko.j jVar = (ko.j) obj;
        PersonalizedStoreActivity personalizedStoreActivity = this.f19183b.f19058a;
        t9 t9Var = this.f19182a;
        jVar.f21593f0 = new fn.a(personalizedStoreActivity, t9.c(t9Var), t9Var.I.get(), t9Var.D.get(), t9Var.H.get(), t9Var.Q0.get());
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
