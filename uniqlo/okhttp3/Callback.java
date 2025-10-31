package okhttp3;

import java.io.IOException;
import kotlin.Metadata;
import okhttp3.internal.connection.RealCall;
import org.jetbrains.annotations.NotNull;

/* compiled from: Callback.kt */
@Metadata
/* loaded from: classes2.dex */
public interface Callback {
    void a(@NotNull RealCall realCall, @NotNull Response response);

    void b(@NotNull RealCall realCall, @NotNull IOException iOException);
}
