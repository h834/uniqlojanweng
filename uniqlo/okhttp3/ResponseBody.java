package okhttp3;

import aj.t;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.Charset;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import mt.g;
import mt.j;
import mt.k;
import okhttp3.MediaType;
import okhttp3.internal.Util;
import org.jetbrains.annotations.NotNull;

/* compiled from: ResponseBody.kt */
@Metadata
/* loaded from: classes2.dex */
public abstract class ResponseBody implements Closeable {

    @NotNull
    public static final Companion Companion = new Companion(0);
    private Reader reader;

    /* compiled from: ResponseBody.kt */
    @Metadata
    /* loaded from: classes2.dex */
    public static final class BomAwareReader extends Reader {

        /* renamed from: a, reason: collision with root package name */
        @NotNull
        public final j f26152a;

        /* renamed from: b, reason: collision with root package name */
        @NotNull
        public final Charset f26153b;

        /* renamed from: c, reason: collision with root package name */
        public boolean f26154c;

        /* renamed from: d, reason: collision with root package name */
        public InputStreamReader f26155d;

        public BomAwareReader(@NotNull j source, @NotNull Charset charset) {
            Intrinsics.checkNotNullParameter(source, "source");
            Intrinsics.checkNotNullParameter(charset, "charset");
            this.f26152a = source;
            this.f26153b = charset;
        }

        @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            Unit unit;
            this.f26154c = true;
            InputStreamReader inputStreamReader = this.f26155d;
            if (inputStreamReader == null) {
                unit = null;
            } else {
                inputStreamReader.close();
                unit = Unit.f21786a;
            }
            if (unit == null) {
                this.f26152a.close();
            }
        }

