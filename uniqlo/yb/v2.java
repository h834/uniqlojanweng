package yb;

import com.google.android.gms.internal.measurement.zzdo;
import com.google.android.gms.measurement.internal.AppMeasurementDynamiteService;

/* compiled from: com.google.android.gms:play-services-measurement-sdk@@22.1.2 */
/* loaded from: classes.dex */
public final class v2 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ zzdo f37373a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f37374b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f37375c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f37376d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AppMeasurementDynamiteService f37377e;

    public v2(AppMeasurementDynamiteService appMeasurementDynamiteService, zzdo zzdoVar, String str, String str2, boolean z10) {
        this.f37373a = zzdoVar;
        this.f37374b = str;
        this.f37375c = str2;
        this.f37376d = z10;
        this.f37377e = appMeasurementDynamiteService;
    }

    @Override // java.lang.Runnable
    public final void run() {
        m4 l10 = this.f37377e.f8906a.l();
        zzdo zzdoVar = this.f37373a;
        String str = this.f37374b;
        String str2 = this.f37375c;
        boolean z10 = this.f37376d;
        l10.i();
        l10.p();
        l10.s(new o4(l10, str, str2, l10.F(false), z10, zzdoVar));
    }
}
