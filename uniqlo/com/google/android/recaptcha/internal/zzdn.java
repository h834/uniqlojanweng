package com.google.android.recaptcha.internal;

import java.util.concurrent.TimeUnit;
import org.jetbrains.annotations.NotNull;

/* compiled from: com.google.android.recaptcha:recaptcha@@18.5.1 */
/* loaded from: classes2.dex */
public final class zzdn {
    @NotNull
    public static final zzoy zza(@NotNull zzbt zzbtVar, @NotNull zzbt zzbtVar2) {
        zzox zzf = zzoy.zzf();
        zzf.zzp(zznr.zzb(zzbtVar.zzb()));
        TimeUnit timeUnit = TimeUnit.NANOSECONDS;
        zzf.zzq(zznp.zza(zzbtVar.zza(timeUnit)));
        zzf.zzd(zznr.zzb(zzbtVar2.zzb()));
        zzf.zze(zznp.zza(zzbtVar2.zza(timeUnit)));
        return (zzoy) zzf.zzj();
    }
}
