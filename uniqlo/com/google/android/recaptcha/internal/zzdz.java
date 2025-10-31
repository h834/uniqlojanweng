package com.google.android.recaptcha.internal;

import cs.a;
import es.j;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import ws.g0;
import yr.i;

/* compiled from: com.google.android.recaptcha:recaptcha@@18.5.1 */
/* loaded from: classes2.dex */
final class zzdz extends j implements Function2 {
    Object zza;
    Object zzb;
    int zzc;
    final /* synthetic */ zzek zzd;
    final /* synthetic */ zzea zze;
    final /* synthetic */ String zzf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzdz(zzek zzekVar, zzea zzeaVar, String str, a aVar) {
        super(2, aVar);
        this.zzd = zzekVar;
        this.zze = zzeaVar;
        this.zzf = str;
    }

    @Override // es.a
    @NotNull
    public final a create(Object obj, @NotNull a aVar) {
        return new zzdz(this.zzd, this.zze, this.zzf, aVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzdz) create((g0) obj, (a) obj2)).invokeSuspend(Unit.f21786a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0081, code lost:
    
        if (r7 != r0) goto L19;
     */
    @Override // es.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(@NotNull Object obj) {
        Object zzh;
        zzge zzgeVar;
        Object zzg;
        Object obj2;
        Object obj3;
        ds.a aVar = ds.a.COROUTINE_SUSPENDED;
        int i10 = this.zzc;
        try {
        } catch (Exception e10) {
            zzea zzeaVar = this.zze;
            zzek zzekVar = this.zzd;
            this.zza = null;
            this.zzb = null;
            this.zzc = 2;
            zzh = zzeaVar.zzh(e10, zzekVar, this);
        }
        if (i10 != 0) {
            if (i10 != 1) {
                i.b(obj);
                return Unit.f21786a;
            }
            obj3 = this.zzb;
            obj2 = this.zza;
            i.b(obj);
        } else {
            i.b(obj);
            this.zzd.zza = new zzbt();
            zzro zzi = zzro.zzi(zzhz.zzh().zzj(this.zzf));
            zzi.zzf();
            zzgeVar = this.zze.zzc;
            zzrg zza = zzgeVar.zza(zzi);
            zzgz zzb = zzgz.zzb();
            zzea zzeaVar2 = this.zze;
            List zzi2 = zza.zzi();
            zzek zzekVar2 = this.zzd;
            this.zza = zzi;
            this.zzb = zzb;
            this.zzc = 1;
            zzg = zzeaVar2.zzg(zzi2, zzekVar2, this);
            if (zzg != aVar) {
                obj2 = zzi;
                obj3 = zzb;
            }
            return aVar;
        }
        ((zzgz) obj3).zzf();
        new Long(((zzgz) obj3).zza(TimeUnit.MICROSECONDS));
        ((zzro) obj2).zzf();
        return Unit.f21786a;
    }
}
