package okhttp3.internal.http2;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: Settings.kt */
@Metadata
/* loaded from: classes2.dex */
public final class Settings {

    /* renamed from: a, reason: collision with root package name */
    public int f26551a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final int[] f26552b = new int[10];

    /* compiled from: Settings.kt */
    @Metadata
    /* loaded from: classes2.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i10) {
            this();
        }
    }

    static {
        new Companion(0);
    }

    public final int a() {
        if ((this.f26551a & 128) != 0) {
            return this.f26552b[7];
        }
        return 65535;
    }

    public final void b(@NotNull Settings other) {
        Intrinsics.checkNotNullParameter(other, "other");
        int i10 = 0;
        while (i10 < 10) {
            int i11 = i10 + 1;
            boolean z10 = true;
            if (((1 << i10) & other.f26551a) == 0) {
                z10 = false;
            }
            if (z10) {
                c(i10, other.f26552b[i10]);
            }
            i10 = i11;
        }
    }

    @NotNull
    public final void c(int i10, int i11) {
        if (i10 >= 0) {
            int[] iArr = this.f26552b;
            if (i10 < iArr.length) {
                this.f26551a = (1 << i10) | this.f26551a;
                iArr[i10] = i11;
            }
        }
    }
}
