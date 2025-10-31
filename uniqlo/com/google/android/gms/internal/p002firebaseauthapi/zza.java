package com.google.android.gms.internal.p002firebaseauthapi;

import android.os.Build;

/* compiled from: com.google.firebase:firebase-auth@@23.1.0 */
/* loaded from: classes.dex */
public final class zza {
    public static boolean zza() {
        if (Build.VERSION.SDK_INT >= 33) {
            return true;
        }
        return false;
    }
}
