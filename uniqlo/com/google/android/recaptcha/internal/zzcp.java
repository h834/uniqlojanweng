package com.google.android.recaptcha.internal;

import cs.a;
import es.c;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.recaptcha:recaptcha@@18.5.1 */
/* loaded from: classes2.dex */
public final class zzcp extends c {
    /* synthetic */ Object zza;
    final /* synthetic */ zzcx zzb;
    int zzc;
    zzdf zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzcp(zzcx zzcxVar, a aVar) {
        super(aVar);
        this.zzb = zzcxVar;
    }

    @Override // es.a
    public final Object invokeSuspend(@NotNull Object obj) {
        Object zzf;
        this.zza = obj;
        this.zzc |= Integer.MIN_VALUE;
        zzf = this.zzb.zzf(0L, null, null, this);
        return zzf;
    }
}
