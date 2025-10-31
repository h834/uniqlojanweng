package okhttp3;

import com.facebook.stetho.dumpapp.Framer;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import mt.g;
import mt.i;
import mt.k;
import okhttp3.MediaType;
import org.jetbrains.annotations.NotNull;

/* compiled from: MultipartBody.kt */
@Metadata
/* loaded from: classes2.dex */
public final class MultipartBody extends RequestBody {

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public static final MediaType f26053f;

    /* renamed from: g, reason: collision with root package name */
    @NotNull
    public static final MediaType f26054g;

    @NotNull
    public static final byte[] h;

    /* renamed from: i, reason: collision with root package name */
    @NotNull
    public static final byte[] f26055i;

    /* renamed from: j, reason: collision with root package name */
    @NotNull
    public static final byte[] f26056j;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final k f26057b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final List<Part> f26058c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final MediaType f26059d;

    /* renamed from: e, reason: collision with root package name */
    public long f26060e;

    /* compiled from: MultipartBody.kt */
    @Metadata
    /* loaded from: classes2.dex */
    public static final class Builder {

        /* renamed from: a, reason: collision with root package name */
        @NotNull
        public final k f26061a;

        /* renamed from: b, reason: collision with root package name */
        @NotNull
        public MediaType f26062b;

        /* renamed from: c, reason: collision with root package name */
        @NotNull
        public final ArrayList f26063c;

        public Builder() {
            String boundary = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(boundary, "randomUUID().toString()");
            Intrinsics.checkNotNullParameter(boundary, "boundary");
            k kVar = k.f23745d;
            this.f26061a = k.a.c(boundary);
            this.f26062b = MultipartBody.f26053f;
            this.f26063c = new ArrayList();
        }
    }

    /* compiled from: MultipartBody.kt */
    @Metadata
    /* loaded from: classes2.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i10) {
            this();
        }
    }

    /* compiled from: MultipartBody.kt */
    @Metadata
    /* loaded from: classes2.dex */
    public static final class Part {

        /* renamed from: c, reason: collision with root package name */
        @NotNull
        public static final Companion f26064c = new Companion(0);

        /* renamed from: a, reason: collision with root package name */
        public final Headers f26065a;

        /* renamed from: b, reason: collision with root package name */
        @NotNull
        public final RequestBody f26066b;

        /* compiled from: MultipartBody.kt */
        @Metadata
        /* loaded from: classes2.dex */
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(int i10) {
                this();
            }
        }

        public Part(Headers headers, RequestBody requestBody) {
            this.f26065a = headers;
            this.f26066b = requestBody;
        }
    }

    static {
        new Companion(0);
        MediaType.f26047d.getClass();
        f26053f = MediaType.Companion.a("multipart/mixed");
        MediaType.Companion.a("multipart/alternative");
        MediaType.Companion.a("multipart/digest");
        MediaType.Companion.a("multipart/parallel");
        f26054g = MediaType.Companion.a("multipart/form-data");
        h = new byte[]{58, 32};
        f26055i = new byte[]{13, 10};
        f26056j = new byte[]{Framer.STDIN_FRAME_PREFIX, Framer.STDIN_FRAME_PREFIX};
    }

    public MultipartBody(@NotNull k boundaryByteString, @NotNull MediaType type, @NotNull List<Part> parts) {
        Intrinsics.checkNotNullParameter(boundaryByteString, "boundaryByteString");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(parts, "parts");
        this.f26057b = boundaryByteString;
        this.f26058c = parts;
        MediaType.Companion companion = MediaType.f26047d;
        String str = type + "; boundary=" + boundaryByteString.s();
        companion.getClass();
        this.f26059d = MediaType.Companion.a(str);
        this.f26060e = -1L;
    }

    @Override // okhttp3.RequestBody
    public final long a() {
        long j10 = this.f26060e;
        if (j10 == -1) {
            long e10 = e(null, true);
            this.f26060e = e10;
            return e10;
        }
        return j10;
    }

    @Override // okhttp3.RequestBody
    @NotNull
    public final MediaType b() {
        return this.f26059d;
    }

    @Override // okhttp3.RequestBody
    public final void d(@NotNull i sink) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        e(sink, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final long e(i iVar, boolean z10) {
        g gVar;
        i iVar2;
        if (z10) {
            iVar2 = new g();
            gVar = iVar2;
        } else {
            gVar = 0;
            iVar2 = iVar;
        }
        List<Part> list = this.f26058c;
        int size = list.size();
        long j10 = 0;
        int i10 = 0;
        while (true) {
            k kVar = this.f26057b;
            byte[] bArr = f26056j;
            byte[] bArr2 = f26055i;
            if (i10 < size) {
                int i11 = i10 + 1;
                Part part = list.get(i10);
                Headers headers = part.f26065a;
                Intrinsics.c(iVar2);
                iVar2.write(bArr);
                iVar2.p(kVar);
                iVar2.write(bArr2);
                if (headers != null) {
                    int length = headers.f26026a.length / 2;
                    for (int i12 = 0; i12 < length; i12++) {
                        iVar2.Q(headers.h(i12)).write(h).Q(headers.m(i12)).write(bArr2);
                    }
                }
                RequestBody requestBody = part.f26066b;
                MediaType b9 = requestBody.b();
                if (b9 != null) {
                    iVar2.Q("Content-Type: ").Q(b9.f26050a).write(bArr2);
                }
                long a10 = requestBody.a();
                if (a10 != -1) {
                    iVar2.Q("Content-Length: ").A0(a10).write(bArr2);
                } else if (z10) {
                    Intrinsics.c(gVar);
                    gVar.M();
                    return -1L;
                }
                iVar2.write(bArr2);
                if (z10) {
                    j10 += a10;
                } else {
                    requestBody.d(iVar2);
                }
                iVar2.write(bArr2);
                i10 = i11;
            } else {
                Intrinsics.c(iVar2);
                iVar2.write(bArr);
                iVar2.p(kVar);
                iVar2.write(bArr);
                iVar2.write(bArr2);
                if (z10) {
                    Intrinsics.c(gVar);
                    long j11 = j10 + gVar.f23741b;
                    gVar.M();
                    return j11;
                }
                return j10;
            }
        }
    }
}
