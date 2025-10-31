package com.google.android.gms.internal.auth;

import android.accounts.Account;
import com.google.android.gms.common.api.Status;

/* compiled from: com.google.android.gms:play-services-auth-base@@18.0.4 */
/* loaded from: classes.dex */
final class zzad extends zzah {
    final /* synthetic */ zzae zza;

    public zzad(zzae zzaeVar) {
        this.zza = zzaeVar;
    }

    @Override // com.google.android.gms.internal.auth.zzah, va.c
    public final void zzb(Account account) {
        Status status;
        zzae zzaeVar = this.zza;
        if (account == null) {
            status = zzal.zza;
        } else {
            status = Status.f8485e;
        }
        zzaeVar.setResult((zzae) new zzai(status, account));
    }
}
