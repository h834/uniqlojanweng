package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.internal.p002firebaseauthapi.zzwa;
import java.security.GeneralSecurityException;

/* compiled from: com.google.firebase:firebase-auth@@23.1.0 */
/* loaded from: classes.dex */
public final class zzbj {
    public static final byte[] zza = new byte[0];

    public static byte[] zza(zzwa.zzb zzbVar) {
        int i10 = zzbm.zza[zzbVar.zzf().ordinal()];
        if (i10 != 1 && i10 != 2) {
            if (i10 != 3) {
                if (i10 == 4) {
                    return zza;
                }
                throw new GeneralSecurityException("unknown output prefix type");
            }
            return zzog.zzb(zzbVar.zza()).zzb();
        }
        return zzog.zza(zzbVar.zza()).zzb();
    }
}
