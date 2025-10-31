package com.google.android.gms.measurement.internal;

import com.google.android.gms.common.internal.r;
import com.google.android.gms.measurement.internal.AppMeasurementDynamiteService;
import yb.d2;
import yb.f3;
import yb.i3;

/* compiled from: com.google.android.gms:play-services-measurement-sdk@@22.1.2 */
/* loaded from: classes.dex */
public final class a implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AppMeasurementDynamiteService.a f8912a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AppMeasurementDynamiteService f8913b;

    public a(AppMeasurementDynamiteService appMeasurementDynamiteService, AppMeasurementDynamiteService.a aVar) {
        this.f8912a = aVar;
        this.f8913b = appMeasurementDynamiteService;
    }

    @Override // java.lang.Runnable
    public final void run() {
        f3 f3Var;
        boolean z10;
        i3 i3Var = this.f8913b.f8906a.f36900x;
        d2.b(i3Var);
        i3Var.i();
        i3Var.p();
        AppMeasurementDynamiteService.a aVar = this.f8912a;
        if (aVar != null && aVar != (f3Var = i3Var.f37006e)) {
            if (f3Var == null) {
                z10 = true;
            } else {
                z10 = false;
            }
            r.l("EventInterceptor already set.", z10);
        }
        i3Var.f37006e = aVar;
    }
}
