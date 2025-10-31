package com.google.android.gms.internal.location;

import com.google.android.gms.common.api.internal.j;
import com.google.android.gms.location.LocationAvailability;
import com.google.android.gms.location.LocationResult;
import vb.e0;

/* compiled from: com.google.android.gms:play-services-location@@20.0.0 */
/* loaded from: classes.dex */
final class zzay extends e0 {
    private final j zza;

    public zzay(j jVar) {
        this.zza = jVar;
    }

    public final synchronized void zzc() {
        j jVar = this.zza;
        jVar.f8574b = null;
        jVar.f8575c = null;
    }

    @Override // vb.f0
    public final void zzd(LocationAvailability locationAvailability) {
        this.zza.a(new zzax(this, locationAvailability));
    }

    @Override // vb.f0
    public final void zze(LocationResult locationResult) {
        this.zza.a(new zzaw(this, locationResult));
    }
}
