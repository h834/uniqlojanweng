package com.google.android.recaptcha.internal;

import kotlin.jvm.functions.Function0;
import ms.j;
import org.jetbrains.annotations.NotNull;

/* compiled from: com.google.android.recaptcha:recaptcha@@18.5.1 */
/* loaded from: classes2.dex */
public final class zzdd extends j implements Function0 {
    public static final zzdd zza = new zzdd();

    public zzdd() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    @NotNull
    public final Object invoke() {
        int i10 = zzbb.zza;
        Object zzb = zzba.zza().zzb(915034663);
        if (zzb != null) {
            return (zzbf) zzb;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.google.android.libraries.abuse.recaptcha.common.Experiments");
    }
}
