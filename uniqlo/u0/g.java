package u0;

import androidx.annotation.NonNull;

/* compiled from: Preconditions.java */
/* loaded from: classes.dex */
public final class g {
    public static void a(@NonNull String str, boolean z10) {
        if (z10) {
        } else {
            throw new IllegalArgumentException(str);
        }
    }

    public static void b(int i10) {
        if (i10 >= 0) {
        } else {
            throw new IllegalArgumentException();
        }
    }

    @NonNull
    public static void c(Object obj, @NonNull String str) {
        if (obj != null) {
        } else {
            throw new NullPointerException(str);
        }
    }
}
