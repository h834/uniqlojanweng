package okhttp3.internal.http2;

import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.Socket;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import ms.x;
import ms.y;
import mt.g;
import mt.i;
import mt.j;
import mt.k;
import okhttp3.internal.Util;
import okhttp3.internal.concurrent.Task;
import okhttp3.internal.concurrent.TaskQueue;
import okhttp3.internal.concurrent.TaskRunner;
import okhttp3.internal.http2.Http2Connection;
import okhttp3.internal.http2.Http2Reader;
import okhttp3.internal.http2.Http2Stream;
import okhttp3.internal.http2.PushObserver;
import okhttp3.internal.platform.Platform;
import org.jetbrains.annotations.NotNull;

/* compiled from: Http2Connection.kt */
@Metadata
/* loaded from: classes2.dex */
public final class Http2Connection implements Closeable {

    @NotNull
    public static final Companion J = new Companion(0);

    @NotNull
    public static final Settings K;

    @NotNull
    public Settings A;
    public long B;
    public long C;
    public long D;
    public long E;

    @NotNull
    public final Socket F;

    @NotNull
    public final Http2Writer G;

    @NotNull
    public final ReaderRunnable H;

    @NotNull
    public final LinkedHashSet I;

    /* renamed from: a, reason: collision with root package name */
    public final boolean f26432a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final Listener f26433b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final LinkedHashMap f26434c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final String f26435d;

    /* renamed from: e, reason: collision with root package name */
    public int f26436e;

    /* renamed from: f, reason: collision with root package name */
    public int f26437f;

    /* renamed from: i, reason: collision with root package name */
    public boolean f26438i;

    /* renamed from: p, reason: collision with root package name */
    @NotNull
    public final TaskRunner f26439p;

    /* renamed from: q, reason: collision with root package name */
    @NotNull
    public final TaskQueue f26440q;

    /* renamed from: r, reason: collision with root package name */
    @NotNull
    public final TaskQueue f26441r;

    /* renamed from: s, reason: collision with root package name */
    @NotNull
    public final TaskQueue f26442s;

    /* renamed from: t, reason: collision with root package name */
    @NotNull
    public final PushObserver f26443t;
    public long u;

    /* renamed from: v, reason: collision with root package name */
    public long f26444v;

    /* renamed from: w, reason: collision with root package name */
    public long f26445w;

    /* renamed from: x, reason: collision with root package name */
    public long f26446x;

    /* renamed from: y, reason: collision with root package name */
    public long f26447y;

    /* renamed from: z, reason: collision with root package name */
    @NotNull
    public final Settings f26448z;

    /* compiled from: Http2Connection.kt */
    @Metadata
    /* loaded from: classes2.dex */
    public static final class Builder {

        /* renamed from: a, reason: collision with root package name */
        public final boolean f26480a;

        /* renamed from: b, reason: collision with root package name */
        @NotNull
        public final TaskRunner f26481b;

        /* renamed from: c, reason: collision with root package name */
        public Socket f26482c;

        /* renamed from: d, reason: collision with root package name */
        public String f26483d;

        /* renamed from: e, reason: collision with root package name */
        public j f26484e;

        /* renamed from: f, reason: collision with root package name */
        public i f26485f;

        /* renamed from: g, reason: collision with root package name */
        @NotNull
        public Listener f26486g;

        @NotNull
        public final PushObserver h;

        /* renamed from: i, reason: collision with root package name */
        public int f26487i;

        public Builder(@NotNull TaskRunner taskRunner) {
            Intrinsics.checkNotNullParameter(taskRunner, "taskRunner");
            this.f26480a = true;
            this.f26481b = taskRunner;
            this.f26486g = Listener.f26488a;
            this.h = PushObserver.f26549a;
        }
    }

    /* compiled from: Http2Connection.kt */
    @Metadata
    /* loaded from: classes2.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i10) {
            this();
        }
    }

    /* compiled from: Http2Connection.kt */
    @Metadata
    /* loaded from: classes2.dex */
    public static abstract class Listener {

        /* renamed from: a, reason: collision with root package name */
        @NotNull
        public static final Http2Connection$Listener$Companion$REFUSE_INCOMING_STREAMS$1 f26488a;

