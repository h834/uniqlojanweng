package okhttp3.internal.http;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: HttpMethod.kt */
@Metadata
/* loaded from: classes2.dex */
public final class HttpMethod {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public static final HttpMethod f26358a = new HttpMethod();

    private HttpMethod() {
    }

    public static boolean a(@NotNull String method) {
        Intrinsics.checkNotNullParameter(method, "method");
        if (!Intrinsics.a(method, "POST") && !Intrinsics.a(method, "PATCH") && !Intrinsics.a(method, "PUT") && !Intrinsics.a(method, "DELETE") && !Intrinsics.a(method, "MOVE")) {
            return false;
        }
        return true;
    }

    public static final boolean b(@NotNull String method) {
        Intrinsics.checkNotNullParameter(method, "method");
        if (!Intrinsics.a(method, "GET") && !Intrinsics.a(method, "HEAD")) {
            return true;
        }
        return false;
    }
}
