package com.google.android.gms.internal.location;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.d;
import com.google.android.gms.common.api.g;
import vb.l;
import vb.n;
import vb.o0;

/* compiled from: com.google.android.gms:play-services-location@@20.0.0 */
/* loaded from: classes.dex */
final class zzbl extends o0 {
    final /* synthetic */ l zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzbl(zzbm zzbmVar, d dVar, l lVar, String str) {
        super(dVar);
        this.zza = lVar;
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final /* synthetic */ g createFailedResult(Status status) {
        return new n(status, null);
    }

    @Override // com.google.android.gms.common.api.internal.c
    public final /* synthetic */ void doExecute(a.b bVar) {
        ((zzbe) bVar).zzr(this.zza, this, null);
    }
}
