package com.google.android.recaptcha.internal;

import java.util.HashMap;
import org.jetbrains.annotations.NotNull;

/* compiled from: com.google.android.recaptcha:recaptcha@@18.5.1 */
/* loaded from: classes2.dex */
public final class zzem {

    @NotNull
    private final zzel zza;

    @NotNull
    private final HashMap zzb;

    @NotNull
    private final zzed zzc;

    @NotNull
    private final zzcb zzd;

    public zzem(@NotNull zzed zzedVar, @NotNull zzcb zzcbVar, @NotNull zzbu zzbuVar) {
        this.zzc = zzedVar;
        this.zzd = zzcbVar;
        zzel zzelVar = new zzel();
        this.zza = zzelVar;
        HashMap hashMap = new HashMap();
        this.zzb = hashMap;
        zzelVar.zzd(173, hashMap);
    }

    @NotNull
    public final zzel zza() {
        return this.zza;
    }

    public final void zzb() {
        this.zza.zzc();
        this.zza.zzd(173, this.zzb);
    }

    @NotNull
    public final zzcb zzc() {
        return this.zzd;
    }

    @NotNull
    public final zzed zzd() {
        return this.zzc;
    }

    public final void zze(@NotNull int i10, @NotNull Object obj) {
        this.zzb.put(Integer.valueOf(i10 - 2), obj);
    }
}
