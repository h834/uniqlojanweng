package com.google.android.recaptcha.internal;

import java.util.List;

/* compiled from: com.google.android.recaptcha:recaptcha@@18.5.1 */
/* loaded from: classes2.dex */
final class zzlk {
    public static final List zza(Object obj, long j10) {
        int i10;
        zzkz zzkzVar = (zzkz) zzni.zzf(obj, j10);
        if (!zzkzVar.zzc()) {
            int size = zzkzVar.size();
            if (size == 0) {
                i10 = 10;
            } else {
                i10 = size + size;
            }
            zzkz zzd = zzkzVar.zzd(i10);
            zzni.zzs(obj, j10, zzd);
            return zzd;
        }
        return zzkzVar;
    }
}
