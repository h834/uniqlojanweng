package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.internal.p002firebaseauthapi.zzdv;
import java.security.GeneralSecurityException;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;

/* compiled from: com.google.firebase:firebase-auth@@23.1.0 */
/* loaded from: classes.dex */
final class zzku implements zzkw {
    private final int zza;

    public zzku(zzdv zzdvVar) {
        if (zzdvVar.zzb() == 12) {
            if (zzdvVar.zzd() == 16) {
                if (zzdvVar.zzf() == zzdv.zzb.zzc) {
                    this.zza = zzdvVar.zzc();
                    return;
                }
                throw new GeneralSecurityException("invalid variant");
            }
            throw new GeneralSecurityException("invalid tag size");
        }
        throw new GeneralSecurityException("invalid IV size");
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzkw
    public final int zza() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzkw
    public final byte[] zza(byte[] bArr, byte[] bArr2, int i10) {
        if (bArr2.length >= i10) {
            if (bArr.length == this.zza) {
                SecretKey zzb = zzgo.zzb(bArr);
                int i11 = i10 + 12;
                if (bArr2.length >= i11 + 16) {
                    AlgorithmParameterSpec zza = zzgo.zza(bArr2, i10, 12);
                    Cipher zza2 = zzgo.zza();
                    zza2.init(2, zzb, zza);
                    return zza2.doFinal(bArr2, i11, (bArr2.length - i10) - 12);
                }
                throw new GeneralSecurityException("ciphertext too short");
            }
            throw new GeneralSecurityException("invalid key size");
        }
        throw new GeneralSecurityException("ciphertext too short");
    }
}
