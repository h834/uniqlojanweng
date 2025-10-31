package com.google.android.gms.internal.auth;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.g;
import com.google.android.gms.common.internal.r;

/* compiled from: com.google.android.gms:play-services-auth-base@@18.0.4 */
/* loaded from: classes.dex */
public final class zzbv implements g {
    private final Status zza;
    private final String zzb;

    public zzbv(Status status) {
        r.j(status);
        this.zza = status;
        this.zzb = "";
    }

    public final String getSpatulaHeader() {
        return this.zzb;
    }

    @Override // com.google.android.gms.common.api.g
    public final Status getStatus() {
        return this.zza;
    }

    public zzbv(String str) {
        r.j(str);
        this.zzb = str;
        this.zza = Status.f8485e;
    }
}
