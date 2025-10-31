package com.google.android.recaptcha.internal;

import org.jetbrains.annotations.NotNull;

/* compiled from: com.google.android.recaptcha:recaptcha@@18.5.1 */
/* loaded from: classes2.dex */
public final class zzfg implements zzfe {

    @NotNull
    public static final zzfg zza = new zzfg();

    private zzfg() {
    }

    @Override // com.google.android.recaptcha.internal.zzfe
    public final void zza(int i10, @NotNull zzek zzekVar, @NotNull zzrr... zzrrVarArr) {
        if (zzrrVarArr.length == 1) {
            Object zza2 = zzekVar.zzc().zza(zzrrVarArr[0]);
            if (true != (zza2 instanceof Object)) {
                zza2 = null;
            }
            if (zza2 != null) {
                try {
                    if (zza2 instanceof String) {
                        zza2 = zzekVar.zzh().zza((String) zza2);
                    }
                    zzekVar.zzc().zze(i10, zzej.zza(zza2));
                    return;
                } catch (zzby e10) {
                    throw e10;
                } catch (Exception e11) {
                    throw new zzby(6, 8, e11);
                }
            }
            throw new zzby(4, 5, null);
        }
        throw new zzby(4, 3, null);
    }
}
