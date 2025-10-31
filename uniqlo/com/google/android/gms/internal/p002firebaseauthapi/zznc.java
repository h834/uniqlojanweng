package com.google.android.gms.internal.p002firebaseauthapi;

/* compiled from: com.google.firebase:firebase-auth@@23.1.0 */
/* loaded from: classes.dex */
public final class zznc extends zzbp {
    private final zzpc zza;

    public zznc(zzpc zzpcVar, zzcn zzcnVar) {
        zza(zzpcVar, zzcnVar);
        this.zza = zzpcVar;
    }

    public final zzpc zza(zzcn zzcnVar) {
        zza(this.zza, zzcnVar);
        return this.zza;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzbp
    public final Integer zza() {
        return this.zza.zze();
    }

    private static void zza(zzpc zzpcVar, zzcn zzcnVar) {
        int i10 = zznf.zza[zzpcVar.zza().ordinal()];
        if (i10 == 1 || i10 == 2) {
            zzcn.zza(zzcnVar);
        }
    }
}
