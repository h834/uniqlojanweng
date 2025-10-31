package com.google.android.recaptcha.internal;

import cs.a;
import es.j;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import ws.g0;
import ws.h;
import yr.i;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.recaptcha:recaptcha@@18.5.1 */
/* loaded from: classes2.dex */
public final class zzgr extends j implements Function2 {
    final /* synthetic */ zzgv zza;
    final /* synthetic */ zzpq zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzgr(zzgv zzgvVar, zzpq zzpqVar, a aVar) {
        super(2, aVar);
        this.zza = zzgvVar;
        this.zzb = zzpqVar;
    }

    @Override // es.a
    @NotNull
    public final a create(Object obj, @NotNull a aVar) {
        return new zzgr(this.zza, this.zzb, aVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzgr) create((g0) obj, (a) obj2)).invokeSuspend(Unit.f21786a);
    }

    @Override // es.a
    public final Object invokeSuspend(@NotNull Object obj) {
        zzdc zzdcVar;
        zzbo zzboVar;
        ds.a aVar = ds.a.COROUTINE_SUSPENDED;
        i.b(obj);
        try {
            zzgv zzgvVar = this.zza;
            zzdq zzp = zzgvVar.zzp();
            zzpq zzpqVar = this.zzb;
            zzdcVar = zzgvVar.zzl;
            String zzb = zzp.zzb(zzpqVar, zzdcVar);
            zzboVar = this.zza.zzn;
            h.c(zzboVar.zzb(), null, new zzgq(this.zza, zzb, null), 3);
        } catch (zzbj e10) {
            this.zza.zzu().h0(e10);
        }
        return Unit.f21786a;
    }
}
