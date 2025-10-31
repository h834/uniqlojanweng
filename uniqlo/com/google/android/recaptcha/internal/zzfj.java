package com.google.android.recaptcha.internal;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import zr.m;

/* compiled from: com.google.android.recaptcha:recaptcha@@18.5.1 */
/* loaded from: classes2.dex */
public final class zzfj implements zzfe {

    @NotNull
    public static final zzfj zza = new zzfj();

    private zzfj() {
    }

    @Override // com.google.android.recaptcha.internal.zzfe
    public final void zza(int i10, @NotNull zzek zzekVar, @NotNull zzrr... zzrrVarArr) {
        Class<?> cls;
        int length = zzrrVarArr.length;
        if (length >= 2) {
            Class<?> zza2 = zzekVar.zzc().zza(zzrrVarArr[0]);
            if (true != (zza2 instanceof Object)) {
                zza2 = null;
            }
            if (zza2 != null) {
                if (zza2 instanceof Class) {
                    cls = zza2;
                } else {
                    cls = zza2.getClass();
                }
                Object zza3 = zzekVar.zzc().zza(zzrrVarArr[1]);
                if (true != (zza3 instanceof String)) {
                    zza3 = null;
                }
                String str = (String) zza3;
                if (str != null) {
                    String zza4 = zzekVar.zzh().zza(str);
                    if (!Intrinsics.a(zza4, "forName")) {
                        Class[] zzf = zzekVar.zzc().zzf(m.m(zzrrVarArr).subList(2, length));
                        try {
                            zzekVar.zzc().zze(i10, cls.getMethod(zza4, (Class[]) Arrays.copyOf(zzf, zzf.length)));
                            return;
                        } catch (Exception e10) {
                            throw new zzby(6, 13, e10);
                        }
                    }
                    throw new zzby(6, 48, null);
                }
                throw new zzby(4, 5, null);
            }
            throw new zzby(4, 5, null);
        }
        throw new zzby(4, 3, null);
    }
}
