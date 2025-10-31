package jj;

import com.uniqlo.ja.catalogue.view.mobile.maintenance.MaintenanceModeActivity;
import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class kv implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18958a;

    public kv(t9 t9Var) {
        this.f18958a = t9Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        MaintenanceModeActivity maintenanceModeActivity = (MaintenanceModeActivity) obj;
        maintenanceModeActivity.getClass();
        return new mv(this.f18958a, maintenanceModeActivity);
    }
}
