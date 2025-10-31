package jj;

import com.uniqlo.ja.catalogue.view.mobile.personalization.personalizedstore.PersonalizedStoreActivity;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class z60 implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f20278a;

    /* renamed from: b, reason: collision with root package name */
    public final m90 f20279b;

    public z60(t9 t9Var, m90 m90Var) {
        this.f20278a = t9Var;
        this.f20279b = m90Var;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        qo.a aVar = (qo.a) obj;
        PersonalizedStoreActivity personalizedStoreActivity = this.f20279b.f19058a;
        t9 t9Var = this.f20278a;
        aVar.f28622v0 = new fn.a(personalizedStoreActivity, t9.c(t9Var), t9Var.I.get(), t9Var.D.get(), t9Var.H.get(), t9Var.Q0.get());
        aVar.f28623w0 = t9.d(t9Var);
        aVar.f28624x0 = t9Var.F.get();
        aVar.f28625y0 = t9Var.K.get();
        aVar.f28626z0 = t9Var.J.get();
        aVar.A0 = t9Var.H.get();
    }
}
