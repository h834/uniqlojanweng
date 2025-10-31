package jj;

import com.uniqlo.ja.catalogue.view.mobile.personalization.personalizedstore.PersonalizedStoreActivity;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class j80 implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18855a;

    /* renamed from: b, reason: collision with root package name */
    public final m90 f18856b;

    public j80(t9 t9Var, m90 m90Var) {
        this.f18855a = t9Var;
        this.f18856b = m90Var;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        qo.h1 h1Var = (qo.h1) obj;
        PersonalizedStoreActivity personalizedStoreActivity = this.f18856b.f19058a;
        t9 t9Var = this.f18855a;
        h1Var.f28685f0 = new fn.a(personalizedStoreActivity, t9.c(t9Var), t9Var.I.get(), t9Var.D.get(), t9Var.H.get(), t9Var.Q0.get());
        h1Var.g0 = t9.d(t9Var);
        h1Var.f28686h0 = t9Var.F.get();
        t9Var.K.get();
    }
}
