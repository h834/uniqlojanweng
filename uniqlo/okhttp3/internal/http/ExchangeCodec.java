package okhttp3.internal.http;

import kotlin.Metadata;
import mt.b0;
import mt.d0;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.internal.connection.RealConnection;
import org.jetbrains.annotations.NotNull;

/* compiled from: ExchangeCodec.kt */
@Metadata
/* loaded from: classes2.dex */
public interface ExchangeCodec {

    /* compiled from: ExchangeCodec.kt */
    @Metadata
    /* loaded from: classes2.dex */
    public static final class Companion {
        static {
            new Companion();
        }

        private Companion() {
        }
    }

    void a();

    void b(@NotNull Request request);

    @NotNull
    d0 c(@NotNull Response response);

    void cancel();

    Response.Builder d(boolean z10);

    @NotNull
    RealConnection e();

    void f();

    long g(@NotNull Response response);

    @NotNull
    b0 h(@NotNull Request request, long j10);
}
