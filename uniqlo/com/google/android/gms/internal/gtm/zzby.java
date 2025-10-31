package com.google.android.gms.internal.gtm;

import sa.v;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-analytics-impl@@17.0.1 */
/* loaded from: classes.dex */
public final class zzby extends zzcw {
    final /* synthetic */ zzcc zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzby(zzcc zzccVar, zzbv zzbvVar) {
        super(zzbvVar);
        this.zza = zzccVar;
    }

    @Override // com.google.android.gms.internal.gtm.zzcw
    public final void zza() {
        zzcc zzccVar = this.zza;
        v.b();
        if (!zzccVar.zzg()) {
            return;
        }
        zzccVar.zzO("Inactivity, disconnecting from device AnalyticsService");
        zzccVar.zzc();
    }
}
