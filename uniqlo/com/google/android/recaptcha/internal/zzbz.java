package com.google.android.recaptcha.internal;

import android.content.Context;
import fb.f;
import org.jetbrains.annotations.NotNull;

/* compiled from: com.google.android.recaptcha:recaptcha@@18.5.1 */
/* loaded from: classes2.dex */
public final class zzbz {
    public static final /* synthetic */ int zza = 0;

    @NotNull
    private static final f zzb = f.f13690b;

    @NotNull
    public static final int zza(@NotNull Context context) {
        int b9 = zzb.b(context);
        if (b9 != 1 && b9 != 3 && b9 != 9) {
            return 3;
        }
        return 4;
    }
}
