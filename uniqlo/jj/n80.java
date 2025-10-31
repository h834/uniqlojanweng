package jj;

import com.uniqlo.ja.catalogue.view.mobile.personalization.personalizedstore.PersonalizedStoreActivity;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class n80 implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19185a;

    /* renamed from: b, reason: collision with root package name */
    public final m90 f19186b;

    public n80(t9 t9Var, m90 m90Var) {
        this.f19185a = t9Var;
        this.f19186b = m90Var;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        ap.g gVar = (ap.g) obj;
        PersonalizedStoreActivity personalizedStoreActivity = this.f19186b.f19058a;
        t9 t9Var = this.f19185a;
        gVar.f6165f0 = new fn.a(personalizedStoreActivity, t9.c(t9Var), t9Var.I.get(), t9Var.D.get(), t9Var.H.get(), t9Var.Q0.get());
        gVar.g0 = t9.d(t9Var);
        t9Var.I.get();
        t9Var.J.get();
        t9Var.H.get();
        gVar.f6166h0 = t9Var.K.get();
        gVar.f6167i0 = new an.r();
    }
}
