package com.google.android.gms.internal.measurement;

import android.app.Activity;
import com.google.android.gms.common.internal.r;
import com.google.android.gms.internal.measurement.zzdy;
import pb.b;

/* compiled from: com.google.android.gms:play-services-measurement-sdk-api@@22.1.2 */
/* loaded from: classes.dex */
final class zzfl extends zzdy.zza {
    private final /* synthetic */ Activity zzc;
    private final /* synthetic */ zzdy.zzd zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzfl(zzdy.zzd zzdVar, Activity activity) {
        super(zzdy.this);
        this.zzc = activity;
        this.zzd = zzdVar;
    }

    @Override // com.google.android.gms.internal.measurement.zzdy.zza
    public final void zza() {
        zzdj zzdjVar;
        zzdjVar = zzdy.this.zzj;
        r.j(zzdjVar);
        zzdjVar.onActivityDestroyed(new b(this.zzc), this.zzb);
    }
}
