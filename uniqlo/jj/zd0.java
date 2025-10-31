package jj;

import com.uniqlo.ja.catalogue.view.mobile.startupconsent.StartupConsentActivity;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class zd0 implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f20297a;

    /* renamed from: b, reason: collision with root package name */
    public final pc0 f20298b;

    public zd0(t9 t9Var, pc0 pc0Var) {
        this.f20297a = t9Var;
        this.f20298b = pc0Var;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        com.uniqlo.ja.catalogue.view.mobile.startupconsent.b bVar = (com.uniqlo.ja.catalogue.view.mobile.startupconsent.b) obj;
        StartupConsentActivity startupConsentActivity = this.f20298b.f19344a;
        t9 t9Var = this.f20297a;
        bVar.f11083f0 = new fn.a(startupConsentActivity, t9.c(t9Var), t9Var.I.get(), t9Var.D.get(), t9Var.H.get(), t9Var.Q0.get());
        bVar.g0 = t9.d(t9Var);
        bVar.f11084h0 = new an.r();
        bVar.f11085i0 = t9Var.J.get();
    }
}
