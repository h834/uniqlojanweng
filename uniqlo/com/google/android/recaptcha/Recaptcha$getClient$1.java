package com.google.android.recaptcha;

import cs.a;
import es.c;
import org.jetbrains.annotations.NotNull;
import yr.h;

/* compiled from: com.google.android.recaptcha:recaptcha@@18.5.1 */
/* loaded from: classes2.dex */
public final class Recaptcha$getClient$1 extends c {
    /* synthetic */ Object zza;
    final /* synthetic */ Recaptcha zzb;
    int zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Recaptcha$getClient$1(Recaptcha recaptcha, a aVar) {
        super(aVar);
        this.zzb = recaptcha;
    }

    @Override // es.a
    public final Object invokeSuspend(@NotNull Object obj) {
        this.zza = obj;
        this.zzc |= Integer.MIN_VALUE;
        Object m1getClientBWLJW6A = this.zzb.m1getClientBWLJW6A(null, null, 0L, this);
        if (m1getClientBWLJW6A == ds.a.COROUTINE_SUSPENDED) {
            return m1getClientBWLJW6A;
        }
        return new h(m1getClientBWLJW6A);
    }
}
