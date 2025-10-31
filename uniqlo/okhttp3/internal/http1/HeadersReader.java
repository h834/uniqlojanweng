package okhttp3.internal.http1;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import mt.j;
import okhttp3.Headers;
import org.jetbrains.annotations.NotNull;

/* compiled from: HeadersReader.kt */
@Metadata
/* loaded from: classes2.dex */
public final class HeadersReader {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final j f26376a;

    /* renamed from: b, reason: collision with root package name */
    public long f26377b;

    /* compiled from: HeadersReader.kt */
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

    public HeadersReader(@NotNull j source) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.f26376a = source;
        this.f26377b = 262144L;
    }

    @NotNull
    public final Headers a() {
        boolean z10;
        Headers.Builder builder = new Headers.Builder();
        while (true) {
            String H = this.f26376a.H(this.f26377b);
            this.f26377b -= H.length();
            if (H.length() == 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                return builder.d();
            }
            builder.b(H);
        }
    }
}
