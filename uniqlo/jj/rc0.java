package jj;

import com.uniqlo.ja.catalogue.view.mobile.startupconsent.StartupConsentActivity;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class rc0 implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19507a;

    /* renamed from: b, reason: collision with root package name */
    public final pc0 f19508b;

    public rc0(t9 t9Var, pc0 pc0Var) {
        this.f19507a = t9Var;
        this.f19508b = pc0Var;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        com.uniqlo.ja.catalogue.view.mobile.startupconsent.a aVar = (com.uniqlo.ja.catalogue.view.mobile.startupconsent.a) obj;
        StartupConsentActivity startupConsentActivity = this.f19508b.f19344a;
        t9 t9Var = this.f19507a;
        aVar.f11072f0 = new fn.a(startupConsentActivity, t9.c(t9Var), t9Var.I.get(), t9Var.D.get(), t9Var.H.get(), t9Var.Q0.get());
        aVar.g0 = t9.d(t9Var);
        aVar.f11073h0 = new an.r();
        t9Var.q();
        t9Var.p();
        aVar.f11074i0 = t9Var.J.get();
    }
}
