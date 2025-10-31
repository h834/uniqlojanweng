package com.google.android.recaptcha.internal;

import android.os.Build;
import cs.a;
import kotlin.Unit;
import org.jetbrains.annotations.NotNull;
import zr.o;

/* compiled from: com.google.android.recaptcha:recaptcha@@18.5.1 */
/* loaded from: classes2.dex */
public final class zzad implements zzaa {

    @NotNull
    private final zzdc zza;

    public zzad(@NotNull zzdc zzdcVar) {
        this.zza = zzdcVar;
    }

    @Override // com.google.android.recaptcha.internal.zzaa
    public final int zza() {
        return 10;
    }

    @Override // com.google.android.recaptcha.internal.zzaa
    @NotNull
    public final zzdc zzb() {
        return this.zza;
    }

    @Override // com.google.android.recaptcha.internal.zzaa
    public final Object zzc(@NotNull String str, @NotNull a aVar) {
        zzdf zzb = zzab.zzb(this, str);
        int i10 = Build.VERSION.SDK_INT;
        zzb.zza();
        zzrj zzf = zzrm.zzf();
        zzrk zzf2 = zzrl.zzf();
        zzf2.zzv(String.valueOf(i10));
        zzf.zzd(o.b(zzf2.zzj()));
        return zzab.zza(this, (zzrm) zzf.zzj());
    }

    @Override // com.google.android.recaptcha.internal.zzaa
    public final Object zzd(@NotNull zzps zzpsVar, @NotNull a aVar) {
        zzab.zzc(this).zza();
        return Unit.f21786a;
    }

    @Override // com.google.android.recaptcha.internal.zzaa
    public final boolean zzf() {
        return true;
    }

    @Override // com.google.android.recaptcha.internal.zzaa
    public final void zze(@NotNull zzqf zzqfVar) {
    }
}
