package yb;

import com.google.android.gms.internal.measurement.zzdo;
import com.google.android.gms.measurement.internal.AppMeasurementDynamiteService;

/* compiled from: com.google.android.gms:play-services-measurement-sdk@@22.1.2 */
/* loaded from: classes.dex */
public final class f2 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f36935a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ zzdo f36936b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AppMeasurementDynamiteService f36937c;

    public /* synthetic */ f2(AppMeasurementDynamiteService appMeasurementDynamiteService, zzdo zzdoVar, int i10) {
        this.f36935a = i10;
        this.f36936b = zzdoVar;
        this.f36937c = appMeasurementDynamiteService;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i10 = this.f36935a;
        zzdo zzdoVar = this.f36936b;
        AppMeasurementDynamiteService appMeasurementDynamiteService = this.f36937c;
        boolean z10 = false;
        switch (i10) {
            case 0:
                m4 l10 = appMeasurementDynamiteService.f8906a.l();
                l10.i();
                l10.p();
                l10.s(new s2(l10, l10.F(false), zzdoVar));
                return;
            default:
                e6 e6Var = appMeasurementDynamiteService.f8906a.f36897t;
                d2.c(e6Var);
                d2 d2Var = appMeasurementDynamiteService.f8906a;
                if (d2Var.I != null && d2Var.I.booleanValue()) {
                    z10 = true;
                }
                e6Var.G(zzdoVar, z10);
                return;
        }
    }
}
