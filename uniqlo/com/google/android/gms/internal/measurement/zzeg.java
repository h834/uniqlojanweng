package com.google.android.gms.internal.measurement;

import com.google.android.gms.common.internal.r;
import com.google.android.gms.internal.measurement.zzdy;

/* compiled from: com.google.android.gms:play-services-measurement-sdk-api@@22.1.2 */
/* loaded from: classes.dex */
final class zzeg extends zzdy.zza {
    private final /* synthetic */ Boolean zzc;
    private final /* synthetic */ zzdy zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzeg(zzdy zzdyVar, Boolean bool) {
        super(zzdyVar);
        this.zzc = bool;
        this.zzd = zzdyVar;
    }

    @Override // com.google.android.gms.internal.measurement.zzdy.zza
    public final void zza() {
        zzdj zzdjVar;
        zzdj zzdjVar2;
        if (this.zzc != null) {
            zzdjVar2 = this.zzd.zzj;
            r.j(zzdjVar2);
            zzdjVar2.setMeasurementEnabled(this.zzc.booleanValue(), this.zza);
        } else {
            zzdjVar = this.zzd.zzj;
            r.j(zzdjVar);
            zzdjVar.clearMeasurementEnabled(this.zza);
        }
    }
}
