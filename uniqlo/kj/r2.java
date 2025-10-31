package kj;

import android.app.Application;
import com.google.android.gms.internal.gtm.zzbv;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DataManagerModule_ProvideAnalyticsManagerFactory.java */
/* loaded from: classes2.dex */
public final class r2 implements lp.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21278a;

    /* renamed from: b, reason: collision with root package name */
    public final wr.a f21279b;

    /* renamed from: c, reason: collision with root package name */
    public final wr.a f21280c;

    /* renamed from: d, reason: collision with root package name */
    public final wr.a f21281d;

    /* renamed from: e, reason: collision with root package name */
    public final wr.a f21282e;

    public /* synthetic */ r2(lp.d dVar, lp.d dVar2, lp.d dVar3, lp.d dVar4, int i10) {
        this.f21278a = i10;
        this.f21279b = dVar;
        this.f21280c = dVar2;
        this.f21281d = dVar3;
        this.f21282e = dVar4;
    }

    @Override // wr.a
    public final Object get() {
        sa.f fVar;
        switch (this.f21278a) {
            case 0:
                Application application = (Application) this.f21279b.get();
                q8.a accountPreferences = (q8.a) this.f21280c.get();
                ah.d remoteConfig = (ah.d) this.f21281d.get();
                an.a0 featureFlagsConfiguration = (an.a0) this.f21282e.get();
                Intrinsics.checkNotNullParameter(application, "application");
                Intrinsics.checkNotNullParameter(accountPreferences, "accountPreferences");
                Intrinsics.checkNotNullParameter(remoteConfig, "remoteConfig");
                Intrinsics.checkNotNullParameter(featureFlagsConfiguration, "featureFlagsConfiguration");
                ArrayList arrayList = sa.a.f30639j;
                sa.a zzc = zzbv.zzg(application).zzc();
                Intrinsics.checkNotNullExpressionValue(zzc, "getInstance(...)");
                String H = featureFlagsConfiguration.H();
                synchronized (zzc) {
                    fVar = new sa.f(zzc.f30655d, H);
                    fVar.zzX();
                }
                sa.z zVar = fVar.f30651d;
                zVar.f30694c = 300000L;
                zVar.zzg();
                sa.z zVar2 = fVar.f30651d;
                zVar2.f30692a = false;
                zVar2.zzg();
                Intrinsics.checkNotNullExpressionValue(fVar, "apply(...)");
                return new hj.a(fVar, accountPreferences, remoteConfig, featureFlagsConfiguration);
            case 1:
                return new ak.d((dm.b) this.f21279b.get(), (hj.j) this.f21280c.get(), (wq.o) this.f21281d.get(), (wq.o) this.f21282e.get());
            case 2:
                return new ol.d((wq.o) this.f21279b.get(), (wq.o) this.f21280c.get(), (an.i1) this.f21281d.get(), (q8.w) this.f21282e.get());
            default:
                return new xm.c((wq.o) this.f21279b.get(), (wq.o) this.f21280c.get(), (an.i1) this.f21281d.get(), (q8.w) this.f21282e.get());
        }
    }
}
