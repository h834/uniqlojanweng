package com.google.android.gms.internal.measurement;

import android.content.Intent;
import com.google.android.gms.common.internal.r;
import com.google.android.gms.internal.measurement.zzdy;

/* compiled from: com.google.android.gms:play-services-measurement-sdk-api@@22.1.2 */
/* loaded from: classes.dex */
final class zzfb extends zzdy.zza {
    private final /* synthetic */ Intent zzc;
    private final /* synthetic */ zzdy zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzfb(zzdy zzdyVar, Intent intent) {
        super(zzdyVar);
        this.zzc = intent;
        this.zzd = zzdyVar;
    }

    @Override // com.google.android.gms.internal.measurement.zzdy.zza
    public final void zza() {
        zzdj zzdjVar;
        zzdjVar = this.zzd.zzj;
        r.j(zzdjVar);
        zzdjVar.setSgtmDebugInfo(this.zzc);
    }
}
