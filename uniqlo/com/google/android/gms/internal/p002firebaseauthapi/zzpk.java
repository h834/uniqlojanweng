package com.google.android.gms.internal.p002firebaseauthapi;

import ag.x;
import java.util.Objects;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.firebase:firebase-auth@@23.1.0 */
/* loaded from: classes.dex */
public final class zzpk {
    private final Class<? extends zzpj> zza;
    private final zzzc zzb;

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzpk)) {
            return false;
        }
        zzpk zzpkVar = (zzpk) obj;
        if (!zzpkVar.zza.equals(this.zza) || !zzpkVar.zzb.equals(this.zzb)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Objects.hash(this.zza, this.zzb);
    }

    public final String toString() {
        return x.h(this.zza.getSimpleName(), ", object identifier: ", String.valueOf(this.zzb));
    }

    private zzpk(Class<? extends zzpj> cls, zzzc zzzcVar) {
        this.zza = cls;
        this.zzb = zzzcVar;
    }
}
