package com.google.android.recaptcha.internal;

import com.google.android.recaptcha.RecaptchaAction;
import cs.a;
import es.j;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import ws.g0;
import yr.h;
import yr.i;

/* compiled from: com.google.android.recaptcha:recaptcha@@18.5.1 */
/* loaded from: classes2.dex */
final class zzct extends j implements Function2 {
    int zza;
    final /* synthetic */ zzcx zzb;
    final /* synthetic */ RecaptchaAction zzc;
    final /* synthetic */ long zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzct(zzcx zzcxVar, RecaptchaAction recaptchaAction, long j10, a aVar) {
        super(2, aVar);
        this.zzb = zzcxVar;
        this.zzc = recaptchaAction;
        this.zzd = j10;
    }

    @Override // es.a
    @NotNull
    public final a create(Object obj, @NotNull a aVar) {
        return new zzct(this.zzb, this.zzc, this.zzd, aVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzct) create((g0) obj, (a) obj2)).invokeSuspend(Unit.f21786a);
    }

    @Override // es.a
    public final Object invokeSuspend(@NotNull Object obj) {
        Object zzg;
        ds.a aVar = ds.a.COROUTINE_SUSPENDED;
        int i10 = this.zza;
        i.b(obj);
        if (i10 != 0) {
            zzg = ((h) obj).f37738a;
        } else {
            zzcx zzcxVar = this.zzb;
            RecaptchaAction recaptchaAction = this.zzc;
            long j10 = this.zzd;
            this.zza = 1;
            zzg = zzcxVar.zzg(recaptchaAction, j10, this);
            if (zzg == aVar) {
                return aVar;
            }
        }
        i.b(zzg);
        return zzg;
    }
}