        /* compiled from: Http2Connection.kt */
        @Metadata
        /* loaded from: classes2.dex */
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(int i10) {
                this();
            }
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [okhttp3.internal.http2.Http2Connection$Listener$Companion$REFUSE_INCOMING_STREAMS$1] */
        static {
            new Companion(0);
            f26488a = new Listener() { // from class: okhttp3.internal.http2.Http2Connection$Listener$Companion$REFUSE_INCOMING_STREAMS$1
                @Override // okhttp3.internal.http2.Http2Connection.Listener
                public final void b(@NotNull Http2Stream stream) {
                    Intrinsics.checkNotNullParameter(stream, "stream");
                    stream.c(ErrorCode.REFUSED_STREAM, null);
                }
            };
        }

        public void a(@NotNull Http2Connection connection, @NotNull Settings settings) {
            Intrinsics.checkNotNullParameter(connection, "connection");
            Intrinsics.checkNotNullParameter(settings, "settings");
        }

        public abstract void b(@NotNull Http2Stream http2Stream);
    }

    static {
        Settings settings = new Settings();
        settings.c(7, 65535);
        settings.c(5, 16384);
        K = settings;
    }

    public Http2Connection(@NotNull Builder builder) {
        int i10;
        Intrinsics.checkNotNullParameter(builder, "builder");
        boolean z10 = builder.f26480a;
        this.f26432a = z10;
        this.f26433b = builder.f26486g;
        this.f26434c = new LinkedHashMap();
        String str = builder.f26483d;
        if (str != null) {
            this.f26435d = str;
            if (z10) {
                i10 = 3;
            } else {
                i10 = 2;
            }
            this.f26437f = i10;
            TaskRunner taskRunner = builder.f26481b;
            this.f26439p = taskRunner;
            TaskQueue f10 = taskRunner.f();
            this.f26440q = f10;
            this.f26441r = taskRunner.f();
            this.f26442s = taskRunner.f();
            this.f26443t = builder.h;
            Settings settings = new Settings();
            if (z10) {
                settings.c(7, 16777216);
            }
            this.f26448z = settings;
            this.A = K;
            this.E = r3.a();
            Socket socket = builder.f26482c;
            if (socket != null) {
                this.F = socket;
                i iVar = builder.f26485f;
                if (iVar != null) {
                    this.G = new Http2Writer(iVar, z10);
                    j jVar = builder.f26484e;
                    if (jVar != null) {
                        this.H = new ReaderRunnable(this, new Http2Reader(jVar, z10));
                        this.I = new LinkedHashSet();
                        int i11 = builder.f26487i;
                        if (i11 != 0) {
                            final long nanos = TimeUnit.MILLISECONDS.toNanos(i11);
                            final String i12 = Intrinsics.i(" ping", str);
                            f10.c(new Task(i12) { // from class: okhttp3.internal.http2.Http2Connection$special$$inlined$schedule$1
                                @Override // okhttp3.internal.concurrent.Task
                                public final long a() {
                                    Http2Connection http2Connection;
                                    boolean z11;
                                    synchronized (this) {
                                        http2Connection = this;
                                        long j10 = http2Connection.f26444v;
                                        long j11 = http2Connection.u;
                                        if (j10 < j11) {
                                            z11 = true;
                                        } else {
                                            http2Connection.u = j11 + 1;
                                            z11 = false;
                                        }
                                    }
                                    if (z11) {
                                        http2Connection.h(null);
                                        return -1L;
                                    }
                                    try {
                                        http2Connection.G.g(1, 0, false);
                                    } catch (IOException e10) {
                                        http2Connection.h(e10);
                                    }
                                    return nanos;
                                }
                            }, nanos);
                            return;
                        }
                        return;
                    }
                    Intrinsics.k("source");
                    throw null;
                }
                Intrinsics.k("sink");
                throw null;
            }
            Intrinsics.k("socket");
            throw null;
        }
        Intrinsics.k("connectionName");
        throw null;
    }

    public final synchronized Http2Stream C(int i10) {
        return (Http2Stream) this.f26434c.get(Integer.valueOf(i10));
    }

    public final synchronized Http2Stream M(int i10) {
        Http2Stream http2Stream;
        http2Stream = (Http2Stream) this.f26434c.remove(Integer.valueOf(i10));
        notifyAll();
        return http2Stream;
    }

