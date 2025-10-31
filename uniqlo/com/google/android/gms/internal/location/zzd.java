package com.google.android.gms.internal.location;

import android.app.PendingIntent;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.d;
import com.google.android.gms.common.internal.r;

/* compiled from: com.google.android.gms:play-services-location@@20.0.0 */
/* loaded from: classes.dex */
final class zzd extends zzf {
    final /* synthetic */ long zza;
    final /* synthetic */ PendingIntent zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzd(zzg zzgVar, d dVar, long j10, PendingIntent pendingIntent) {
        super(dVar);
        this.zza = j10;
        this.zzb = pendingIntent;
    }

    @Override // com.google.android.gms.common.api.internal.c
    public final /* bridge */ /* synthetic */ void doExecute(a.b bVar) {
        boolean z10;
        zzbe zzbeVar = (zzbe) bVar;
        long j10 = this.zza;
        PendingIntent pendingIntent = this.zzb;
        r.j(pendingIntent);
        if (j10 >= 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        r.a("detectionIntervalMillis must be >= 0", z10);
        ((zzam) zzbeVar.getService()).zzr(j10, true, pendingIntent);
        setResult((zzd) Status.f8485e);
    }
}
