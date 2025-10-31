package com.google.android.recaptcha.internal;

import android.content.ContentResolver;
import cs.a;
import kotlin.Unit;
import org.jetbrains.annotations.NotNull;
import zr.o;

/* compiled from: com.google.android.recaptcha:recaptcha@@18.5.1 */
/* loaded from: classes2.dex */
public final class zzm implements zzaa {

    @NotNull
    private final zzdc zza;

    @NotNull
    private final ContentResolver zzb;

    public zzm(@NotNull zzdc zzdcVar, @NotNull ContentResolver contentResolver) {
        this.zza = zzdcVar;
        this.zzb = contentResolver;
    }

    @Override // com.google.android.recaptcha.internal.zzaa
    public final int zza() {
        return 17;
    }

    @Override // com.google.android.recaptcha.internal.zzaa
    @NotNull
    public final zzdc zzb() {
        return this.zza;
    }

    @Override // com.google.android.recaptcha.internal.zzaa
    public final Object zzc(@NotNull String str, @NotNull a aVar) {
        ContentResolver contentResolver = this.zzb;
        zzdf zzb = zzab.zzb(this, str);
        String zza = zzau.zza(contentResolver);
        zzb.zza();
        zzrj zzf = zzrm.zzf();
        zzrk zzf2 = zzrl.zzf();
        zzf2.zzv(zza);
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
