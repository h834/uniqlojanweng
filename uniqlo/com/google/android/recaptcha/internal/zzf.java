package com.google.android.recaptcha.internal;

import kotlinx.coroutines.TimeoutCancellationException;
import org.jetbrains.annotations.NotNull;

/* compiled from: com.google.android.recaptcha:recaptcha@@18.5.1 */
/* loaded from: classes2.dex */
public final class zzf {
    @NotNull
    public static final zzbj zza(@NotNull Exception exc, @NotNull zzbj zzbjVar) {
        if (exc instanceof TimeoutCancellationException) {
            return new zzbj(zzbh.zzb, zzbg.zzb, null);
        }
        if (exc instanceof zzbj) {
            return (zzbj) exc;
        }
        return zzbjVar;
    }
}
