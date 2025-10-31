package com.google.android.gms.internal.p002firebaseauthapi;

import java.util.List;

/* compiled from: com.google.firebase:firebase-auth@@23.1.0 */
/* loaded from: classes.dex */
final class zzakp implements zzakm {
    private static <E> zzakc<E> zzc(Object obj, long j10) {
        return (zzakc) zzamp.zze(obj, j10);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzakm
    public final <L> List<L> zza(Object obj, long j10) {
        zzakc zzc = zzc(obj, j10);
        if (zzc.zzc()) {
            return zzc;
        }
        int size = zzc.size();
        zzakc zza = zzc.zza(size == 0 ? 10 : size << 1);
        zzamp.zza(obj, j10, zza);
        return zza;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzakm
    public final void zzb(Object obj, long j10) {
        zzc(obj, j10).zzb();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzakm
    public final <E> void zza(Object obj, Object obj2, long j10) {
        zzakc zzc = zzc(obj, j10);
        zzakc zzc2 = zzc(obj2, j10);
        int size = zzc.size();
        int size2 = zzc2.size();
        if (size > 0 && size2 > 0) {
            if (!zzc.zzc()) {
                zzc = zzc.zza(size2 + size);
            }
            zzc.addAll(zzc2);
        }
        if (size > 0) {
            zzc2 = zzc;
        }
        zzamp.zza(obj, j10, zzc2);
    }
}
