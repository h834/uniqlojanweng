package com.appsflyer.internal;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata
/* loaded from: classes.dex */
public abstract class AFg1cSDK {
    private final boolean values;

    @NotNull
    public static final AFa1zSDK AFa1zSDK = new AFa1zSDK(null);
    public static long AFKeystoreWrapper = System.currentTimeMillis();

    @Metadata
    /* loaded from: classes.dex */
    public static final class AFa1zSDK {
        private AFa1zSDK() {
        }

        public /* synthetic */ AFa1zSDK(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static /* synthetic */ void d$default(AFg1cSDK aFg1cSDK, AFg1bSDK aFg1bSDK, String str, boolean z10, int i10, Object obj) {
        if (obj == null) {
            if ((i10 & 4) != 0) {
                z10 = true;
            }
            aFg1cSDK.d(aFg1bSDK, str, z10);
            return;
        }
        throw new UnsupportedOperationException();
    }

    public static /* synthetic */ void e$default(AFg1cSDK aFg1cSDK, AFg1bSDK aFg1bSDK, String str, Throwable th2, boolean z10, boolean z11, boolean z12, boolean z13, int i10, Object obj) {
        boolean z14;
        boolean z15;
        boolean z16;
        boolean z17;
        if (obj == null) {
            if ((i10 & 8) != 0) {
                z14 = true;
            } else {
                z14 = z10;
            }
            if ((i10 & 16) != 0) {
                z15 = true;
            } else {
                z15 = z11;
            }
            if ((i10 & 32) != 0) {
                z16 = true;
            } else {
                z16 = z12;
            }
            if ((i10 & 64) != 0) {
                z17 = true;
            } else {
                z17 = z13;
            }
            aFg1cSDK.e(aFg1bSDK, str, th2, z14, z15, z16, z17);
            return;
        }
        throw new UnsupportedOperationException();
    }

    public static /* synthetic */ void i$default(AFg1cSDK aFg1cSDK, AFg1bSDK aFg1bSDK, String str, boolean z10, int i10, Object obj) {
        if (obj == null) {
            if ((i10 & 4) != 0) {
                z10 = true;
            }
            aFg1cSDK.i(aFg1bSDK, str, z10);
            return;
        }
        throw new UnsupportedOperationException();
    }

    public static /* synthetic */ void v$default(AFg1cSDK aFg1cSDK, AFg1bSDK aFg1bSDK, String str, boolean z10, int i10, Object obj) {
        if (obj == null) {
            if ((i10 & 4) != 0) {
                z10 = true;
            }
            aFg1cSDK.v(aFg1bSDK, str, z10);
            return;
        }
        throw new UnsupportedOperationException();
    }

    public static /* synthetic */ void w$default(AFg1cSDK aFg1cSDK, AFg1bSDK aFg1bSDK, String str, boolean z10, int i10, Object obj) {
        if (obj == null) {
            if ((i10 & 4) != 0) {
                z10 = true;
            }
            aFg1cSDK.w(aFg1bSDK, str, z10);
            return;
        }
        throw new UnsupportedOperationException();
    }

    @NotNull
    public final String AFInAppEventParameterName(String str, @NotNull AFg1bSDK aFg1bSDK) {
        boolean z10;
        Intrinsics.checkNotNullParameter(aFg1bSDK, "");
        if (str != null && !kotlin.text.n.k(str)) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (z10) {
            str = "null";
        }
        String withTag$SDK_prodRelease = withTag$SDK_prodRelease(str, aFg1bSDK);
        if (getShouldExtendMsg()) {
            StringBuilder sb2 = new StringBuilder("(");
            sb2.append(System.currentTimeMillis() - AFKeystoreWrapper);
            sb2.append(") [");
            sb2.append(Thread.currentThread().getName());
            sb2.append("] ");
            sb2.append(withTag$SDK_prodRelease);
            return sb2.toString();
        }
        return withTag$SDK_prodRelease;
    }

    public final void d(@NotNull AFg1bSDK aFg1bSDK, @NotNull String str) {
        Intrinsics.checkNotNullParameter(aFg1bSDK, "");
        Intrinsics.checkNotNullParameter(str, "");
        d$default(this, aFg1bSDK, str, false, 4, null);
    }

    public final void e(@NotNull AFg1bSDK aFg1bSDK, @NotNull String str, @NotNull Throwable th2) {
        Intrinsics.checkNotNullParameter(aFg1bSDK, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(th2, "");
        e$default(this, aFg1bSDK, str, th2, false, false, false, false, 120, null);
    }

    public void force(@NotNull AFg1bSDK aFg1bSDK, @NotNull String str) {
        Intrinsics.checkNotNullParameter(aFg1bSDK, "");
        Intrinsics.checkNotNullParameter(str, "");
    }

    public boolean getShouldExtendMsg() {
        return this.values;
    }

    public final void i(@NotNull AFg1bSDK aFg1bSDK, @NotNull String str) {
        Intrinsics.checkNotNullParameter(aFg1bSDK, "");
        Intrinsics.checkNotNullParameter(str, "");
        i$default(this, aFg1bSDK, str, false, 4, null);
    }

    public final void v(@NotNull AFg1bSDK aFg1bSDK, @NotNull String str) {
        Intrinsics.checkNotNullParameter(aFg1bSDK, "");
        Intrinsics.checkNotNullParameter(str, "");
        v$default(this, aFg1bSDK, str, false, 4, null);
    }

    public final void w(@NotNull AFg1bSDK aFg1bSDK, @NotNull String str) {
        Intrinsics.checkNotNullParameter(aFg1bSDK, "");
        Intrinsics.checkNotNullParameter(str, "");
        w$default(this, aFg1bSDK, str, false, 4, null);
    }

    @NotNull
    public final String withTag$SDK_prodRelease(@NotNull String str, @NotNull AFg1bSDK aFg1bSDK) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(aFg1bSDK, "");
        StringBuilder sb2 = new StringBuilder("[");
        sb2.append(aFg1bSDK.AFInAppEventType);
        sb2.append("] ");
        sb2.append(str);
        return sb2.toString();
    }

    public void d(@NotNull AFg1bSDK aFg1bSDK, @NotNull String str, boolean z10) {
        Intrinsics.checkNotNullParameter(aFg1bSDK, "");
        Intrinsics.checkNotNullParameter(str, "");
    }

    public final void e(@NotNull AFg1bSDK aFg1bSDK, @NotNull String str, @NotNull Throwable th2, boolean z10) {
        Intrinsics.checkNotNullParameter(aFg1bSDK, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(th2, "");
        e$default(this, aFg1bSDK, str, th2, z10, false, false, false, 112, null);
    }

    public void i(@NotNull AFg1bSDK aFg1bSDK, @NotNull String str, boolean z10) {
        Intrinsics.checkNotNullParameter(aFg1bSDK, "");
        Intrinsics.checkNotNullParameter(str, "");
    }

    public void v(@NotNull AFg1bSDK aFg1bSDK, @NotNull String str, boolean z10) {
        Intrinsics.checkNotNullParameter(aFg1bSDK, "");
        Intrinsics.checkNotNullParameter(str, "");
    }

    public void w(@NotNull AFg1bSDK aFg1bSDK, @NotNull String str, boolean z10) {
        Intrinsics.checkNotNullParameter(aFg1bSDK, "");
        Intrinsics.checkNotNullParameter(str, "");
    }

    public final void e(@NotNull AFg1bSDK aFg1bSDK, @NotNull String str, @NotNull Throwable th2, boolean z10, boolean z11) {
        Intrinsics.checkNotNullParameter(aFg1bSDK, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(th2, "");
        e$default(this, aFg1bSDK, str, th2, z10, z11, false, false, 96, null);
    }

    public final void e(@NotNull AFg1bSDK aFg1bSDK, @NotNull String str, @NotNull Throwable th2, boolean z10, boolean z11, boolean z12) {
        Intrinsics.checkNotNullParameter(aFg1bSDK, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(th2, "");
        e$default(this, aFg1bSDK, str, th2, z10, z11, z12, false, 64, null);
    }

    public void e(@NotNull AFg1bSDK aFg1bSDK, @NotNull String str, @NotNull Throwable th2, boolean z10, boolean z11, boolean z12, boolean z13) {
        Intrinsics.checkNotNullParameter(aFg1bSDK, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(th2, "");
    }
}
