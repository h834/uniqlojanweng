package com.google.android.gms.internal.location;

import android.location.Location;
import com.google.android.gms.common.api.internal.j;
import vb.h0;

/* compiled from: com.google.android.gms:play-services-location@@20.0.0 */
/* loaded from: classes.dex */
final class zzbc extends h0 {
    private final j zza;

    public zzbc(j jVar) {
        this.zza = jVar;
    }

    public final synchronized void zzc() {
        j jVar = this.zza;
        jVar.f8574b = null;
        jVar.f8575c = null;
    }

    @Override // vb.i0
    public final synchronized void zzd(Location location) {
        this.zza.a(new zzbb(this, location));
    }
}
