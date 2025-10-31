package com.google.android.recaptcha.internal;

import org.jetbrains.annotations.NotNull;

/* compiled from: com.google.android.recaptcha:recaptcha@@18.5.1 */
/* loaded from: classes2.dex */
public final class zzet implements zzfe {

    @NotNull
    public static final zzet zza = new zzet();

    private zzet() {
    }

    @Override // com.google.android.recaptcha.internal.zzfe
    public final void zza(int i10, @NotNull zzek zzekVar, @NotNull zzrr... zzrrVarArr) {
        boolean z10 = true;
        if (zzrrVarArr.length == 1) {
            Object zza2 = zzekVar.zzc().zza(zzrrVarArr[0]);
            if (true != (zza2 instanceof Object)) {
                zza2 = null;
            }
            if (zza2 != null) {
                try {
                    try {
                        if (zza2 instanceof String) {
                            zza2 = zzekVar.zzh().zza((String) zza2);
                        }
                        zzel zzc = zzekVar.zzc();
                        try {
                            zzej.zza(zza2);
                        } catch (zzby e10) {
                            if (e10.zzb() != 8 && e10.zzb() != 6) {
                                if (e10.zzb() != 47) {
                                    throw e10;
                                }
                            }
                            z10 = false;
                        }
                        zzc.zze(i10, Boolean.valueOf(z10));
                        return;
                    } catch (zzby e11) {
                        throw e11;
                    }
                } catch (Exception e12) {
                    throw new zzby(6, 8, e12);
                }
            }
            throw new zzby(4, 5, null);
        }
        throw new zzby(4, 3, null);
    }
}
