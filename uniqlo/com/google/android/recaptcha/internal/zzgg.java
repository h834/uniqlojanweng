package com.google.android.recaptcha.internal;

import java.util.List;
import java.util.concurrent.TimeUnit;
import org.jetbrains.annotations.NotNull;
import yr.n;
import zr.z;

/* compiled from: com.google.android.recaptcha:recaptcha@@18.5.1 */
/* loaded from: classes2.dex */
public final class zzgg implements zzge {

    @NotNull
    private final zzgf zza;

    public zzgg(@NotNull zzgf zzgfVar, @NotNull zzgd zzgdVar) {
        this.zza = zzgfVar;
    }

    private final zzrg zzb(String str, List list) {
        zzgb zzgbVar;
        if (str.length() != 0) {
            try {
                long zza = this.zza.zza(z.N(list));
                zzgbVar = zzgc.zza;
                zzgc zzgcVar = new zzgc(zza, 255L, zzgbVar);
                StringBuilder sb2 = new StringBuilder(str.length());
                for (int i10 = 0; i10 < str.length(); i10++) {
                    char charAt = str.charAt(i10);
                    n.a aVar = n.f37750a;
                    sb2.append((char) (charAt ^ ((int) zzgcVar.zza())));
                }
                return zzrg.zzg(zzhz.zzh().zzj(sb2.toString()));
            } catch (Exception e10) {
                throw new zzby(3, 18, e10);
            }
        }
        throw new zzby(3, 17, null);
    }

    @Override // com.google.android.recaptcha.internal.zzge
    @NotNull
    public final zzrg zza(@NotNull zzro zzroVar) {
        zzgz zzb = zzgz.zzb();
        zzrg zzb2 = zzb(zzroVar.zzj(), zzroVar.zzk());
        zzb.zzf();
        long zza = zzb.zza(TimeUnit.MICROSECONDS);
        int i10 = zzbq.zza;
        zzbq.zza(zzbr.zzh.zza(), zza);
        return zzb2;
    }
}
