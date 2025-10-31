package com.google.android.recaptcha.internal;

import java.lang.reflect.Field;
import org.jetbrains.annotations.NotNull;

/* compiled from: com.google.android.recaptcha:recaptcha@@18.5.1 */
/* loaded from: classes2.dex */
public final class zzfk implements zzfe {

    @NotNull
    public static final zzfk zza = new zzfk();

    private zzfk() {
    }

    @Override // com.google.android.recaptcha.internal.zzfe
    public final void zza(int i10, @NotNull zzek zzekVar, @NotNull zzrr... zzrrVarArr) {
        if (zzrrVarArr.length == 2) {
            Object zza2 = zzekVar.zzc().zza(zzrrVarArr[0]);
            if (true != (zza2 instanceof Field)) {
                zza2 = null;
            }
            Field field = (Field) zza2;
            if (field != null) {
                try {
                    zzekVar.zzc().zze(i10, field.get(zzekVar.zzc().zza(zzrrVarArr[1])));
                    return;
                } catch (Exception e10) {
                    throw new zzby(6, 16, e10);
                }
            }
            throw new zzby(4, 5, null);
        }
        throw new zzby(4, 3, null);
    }
}
