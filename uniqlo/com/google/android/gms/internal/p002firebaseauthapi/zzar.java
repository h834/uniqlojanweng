package com.google.android.gms.internal.p002firebaseauthapi;

import a2.p;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.firebase:firebase-auth@@23.1.0 */
/* loaded from: classes.dex */
public final class zzar {
    private final Object zza;
    private final Object zzb;
    private final Object zzc;

    public zzar(Object obj, Object obj2, Object obj3) {
        this.zza = obj;
        this.zzb = obj2;
        this.zzc = obj3;
    }

    public final IllegalArgumentException zza() {
        String valueOf = String.valueOf(this.zza);
        String valueOf2 = String.valueOf(this.zzb);
        String valueOf3 = String.valueOf(this.zza);
        String valueOf4 = String.valueOf(this.zzc);
        StringBuilder n10 = p.n("Multiple entries with same key: ", valueOf, "=", valueOf2, " and ");
        n10.append(valueOf3);
        n10.append("=");
        n10.append(valueOf4);
        return new IllegalArgumentException(n10.toString());
    }
}
