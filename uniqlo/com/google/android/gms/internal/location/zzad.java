package com.google.android.gms.internal.location;

import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.d;
import com.google.android.gms.common.internal.r;
import vb.u0;

/* compiled from: com.google.android.gms:play-services-location@@20.0.0 */
/* loaded from: classes.dex */
final class zzad extends zzae {
    final /* synthetic */ u0 zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzad(zzaf zzafVar, d dVar, u0 u0Var) {
        super(dVar);
        this.zza = u0Var;
    }

    @Override // com.google.android.gms.common.api.internal.c
    public final /* synthetic */ void doExecute(a.b bVar) {
        u0 u0Var = this.zza;
        r.k(u0Var, "removeGeofencingRequest can't be null.");
        ((zzam) ((zzbe) bVar).getService()).zzm(u0Var, new zzba(this));
    }
}
