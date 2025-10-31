package jj;

import com.uniqlo.ja.catalogue.view.mobile.maintenance.MaintenanceModeActivity;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class ov implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19300a;

    /* renamed from: b, reason: collision with root package name */
    public final mv f19301b;

    public ov(t9 t9Var, mv mvVar) {
        this.f19300a = t9Var;
        this.f19301b = mvVar;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        com.uniqlo.ja.catalogue.view.mobile.maintenance.a aVar = (com.uniqlo.ja.catalogue.view.mobile.maintenance.a) obj;
        MaintenanceModeActivity maintenanceModeActivity = this.f19301b.f19149a;
        t9 t9Var = this.f19300a;
        aVar.f10965f0 = new fn.a(maintenanceModeActivity, t9.c(t9Var), t9Var.I.get(), t9Var.D.get(), t9Var.H.get(), t9Var.Q0.get());
        aVar.g0 = t9.d(t9Var);
    }
}
