package com.google.android.recaptcha.internal;

import cs.a;
import es.j;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import ws.g0;
import yr.h;
import yr.i;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.recaptcha:recaptcha@@18.5.1 */
/* loaded from: classes2.dex */
public final class zzw extends j implements Function2 {
    Object zza;
    Object zzb;
    int zzc;
    final /* synthetic */ zzpq zzd;
    final /* synthetic */ zzx zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzw(zzpq zzpqVar, zzx zzxVar, a aVar) {
        super(2, aVar);
        this.zzd = zzpqVar;
        this.zze = zzxVar;
    }

    @Override // es.a
    @NotNull
    public final a create(Object obj, @NotNull a aVar) {
        return new zzw(this.zzd, this.zze, aVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzw) create((g0) obj, (a) obj2)).invokeSuspend(Unit.f21786a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // es.a
    public final Object invokeSuspend(@NotNull Object obj) {
        List list;
        Object obj2;
        Iterator it;
        ds.a aVar = ds.a.COROUTINE_SUSPENDED;
        if (this.zzc != 0) {
            Object obj3 = this.zzb;
            Object obj4 = this.zza;
            i.b(obj);
            it = obj3;
            obj2 = obj4;
        } else {
            i.b(obj);
            if (!this.zzd.zzO()) {
                h.a aVar2 = h.f37737b;
                return new h(i.a(new zzbj(zzbh.zzb, zzbg.zzac, null)));
            }
            zzpq zzpqVar = this.zzd;
            zzx zzxVar = this.zze;
            zzps zzj = zzpqVar.zzj();
            zzxVar.zzc = zzj.zzi();
            list = this.zze.zzb;
            it = list.iterator();
            obj2 = zzj;
        }
        while (it.hasNext()) {
            zzaa zzaaVar = (zzaa) it.next();
            this.zza = obj2;
            this.zzb = it;
            this.zzc = 1;
            if (zzaaVar.zzd((zzps) obj2, this) == aVar) {
                return aVar;
            }
        }
        h.a aVar3 = h.f37737b;
        return new h(Unit.f21786a);
    }
}
