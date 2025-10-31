package com.google.android.recaptcha.internal;

import android.content.Context;
import cs.a;
import java.nio.charset.StandardCharsets;
import kotlin.Unit;
import org.jetbrains.annotations.NotNull;
import ws.g0;
import ws.h0;
import yr.i;

/* compiled from: com.google.android.recaptcha:recaptcha@@18.5.1 */
/* loaded from: classes2.dex */
public final class zzag implements zzaa {

    @NotNull
    private final zzdc zza;

    @NotNull
    private final zzap zzb;
    private boolean zzc = true;

    @NotNull
    private String zzd = "";

    @NotNull
    private final int zze;

    public zzag(@NotNull zzdc zzdcVar, @NotNull Context context, @NotNull g0 g0Var, @NotNull zzap zzapVar, @NotNull int i10) {
        this.zza = zzdcVar;
        this.zzb = zzapVar;
        this.zze = i10;
    }

    private static final String zzi(zziv zzivVar) {
        zzhz zzg = zzhz.zzg();
        byte[] zzl = zzivVar.zzl();
        byte[] zzd = zzhr.zza().zza(zzg.zzi(zzl, 0, zzl.length), StandardCharsets.UTF_8).zzd();
        zziv zzk = zziv.zzk(zzd, 0, zzd.length);
        zzhz zzh = zzhz.zzh();
        byte[] zzl2 = zzk.zzl();
        return zzh.zzi(zzl2, 0, zzl2.length);
    }

    @Override // com.google.android.recaptcha.internal.zzaa
    public final int zza() {
        return 2;
    }

    @Override // com.google.android.recaptcha.internal.zzaa
    @NotNull
    public final zzdc zzb() {
        return this.zza;
    }

    @Override // com.google.android.recaptcha.internal.zzaa
    public final Object zzc(@NotNull String str, @NotNull a aVar) {
        return h0.b(new zzae(this, str, null), aVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0082, code lost:
    
        if (r12.zze(r0) != r1) goto L27;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    @Override // com.google.android.recaptcha.internal.zzaa
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzd(@NotNull zzps zzpsVar, @NotNull a aVar) {
        zzaf zzafVar;
        int i10;
        zzag zzagVar;
        zzdf zzdfVar;
        if (aVar instanceof zzaf) {
            zzafVar = (zzaf) aVar;
            int i11 = zzafVar.zzd;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                zzafVar.zzd = i11 - Integer.MIN_VALUE;
                Object obj = zzafVar.zzb;
                ds.a aVar2 = ds.a.COROUTINE_SUSPENDED;
                i10 = zzafVar.zzd;
                if (i10 == 0) {
                    if (i10 != 1) {
                        if (i10 == 2) {
                            zzdfVar = (zzdf) zzafVar.zza;
                            i.b(obj);
                            zzdfVar.zza();
                            return Unit.f21786a;
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    zzdfVar = zzafVar.zze;
                    zzagVar = (zzag) zzafVar.zza;
                    i.b(obj);
                } else {
                    i.b(obj);
                    zzdf zzc = zzab.zzc(this);
                    if (this.zze == 3 && zzpsVar.zzf() != 0) {
                        this.zzd = zzi(zzpsVar.zzg());
                        zzap zzapVar = this.zzb;
                        long zzf = zzpsVar.zzf();
                        zzafVar.zza = this;
                        zzafVar.zze = zzc;
                        zzafVar.zzd = 1;
                        if (zzapVar.zzd(zzf, zzafVar) != aVar2) {
                            zzagVar = this;
                            zzdfVar = zzc;
                        }
                        return aVar2;
                    }
                    this.zzc = false;
                    zzc.zzb(new zzbj(zzbh.zzb, zzbg.zzac, null));
                    return Unit.f21786a;
                }
                zzap zzapVar2 = zzagVar.zzb;
                zzafVar.zza = zzdfVar;
                zzafVar.zze = null;
                zzafVar.zzd = 2;
            }
        }
        zzafVar = new zzaf(this, aVar);
        Object obj2 = zzafVar.zzb;
        ds.a aVar22 = ds.a.COROUTINE_SUSPENDED;
        i10 = zzafVar.zzd;
        if (i10 == 0) {
        }
        zzap zzapVar22 = zzagVar.zzb;
        zzafVar.zza = zzdfVar;
        zzafVar.zze = null;
        zzafVar.zzd = 2;
    }

    @Override // com.google.android.recaptcha.internal.zzaa
    public final void zze(@NotNull zzqf zzqfVar) {
        this.zzd = zzi(zzqfVar.zzf());
    }

    @Override // com.google.android.recaptcha.internal.zzaa
    public final boolean zzf() {
        return this.zzc;
    }
}