    public final void a(@NotNull ErrorCode connectionCode, @NotNull ErrorCode streamCode, IOException iOException) {
        int i10;
        Object[] objArr;
        Intrinsics.checkNotNullParameter(connectionCode, "connectionCode");
        Intrinsics.checkNotNullParameter(streamCode, "streamCode");
        byte[] bArr = Util.f26162a;
        try {
            d0(connectionCode);
        } catch (IOException unused) {
        }
        synchronized (this) {
            if (!this.f26434c.isEmpty()) {
                objArr = this.f26434c.values().toArray(new Http2Stream[0]);
                if (objArr != null) {
                    this.f26434c.clear();
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
                }
            } else {
                objArr = null;
            }
            Unit unit = Unit.f21786a;
        }
        Http2Stream[] http2StreamArr = (Http2Stream[]) objArr;
        if (http2StreamArr != null) {
            for (Http2Stream http2Stream : http2StreamArr) {
                try {
                    http2Stream.c(streamCode, iOException);
                } catch (IOException unused2) {
                }
            }
        }
        try {
            this.G.close();
        } catch (IOException unused3) {
        }
        try {
            this.F.close();
        } catch (IOException unused4) {
        }
        this.f26440q.f();
        this.f26441r.f();
        this.f26442s.f();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        a(ErrorCode.NO_ERROR, ErrorCode.CANCEL, null);
    }

    public final void d0(@NotNull ErrorCode statusCode) {
        Intrinsics.checkNotNullParameter(statusCode, "statusCode");
        synchronized (this.G) {
            x xVar = new x();
            synchronized (this) {
                if (this.f26438i) {
                    return;
                }
                this.f26438i = true;
                int i10 = this.f26436e;
                xVar.f23715a = i10;
                Unit unit = Unit.f21786a;
                this.G.C(i10, statusCode, Util.f26162a);
            }
        }
    }

    public final synchronized void e0(long j10) {
        long j11 = this.B + j10;
        this.B = j11;
        long j12 = j11 - this.C;
        if (j12 >= this.f26448z.a() / 2) {
            m0(0, j12);
            this.C += j12;
        }
    }

    public final void flush() {
        Http2Writer http2Writer = this.G;
        synchronized (http2Writer) {
            if (!http2Writer.f26540e) {
                http2Writer.f26536a.flush();
            } else {
                throw new IOException("closed");
            }
        }
    }

