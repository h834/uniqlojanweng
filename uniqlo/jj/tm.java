package jj;

import com.uniqlo.ja.catalogue.view.mobile.forceupdate.ForceUpdateActivity;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class tm implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19881a;

    /* renamed from: b, reason: collision with root package name */
    public final rm f19882b;

    public tm(t9 t9Var, rm rmVar) {
        this.f19881a = t9Var;
        this.f19882b = rmVar;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        com.uniqlo.ja.catalogue.view.mobile.forceupdate.a aVar = (com.uniqlo.ja.catalogue.view.mobile.forceupdate.a) obj;
        ForceUpdateActivity forceUpdateActivity = this.f19882b.f19525a;
        t9 t9Var = this.f19881a;
        aVar.f10891f0 = new fn.a(forceUpdateActivity, t9.c(t9Var), t9Var.I.get(), t9Var.D.get(), t9Var.H.get(), t9Var.Q0.get());
        aVar.g0 = t9.d(t9Var);
        aVar.f10892h0 = new an.r();
    }
}
