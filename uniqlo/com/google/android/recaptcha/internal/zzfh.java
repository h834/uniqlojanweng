package com.google.android.recaptcha.internal;

import java.util.Arrays;
import org.jetbrains.annotations.NotNull;
import zr.m;

/* compiled from: com.google.android.recaptcha:recaptcha@@18.5.1 */
/* loaded from: classes2.dex */
public final class zzfh implements zzfe {

    @NotNull
    public static final zzfh zza = new zzfh();

    private zzfh() {
    }

    @Override // com.google.android.recaptcha.internal.zzfe
    public final void zza(int i10, @NotNull zzek zzekVar, @NotNull zzrr... zzrrVarArr) {
        int length = zzrrVarArr.length;
        if (length != 0) {
            Object zza2 = zzekVar.zzc().zza(zzrrVarArr[0]);
            if (true != (zza2 instanceof Class)) {
                zza2 = null;
            }
            Class cls = (Class) zza2;
            if (cls != null) {
                Class[] zzf = zzekVar.zzc().zzf(m.m(zzrrVarArr).subList(1, length));
                try {
                    zzekVar.zzc().zze(i10, cls.getConstructor((Class[]) Arrays.copyOf(zzf, zzf.length)));
                    return;
                } catch (Exception e10) {
                    throw new zzby(6, 9, e10);
                }
            }
            throw new zzby(4, 5, null);
        }
        throw new zzby(4, 3, null);
    }
}
