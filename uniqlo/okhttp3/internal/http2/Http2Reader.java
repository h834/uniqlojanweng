package okhttp3.internal.http2;

import a0.a;
import androidx.activity.b;
import com.google.android.gms.common.api.a;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.c;
import kotlin.ranges.f;
import mt.d0;
import mt.e0;
import mt.g;
import mt.j;
import mt.k;
import mt.x;
import okhttp3.internal.Util;
import okhttp3.internal.http2.Hpack;
import org.jetbrains.annotations.NotNull;
import zr.z;

/* compiled from: Http2Reader.kt */
@Metadata
/* loaded from: classes2.dex */
public final class Http2Reader implements Closeable {

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public static final Companion f26499e = new Companion(0);

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public static final Logger f26500f;

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final j f26501a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f26502b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final ContinuationSource f26503c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final Hpack.Reader f26504d;

    /* compiled from: Http2Reader.kt */
    @Metadata
    /* loaded from: classes2.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i10) {
            this();
        }

        public static int a(int i10, int i11, int i12) {
            if ((i11 & 8) != 0) {
                i10--;
            }
            if (i12 <= i10) {
                return i10 - i12;
            }
            throw new IOException(a.j("PROTOCOL_ERROR padding ", i12, " > remaining length ", i10));
        }
    }

    /* compiled from: Http2Reader.kt */
    @Metadata
    /* loaded from: classes2.dex */
    public interface Handler {
        void f(int i10, long j10);

        void g(int i10, int i11, boolean z10);

        void h(int i10, @NotNull List list);

        void i();

        void k(int i10, int i11, @NotNull j jVar, boolean z10);

        void l();

        void m(@NotNull Settings settings);

        void n(int i10, @NotNull ErrorCode errorCode);

        void o(int i10, @NotNull List list, boolean z10);

        void p(int i10, @NotNull ErrorCode errorCode, @NotNull k kVar);
    }

    static {
        Logger logger = Logger.getLogger(Http2.class.getName());
        Intrinsics.checkNotNullExpressionValue(logger, "getLogger(Http2::class.java.name)");
        f26500f = logger;
    }

