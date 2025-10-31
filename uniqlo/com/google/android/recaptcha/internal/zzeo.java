package com.google.android.recaptcha.internal;

import java.lang.reflect.Array;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* compiled from: com.google.android.recaptcha:recaptcha@@18.5.1 */
/* loaded from: classes2.dex */
public final class zzeo implements zzfe {

    @NotNull
    public static final zzeo zza = new zzeo();

    private zzeo() {
    }

    @Override // com.google.android.recaptcha.internal.zzfe
    public final void zza(int i10, @NotNull zzek zzekVar, @NotNull zzrr... zzrrVarArr) {
        Object obj;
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
                            obj = String.valueOf(((String) zza2).charAt(intValue));
                        } else if (zza2 instanceof List) {
                            obj = ((List) zza2).get(intValue);
                        } else {
                            obj = Array.get(zza2, intValue);
                        }
                        zzekVar.zzc().zze(i10, obj);
                        return;
                    } catch (Exception e10) {
                        if (e10 instanceof ArrayIndexOutOfBoundsException) {
                            throw new zzby(4, 22, e10);
                        }
                        throw new zzby(4, 23, e10);
                    }
                }
                throw new zzby(4, 5, null);
            }
            throw new zzby(4, 5, null);
        }
        throw new zzby(4, 3, null);
    }
}
