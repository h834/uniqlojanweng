package com.google.android.gms.common.api.internal;

import android.os.Looper;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.internal.j;

/* compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* loaded from: classes.dex */
public final class k {
    @NonNull
    public static j a(@NonNull Looper looper, @NonNull Object obj, @NonNull String str) {
        if (obj != null) {
            if (looper != null) {
                if (str != null) {
                    return new j(looper, obj, str);
                }
                throw new NullPointerException("Listener type must not be null");
            }
            throw new NullPointerException("Looper must not be null");
        }
        throw new NullPointerException("Listener must not be null");
    }

    @NonNull
    public static <L> j.a<L> b(@NonNull L l10, @NonNull String str) {
        if (l10 != null) {
            com.google.android.gms.common.internal.r.g("Listener type must not be empty", str);
            return new j.a<>(l10, str);
        }
        throw new NullPointerException("Listener must not be null");
    }
}
