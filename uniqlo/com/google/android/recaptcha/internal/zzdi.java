package com.google.android.recaptcha.internal;

import cs.a;
import es.j;
import java.util.Timer;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import ws.g0;
import yr.i;

/* compiled from: com.google.android.recaptcha:recaptcha@@18.5.1 */
/* loaded from: classes2.dex */
final class zzdi extends j implements Function2 {
    final /* synthetic */ zzdk zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzdi(zzdk zzdkVar, a aVar) {
        super(2, aVar);
        this.zza = zzdkVar;
    }

    @Override // es.a
    @NotNull
    public final a create(Object obj, @NotNull a aVar) {
        return new zzdi(this.zza, aVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzdi) create((g0) obj, (a) obj2)).invokeSuspend(Unit.f21786a);
    }

    @Override // es.a
    public final Object invokeSuspend(@NotNull Object obj) {
        zzda zzdaVar;
        Timer timer;
        ds.a aVar = ds.a.COROUTINE_SUSPENDED;
        i.b(obj);
        zzdk zzdkVar = this.zza;
        synchronized (zzdg.class) {
            zzdaVar = zzdkVar.zze;
            if (zzdaVar != null && zzdaVar.zzb() == 0) {
                timer = zzdk.zza;
                if (timer != null) {
                    timer.cancel();
                }
                zzdk.zza = null;
            }
            zzdkVar.zzg();
        }
        return Unit.f21786a;
    }
}
