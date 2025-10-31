package okhttp3.internal.cache2;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import mt.d0;
import mt.e0;
import mt.g;
import mt.k;
import org.jetbrains.annotations.NotNull;

/* compiled from: Relay.kt */
@Metadata
/* loaded from: classes2.dex */
public final class Relay {

    /* compiled from: Relay.kt */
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
        k kVar = k.f23745d;
        k.a.c("OkHttp cache v1\n");
        k.a.c("OkHttp DIRTY :(\n");
    }

    /* compiled from: Relay.kt */
    @Metadata
    /* loaded from: classes2.dex */
    public final class RelaySource implements d0 {
        @Override // mt.d0
        public final long N(@NotNull g sink, long j10) {
            Intrinsics.checkNotNullParameter(sink, "sink");
            throw new IllegalStateException("Check failed.".toString());
        }

        @Override // mt.d0
        @NotNull
        public final e0 e() {
            return null;
        }

        @Override // mt.d0, java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
        }
    }
}
