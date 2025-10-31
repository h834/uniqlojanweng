package com.google.android.gms.internal.p002firebaseauthapi;

import a0.f;
import ag.x;
import com.google.android.gms.internal.p002firebaseauthapi.zzga;
import java.security.GeneralSecurityException;

/* compiled from: com.google.firebase:firebase-auth@@23.1.0 */
/* loaded from: classes.dex */
public final class zzfv extends zzcu {
    private final zzga zza;
    private final zzze zzb;
    private final zzzc zzc;
    private final Integer zzd;

    private zzfv(zzga zzgaVar, zzze zzzeVar, zzzc zzzcVar, Integer num) {
        this.zza = zzgaVar;
        this.zzb = zzzeVar;
        this.zzc = zzzcVar;
        this.zzd = num;
    }

    public static zzfv zza(zzga.zza zzaVar, zzze zzzeVar, Integer num) {
        zzzc zzb;
        zzga.zza zzaVar2 = zzga.zza.zzc;
        if (zzaVar != zzaVar2 && num == null) {
            throw new GeneralSecurityException(f.i("For given Variant ", String.valueOf(zzaVar), " the value of idRequirement must be non-null"));
        }
        if (zzaVar == zzaVar2 && num != null) {
            throw new GeneralSecurityException("For given Variant NO_PREFIX the value of idRequirement must be null");
        }
        if (zzzeVar.zza() == 32) {
            zzga zza = zzga.zza(zzaVar);
            if (zza.zzb() == zzaVar2) {
                zzb = zzog.zza;
            } else if (zza.zzb() == zzga.zza.zzb) {
                zzb = zzog.zza(num.intValue());
            } else if (zza.zzb() == zzga.zza.zza) {
                zzb = zzog.zzb(num.intValue());
            } else {
                throw new IllegalStateException("Unknown Variant: ".concat(String.valueOf(zza.zzb())));
            }
            return new zzfv(zza, zzzeVar, zzb, num);
        }
        throw new GeneralSecurityException(x.f("XChaCha20Poly1305 key must be constructed with key of length 32 bytes, not ", zzzeVar.zza()));
    }

    public final zzga zzb() {
        return this.zza;
    }

    public final zzzc zzc() {
        return this.zzc;
    }

    public final zzze zzd() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzbp
    public final Integer zza() {
        return this.zzd;
    }
}
