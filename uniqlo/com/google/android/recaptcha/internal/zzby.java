package com.google.android.recaptcha.internal;

import org.jetbrains.annotations.NotNull;

/* compiled from: com.google.android.recaptcha:recaptcha@@18.5.1 */
/* loaded from: classes2.dex */
public final class zzby extends Exception {
    private final Throwable zza;

    @NotNull
    private final zzrh zzb;

    @NotNull
    private final int zzc;

    @NotNull
    private final int zzd;

    public zzby(@NotNull int i10, @NotNull int i11, Throwable th2) {
        this.zzc = i10;
        this.zzd = i11;
        this.zza = th2;
        zzrh zzf = zzri.zzf();
        zzf.zzp(i11);
        zzf.zzq(i10);
        this.zzb = zzf;
    }

    @Override // java.lang.Throwable
    public final Throwable getCause() {
        return this.zza;
    }

    @NotNull
    public final zzrh zza() {
        return this.zzb;
    }

    @NotNull
    public final int zzb() {
        return this.zzd;
    }
}