        @Override // java.io.Reader
        public final int read(@NotNull char[] cbuf, int i10, int i11) {
            Intrinsics.checkNotNullParameter(cbuf, "cbuf");
            if (!this.f26154c) {
                InputStreamReader inputStreamReader = this.f26155d;
                if (inputStreamReader == null) {
                    j jVar = this.f26152a;
                    inputStreamReader = new InputStreamReader(jVar.F0(), Util.r(jVar, this.f26153b));
                    this.f26155d = inputStreamReader;
                }
                return inputStreamReader.read(cbuf, i10, i11);
            }
            throw new IOException("Stream closed");
        }
    }

    /* compiled from: ResponseBody.kt */
    @Metadata
    /* loaded from: classes2.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i10) {
            this();
        }

        @NotNull
        public static ResponseBody$Companion$asResponseBody$1 a(@NotNull String string, MediaType mediaType) {
            Intrinsics.checkNotNullParameter(string, "<this>");
            Charset charset = Charsets.UTF_8;
            if (mediaType != null) {
                MediaType.Companion companion = MediaType.f26047d;
                Charset a10 = mediaType.a(null);
                if (a10 == null) {
                    MediaType.f26047d.getClass();
                    mediaType = MediaType.Companion.b(mediaType + "; charset=utf-8");
                } else {
                    charset = a10;
                }
            }
            g gVar = new g();
            Intrinsics.checkNotNullParameter(string, "string");
            Intrinsics.checkNotNullParameter(charset, "charset");
            gVar.S0(string, 0, string.length(), charset);
            return b(gVar, mediaType, gVar.f23741b);
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [okhttp3.ResponseBody$Companion$asResponseBody$1] */
        @NotNull
        public static ResponseBody$Companion$asResponseBody$1 b(@NotNull final j jVar, final MediaType mediaType, final long j10) {
            Intrinsics.checkNotNullParameter(jVar, "<this>");
            return new ResponseBody() { // from class: okhttp3.ResponseBody$Companion$asResponseBody$1
                @Override // okhttp3.ResponseBody
                public final long contentLength() {
                    return j10;
                }

                @Override // okhttp3.ResponseBody
                public final MediaType contentType() {
                    return MediaType.this;
                }

                @Override // okhttp3.ResponseBody
                @NotNull
                public final j source() {
                    return jVar;
                }
            };
        }

        @NotNull
        public static ResponseBody$Companion$asResponseBody$1 c(@NotNull byte[] bArr, MediaType mediaType) {
            Intrinsics.checkNotNullParameter(bArr, "<this>");
            g gVar = new g();
            gVar.m4write(bArr);
            return b(gVar, mediaType, bArr.length);
        }
    }

    private final Charset charset() {
        Charset a10;
        MediaType contentType = contentType();
        if (contentType == null) {
            a10 = null;
        } else {
            a10 = contentType.a(Charsets.UTF_8);
        }
        if (a10 == null) {
            return Charsets.UTF_8;
        }
        return a10;
    }

    /* JADX WARN: Type inference failed for: r5v3, types: [T, java.lang.Object] */
    private final <T> T consumeSource(Function1<? super j, ? extends T> function1, Function1<? super T, Integer> function12) {
        long contentLength = contentLength();
        if (contentLength <= 2147483647L) {
            j source = source();
            try {
                T invoke = function1.invoke(source);
                t.F(source, null);
                int intValue = function12.invoke(invoke).intValue();
                if (contentLength != -1 && contentLength != intValue) {
                    throw new IOException("Content-Length (" + contentLength + ") and stream length (" + intValue + ") disagree");
                }
                return invoke;
            } finally {
            }
        } else {
            throw new IOException(Intrinsics.i(Long.valueOf(contentLength), "Cannot buffer entire body for content length: "));
        }
    }

    @NotNull
    public static final ResponseBody create(@NotNull String str, MediaType mediaType) {
        Companion.getClass();
        return Companion.a(str, mediaType);
    }

    @NotNull
    public final InputStream byteStream() {
        return source().F0();
    }

    @NotNull
    public final k byteString() {
        long contentLength = contentLength();
        if (contentLength <= 2147483647L) {
            j source = source();
            try {
                k a02 = source.a0();
                t.F(source, null);
                int i10 = a02.i();
                if (contentLength != -1 && contentLength != i10) {
                    throw new IOException("Content-Length (" + contentLength + ") and stream length (" + i10 + ") disagree");
                }
                return a02;
            } finally {
            }
        } else {
            throw new IOException(Intrinsics.i(Long.valueOf(contentLength), "Cannot buffer entire body for content length: "));
        }
    }

    @NotNull
    public final byte[] bytes() {
        long contentLength = contentLength();
        if (contentLength <= 2147483647L) {
            j source = source();
            try {
                byte[] y10 = source.y();
                t.F(source, null);
                int length = y10.length;
                if (contentLength != -1 && contentLength != length) {
                    throw new IOException("Content-Length (" + contentLength + ") and stream length (" + length + ") disagree");
                }
                return y10;
            } finally {
            }
        } else {
            throw new IOException(Intrinsics.i(Long.valueOf(contentLength), "Cannot buffer entire body for content length: "));
        }
    }

    @NotNull
    public final Reader charStream() {
        Reader reader = this.reader;
        if (reader == null) {
            BomAwareReader bomAwareReader = new BomAwareReader(source(), charset());
            this.reader = bomAwareReader;
            return bomAwareReader;
        }
        return reader;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        Util.c(source());
    }

    public abstract long contentLength();

    public abstract MediaType contentType();

    @NotNull
    public abstract j source();

    @NotNull
    public final String string() {
        j source = source();
        try {
            String U = source.U(Util.r(source, charset()));
            t.F(source, null);
            return U;
        } finally {
        }
    }

    @NotNull
    public static final ResponseBody create(@NotNull j jVar, MediaType mediaType, long j10) {
        Companion.getClass();
        return Companion.b(jVar, mediaType, j10);
    }

    @NotNull
    public static final ResponseBody create(@NotNull k kVar, MediaType mediaType) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(kVar, "<this>");
        g gVar = new g();
        gVar.M0(kVar);
        return Companion.b(gVar, mediaType, kVar.i());
    }

    @NotNull
    public static final ResponseBody create(MediaType mediaType, long j10, @NotNull j content) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(content, "content");
        return Companion.b(content, mediaType, j10);
    }

    @NotNull
    public static final ResponseBody create(MediaType mediaType, @NotNull String content) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(content, "content");
        return Companion.a(content, mediaType);
    }

    @NotNull
    public static final ResponseBody create(MediaType mediaType, @NotNull k content) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(content, "<this>");
        g gVar = new g();
        gVar.M0(content);
        return Companion.b(gVar, mediaType, content.i());
    }

    @NotNull
    public static final ResponseBody create(MediaType mediaType, @NotNull byte[] content) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(content, "content");
        return Companion.c(content, mediaType);
    }

    @NotNull
    public static final ResponseBody create(@NotNull byte[] bArr, MediaType mediaType) {
        Companion.getClass();
        return Companion.c(bArr, mediaType);
    }
}
