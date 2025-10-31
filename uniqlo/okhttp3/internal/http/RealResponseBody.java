package okhttp3.internal.http;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import mt.j;
import mt.x;
import okhttp3.MediaType;
import okhttp3.ResponseBody;
import org.jetbrains.annotations.NotNull;

/* compiled from: RealResponseBody.kt */
@Metadata
/* loaded from: classes2.dex */
public final class RealResponseBody extends ResponseBody {

    /* renamed from: a, reason: collision with root package name */
    public final String f26367a;

    /* renamed from: b, reason: collision with root package name */
    public final long f26368b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final j f26369c;

    public RealResponseBody(String str, long j10, @NotNull x source) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.f26367a = str;
        this.f26368b = j10;
        this.f26369c = source;
    }

    @Override // okhttp3.ResponseBody
    public final long contentLength() {
        return this.f26368b;
    }

    @Override // okhttp3.ResponseBody
    public final MediaType contentType() {
        String str = this.f26367a;
        if (str == null) {
            return null;
        }
        MediaType.f26047d.getClass();
        return MediaType.Companion.b(str);
    }

    @Override // okhttp3.ResponseBody
    @NotNull
    public final j source() {
        return this.f26369c;
    }
}
