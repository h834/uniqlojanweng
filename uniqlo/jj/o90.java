package jj;

import com.uniqlo.ja.catalogue.view.mobile.personalization.personalizedstore.PersonalizedStoreActivity;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class o90 implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19263a;

    /* renamed from: b, reason: collision with root package name */
    public final m90 f19264b;

    public o90(t9 t9Var, m90 m90Var) {
        this.f19263a = t9Var;
        this.f19264b = m90Var;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        com.uniqlo.ja.catalogue.view.mobile.personalization.personalizedstore.a aVar = (com.uniqlo.ja.catalogue.view.mobile.personalization.personalizedstore.a) obj;
        PersonalizedStoreActivity personalizedStoreActivity = this.f19264b.f19058a;
        t9 t9Var = this.f19263a;
        aVar.f34826f0 = new fn.a(personalizedStoreActivity, t9.c(t9Var), t9Var.I.get(), t9Var.D.get(), t9Var.H.get(), t9Var.Q0.get());
        aVar.g0 = t9Var.I.get();
        aVar.f34827h0 = t9Var.J.get();
        aVar.f34830k0 = t9.d(t9Var);
    }
}
