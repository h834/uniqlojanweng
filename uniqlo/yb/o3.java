package yb;

import com.google.android.gms.internal.measurement.zzdo;
import com.google.android.gms.measurement.internal.AppMeasurementDynamiteService;

/* compiled from: com.google.android.gms:play-services-measurement-sdk@@22.1.2 */
/* loaded from: classes.dex */
public final class o3 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f37175a = 1;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ zzdo f37176b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f37177c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppMeasurementDynamiteService f37178d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f37179e;

    public o3(AppMeasurementDynamiteService appMeasurementDynamiteService, zzdo zzdoVar, String str, String str2) {
        this.f37176b = zzdoVar;
        this.f37177c = str;
        this.f37179e = str2;
        this.f37178d = appMeasurementDynamiteService;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i10 = this.f37175a;
        Object obj = this.f37179e;
        AppMeasurementDynamiteService appMeasurementDynamiteService = this.f37178d;
        switch (i10) {
            case 0:
                m4 l10 = appMeasurementDynamiteService.f8906a.l();
                zzdo zzdoVar = this.f37176b;
                z zVar = (z) obj;
                String str = this.f37177c;
                l10.i();
                l10.p();
                if (fb.f.f13690b.c(l10.h().zza(), 12451000) != 0) {
                    l10.zzj().f37407r.a("Not bundling data. Service unavailable or out of date");
                    l10.h().H(zzdoVar, new byte[0]);
                    return;
                } else {
                    l10.s(new q4(l10, zVar, str, zzdoVar, 1));
                    return;
                }
            default:
                m4 l11 = appMeasurementDynamiteService.f8906a.l();
                zzdo zzdoVar2 = this.f37176b;
                l11.i();
                l11.p();
                l11.s(new w4(l11, this.f37177c, (String) obj, l11.F(false), zzdoVar2));
                return;
        }
    }

    public o3(AppMeasurementDynamiteService appMeasurementDynamiteService, zzdo zzdoVar, z zVar, String str) {
        this.f37176b = zzdoVar;
        this.f37179e = zVar;
        this.f37177c = str;
        this.f37178d = appMeasurementDynamiteService;
    }
}
