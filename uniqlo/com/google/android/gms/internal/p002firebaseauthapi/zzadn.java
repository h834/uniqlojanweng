package com.google.android.gms.internal.p002firebaseauthapi;

import android.content.Context;
import fb.f;

/* compiled from: com.google.firebase:firebase-auth@@23.1.0 */
/* loaded from: classes.dex */
public final class zzadn {
    private static Boolean zza;

    public static boolean zza(Context context) {
        boolean z10;
        if (zza == null) {
            int c10 = f.f13690b.c(context, 12451000);
            if (c10 != 0 && c10 != 2) {
                z10 = false;
            } else {
                z10 = true;
            }
            zza = Boolean.valueOf(z10);
        }
        return zza.booleanValue();
    }
}
