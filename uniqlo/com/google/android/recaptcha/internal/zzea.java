package com.google.android.recaptcha.internal;

import cs.a;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import org.jetbrains.annotations.NotNull;
import ws.g0;
import ws.h;
import ws.h0;

/* compiled from: com.google.android.recaptcha:recaptcha@@18.5.1 */
/* loaded from: classes2.dex */
public final class zzea implements zzdv {

    @NotNull
    private final g0 zza;

    @NotNull
    private final zzem zzb;

    @NotNull
    private final zzge zzc;

    @NotNull
    private final Map zzd;

    public zzea(@NotNull g0 g0Var, @NotNull zzem zzemVar, @NotNull zzge zzgeVar, @NotNull Map map) {
        this.zza = g0Var;
        this.zzb = zzemVar;
        this.zzc = zzgeVar;
        this.zzd = map;
    }

    public static final /* synthetic */ void zzf(zzea zzeaVar, zzrs zzrsVar, zzek zzekVar) {
        zzgz zzb = zzgz.zzb();
        int zza = zzekVar.zza();
        zzfe zzfeVar = (zzfe) zzeaVar.zzd.get(Integer.valueOf(zzrsVar.zzf()));
        if (zzfeVar != null) {
            int zzg = zzrsVar.zzg();
            zzrr[] zzrrVarArr = (zzrr[]) zzrsVar.zzj().toArray(new zzrr[0]);
            zzfeVar.zza(zzg, zzekVar, (zzrr[]) Arrays.copyOf(zzrrVarArr, zzrrVarArr.length));
            if (zza == zzekVar.zza()) {
                zzekVar.zzg(zzekVar.zza() + 1);
            }
            zzb.zzf();
            long zza2 = zzb.zza(TimeUnit.MICROSECONDS);
            int i10 = zzbq.zza;
            int zzk = zzrsVar.zzk();
            if (zzk != 1) {
                zzbq.zza(zzk - 2, zza2);
                return;
            }
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }
        throw new zzby(5, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object zzg(List list, zzek zzekVar, a aVar) {
        Object b9 = h0.b(new zzdx(zzekVar, list, this, null), aVar);
        if (b9 == ds.a.COROUTINE_SUSPENDED) {
            return b9;
        }
        return Unit.f21786a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object zzh(Exception exc, zzek zzekVar, a aVar) {
        Object b9 = h0.b(new zzdy(exc, zzekVar, this, null), aVar);
        if (b9 == ds.a.COROUTINE_SUSPENDED) {
            return b9;
        }
        return Unit.f21786a;
    }

    @Override // com.google.android.recaptcha.internal.zzdv
    public final void zza(@NotNull String str) {
        h.c(this.zza, null, new zzdz(new zzek(this.zzb), this, str, null), 3);
    }
}
