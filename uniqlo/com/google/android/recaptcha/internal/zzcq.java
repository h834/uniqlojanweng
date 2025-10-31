package com.google.android.recaptcha.internal;

import cs.a;
import es.c;
import org.jetbrains.annotations.NotNull;
import yr.h;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.recaptcha:recaptcha@@18.5.1 */
/* loaded from: classes2.dex */
public final class zzcq extends c {
    /* synthetic */ Object zza;
    final /* synthetic */ zzcx zzb;
    int zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzcq(zzcx zzcxVar, a aVar) {
        super(aVar);
        this.zzb = zzcxVar;
    }

    @Override // es.a
    public final Object invokeSuspend(@NotNull Object obj) {
        this.zza = obj;
        this.zzc |= Integer.MIN_VALUE;
        Object mo2execute0E7RQCE = this.zzb.mo2execute0E7RQCE(null, 0L, this);
        if (mo2execute0E7RQCE == ds.a.COROUTINE_SUSPENDED) {
            return mo2execute0E7RQCE;
        }
        return new h(mo2execute0E7RQCE);
    }
}
