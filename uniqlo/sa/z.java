package sa;

import android.app.Application;
import android.content.Context;
import com.google.android.gms.internal.gtm.zzbs;
import com.google.android.gms.internal.gtm.zzbv;

/* compiled from: com.google.android.gms:play-services-analytics-impl@@17.0.1 */
/* loaded from: classes.dex */
public final class z extends zzbs {

    /* renamed from: a, reason: collision with root package name */
    public boolean f30692a;

    /* renamed from: b, reason: collision with root package name */
    public int f30693b;

    /* renamed from: c, reason: collision with root package name */
    public long f30694c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f30695d;

    /* renamed from: e, reason: collision with root package name */
    public long f30696e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ f f30697f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(f fVar, zzbv zzbvVar) {
        super(zzbvVar);
        this.f30697f = fVar;
        this.f30694c = -1L;
    }

    public final void zzg() {
        long j10 = this.f30694c;
        f fVar = this.f30697f;
        if (j10 < 0 && !this.f30692a) {
            a zzp = zzp();
            zzp.f30641g.remove(fVar.f30651d);
            return;
        }
        a zzp2 = zzp();
        zzp2.f30641g.add(fVar.f30651d);
        Context zza = zzp2.f30655d.zza();
        if (zza instanceof Application) {
            Application application = (Application) zza;
            if (!zzp2.h) {
                application.registerActivityLifecycleCallbacks(new k(zzp2));
                zzp2.h = true;
            }
        }
    }

    @Override // com.google.android.gms.internal.gtm.zzbs
    public final void zzd() {
    }
}
