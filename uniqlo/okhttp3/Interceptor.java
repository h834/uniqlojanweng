package okhttp3;

import kotlin.Metadata;
import okhttp3.internal.connection.RealConnection;
import org.jetbrains.annotations.NotNull;

/* compiled from: Interceptor.kt */
@Metadata
/* loaded from: classes2.dex */
public interface Interceptor {

    /* compiled from: Interceptor.kt */
    @Metadata
    /* loaded from: classes2.dex */
    public interface Chain {
        @NotNull
        Request a();

        @NotNull
        Response b(@NotNull Request request);

        RealConnection c();
    }

    /* compiled from: Interceptor.kt */
    @Metadata
    /* loaded from: classes2.dex */
    public static final class Companion {
        static {
            new Companion();
        }

        private Companion() {
        }
    }

    @NotNull
    Response intercept(@NotNull Chain chain);
}
