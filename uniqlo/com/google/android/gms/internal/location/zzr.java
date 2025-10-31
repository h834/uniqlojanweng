package com.google.android.gms.internal.location;

import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.d;
import com.google.android.gms.common.api.internal.k;
import com.google.android.gms.location.LocationRequest;
import vb.j;

/* compiled from: com.google.android.gms:play-services-location@@20.0.0 */
/* loaded from: classes.dex */
final class zzr extends zzw {
    final /* synthetic */ LocationRequest zza;
    final /* synthetic */ j zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzr(zzz zzzVar, d dVar, LocationRequest locationRequest, j jVar) {
        super(dVar);
        this.zza = locationRequest;
        this.zzb = jVar;
    }

    @Override // com.google.android.gms.common.api.internal.c
    public final /* bridge */ /* synthetic */ void doExecute(a.b bVar) {
        zzx zzxVar = new zzx(this);
        ((zzbe) bVar).zzC(zzbf.zzc(null, this.zza), k.a(zzbn.zzb(), this.zzb, j.class.getSimpleName()), zzxVar);
    }
}
