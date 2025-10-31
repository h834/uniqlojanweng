package okhttp3.internal.http2;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;
import java.util.ArrayDeque;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import mt.b0;
import mt.c;
import mt.d0;
import mt.e0;
import mt.g;
import okhttp3.Headers;
import okhttp3.internal.Util;
import okhttp3.internal.concurrent.Task;
import okhttp3.internal.concurrent.TaskQueue;
import org.jetbrains.annotations.NotNull;

/* compiled from: Http2Stream.kt */
@Metadata
/* loaded from: classes2.dex */
public final class Http2Stream {

    /* renamed from: a, reason: collision with root package name */
    public final int f26511a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final Http2Connection f26512b;

    /* renamed from: c, reason: collision with root package name */
    public long f26513c;

    /* renamed from: d, reason: collision with root package name */
    public long f26514d;

    /* renamed from: e, reason: collision with root package name */
    public long f26515e;

    /* renamed from: f, reason: collision with root package name */
    public long f26516f;

    /* renamed from: g, reason: collision with root package name */
    @NotNull
    public final ArrayDeque<Headers> f26517g;
    public boolean h;

    /* renamed from: i, reason: collision with root package name */
    @NotNull
    public final FramingSource f26518i;

    /* renamed from: j, reason: collision with root package name */
    @NotNull
    public final FramingSink f26519j;

    /* renamed from: k, reason: collision with root package name */
    @NotNull
    public final StreamTimeout f26520k;

    /* renamed from: l, reason: collision with root package name */
    @NotNull
    public final StreamTimeout f26521l;

    /* renamed from: m, reason: collision with root package name */
    public ErrorCode f26522m;

    /* renamed from: n, reason: collision with root package name */
    public IOException f26523n;

    /* compiled from: Http2Stream.kt */
    @Metadata
    /* loaded from: classes2.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i10) {
            this();
        }
    }

    /* compiled from: Http2Stream.kt */
    @Metadata
    /* loaded from: classes2.dex */
    public final class FramingSink implements b0 {

        /* renamed from: a, reason: collision with root package name */
        public final boolean f26524a;

        /* renamed from: b, reason: collision with root package name */
        @NotNull
        public final g f26525b;

        /* renamed from: c, reason: collision with root package name */
        public boolean f26526c;

        /* renamed from: d, reason: collision with root package name */
        public final /* synthetic */ Http2Stream f26527d;

        public FramingSink(Http2Stream this$0, boolean z10) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            this.f26527d = this$0;
            this.f26524a = z10;
            this.f26525b = new g();
        }

        @Override // mt.b0
        public final void A(@NotNull g source, long j10) {
            Intrinsics.checkNotNullParameter(source, "source");
            byte[] bArr = Util.f26162a;
            g gVar = this.f26525b;
            gVar.A(source, j10);
            while (gVar.f23741b >= 16384) {
                a(false);
            }
        }

        public final void a(boolean z10) {
            long min;
            boolean z11;
            boolean z12;
            Http2Stream http2Stream = this.f26527d;
            synchronized (http2Stream) {
                http2Stream.f26521l.h();
                while (http2Stream.f26515e >= http2Stream.f26516f && !this.f26524a && !this.f26526c) {
                    try {
                        synchronized (http2Stream) {
                            ErrorCode errorCode = http2Stream.f26522m;
                            if (errorCode != null) {
                                break;
                            } else {
                                http2Stream.j();
                            }
                        }
                    } finally {
                        http2Stream.f26521l.l();
                    }
                }
                http2Stream.f26521l.l();
                http2Stream.b();
                min = Math.min(http2Stream.f26516f - http2Stream.f26515e, this.f26525b.f23741b);
                http2Stream.f26515e += min;
                if (z10 && min == this.f26525b.f23741b) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                z12 = z11;
                Unit unit = Unit.f21786a;
            }
            this.f26527d.f26521l.h();
            try {
                Http2Stream http2Stream2 = this.f26527d;
                http2Stream2.f26512b.h0(http2Stream2.f26511a, z12, this.f26525b, min);
            } finally {
                http2Stream = this.f26527d;
            }
        }

