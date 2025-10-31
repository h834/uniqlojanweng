package com.google.android.gms.internal.location;

import com.google.android.gms.common.api.internal.d;
import com.google.android.gms.common.internal.r;
import vb.n;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-location@@20.0.0 */
/* loaded from: classes.dex */
public final class zzbd extends zzap {
    private final d zza;

    public zzbd(d dVar) {
        boolean z10;
        if (dVar != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        r.a("listener can't be null.", z10);
        this.zza = dVar;
    }

    @Override // com.google.android.gms.internal.location.zzaq
    public final void zzb(n nVar) {
        this.zza.setResult(nVar);
    }
}
