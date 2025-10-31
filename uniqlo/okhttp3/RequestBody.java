package okhttp3;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import mt.i;
import okhttp3.internal.Util;
import org.jetbrains.annotations.NotNull;

/* compiled from: RequestBody.kt */
@Metadata
/* loaded from: classes2.dex */
public abstract class RequestBody {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public static final Companion f26120a = new Companion(0);

    /* compiled from: RequestBody.kt */
    @Metadata
    /* loaded from: classes2.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i10) {
            this();
        }

        /* JADX WARN: Type inference failed for: r0v5, types: [okhttp3.RequestBody$Companion$toRequestBody$2] */
        @NotNull
        public static RequestBody$Companion$toRequestBody$2 a(@NotNull final byte[] bArr, final MediaType mediaType, final int i10, final int i11) {
            Intrinsics.checkNotNullParameter(bArr, "<this>");
            long length = bArr.length;
            long j10 = i10;
            long j11 = i11;
            byte[] bArr2 = Util.f26162a;
            if ((j10 | j11) >= 0 && j10 <= length && length - j10 >= j11) {
                return new RequestBody() { // from class: okhttp3.RequestBody$Companion$toRequestBody$2
                    @Override // okhttp3.RequestBody
                    public final long a() {
                        return i11;
                    }

                    @Override // okhttp3.RequestBody
                    public final MediaType b() {
                        return MediaType.this;
                    }

                    @Override // okhttp3.RequestBody
                    public final void d(@NotNull i sink) {
                        Intrinsics.checkNotNullParameter(sink, "sink");
                        sink.write(bArr, i10, i11);
                    }
                };
            }
            throw new ArrayIndexOutOfBoundsException();
        }
    }

    @NotNull
    public static final RequestBody$Companion$toRequestBody$2 c(@NotNull byte[] content) {
        f26120a.getClass();
        Intrinsics.checkNotNullParameter(content, "content");
        int length = content.length;
        Intrinsics.checkNotNullParameter(content, "content");
        return Companion.a(content, null, 0, length);
    }

    public long a() {
        return -1L;
    }

    public abstract MediaType b();

    public abstract void d(@NotNull i iVar);
}
