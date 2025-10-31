package com.google.android.recaptcha.internal;

import org.jetbrains.annotations.NotNull;

/* compiled from: com.google.android.recaptcha:recaptcha@@18.5.1 */
/* loaded from: classes2.dex */
public final class zzab {
    @NotNull
    public static final zzac zza(@NotNull zzaa zzaaVar, @NotNull zzrm zzrmVar) {
        zzrj zzrjVar = (zzrj) zzrmVar.zzq();
        zzrjVar.zzp(zzaaVar.zza());
        return new zzz(zzaaVar.zza(), (zzrm) zzrjVar.zzj());
    }

    @NotNull
    public static final zzdf zzb(@NotNull zzaa zzaaVar, @NotNull String str) {
        zzdc zzb = zzaaVar.zzb();
        zzb.zzc(str);
        zzb.zzb(zzaaVar.zza());
        return zzb.zzf(37);
    }

    @NotNull
    public static final zzdf zzc(@NotNull zzaa zzaaVar) {
        zzdc zzb = zzaaVar.zzb();
        zzb.zzc(zzaaVar.zzb().zzd());
        zzb.zzb(zzaaVar.zza());
        return zzb.zzf(36);
    }
}
