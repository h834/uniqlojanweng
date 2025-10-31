package com.google.android.recaptcha.internal;

import java.lang.reflect.Proxy;
import org.jetbrains.annotations.NotNull;

/* compiled from: com.google.android.recaptcha:recaptcha@@18.5.1 */
/* loaded from: classes2.dex */
public final class zzfa implements zzfe {

    @NotNull
    public static final zzfa zza = new zzfa();

    private zzfa() {
    }

    @Override // com.google.android.recaptcha.internal.zzfe
    public final void zza(int i10, @NotNull zzek zzekVar, @NotNull zzrr... zzrrVarArr) {
        int length = zzrrVarArr.length;
        Object obj = null;
        if (length != 4 && length != 5) {
            throw new zzby(4, 3, null);
        }
        Object zza2 = zzekVar.zzc().zza(zzrrVarArr[0]);
        if (true != (zza2 instanceof Integer)) {
            zza2 = null;
        }
        Integer num = (Integer) zza2;
        if (num != null) {
            int intValue = num.intValue();
            Object zza3 = zzekVar.zzc().zza(zzrrVarArr[1]);
            if (true != (zza3 instanceof Integer)) {
                zza3 = null;
            }
            Integer num2 = (Integer) zza3;
            if (num2 != null) {
                int intValue2 = num2.intValue();
                Object zza4 = zzekVar.zzc().zza(zzrrVarArr[2]);
                if (true != (zza4 instanceof String)) {
                    zza4 = null;
                }
                String str = (String) zza4;
                if (str != null) {
                    String zza5 = zzekVar.zzh().zza(str);
                    Object zza6 = zzekVar.zzc().zza(zzrrVarArr[3]);
                    if (true != (zza6 instanceof String)) {
                        zza6 = null;
                    }
                    String str2 = (String) zza6;
                    if (str2 != null) {
                        String zza7 = zzekVar.zzh().zza(str2);
                        if (length == 5) {
                            obj = zzekVar.zzc().zza(zzrrVarArr[4]);
                        }
                        zzeg zzegVar = new zzeg(intValue2);
                        try {
                            Class zza8 = zzej.zza(zza5);
                            zzekVar.zzc().zze(intValue, Proxy.newProxyInstance(zza8.getClassLoader(), new Class[]{zza8}, new zzeh(zzegVar, zza7, obj)));
                            zzekVar.zzc().zze(i10, zzegVar);
                            return;
                        } catch (Exception e10) {
                            throw new zzby(6, 20, e10);
                        }
                    }
                    throw new zzby(4, 5, null);
                }
                throw new zzby(4, 5, null);
            }
            throw new zzby(4, 5, null);
        }
        throw new zzby(4, 5, null);
    }
}
