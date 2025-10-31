package okhttp3;

import kotlin.Metadata;
import okhttp3.internal.connection.RealCall;
import org.jetbrains.annotations.NotNull;
import ug.g;

/* compiled from: Call.kt */
@Metadata
/* loaded from: classes2.dex */
public interface Call extends Cloneable {

    /* compiled from: Call.kt */
    @Metadata
    /* loaded from: classes2.dex */
    public interface Factory {
        @NotNull
        RealCall b(@NotNull Request request);
    }

    @NotNull
    Request a();

    void cancel();

    void d0(@NotNull g gVar);

    @NotNull
    Response execute();

    boolean h();
}
