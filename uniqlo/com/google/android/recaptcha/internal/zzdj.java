package com.google.android.recaptcha.internal;

import android.content.ContentValues;
import cs.a;
import es.j;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import ws.g0;
import yr.i;
import zr.z;

/* compiled from: com.google.android.recaptcha:recaptcha@@18.5.1 */
/* loaded from: classes2.dex */
final class zzdj extends j implements Function2 {
    final /* synthetic */ zzdk zza;
    final /* synthetic */ zzre zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzdj(zzdk zzdkVar, zzre zzreVar, a aVar) {
        super(2, aVar);
        this.zza = zzdkVar;
        this.zzb = zzreVar;
    }

    @Override // es.a
    @NotNull
    public final a create(Object obj, @NotNull a aVar) {
        return new zzdj(this.zza, this.zzb, aVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzdj) create((g0) obj, (a) obj2)).invokeSuspend(Unit.f21786a);
    }

    @Override // es.a
    public final Object invokeSuspend(@NotNull Object obj) {
        zzda zzdaVar;
        zzda zzdaVar2;
        zzda zzdaVar3;
        zzda zzdaVar4;
        zzda zzdaVar5;
        zzda zzdaVar6;
        ds.a aVar = ds.a.COROUTINE_SUSPENDED;
        i.b(obj);
        zzre zzreVar = this.zzb;
        zzdk zzdkVar = this.zza;
        synchronized (zzdg.class) {
            zzdaVar = zzdkVar.zze;
            if (zzdaVar != null) {
                byte[] zzd = zzreVar.zzd();
                zzdb zzdbVar = new zzdb(zzhz.zzg().zzi(zzd, 0, zzd.length), System.currentTimeMillis(), 0);
                zzdaVar2 = zzdkVar.zze;
                ContentValues contentValues = new ContentValues();
                contentValues.put("ss", zzdbVar.zzc());
                contentValues.put("ts", Long.valueOf(zzdbVar.zzb()));
                zzdaVar2.getWritableDatabase().insert("ce", null, contentValues);
                zzdaVar3 = zzdkVar.zze;
                int zzb = zzdaVar3.zzb() - 500;
                if (zzb > 0) {
                    zzdaVar5 = zzdkVar.zze;
                    List I = z.I(zzdaVar5.zzd(), zzb);
                    zzdaVar6 = zzdkVar.zze;
                    zzdaVar6.zza(I);
                }
                zzdaVar4 = zzdkVar.zze;
                if (zzdaVar4.zzb() >= 20) {
                    zzdkVar.zzg();
                }
            }
        }
        return Unit.f21786a;
    }
}
