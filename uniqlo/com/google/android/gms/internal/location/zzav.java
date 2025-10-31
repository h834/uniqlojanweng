package com.google.android.gms.internal.location;

import com.google.android.gms.common.api.Status;

/* compiled from: com.google.android.gms:play-services-location@@20.0.0 */
/* loaded from: classes.dex */
final class zzav extends zzah {
    final /* synthetic */ zzao zza;

    public zzav(zzbe zzbeVar, zzao zzaoVar) {
        this.zza = zzaoVar;
    }

    @Override // com.google.android.gms.internal.location.zzai
    public final void zzb(zzaa zzaaVar) {
        if (!zzaaVar.getStatus().X()) {
            this.zza.zzb(zzaaVar.getStatus(), null);
        }
    }

    @Override // com.google.android.gms.internal.location.zzai
    public final void zzc() {
        this.zza.zzb(Status.f8485e, null);
    }
}
