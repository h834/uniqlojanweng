package com.google.android.recaptcha.internal;

import java.lang.reflect.Array;
import org.jetbrains.annotations.NotNull;

/* compiled from: com.google.android.recaptcha:recaptcha@@18.5.1 */
/* loaded from: classes2.dex */
public final class zzfb implements zzfe {

    @NotNull
    public static final zzfb zza = new zzfb();

    private zzfb() {
    }

    @Override // com.google.android.recaptcha.internal.zzfe
    public final void zza(int i10, @NotNull zzek zzekVar, @NotNull zzrr... zzrrVarArr) {
        if (zzrrVarArr.length == 2) {
            Object zza2 = zzekVar.zzc().zza(zzrrVarArr[0]);
            if (true != (zza2 instanceof Object)) {
                zza2 = null;
            }
            if (zza2 != null) {
                Object zza3 = zzekVar.zzc().zza(zzrrVarArr[1]);
                if (true != (zza3 instanceof Integer)) {
                    zza3 = null;
                }
                Integer num = (Integer) zza3;
                if (num != null) {
                    int intValue = num.intValue();
                    try {
                        if (zza2 instanceof String) {
                            zza2 = zzekVar.zzh().zza((String) zza2);
                        }
                        zzekVar.zzc().zze(i10, Array.newInstance((Class<?>) zzej.zza(zza2), intValue));
                        return;
                    } catch (Exception e10) {
                        throw new zzby(6, 21, e10);
                    }
                }
                throw new zzby(4, 5, null);
            }
            throw new zzby(4, 5, null);
        }
        throw new zzby(4, 3, null);
    }
}
