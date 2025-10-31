package com.google.android.gms.common.internal;

import android.os.Looper;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.google.android.gms.internal.base.zau;

/* compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* loaded from: classes.dex */
public final class r {
    public static void a(@NonNull String str, boolean z10) {
        if (z10) {
        } else {
            throw new IllegalArgumentException(String.valueOf(str));
        }
    }

    public static void b(boolean z10) {
        if (z10) {
        } else {
            throw new IllegalArgumentException();
        }
    }

    public static void c(boolean z10, @NonNull String str, @NonNull Object... objArr) {
        if (z10) {
        } else {
            throw new IllegalArgumentException(String.format(str, objArr));
        }
    }

    public static void d(@NonNull zau zauVar) {
        String str;
        Looper myLooper = Looper.myLooper();
        if (myLooper != zauVar.getLooper()) {
            if (myLooper != null) {
                str = myLooper.getThread().getName();
            } else {
                str = "null current looper";
            }
            throw new IllegalStateException(ag.x.i("Must be called on ", zauVar.getLooper().getThread().getName(), " thread, but got ", str, "."));
        }
    }

    public static void e(@NonNull String str) {
        boolean z10;
        if (Looper.getMainLooper() == Looper.myLooper()) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
        } else {
            throw new IllegalStateException(str);
        }
    }

    @NonNull
    public static void f(String str) {
        if (!TextUtils.isEmpty(str)) {
        } else {
            throw new IllegalArgumentException("Given String is empty or null");
        }
    }

    @NonNull
    public static void g(@NonNull String str, String str2) {
        if (!TextUtils.isEmpty(str2)) {
        } else {
            throw new IllegalArgumentException(str);
        }
    }

    public static void h() {
        Looper myLooper = Looper.myLooper();
        if (myLooper != null) {
            String name = myLooper.getThread().getName();
            if (name == "GoogleApiHandler" || (name != null && name.equals("GoogleApiHandler"))) {
                throw new IllegalStateException("Must not be called on GoogleApiHandler thread.");
            }
        }
    }

    public static void i(@NonNull String str) {
        boolean z10;
        if (Looper.getMainLooper() == Looper.myLooper()) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
        } else {
            throw new IllegalStateException(str);
        }
    }

    @NonNull
    public static void j(Object obj) {
        if (obj != null) {
        } else {
            throw new NullPointerException("null reference");
        }
    }

    @NonNull
    public static void k(@NonNull Object obj, @NonNull String str) {
        if (obj != null) {
        } else {
            throw new NullPointerException(str);
        }
    }

    public static void l(@NonNull String str, boolean z10) {
        if (z10) {
        } else {
            throw new IllegalStateException(String.valueOf(str));
        }
    }
}
