package h7;

import androidx.annotation.NonNull;

/* compiled from: Preconditions.java */
/* loaded from: classes.dex */
public final class j {
    public static void a(@NonNull String str, boolean z10) {
        if (z10) {
        } else {
            throw new IllegalArgumentException(str);
        }
    }

    @NonNull
    public static void b(Object obj) {
        if (obj != null) {
        } else {
            throw new NullPointerException("Argument must not be null");
        }
    }
}