    public Http2Reader(@NotNull j source, boolean z10) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.f26501a = source;
        this.f26502b = z10;
        ContinuationSource continuationSource = new ContinuationSource(source);
        this.f26503c = continuationSource;
        this.f26504d = new Hpack.Reader(continuationSource);
    }

    /* JADX WARN: Code restructure failed: missing block: B:47:0x00fe, code lost:
    
        throw new java.io.IOException(kotlin.jvm.internal.Intrinsics.i(java.lang.Integer.valueOf(r3.f26413b), "Invalid dynamic table size update "));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final List<Header> C(int i10, int i11, int i12, int i13) {
        int e10;
        ContinuationSource continuationSource = this.f26503c;
        continuationSource.f26509e = i10;
        continuationSource.f26506b = i10;
        continuationSource.f26510f = i11;
        continuationSource.f26507c = i12;
        continuationSource.f26508d = i13;
        while (true) {
            Hpack.Reader reader = this.f26504d;
            x xVar = reader.f26415d;
            boolean z10 = xVar.z();
            ArrayList arrayList = reader.f26414c;
            if (!z10) {
                byte readByte = xVar.readByte();
                byte[] bArr = Util.f26162a;
                int i14 = readByte & 255;
                if (i14 != 128) {
                    boolean z11 = false;
                    if ((i14 & 128) == 128) {
                        e10 = reader.e(i14, ModuleDescriptor.MODULE_VERSION) - 1;
                        if (e10 >= 0) {
                            Hpack.f26409a.getClass();
                            if (e10 <= Hpack.f26410b.length - 1) {
                                z11 = true;
                            }
                        }
                        if (z11) {
                            Hpack.f26409a.getClass();
                            arrayList.add(Hpack.f26410b[e10]);
                        } else {
                            Hpack.f26409a.getClass();
                            int length = reader.f26417f + 1 + (e10 - Hpack.f26410b.length);
                            if (length < 0) {
                                break;
                            }
                            Header[] headerArr = reader.f26416e;
                            if (length >= headerArr.length) {
                                break;
                            }
                            Header header = headerArr[length];
                            Intrinsics.c(header);
                            arrayList.add(header);
                        }
                    } else if (i14 == 64) {
                        Hpack hpack = Hpack.f26409a;
                        k d5 = reader.d();
                        hpack.getClass();
                        Hpack.a(d5);
                        reader.c(new Header(d5, reader.d()));
                    } else if ((i14 & 64) == 64) {
                        reader.c(new Header(reader.b(reader.e(i14, 63) - 1), reader.d()));
                    } else if ((i14 & 32) == 32) {
                        int e11 = reader.e(i14, 31);
                        reader.f26413b = e11;
                        if (e11 < 0 || e11 > reader.f26412a) {
                            break;
                        }
                        int i15 = reader.h;
                        if (e11 < i15) {
                            if (e11 == 0) {
                                zr.k.f(reader.f26416e, null);
                                reader.f26417f = reader.f26416e.length - 1;
                                reader.f26418g = 0;
                                reader.h = 0;
                            } else {
                                reader.a(i15 - e11);
                            }
                        }
                    } else if (i14 != 16 && i14 != 0) {
                        arrayList.add(new Header(reader.b(reader.e(i14, 15) - 1), reader.d()));
                    } else {
                        Hpack hpack2 = Hpack.f26409a;
                        k d10 = reader.d();
                        hpack2.getClass();
                        Hpack.a(d10);
                        arrayList.add(new Header(d10, reader.d()));
                    }
                } else {
                    throw new IOException("index == 0");
                }
            } else {
                List<Header> M = z.M(arrayList);
                arrayList.clear();
                return M;
            }
        }
        throw new IOException(Intrinsics.i(Integer.valueOf(e10 + 1), "Header index too large "));
    }

    public final void M(Handler handler, int i10) {
        j jVar = this.f26501a;
        jVar.readInt();
        jVar.readByte();
        byte[] bArr = Util.f26162a;
        handler.l();
    }

    /* JADX WARN: Code restructure failed: missing block: B:96:0x01ce, code lost:
    
        throw new java.io.IOException(kotlin.jvm.internal.Intrinsics.i(java.lang.Integer.valueOf(r7), "PROTOCOL_ERROR SETTINGS_MAX_FRAME_SIZE: "));
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean a(boolean z10, @NotNull Handler handler) {
        boolean z11;
        ?? r32;
        boolean z12;
        ?? r72;
        ?? r92;
        String h;
        j jVar = this.f26501a;
        Intrinsics.checkNotNullParameter(handler, "handler");
        int i10 = 0;
        boolean z13 = false;
        int i11 = 0;
        int i12 = 0;
        try {
            jVar.x0(9L);
            int s10 = Util.s(jVar);
            if (s10 <= 16384) {
                int readByte = jVar.readByte() & 255;
                int readByte2 = jVar.readByte() & 255;
                int readInt = jVar.readInt() & a.e.API_PRIORITY_OTHER;
                Level level = Level.FINE;
                Logger logger = f26500f;
                if (logger.isLoggable(level)) {
                    Http2.f26427a.getClass();
                    logger.fine(Http2.a(true, readInt, s10, readByte, readByte2));
                }
                if (z10 && readByte != 4) {
                    Http2.f26427a.getClass();
                    String[] strArr = Http2.f26429c;
                    if (readByte < strArr.length) {
                        h = strArr[readByte];
                    } else {
                        h = Util.h("0x%02x", Integer.valueOf(readByte));
                    }
                    throw new IOException(Intrinsics.i(h, "Expected a SETTINGS frame but was "));
                }
                ErrorCode errorCode = null;
                Companion companion = f26499e;
                switch (readByte) {
                    case 0:
                        if (readInt != 0) {
                            if ((readByte2 & 1) != 0) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            if ((readByte2 & 32) != 0) {
                                r32 = true;
                            } else {
                                r32 = false;
                            }
                            if (r32 == false) {
                                if ((readByte2 & 8) != 0) {
                                    i10 = jVar.readByte() & 255;
                                }
                                companion.getClass();
                                handler.k(readInt, Companion.a(s10, readByte2, i10), jVar, z11);
                                jVar.skip(i10);
                                return true;
                            }
                            throw new IOException("PROTOCOL_ERROR: FLAG_COMPRESSED without SETTINGS_COMPRESS_DATA");
                        }
                        throw new IOException("PROTOCOL_ERROR: TYPE_DATA streamId == 0");
                    case 1:
                        if (readInt != 0) {
                            if ((readByte2 & 1) != 0) {
                                z12 = true;
                            } else {
                                z12 = false;
                            }
                            if ((readByte2 & 8) != 0) {
                                i12 = jVar.readByte() & 255;
                            }
                            if ((readByte2 & 32) != 0) {
                                M(handler, readInt);
                                s10 -= 5;
                            }
                            companion.getClass();
                            handler.o(readInt, C(Companion.a(s10, readByte2, i12), i12, readByte2, readInt), z12);
                            return true;
                        }
                        throw new IOException("PROTOCOL_ERROR: TYPE_HEADERS streamId == 0");
                    case 2:
                        if (s10 == 5) {
                            if (readInt != 0) {
                                M(handler, readInt);
                                return true;
                            }
                            throw new IOException("TYPE_PRIORITY streamId == 0");
                        }
                        throw new IOException(b.c("TYPE_PRIORITY length: ", s10, " != 5"));
                    case 3:
                        if (s10 == 4) {
                            if (readInt != 0) {
                                int readInt2 = jVar.readInt();
                                ErrorCode.Companion.getClass();
                                ErrorCode[] values = ErrorCode.values();
                                int length = values.length;
                                int i13 = 0;
                                while (true) {
                                    if (i13 < length) {
                                        ErrorCode errorCode2 = values[i13];
                                        if (errorCode2.getHttpCode() == readInt2) {
                                            r72 = true;
                                        } else {
                                            r72 = false;
                                        }
                                        if (r72 != false) {
                                            errorCode = errorCode2;
                                        } else {
                                            i13++;
                                        }
                                    }
                                }
                                if (errorCode != null) {
                                    handler.n(readInt, errorCode);
                                    return true;
                                }
                                throw new IOException(Intrinsics.i(Integer.valueOf(readInt2), "TYPE_RST_STREAM unexpected error code: "));
                            }
                            throw new IOException("TYPE_RST_STREAM streamId == 0");
                        }
                        throw new IOException(b.c("TYPE_RST_STREAM length: ", s10, " != 4"));
                    case 4:
                        if (readInt == 0) {
                            if ((readByte2 & 1) != 0) {
                                if (s10 == 0) {
                                    handler.i();
                                } else {
                                    throw new IOException("FRAME_SIZE_ERROR ack frame should be empty!");
                                }
                            } else if (s10 % 6 == 0) {
                                Settings settings = new Settings();
                                c b9 = f.b(f.c(0, s10), 6);
                                int i14 = b9.f21807a;
                                int i15 = b9.f21808b;
                                int i16 = b9.f21809c;
                                if ((i16 > 0 && i14 <= i15) || (i16 < 0 && i15 <= i14)) {
                                    while (true) {
                                        int i17 = i14 + i16;
                                        short readShort = jVar.readShort();
                                        byte[] bArr = Util.f26162a;
                                        int i18 = readShort & 65535;
                                        int readInt3 = jVar.readInt();
                                        if (i18 != 2) {
                                            if (i18 != 3) {
                                                if (i18 != 4) {
                                                    if (i18 == 5 && (readInt3 < 16384 || readInt3 > 16777215)) {
                                                    }
                                                } else if (readInt3 >= 0) {
                                                    i18 = 7;
                                                } else {
                                                    throw new IOException("PROTOCOL_ERROR SETTINGS_INITIAL_WINDOW_SIZE > 2^31 - 1");
                                                }
                                            } else {
                                                i18 = 4;
                                            }
                                        } else if (readInt3 != 0 && readInt3 != 1) {
                                            throw new IOException("PROTOCOL_ERROR SETTINGS_ENABLE_PUSH != 0 or 1");
                                        }
                                        settings.c(i18, readInt3);
                                        if (i14 != i15) {
                                            i14 = i17;
                                        }
                                    }
                                }
                                handler.m(settings);
                            } else {
                                throw new IOException(Intrinsics.i(Integer.valueOf(s10), "TYPE_SETTINGS length % 6 != 0: "));
                            }
                            return true;
                        }
                        throw new IOException("TYPE_SETTINGS streamId != 0");
                    case 5:
                        if (readInt != 0) {
                            if ((readByte2 & 8) != 0) {
                                i11 = jVar.readByte() & 255;
                            }
                            int readInt4 = jVar.readInt() & a.e.API_PRIORITY_OTHER;
                            companion.getClass();
                            handler.h(readInt4, C(Companion.a(s10 - 4, readByte2, i11), i11, readByte2, readInt));
                            return true;
                        }
                        throw new IOException("PROTOCOL_ERROR: TYPE_PUSH_PROMISE streamId == 0");
                    case 6:
                        if (s10 == 8) {
                            if (readInt == 0) {
                                int readInt5 = jVar.readInt();
                                int readInt6 = jVar.readInt();
                                if ((readByte2 & 1) != 0) {
                                    z13 = true;
                                }
                                handler.g(readInt5, readInt6, z13);
                                return true;
                            }
                            throw new IOException("TYPE_PING streamId != 0");
                        }
                        throw new IOException(Intrinsics.i(Integer.valueOf(s10), "TYPE_PING length != 8: "));
                    case 7:
                        if (s10 >= 8) {
                            if (readInt == 0) {
                                int readInt7 = jVar.readInt();
                                int readInt8 = jVar.readInt();
                                int i19 = s10 - 8;
                                ErrorCode.Companion.getClass();
                                ErrorCode[] values2 = ErrorCode.values();
                                int length2 = values2.length;
                                int i20 = 0;
                                while (true) {
                                    if (i20 < length2) {
                                        ErrorCode errorCode3 = values2[i20];
                                        if (errorCode3.getHttpCode() == readInt8) {
                                            r92 = true;
                                        } else {
                                            r92 = false;
                                        }
                                        if (r92 != false) {
                                            errorCode = errorCode3;
                                        } else {
                                            i20++;
                                        }
                                    }
                                }
                                if (errorCode != null) {
                                    k kVar = k.f23745d;
                                    if (i19 > 0) {
                                        kVar = jVar.m(i19);
                                    }
                                    handler.p(readInt7, errorCode, kVar);
                                    return true;
                                }
                                throw new IOException(Intrinsics.i(Integer.valueOf(readInt8), "TYPE_GOAWAY unexpected error code: "));
                            }
                            throw new IOException("TYPE_GOAWAY streamId != 0");
                        }
                        throw new IOException(Intrinsics.i(Integer.valueOf(s10), "TYPE_GOAWAY length < 8: "));
                    case 8:
                        if (s10 == 4) {
                            long readInt9 = jVar.readInt() & 2147483647L;
                            if (readInt9 != 0) {
                                handler.f(readInt, readInt9);
                                return true;
                            }
                            throw new IOException("windowSizeIncrement was 0");
                        }
                        throw new IOException(Intrinsics.i(Integer.valueOf(s10), "TYPE_WINDOW_UPDATE length !=4: "));
                    default:
                        jVar.skip(s10);
                        return true;
                }
            }
            throw new IOException(Intrinsics.i(Integer.valueOf(s10), "FRAME_SIZE_ERROR: "));
        } catch (EOFException unused) {
            return false;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f26501a.close();
    }

    public final void h(@NotNull Handler handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        if (this.f26502b) {
            if (!a(true, handler)) {
                throw new IOException("Required SETTINGS preface not received");
            }
            return;
        }
        k kVar = Http2.f26428b;
        k m4 = this.f26501a.m(kVar.f23746a.length);
        Level level = Level.FINE;
        Logger logger = f26500f;
        if (logger.isLoggable(level)) {
            logger.fine(Util.h(Intrinsics.i(m4.j(), "<< CONNECTION "), new Object[0]));
        }
        if (Intrinsics.a(kVar, m4)) {
        } else {
            throw new IOException(Intrinsics.i(m4.s(), "Expected a connection header but was "));
        }
    }

    /* compiled from: Http2Reader.kt */
    @Metadata
    /* loaded from: classes2.dex */
    public static final class ContinuationSource implements d0 {

        /* renamed from: a, reason: collision with root package name */
        @NotNull
        public final j f26505a;

        /* renamed from: b, reason: collision with root package name */
        public int f26506b;

        /* renamed from: c, reason: collision with root package name */
        public int f26507c;

        /* renamed from: d, reason: collision with root package name */
        public int f26508d;

        /* renamed from: e, reason: collision with root package name */
        public int f26509e;

        /* renamed from: f, reason: collision with root package name */
        public int f26510f;

        public ContinuationSource(@NotNull j source) {
            Intrinsics.checkNotNullParameter(source, "source");
            this.f26505a = source;
        }

        @Override // mt.d0
        public final long N(@NotNull g sink, long j10) {
            int i10;
            int readInt;
            Intrinsics.checkNotNullParameter(sink, "sink");
            do {
                int i11 = this.f26509e;
                j jVar = this.f26505a;
                if (i11 == 0) {
                    jVar.skip(this.f26510f);
                    this.f26510f = 0;
                    if ((this.f26507c & 4) != 0) {
                        return -1L;
                    }
                    i10 = this.f26508d;
                    int s10 = Util.s(jVar);
                    this.f26509e = s10;
                    this.f26506b = s10;
                    int readByte = jVar.readByte() & 255;
                    this.f26507c = jVar.readByte() & 255;
                    Http2Reader.f26499e.getClass();
                    Logger logger = Http2Reader.f26500f;
                    if (logger.isLoggable(Level.FINE)) {
                        Http2 http2 = Http2.f26427a;
                        int i12 = this.f26508d;
                        int i13 = this.f26506b;
                        int i14 = this.f26507c;
                        http2.getClass();
                        logger.fine(Http2.a(true, i12, i13, readByte, i14));
                    }
                    readInt = jVar.readInt() & a.e.API_PRIORITY_OTHER;
                    this.f26508d = readInt;
                    if (readByte != 9) {
                        throw new IOException(readByte + " != TYPE_CONTINUATION");
                    }
                } else {
                    long N = jVar.N(sink, Math.min(j10, i11));
                    if (N == -1) {
                        return -1L;
                    }
                    this.f26509e -= (int) N;
                    return N;
                }
            } while (readInt == i10);
            throw new IOException("TYPE_CONTINUATION streamId changed");
        }

        @Override // mt.d0
        @NotNull
        public final e0 e() {
            return this.f26505a.e();
        }

        @Override // mt.d0, java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
        }
    }
}
