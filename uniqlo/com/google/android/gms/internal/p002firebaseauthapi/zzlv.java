package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;

/* compiled from: com.google.firebase:firebase-auth@@23.1.0 */
/* loaded from: classes.dex */
public final class zzlv implements zzbn {
    private zzlv(zzbn zzbnVar, byte[] bArr) {
    }

    public static zzbn zza(zznc zzncVar) {
        byte[] zzb;
        zzpc zza = zzncVar.zza(zzbq.zza());
        zzbn zzbnVar = (zzbn) zzco.zza((zzvq) ((zzajy) zzvq.zza().zza(zza.zzf()).zza(zza.zzd()).zza(zza.zza()).zze()), zzbn.class);
        zzws zzb2 = zza.zzb();
        int i10 = zzlu.zza[zzb2.ordinal()];
        if (i10 != 1) {
            if (i10 != 2 && i10 != 3) {
                if (i10 == 4) {
                    zzb = zzog.zzb(zzncVar.zza().intValue()).zzb();
                } else {
                    throw new GeneralSecurityException("unknown output prefix type ".concat(String.valueOf(zzb2)));
                }
            } else {
                zzb = zzog.zza(zzncVar.zza().intValue()).zzb();
            }
        } else {
            zzb = zzog.zza.zzb();
        }
        return new zzlv(zzbnVar, zzb);
    }
}
