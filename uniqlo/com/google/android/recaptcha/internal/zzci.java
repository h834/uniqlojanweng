package com.google.android.recaptcha.internal;

import kotlin.jvm.functions.Function0;
import ms.j;
import org.jetbrains.annotations.NotNull;

/* compiled from: com.google.android.recaptcha:recaptcha@@18.5.1 */
/* loaded from: classes2.dex */
public final class zzci extends j implements Function0 {
    public static final zzci zza = new zzci();

    public zzci() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    @NotNull
    public final Object invoke() {
        int i10 = zzbb.zza;
        Object zzb = zzba.zza().zzb(915034752);
        if (zzb != null) {
            return (zzeb) zzb;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.google.android.libraries.abuse.recaptcha.vm.allowlist.AllowlistHandler");
    }
}
