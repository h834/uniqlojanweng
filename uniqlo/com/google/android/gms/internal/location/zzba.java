package com.google.android.gms.internal.location;

import android.app.PendingIntent;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.d;
import com.google.android.gms.common.internal.r;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-location@@20.0.0 */
/* loaded from: classes.dex */
public final class zzba extends zzaj {
    private final d zza;

    public zzba(d dVar) {
        boolean z10;
        if (dVar != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        r.a("listener can't be null.", z10);
        this.zza = dVar;
    }

    private final void zze(int i10) {
        d dVar = this.zza;
        if (i10 != 0 && (i10 < 1000 || i10 >= 1006)) {
            i10 = 13;
        }
        dVar.setResult(new Status(i10, null, null, null));
    }

    @Override // com.google.android.gms.internal.location.zzak
    public final void zzb(int i10, String[] strArr) {
        zze(i10);
    }

    @Override // com.google.android.gms.internal.location.zzak
    public final void zzc(int i10, PendingIntent pendingIntent) {
        zze(i10);
    }

    @Override // com.google.android.gms.internal.location.zzak
    public final void zzd(int i10, String[] strArr) {
        zze(i10);
    }
}
