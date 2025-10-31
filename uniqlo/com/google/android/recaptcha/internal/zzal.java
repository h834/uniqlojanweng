package com.google.android.recaptcha.internal;

import cs.a;
import es.j;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import ws.g0;
import yr.i;

/* compiled from: com.google.android.recaptcha:recaptcha@@18.5.1 */
/* loaded from: classes2.dex */
final class zzal extends j implements Function2 {
    int zza;
    final /* synthetic */ zzap zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzal(zzap zzapVar, a aVar) {
        super(2, aVar);
        this.zzb = zzapVar;
    }

    @Override // es.a
    @NotNull
    public final a create(Object obj, @NotNull a aVar) {
        return new zzal(this.zzb, aVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzal) create((g0) obj, (a) obj2)).invokeSuspend(Unit.f21786a);
    }

    @Override // es.a
    public final Object invokeSuspend(@NotNull Object obj) {
        ds.a aVar = ds.a.COROUTINE_SUSPENDED;
        int i10 = this.zza;
        i.b(obj);
        if (i10 == 0) {
            this.zzb.zze = zzat.zza;
            zzap zzapVar = this.zzb;
            this.zza = 1;
            if (zzapVar.zze(this) == aVar) {
                return aVar;
            }
        }
        return Unit.f21786a;
    }
}
