package com.google.android.recaptcha.internal;

import java.util.Map;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

/* compiled from: com.google.android.recaptcha:recaptcha@@18.5.1 */
/* loaded from: classes2.dex */
public final class zzba {
    @NotNull
    public static final zzbb zza() {
        zzbb zzbbVar;
        Function0 function0;
        zzbbVar = zzbb.zzb;
        if (zzbbVar == null) {
            function0 = zzbb.zzc;
            zzbb zzbbVar2 = new zzbb((Map) function0.invoke(), null);
            zzbb.zzb = zzbbVar2;
            return zzbbVar2;
        }
        return zzbbVar;
    }

    public static final void zzb(@NotNull zzbc... zzbcVarArr) {
        zzbb.zzc = new zzaz(zzbcVarArr);
    }
}
