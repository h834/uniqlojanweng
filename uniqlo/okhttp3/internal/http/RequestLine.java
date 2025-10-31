package okhttp3.internal.http;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.HttpUrl;
import org.jetbrains.annotations.NotNull;

/* compiled from: RequestLine.kt */
@Metadata
/* loaded from: classes2.dex */
public final class RequestLine {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public static final RequestLine f26370a = new RequestLine();

    private RequestLine() {
    }

    @NotNull
    public static String a(@NotNull HttpUrl url) {
        Intrinsics.checkNotNullParameter(url, "url");
        String b9 = url.b();
        String d5 = url.d();
        if (d5 != null) {
            return b9 + '?' + ((Object) d5);
        }
        return b9;
    }
}
