package com.google.android.recaptcha.internal;

import java.util.Map;
import org.jetbrains.annotations.NotNull;

/* compiled from: com.google.android.recaptcha:recaptcha@@18.5.1 */
/* loaded from: classes2.dex */
public final class zzbi {
    @NotNull
    public static final zzbj zza(@NotNull zzrc zzrcVar) {
        Map map;
        map = zzbj.zzb;
        zzbj zzbjVar = (zzbj) map.get(zzrcVar);
        if (zzbjVar == null) {
            return new zzbj(zzbh.zza, zzbg.zzar, null);
        }
        return zzbjVar;
    }
}
