package com.google.android.recaptcha.internal;

import cs.a;
import kotlin.Pair;
import kotlin.Unit;
import org.jetbrains.annotations.NotNull;
import zr.k0;
import zr.o;

/* compiled from: com.google.android.recaptcha:recaptcha@@18.5.1 */
/* loaded from: classes2.dex */
public final class zzp implements zzaa {

    @NotNull
    private final zzdc zza;

    @NotNull
    private final zzbl zzb;
    private boolean zzc = true;

    public zzp(@NotNull zzdc zzdcVar, @NotNull zzbl zzblVar) {
        this.zza = zzdcVar;
        this.zzb = zzblVar;
    }

    @Override // com.google.android.recaptcha.internal.zzaa
    public final int zza() {
        return 25;
    }

    @Override // com.google.android.recaptcha.internal.zzaa
    @NotNull
    public final zzdc zzb() {
        return this.zza;
    }

    @Override // com.google.android.recaptcha.internal.zzaa
    public final Object zzc(@NotNull String str, @NotNull a aVar) {
        zzbl zzblVar = this.zzb;
        zzdf zzb = zzab.zzb(this, str);
        String zza = zzblVar.zza();
        zzb.zza();
        zzrj zzf = zzrm.zzf();
        zzrk zzf2 = zzrl.zzf();
        zzf2.zzv(zza);
        zzf.zzd(o.b(zzf2.zzj()));
        return zzab.zza(this, (zzrm) zzf.zzj());
    }

    @Override // com.google.android.recaptcha.internal.zzaa
    public final Object zzd(@NotNull zzps zzpsVar, @NotNull a aVar) {
        zzdf zzc = zzab.zzc(this);
        if (zzpsVar.zzJ().length() == 0) {
            this.zzc = false;
            zzc.zzb(new zzbj(zzbh.zzb, zzbg.zzac, null));
            return Unit.f21786a;
        }
        this.zzb.zzb(k0.b(new Pair("_GRECAPTCHA_KC", zzpsVar.zzJ())));
        zzc.zza();
        return Unit.f21786a;
    }

    @Override // com.google.android.recaptcha.internal.zzaa
    public final boolean zzf() {
        return this.zzc;
    }

    @Override // com.google.android.recaptcha.internal.zzaa
    public final void zze(@NotNull zzqf zzqfVar) {
    }
}
