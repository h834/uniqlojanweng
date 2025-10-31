package com.google.android.gms.internal.auth;

import com.google.android.gms.common.api.Status;

/* compiled from: com.google.android.gms:play-services-auth-base@@18.0.4 */
/* loaded from: classes.dex */
final class zzaf extends zzah {
    final /* synthetic */ zzag zza;

    public zzaf(zzag zzagVar) {
        this.zza = zzagVar;
    }

    @Override // com.google.android.gms.internal.auth.zzah, va.c
    public final void zzc(boolean z10) {
        Status status;
        zzag zzagVar = this.zza;
        if (!z10) {
            status = zzal.zza;
        } else {
            status = Status.f8485e;
        }
        zzagVar.setResult((zzag) new zzak(status));
    }
}