    public final void h(IOException iOException) {
        ErrorCode errorCode = ErrorCode.PROTOCOL_ERROR;
        a(errorCode, errorCode, iOException);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0031, code lost:
    
        throw new java.io.IOException("stream closed");
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0033, code lost:
    
        r2 = java.lang.Math.min((int) java.lang.Math.min(r12, r6 - r4), r8.G.f26539d);
        r6 = r2;
        r8.D += r6;
        r4 = kotlin.Unit.f21786a;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h0(int i10, boolean z10, g gVar, long j10) {
        int min;
        long j11;
        boolean z11;
        if (j10 == 0) {
            this.G.w(z10, i10, gVar, 0);
            return;
        }
        loop0: while (j10 > 0) {
            synchronized (this) {
                while (true) {
                    try {
                        long j12 = this.D;
                        long j13 = this.E;
                        if (j12 < j13) {
                            break;
                        } else if (!this.f26434c.containsKey(Integer.valueOf(i10))) {
                            break loop0;
                        } else {
                            wait();
                        }
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                        throw new InterruptedIOException();
                    }
                }
            }
            j10 -= j11;
            Http2Writer http2Writer = this.G;
            if (z10 && j10 == 0) {
                z11 = true;
            } else {
                z11 = false;
            }
            http2Writer.w(z11, i10, gVar, min);
        }
    }

    public final void i0(final int i10, @NotNull final ErrorCode errorCode) {
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
        final String str = this.f26435d + '[' + i10 + "] writeSynReset";
        this.f26440q.c(new Task(str) { // from class: okhttp3.internal.http2.Http2Connection$writeSynResetLater$$inlined$execute$default$1
            @Override // okhttp3.internal.concurrent.Task
            public final long a() {
                Http2Connection http2Connection = this;
                try {
                    int i11 = i10;
                    ErrorCode statusCode = errorCode;
                    http2Connection.getClass();
                    Intrinsics.checkNotNullParameter(statusCode, "statusCode");
                    http2Connection.G.M(i11, statusCode);
                    return -1L;
                } catch (IOException e10) {
                    Http2Connection.Companion companion = Http2Connection.J;
                    http2Connection.h(e10);
                    return -1L;
                }
            }
        }, 0L);
    }

    public final void m0(final int i10, final long j10) {
        final String str = this.f26435d + '[' + i10 + "] windowUpdate";
        this.f26440q.c(new Task(str) { // from class: okhttp3.internal.http2.Http2Connection$writeWindowUpdateLater$$inlined$execute$default$1
            @Override // okhttp3.internal.concurrent.Task
            public final long a() {
                Http2Connection http2Connection = this;
                try {
                    http2Connection.G.f(i10, j10);
                    return -1L;
                } catch (IOException e10) {
                    Http2Connection.Companion companion = Http2Connection.J;
                    http2Connection.h(e10);
                    return -1L;
                }
            }
        }, 0L);
    }

    /* compiled from: Http2Connection.kt */
    @Metadata
    /* loaded from: classes2.dex */
    public final class ReaderRunnable implements Http2Reader.Handler, Function0<Unit> {

        /* renamed from: a, reason: collision with root package name */
        @NotNull
        public final Http2Reader f26489a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Http2Connection f26490b;

        public ReaderRunnable(@NotNull Http2Connection this$0, Http2Reader reader) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(reader, "reader");
            this.f26490b = this$0;
            this.f26489a = reader;
        }

        @Override // okhttp3.internal.http2.Http2Reader.Handler
        public final void f(int i10, long j10) {
            if (i10 == 0) {
                Http2Connection http2Connection = this.f26490b;
                synchronized (http2Connection) {
                    http2Connection.E += j10;
                    http2Connection.notifyAll();
                    Unit unit = Unit.f21786a;
                }
                return;
            }
            Http2Stream C = this.f26490b.C(i10);
            if (C != null) {
                synchronized (C) {
                    C.f26516f += j10;
                    if (j10 > 0) {
                        C.notifyAll();
                    }
                    Unit unit2 = Unit.f21786a;
                }
            }
        }

        @Override // okhttp3.internal.http2.Http2Reader.Handler
        public final void g(final int i10, final int i11, boolean z10) {
            if (z10) {
                Http2Connection http2Connection = this.f26490b;
                synchronized (http2Connection) {
                    if (i10 != 1) {
                        if (i10 != 2) {
                            if (i10 == 3) {
                                http2Connection.notifyAll();
                            }
                            Unit unit = Unit.f21786a;
                        } else {
                            http2Connection.f26446x++;
                        }
                    } else {
                        http2Connection.f26444v++;
                    }
                }
                return;
            }
            Http2Connection http2Connection2 = this.f26490b;
            TaskQueue taskQueue = http2Connection2.f26440q;
            final String i12 = Intrinsics.i(" ping", http2Connection2.f26435d);
            final Http2Connection http2Connection3 = this.f26490b;
            taskQueue.c(new Task(i12) { // from class: okhttp3.internal.http2.Http2Connection$ReaderRunnable$ping$$inlined$execute$default$1
                @Override // okhttp3.internal.concurrent.Task
                public final long a() {
                    int i13 = i10;
                    int i14 = i11;
                    Http2Connection http2Connection4 = http2Connection3;
                    http2Connection4.getClass();
                    try {
                        http2Connection4.G.g(i13, i14, true);
                        return -1L;
                    } catch (IOException e10) {
                        http2Connection4.h(e10);
                        return -1L;
                    }
                }
            }, 0L);
        }

        @Override // okhttp3.internal.http2.Http2Reader.Handler
        public final void h(final int i10, @NotNull final List requestHeaders) {
            Intrinsics.checkNotNullParameter(requestHeaders, "requestHeaders");
            final Http2Connection http2Connection = this.f26490b;
            http2Connection.getClass();
            Intrinsics.checkNotNullParameter(requestHeaders, "requestHeaders");
            synchronized (http2Connection) {
                if (http2Connection.I.contains(Integer.valueOf(i10))) {
                    http2Connection.i0(i10, ErrorCode.PROTOCOL_ERROR);
                    return;
                }
                http2Connection.I.add(Integer.valueOf(i10));
                TaskQueue taskQueue = http2Connection.f26441r;
                final String str = http2Connection.f26435d + '[' + i10 + "] onRequest";
                taskQueue.c(new Task(str) { // from class: okhttp3.internal.http2.Http2Connection$pushRequestLater$$inlined$execute$default$1
                    @Override // okhttp3.internal.concurrent.Task
                    public final long a() {
                        PushObserver pushObserver = http2Connection.f26443t;
                        List requestHeaders2 = requestHeaders;
                        ((PushObserver.Companion.PushObserverCancel) pushObserver).getClass();
                        Intrinsics.checkNotNullParameter(requestHeaders2, "requestHeaders");
                        try {
                            http2Connection.G.M(i10, ErrorCode.CANCEL);
                            synchronized (http2Connection) {
                                http2Connection.I.remove(Integer.valueOf(i10));
                            }
                            return -1L;
                        } catch (IOException unused) {
                            return -1L;
                        }
                    }
                }, 0L);
            }
        }

        @Override // kotlin.jvm.functions.Function0
        public final Unit invoke() {
            Throwable th2;
            ErrorCode errorCode;
            Http2Connection http2Connection = this.f26490b;
            Http2Reader http2Reader = this.f26489a;
            ErrorCode errorCode2 = ErrorCode.INTERNAL_ERROR;
            IOException e10 = null;
            try {
                http2Reader.h(this);
                do {
                } while (http2Reader.a(false, this));
                errorCode = ErrorCode.NO_ERROR;
                try {
                    try {
                        http2Connection.a(errorCode, ErrorCode.CANCEL, null);
                    } catch (IOException e11) {
                        e10 = e11;
                        ErrorCode errorCode3 = ErrorCode.PROTOCOL_ERROR;
                        http2Connection.a(errorCode3, errorCode3, e10);
                        Util.c(http2Reader);
                        return Unit.f21786a;
                    }
                } catch (Throwable th3) {
                    th2 = th3;
                    http2Connection.a(errorCode, errorCode2, e10);
                    Util.c(http2Reader);
                    throw th2;
                }
            } catch (IOException e12) {
                e10 = e12;
                errorCode = errorCode2;
            } catch (Throwable th4) {
                th2 = th4;
                errorCode = errorCode2;
                http2Connection.a(errorCode, errorCode2, e10);
                Util.c(http2Reader);
                throw th2;
            }
            Util.c(http2Reader);
            return Unit.f21786a;
        }

        @Override // okhttp3.internal.http2.Http2Reader.Handler
        public final void k(final int i10, final int i11, @NotNull j source, final boolean z10) {
            boolean z11;
            boolean z12;
            boolean z13;
            boolean z14;
            long j10;
            Intrinsics.checkNotNullParameter(source, "source");
            this.f26490b.getClass();
            if (i10 != 0 && (i10 & 1) == 0) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (z11) {
                final Http2Connection http2Connection = this.f26490b;
                http2Connection.getClass();
                Intrinsics.checkNotNullParameter(source, "source");
                final g gVar = new g();
                long j11 = i11;
                source.x0(j11);
                source.N(gVar, j11);
                final String str = http2Connection.f26435d + '[' + i10 + "] onData";
                http2Connection.f26441r.c(new Task(str, http2Connection, i10, gVar, i11, z10) { // from class: okhttp3.internal.http2.Http2Connection$pushDataLater$$inlined$execute$default$1

                    /* renamed from: e, reason: collision with root package name */
                    public final /* synthetic */ Http2Connection f26459e;

                    /* renamed from: f, reason: collision with root package name */
                    public final /* synthetic */ int f26460f;

                    /* renamed from: g, reason: collision with root package name */
                    public final /* synthetic */ g f26461g;
                    public final /* synthetic */ int h;

                    @Override // okhttp3.internal.concurrent.Task
                    public final long a() {
                        try {
                            PushObserver pushObserver = this.f26459e.f26443t;
                            g source2 = this.f26461g;
                            int i12 = this.h;
                            ((PushObserver.Companion.PushObserverCancel) pushObserver).getClass();
                            Intrinsics.checkNotNullParameter(source2, "source");
                            source2.skip(i12);
                            this.f26459e.G.M(this.f26460f, ErrorCode.CANCEL);
                            synchronized (this.f26459e) {
                                this.f26459e.I.remove(Integer.valueOf(this.f26460f));
                            }
                            return -1L;
                        } catch (IOException unused) {
                            return -1L;
                        }
                    }
                }, 0L);
                return;
            }
            Http2Stream C = this.f26490b.C(i10);
            if (C == null) {
                this.f26490b.i0(i10, ErrorCode.PROTOCOL_ERROR);
                long j12 = i11;
                this.f26490b.e0(j12);
                source.skip(j12);
                return;
            }
            Intrinsics.checkNotNullParameter(source, "source");
            byte[] bArr = Util.f26162a;
            Http2Stream.FramingSource framingSource = C.f26518i;
            long j13 = i11;
            framingSource.getClass();
            Intrinsics.checkNotNullParameter(source, "source");
            while (true) {
                if (j13 <= 0) {
                    break;
                }
                synchronized (framingSource.f26533f) {
                    z12 = framingSource.f26529b;
                    if (framingSource.f26531d.f23741b + j13 > framingSource.f26528a) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    Unit unit = Unit.f21786a;
                }
                if (z13) {
                    source.skip(j13);
                    framingSource.f26533f.e(ErrorCode.FLOW_CONTROL_ERROR);
                    break;
                }
                if (z12) {
                    source.skip(j13);
                    break;
                }
                long N = source.N(framingSource.f26530c, j13);
                if (N != -1) {
                    j13 -= N;
                    Http2Stream http2Stream = framingSource.f26533f;
                    synchronized (http2Stream) {
                        if (framingSource.f26532e) {
                            g gVar2 = framingSource.f26530c;
                            j10 = gVar2.f23741b;
                            gVar2.M();
                        } else {
                            g gVar3 = framingSource.f26531d;
                            if (gVar3.f23741b == 0) {
                                z14 = true;
                            } else {
                                z14 = false;
                            }
                            gVar3.T(framingSource.f26530c);
                            if (z14) {
                                http2Stream.notifyAll();
                            }
                            j10 = 0;
                        }
                    }
                    if (j10 > 0) {
                        framingSource.a(j10);
                    }
                } else {
                    throw new EOFException();
                }
            }
            if (z10) {
                C.i(Util.f26163b, true);
            }
        }

        @Override // okhttp3.internal.http2.Http2Reader.Handler
        public final void m(@NotNull final Settings settings) {
            Intrinsics.checkNotNullParameter(settings, "settings");
            Http2Connection http2Connection = this.f26490b;
            TaskQueue taskQueue = http2Connection.f26440q;
            final String i10 = Intrinsics.i(" applyAndAckSettings", http2Connection.f26435d);
            taskQueue.c(new Task(i10) { // from class: okhttp3.internal.http2.Http2Connection$ReaderRunnable$settings$$inlined$execute$default$1

                /* renamed from: f, reason: collision with root package name */
                public final /* synthetic */ boolean f26457f = false;

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r2v1 */
                /* JADX WARN: Type inference failed for: r2v2, types: [T, okhttp3.internal.http2.Settings] */
                /* JADX WARN: Type inference failed for: r2v3 */
                @Override // okhttp3.internal.concurrent.Task
                public final long a() {
                    ?? r22;
                    long a10;
                    int i11;
                    Http2Stream[] http2StreamArr;
                    Http2Connection.ReaderRunnable readerRunnable = this;
                    boolean z10 = this.f26457f;
                    Settings settings2 = settings;
                    readerRunnable.getClass();
                    Intrinsics.checkNotNullParameter(settings2, "settings");
                    final y yVar = new y();
                    final Http2Connection http2Connection2 = readerRunnable.f26490b;
                    synchronized (http2Connection2.G) {
                        synchronized (http2Connection2) {
                            Settings settings3 = http2Connection2.A;
                            if (z10) {
                                r22 = settings2;
                            } else {
                                Settings settings4 = new Settings();
                                settings4.b(settings3);
                                settings4.b(settings2);
                                r22 = settings4;
                            }
                            yVar.f23716a = r22;
                            a10 = r22.a() - settings3.a();
                            i11 = 0;
                            if (a10 != 0 && !http2Connection2.f26434c.isEmpty()) {
                                Object[] array = http2Connection2.f26434c.values().toArray(new Http2Stream[0]);
                                if (array != null) {
                                    http2StreamArr = (Http2Stream[]) array;
                                    Settings settings5 = (Settings) yVar.f23716a;
                                    Intrinsics.checkNotNullParameter(settings5, "<set-?>");
                                    http2Connection2.A = settings5;
                                    http2Connection2.f26442s.c(new Task(Intrinsics.i(" onSettings", http2Connection2.f26435d)) { // from class: okhttp3.internal.http2.Http2Connection$ReaderRunnable$applyAndAckSettings$lambda-7$lambda-6$$inlined$execute$default$1
                                        /* JADX WARN: Multi-variable type inference failed */
                                        @Override // okhttp3.internal.concurrent.Task
                                        public final long a() {
                                            Http2Connection http2Connection3 = http2Connection2;
                                            http2Connection3.f26433b.a(http2Connection3, (Settings) yVar.f23716a);
                                            return -1L;
                                        }
                                    }, 0L);
                                    Unit unit = Unit.f21786a;
                                } else {
                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
                                }
                            }
                            http2StreamArr = null;
                            Settings settings52 = (Settings) yVar.f23716a;
                            Intrinsics.checkNotNullParameter(settings52, "<set-?>");
                            http2Connection2.A = settings52;
                            http2Connection2.f26442s.c(new Task(Intrinsics.i(" onSettings", http2Connection2.f26435d)) { // from class: okhttp3.internal.http2.Http2Connection$ReaderRunnable$applyAndAckSettings$lambda-7$lambda-6$$inlined$execute$default$1
                                /* JADX WARN: Multi-variable type inference failed */
                                @Override // okhttp3.internal.concurrent.Task
                                public final long a() {
                                    Http2Connection http2Connection3 = http2Connection2;
                                    http2Connection3.f26433b.a(http2Connection3, (Settings) yVar.f23716a);
                                    return -1L;
                                }
                            }, 0L);
                            Unit unit2 = Unit.f21786a;
                        }
                        try {
                            http2Connection2.G.a((Settings) yVar.f23716a);
                        } catch (IOException e10) {
                            http2Connection2.h(e10);
                        }
                        Unit unit3 = Unit.f21786a;
                    }
                    if (http2StreamArr != null) {
                        int length = http2StreamArr.length;
                        while (i11 < length) {
                            Http2Stream http2Stream = http2StreamArr[i11];
                            i11++;
                            synchronized (http2Stream) {
                                http2Stream.f26516f += a10;
                                if (a10 > 0) {
                                    http2Stream.notifyAll();
                                }
                                Unit unit4 = Unit.f21786a;
                            }
                        }
                        return -1L;
                    }
                    return -1L;
                }
            }, 0L);
        }

        @Override // okhttp3.internal.http2.Http2Reader.Handler
        public final void n(final int i10, @NotNull final ErrorCode errorCode) {
            boolean z10;
            Intrinsics.checkNotNullParameter(errorCode, "errorCode");
            final Http2Connection http2Connection = this.f26490b;
            http2Connection.getClass();
            if (i10 != 0 && (i10 & 1) == 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                Intrinsics.checkNotNullParameter(errorCode, "errorCode");
                final String str = http2Connection.f26435d + '[' + i10 + "] onReset";
                http2Connection.f26441r.c(new Task(str) { // from class: okhttp3.internal.http2.Http2Connection$pushResetLater$$inlined$execute$default$1
                    @Override // okhttp3.internal.concurrent.Task
                    public final long a() {
                        PushObserver pushObserver = http2Connection.f26443t;
                        ErrorCode errorCode2 = errorCode;
                        ((PushObserver.Companion.PushObserverCancel) pushObserver).getClass();
                        Intrinsics.checkNotNullParameter(errorCode2, "errorCode");
                        synchronized (http2Connection) {
                            http2Connection.I.remove(Integer.valueOf(i10));
                            Unit unit = Unit.f21786a;
                        }
                        return -1L;
                    }
                }, 0L);
                return;
            }
            Http2Stream M = http2Connection.M(i10);
            if (M != null) {
                synchronized (M) {
                    Intrinsics.checkNotNullParameter(errorCode, "errorCode");
                    if (M.f26522m == null) {
                        M.f26522m = errorCode;
                        M.notifyAll();
                    }
                }
            }
        }

        @Override // okhttp3.internal.http2.Http2Reader.Handler
        public final void o(final int i10, @NotNull final List requestHeaders, final boolean z10) {
            boolean z11;
            Intrinsics.checkNotNullParameter(requestHeaders, "headerBlock");
            this.f26490b.getClass();
            if (i10 != 0 && (i10 & 1) == 0) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (z11) {
                final Http2Connection http2Connection = this.f26490b;
                http2Connection.getClass();
                Intrinsics.checkNotNullParameter(requestHeaders, "requestHeaders");
                final String str = http2Connection.f26435d + '[' + i10 + "] onHeaders";
                http2Connection.f26441r.c(new Task(str, http2Connection, i10, requestHeaders, z10) { // from class: okhttp3.internal.http2.Http2Connection$pushHeadersLater$$inlined$execute$default$1

                    /* renamed from: e, reason: collision with root package name */
                    public final /* synthetic */ Http2Connection f26462e;

                    /* renamed from: f, reason: collision with root package name */
                    public final /* synthetic */ int f26463f;

                    /* renamed from: g, reason: collision with root package name */
                    public final /* synthetic */ List f26464g;

                    @Override // okhttp3.internal.concurrent.Task
                    public final long a() {
                        PushObserver pushObserver = this.f26462e.f26443t;
                        List responseHeaders = this.f26464g;
                        ((PushObserver.Companion.PushObserverCancel) pushObserver).getClass();
                        Intrinsics.checkNotNullParameter(responseHeaders, "responseHeaders");
                        try {
                            this.f26462e.G.M(this.f26463f, ErrorCode.CANCEL);
                            synchronized (this.f26462e) {
                                this.f26462e.I.remove(Integer.valueOf(this.f26463f));
                            }
                            return -1L;
                        } catch (IOException unused) {
                            return -1L;
                        }
                    }
                }, 0L);
                return;
            }
            final Http2Connection http2Connection2 = this.f26490b;
            synchronized (http2Connection2) {
                Http2Stream C = http2Connection2.C(i10);
                if (C == null) {
                    if (http2Connection2.f26438i) {
                        return;
                    }
                    if (i10 <= http2Connection2.f26436e) {
                        return;
                    }
                    if (i10 % 2 == http2Connection2.f26437f % 2) {
                        return;
                    }
                    final Http2Stream http2Stream = new Http2Stream(i10, http2Connection2, false, z10, Util.v(requestHeaders));
                    http2Connection2.f26436e = i10;
                    http2Connection2.f26434c.put(Integer.valueOf(i10), http2Stream);
                    TaskQueue f10 = http2Connection2.f26439p.f();
                    final String str2 = http2Connection2.f26435d + '[' + i10 + "] onStream";
                    f10.c(new Task(str2) { // from class: okhttp3.internal.http2.Http2Connection$ReaderRunnable$headers$lambda-2$$inlined$execute$default$1
                        @Override // okhttp3.internal.concurrent.Task
                        public final long a() {
                            try {
                                http2Connection2.f26433b.b(http2Stream);
                                return -1L;
                            } catch (IOException e10) {
                                Platform.f26585a.getClass();
                                Platform platform = Platform.f26586b;
                                String i11 = Intrinsics.i(http2Connection2.f26435d, "Http2Connection.Listener failure for ");
                                platform.getClass();
                                Platform.i(4, i11, e10);
                                try {
                                    http2Stream.c(ErrorCode.PROTOCOL_ERROR, e10);
                                    return -1L;
                                } catch (IOException unused) {
                                    return -1L;
                                }
                            }
                        }
                    }, 0L);
                    return;
                }
                Unit unit = Unit.f21786a;
                C.i(Util.v(requestHeaders), z10);
            }
        }

        @Override // okhttp3.internal.http2.Http2Reader.Handler
        public final void p(int i10, @NotNull ErrorCode errorCode, @NotNull k debugData) {
            int i11;
            Object[] array;
            Intrinsics.checkNotNullParameter(errorCode, "errorCode");
            Intrinsics.checkNotNullParameter(debugData, "debugData");
            debugData.i();
            Http2Connection http2Connection = this.f26490b;
            synchronized (http2Connection) {
                i11 = 0;
                array = http2Connection.f26434c.values().toArray(new Http2Stream[0]);
                if (array != null) {
                    http2Connection.f26438i = true;
                    Unit unit = Unit.f21786a;
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
                }
            }
            Http2Stream[] http2StreamArr = (Http2Stream[]) array;
            int length = http2StreamArr.length;
            while (i11 < length) {
                Http2Stream http2Stream = http2StreamArr[i11];
                i11++;
                if (http2Stream.f26511a > i10 && http2Stream.g()) {
                    ErrorCode errorCode2 = ErrorCode.REFUSED_STREAM;
                    synchronized (http2Stream) {
                        Intrinsics.checkNotNullParameter(errorCode2, "errorCode");
                        if (http2Stream.f26522m == null) {
                            http2Stream.f26522m = errorCode2;
                            http2Stream.notifyAll();
                        }
                    }
                    this.f26490b.M(http2Stream.f26511a);
                }
            }
        }

        @Override // okhttp3.internal.http2.Http2Reader.Handler
        public final void i() {
        }

        @Override // okhttp3.internal.http2.Http2Reader.Handler
        public final void l() {
        }
    }
}