        @Override // mt.b0, java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            boolean z10;
            boolean z11;
            Http2Stream http2Stream = this.f26527d;
            byte[] bArr = Util.f26162a;
            synchronized (http2Stream) {
                if (this.f26526c) {
                    return;
                }
                synchronized (http2Stream) {
                    ErrorCode errorCode = http2Stream.f26522m;
                    z10 = false;
                    if (errorCode == null) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    Unit unit = Unit.f21786a;
                }
                Http2Stream http2Stream2 = this.f26527d;
                if (!http2Stream2.f26519j.f26524a) {
                    if (this.f26525b.f23741b > 0) {
                        z10 = true;
                    }
                    if (z10) {
                        while (this.f26525b.f23741b > 0) {
                            a(true);
                        }
                    } else if (z11) {
                        http2Stream2.f26512b.h0(http2Stream2.f26511a, true, null, 0L);
                    }
                }
                synchronized (this.f26527d) {
                    this.f26526c = true;
                    Unit unit2 = Unit.f21786a;
                }
                this.f26527d.f26512b.flush();
                this.f26527d.a();
            }
        }

        @Override // mt.b0
        @NotNull
        public final e0 e() {
            return this.f26527d.f26521l;
        }

        @Override // mt.b0, java.io.Flushable
        public final void flush() {
            Http2Stream http2Stream = this.f26527d;
            byte[] bArr = Util.f26162a;
            synchronized (http2Stream) {
                http2Stream.b();
                Unit unit = Unit.f21786a;
            }
            while (this.f26525b.f23741b > 0) {
                a(false);
                this.f26527d.f26512b.flush();
            }
        }
    }

    /* compiled from: Http2Stream.kt */
    @Metadata
    /* loaded from: classes2.dex */
    public final class FramingSource implements d0 {

        /* renamed from: a, reason: collision with root package name */
        public final long f26528a;

        /* renamed from: b, reason: collision with root package name */
        public boolean f26529b;

        /* renamed from: c, reason: collision with root package name */
        @NotNull
        public final g f26530c;

        /* renamed from: d, reason: collision with root package name */
        @NotNull
        public final g f26531d;

        /* renamed from: e, reason: collision with root package name */
        public boolean f26532e;

        /* renamed from: f, reason: collision with root package name */
        public final /* synthetic */ Http2Stream f26533f;

        public FramingSource(Http2Stream this$0, long j10, boolean z10) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            this.f26533f = this$0;
            this.f26528a = j10;
            this.f26529b = z10;
            this.f26530c = new g();
            this.f26531d = new g();
        }

        /* JADX WARN: Finally extract failed */
        /* JADX WARN: Removed duplicated region for block: B:42:0x0092 A[LOOP:0: B:5:0x0018->B:42:0x0092, LOOP_END] */
        /* JADX WARN: Removed duplicated region for block: B:43:0x0095 A[SYNTHETIC] */
        @Override // mt.d0
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final long N(@NotNull g sink, long j10) {
            boolean z10;
            ErrorCode errorCode;
            Throwable th2;
            boolean z11;
            long j11;
            Intrinsics.checkNotNullParameter(sink, "sink");
            long j12 = 0;
            if (j10 >= 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (!z10) {
                throw new IllegalArgumentException(Intrinsics.i(Long.valueOf(j10), "byteCount < 0: ").toString());
            }
            while (true) {
                Http2Stream http2Stream = this.f26533f;
                synchronized (http2Stream) {
                    http2Stream.f26520k.h();
                    try {
                        synchronized (http2Stream) {
                            errorCode = http2Stream.f26522m;
                        }
                        if (!z11) {
                            j12 = 0;
                        } else {
                            if (j11 != -1) {
                                a(j11);
                                return j11;
                            }
                            if (th2 == null) {
                                return -1L;
                            }
                            throw th2;
                        }
                    } catch (Throwable th3) {
                        http2Stream.f26520k.l();
                        throw th3;
                    }
                }
                if (errorCode != null) {
                    th2 = http2Stream.f26523n;
                    if (th2 == null) {
                        synchronized (http2Stream) {
                            ErrorCode errorCode2 = http2Stream.f26522m;
                            Intrinsics.c(errorCode2);
                            th2 = new StreamResetException(errorCode2);
                        }
                    }
                } else {
                    th2 = null;
                }
                if (!this.f26532e) {
                    g gVar = this.f26531d;
                    long j13 = gVar.f23741b;
                    if (j13 > j12) {
                        j11 = gVar.N(sink, Math.min(j10, j13));
                        long j14 = http2Stream.f26513c + j11;
                        http2Stream.f26513c = j14;
                        long j15 = j14 - http2Stream.f26514d;
                        if (th2 == null && j15 >= http2Stream.f26512b.f26448z.a() / 2) {
                            http2Stream.f26512b.m0(http2Stream.f26511a, j15);
                            http2Stream.f26514d = http2Stream.f26513c;
                        }
                        z11 = false;
                    } else {
                        if (!this.f26529b && th2 == null) {
                            http2Stream.j();
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        j11 = -1;
                    }
                    http2Stream.f26520k.l();
                    Unit unit = Unit.f21786a;
                    if (!z11) {
                    }
                } else {
                    throw new IOException("stream closed");
                }
            }
        }

        public final void a(long j10) {
            byte[] bArr = Util.f26162a;
            this.f26533f.f26512b.e0(j10);
        }

        @Override // mt.d0, java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            long j10;
            Http2Stream http2Stream = this.f26533f;
            synchronized (http2Stream) {
                this.f26532e = true;
                g gVar = this.f26531d;
                j10 = gVar.f23741b;
                gVar.M();
                http2Stream.notifyAll();
                Unit unit = Unit.f21786a;
            }
            if (j10 > 0) {
                a(j10);
            }
            this.f26533f.a();
        }

        @Override // mt.d0
        @NotNull
        public final e0 e() {
            return this.f26533f.f26520k;
        }
    }

    /* compiled from: Http2Stream.kt */
    @Metadata
    /* loaded from: classes2.dex */
    public final class StreamTimeout extends c {

        /* renamed from: m, reason: collision with root package name */
        public final /* synthetic */ Http2Stream f26534m;

        public StreamTimeout(Http2Stream this$0) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            this.f26534m = this$0;
        }

        @Override // mt.c
        @NotNull
        public final IOException j(IOException iOException) {
            SocketTimeoutException socketTimeoutException = new SocketTimeoutException("timeout");
            if (iOException != null) {
                socketTimeoutException.initCause(iOException);
            }
            return socketTimeoutException;
        }

        @Override // mt.c
        public final void k() {
            this.f26534m.e(ErrorCode.CANCEL);
            final Http2Connection http2Connection = this.f26534m.f26512b;
            synchronized (http2Connection) {
                long j10 = http2Connection.f26446x;
                long j11 = http2Connection.f26445w;
                if (j10 >= j11) {
                    http2Connection.f26445w = j11 + 1;
                    http2Connection.f26447y = System.nanoTime() + 1000000000;
                    Unit unit = Unit.f21786a;
                    TaskQueue taskQueue = http2Connection.f26440q;
                    final String i10 = Intrinsics.i(" ping", http2Connection.f26435d);
                    taskQueue.c(new Task(i10) { // from class: okhttp3.internal.http2.Http2Connection$sendDegradedPingLater$$inlined$execute$default$1
                        @Override // okhttp3.internal.concurrent.Task
                        public final long a() {
                            Http2Connection http2Connection2 = http2Connection;
                            http2Connection2.getClass();
                            try {
                                http2Connection2.G.g(2, 0, false);
                                return -1L;
                            } catch (IOException e10) {
                                http2Connection2.h(e10);
                                return -1L;
                            }
                        }
                    }, 0L);
                }
            }
        }

        public final void l() {
            if (!i()) {
            } else {
                throw j(null);
            }
        }
    }

    static {
        new Companion(0);
    }

    public Http2Stream(int i10, @NotNull Http2Connection connection, boolean z10, boolean z11, Headers headers) {
        Intrinsics.checkNotNullParameter(connection, "connection");
        this.f26511a = i10;
        this.f26512b = connection;
        this.f26516f = connection.A.a();
        ArrayDeque<Headers> arrayDeque = new ArrayDeque<>();
        this.f26517g = arrayDeque;
        this.f26518i = new FramingSource(this, connection.f26448z.a(), z11);
        this.f26519j = new FramingSink(this, z10);
        this.f26520k = new StreamTimeout(this);
        this.f26521l = new StreamTimeout(this);
        if (headers != null) {
            if (!g()) {
                arrayDeque.add(headers);
                return;
            }
            throw new IllegalStateException("locally-initiated streams shouldn't have headers yet".toString());
        }
        if (g()) {
        } else {
            throw new IllegalStateException("remotely-initiated streams should have headers".toString());
        }
    }

    public final void a() {
        boolean z10;
        boolean h;
        byte[] bArr = Util.f26162a;
        synchronized (this) {
            FramingSource framingSource = this.f26518i;
            if (!framingSource.f26529b && framingSource.f26532e) {
                FramingSink framingSink = this.f26519j;
                if (framingSink.f26524a || framingSink.f26526c) {
                    z10 = true;
                    h = h();
                    Unit unit = Unit.f21786a;
                }
            }
            z10 = false;
            h = h();
            Unit unit2 = Unit.f21786a;
        }
        if (z10) {
            c(ErrorCode.CANCEL, null);
        } else if (!h) {
            this.f26512b.M(this.f26511a);
        }
    }

    public final void b() {
        FramingSink framingSink = this.f26519j;
        if (!framingSink.f26526c) {
            if (!framingSink.f26524a) {
                if (this.f26522m != null) {
                    IOException iOException = this.f26523n;
                    if (iOException == null) {
                        ErrorCode errorCode = this.f26522m;
                        Intrinsics.c(errorCode);
                        throw new StreamResetException(errorCode);
                    }
                    throw iOException;
                }
                return;
            }
            throw new IOException("stream finished");
        }
        throw new IOException("stream closed");
    }

    public final void c(@NotNull ErrorCode statusCode, IOException iOException) {
        Intrinsics.checkNotNullParameter(statusCode, "rstStatusCode");
        if (!d(statusCode, iOException)) {
            return;
        }
        Http2Connection http2Connection = this.f26512b;
        http2Connection.getClass();
        Intrinsics.checkNotNullParameter(statusCode, "statusCode");
        http2Connection.G.M(this.f26511a, statusCode);
    }

    public final boolean d(ErrorCode errorCode, IOException iOException) {
        ErrorCode errorCode2;
        byte[] bArr = Util.f26162a;
        synchronized (this) {
            synchronized (this) {
                errorCode2 = this.f26522m;
            }
        }
        if (errorCode2 != null) {
            return false;
        }
        if (this.f26518i.f26529b && this.f26519j.f26524a) {
            return false;
        }
        this.f26522m = errorCode;
        this.f26523n = iOException;
        notifyAll();
        Unit unit = Unit.f21786a;
        this.f26512b.M(this.f26511a);
        return true;
    }

    public final void e(@NotNull ErrorCode errorCode) {
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
        if (!d(errorCode, null)) {
            return;
        }
        this.f26512b.i0(this.f26511a, errorCode);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0011 A[Catch: all -> 0x0023, TRY_LEAVE, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x0005, B:10:0x0011, B:15:0x0017, B:16:0x0022), top: B:2:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0017 A[Catch: all -> 0x0023, TRY_ENTER, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x0005, B:10:0x0011, B:15:0x0017, B:16:0x0022), top: B:2:0x0001 }] */
    @NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final FramingSink f() {
        boolean z10;
        synchronized (this) {
            if (!this.h && !g()) {
                z10 = false;
                if (!z10) {
                    Unit unit = Unit.f21786a;
                } else {
                    throw new IllegalStateException("reply before requesting the sink".toString());
                }
            }
            z10 = true;
            if (!z10) {
            }
        }
        return this.f26519j;
    }

    public final boolean g() {
        boolean z10;
        if ((this.f26511a & 1) == 1) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (this.f26512b.f26432a == z10) {
            return true;
        }
        return false;
    }

    public final synchronized boolean h() {
        if (this.f26522m != null) {
            return false;
        }
        FramingSource framingSource = this.f26518i;
        if (framingSource.f26529b || framingSource.f26532e) {
            FramingSink framingSink = this.f26519j;
            if (framingSink.f26524a || framingSink.f26526c) {
                if (this.h) {
                    return false;
                }
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001f A[Catch: all -> 0x0037, TryCatch #0 {, blocks: (B:4:0x0008, B:8:0x0010, B:10:0x001f, B:11:0x0023, B:19:0x0016), top: B:3:0x0008 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(@NotNull Headers headers, boolean z10) {
        boolean h;
        Intrinsics.checkNotNullParameter(headers, "headers");
        byte[] bArr = Util.f26162a;
        synchronized (this) {
            if (this.h && z10) {
                this.f26518i.getClass();
                if (z10) {
                    this.f26518i.f26529b = true;
                }
                h = h();
                notifyAll();
                Unit unit = Unit.f21786a;
            }
            this.h = true;
            this.f26517g.add(headers);
            if (z10) {
            }
            h = h();
            notifyAll();
            Unit unit2 = Unit.f21786a;
        }
        if (!h) {
            this.f26512b.M(this.f26511a);
        }
    }

    public final void j() {
        try {
            wait();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            throw new InterruptedIOException();
        }
    }
}
