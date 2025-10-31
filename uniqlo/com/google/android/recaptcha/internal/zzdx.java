package com.google.android.recaptcha.internal;

import cs.a;
import es.j;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import ws.g0;
import ws.h0;
import yr.i;
import zr.z;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.recaptcha:recaptcha@@18.5.1 */
/* loaded from: classes2.dex */
public final class zzdx extends j implements Function2 {
    int zza;
    final /* synthetic */ zzek zzb;
    final /* synthetic */ List zzc;
    final /* synthetic */ zzea zzd;
    private /* synthetic */ Object zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzdx(zzek zzekVar, List list, zzea zzeaVar, a aVar) {
        super(2, aVar);
        this.zzb = zzekVar;
        this.zzc = list;
        this.zzd = zzeaVar;
    }

    @Override // es.a
    @NotNull
    public final a create(Object obj, @NotNull a aVar) {
        zzdx zzdxVar = new zzdx(this.zzb, this.zzc, this.zzd, aVar);
        zzdxVar.zze = obj;
        return zzdxVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzdx) create((g0) obj, (a) obj2)).invokeSuspend(Unit.f21786a);
    }

    @Override // es.a
    public final Object invokeSuspend(@NotNull Object obj) {
        Object zzh;
        ds.a aVar = ds.a.COROUTINE_SUSPENDED;
        int i10 = this.zza;
        i.b(obj);
        if (i10 == 0) {
            g0 g0Var = (g0) this.zze;
            while (true) {
                zzek zzekVar = this.zzb;
                if (zzekVar.zza() < 0) {
                    break;
                }
                if (zzekVar.zza() >= this.zzc.size() || !h0.c(g0Var)) {
                    break;
                }
                zzrs zzrsVar = (zzrs) this.zzc.get(this.zzb.zza());
                try {
                    zzea.zzf(this.zzd, zzrsVar, this.zzb);
                } catch (Exception e10) {
                    zzrsVar.zzk();
                    new Integer(zzrsVar.zzg());
                    z.z(zzrsVar.zzj(), null, null, null, new zzdw(this.zzd), 31);
                    zzea zzeaVar = this.zzd;
                    zzek zzekVar2 = this.zzb;
                    this.zza = 1;
                    zzh = zzeaVar.zzh(e10, zzekVar2, this);
                    if (zzh == aVar) {
                        return aVar;
                    }
                }
            }
            return Unit.f21786a;
        }
        return Unit.f21786a;
    }
}
