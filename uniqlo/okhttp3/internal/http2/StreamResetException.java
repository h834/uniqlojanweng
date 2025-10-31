package okhttp3.internal.http2;

import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: StreamResetException.kt */
@Metadata
/* loaded from: classes2.dex */
public final class StreamResetException extends IOException {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final ErrorCode f26553a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StreamResetException(@NotNull ErrorCode errorCode) {
        super(Intrinsics.i(errorCode, "stream was reset: "));
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
        this.f26553a = errorCode;
    }
}
