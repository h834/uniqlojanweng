package com.google.android.recaptcha.internal;

import cs.a;
import es.c;
import org.jetbrains.annotations.NotNull;
import yr.h;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.recaptcha:recaptcha@@18.5.1 */
/* loaded from: classes2.dex */
public final class zzcs extends c {
    Object zza;
    Object zzb;
    double zzc;
    /* synthetic */ Object zzd;
    final /* synthetic */ zzcx zze;
    int zzf;
    zzcx zzg;
    zzdf zzh;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzcs(zzcx zzcxVar, a aVar) {
        super(aVar);
        this.zze = zzcxVar;
    }

    @Override // es.a
    public final Object invokeSuspend(@NotNull Object obj) {
        Object zzg;
        this.zzd = obj;
        this.zzf |= Integer.MIN_VALUE;
        zzg = this.zze.zzg(null, 0L, this);
        if (zzg == ds.a.COROUTINE_SUSPENDED) {
            return zzg;
        }
        return new h(zzg);
    }
}
