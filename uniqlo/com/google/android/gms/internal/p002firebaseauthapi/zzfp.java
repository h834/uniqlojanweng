package com.google.android.gms.internal.p002firebaseauthapi;

import a0.f;
import ag.x;
import com.google.android.gms.internal.p002firebaseauthapi.zzft;
import java.security.GeneralSecurityException;

/* compiled from: com.google.firebase:firebase-auth@@23.1.0 */
/* loaded from: classes.dex */
public final class zzfp extends zzcu {
    private final zzft zza;
    private final zzze zzb;
    private final zzzc zzc;
    private final Integer zzd;

    private zzfp(zzft zzftVar, zzze zzzeVar, zzzc zzzcVar, Integer num) {
        this.zza = zzftVar;
        this.zzb = zzzeVar;
        this.zzc = zzzcVar;
        this.zzd = num;
    }

    public static zzfp zza(zzft zzftVar, zzze zzzeVar, Integer num) {
        zzzc zzb;
        zzft.zza zzc = zzftVar.zzc();
        zzft.zza zzaVar = zzft.zza.zzb;
        if (zzc != zzaVar && num == null) {
            throw new GeneralSecurityException(f.i("For given Variant ", String.valueOf(zzftVar.zzc()), " the value of idRequirement must be non-null"));
        }
        if (zzftVar.zzc() == zzaVar && num != null) {
            throw new GeneralSecurityException("For given Variant NO_PREFIX the value of idRequirement must be null");
        }
        if (zzzeVar.zza() == 32) {
            if (zzftVar.zzc() == zzaVar) {
                zzb = zzog.zza;
            } else if (zzftVar.zzc() == zzft.zza.zza) {
                zzb = zzog.zzb(num.intValue());
            } else {
                throw new IllegalStateException("Unknown Variant: ".concat(String.valueOf(zzftVar.zzc())));
            }
            return new zzfp(zzftVar, zzzeVar, zzb, num);
        }
        throw new GeneralSecurityException(x.f("XAesGcmKey key must be constructed with key of length 32 bytes, not ", zzzeVar.zza()));
    }

    public final zzft zzb() {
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
