package okhttp3.internal.connection;

import java.io.IOException;
import java.net.ProtocolException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import mt.b0;
import mt.d0;
import mt.g;
import mt.m;
import mt.n;
import okhttp3.EventListener;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.internal.http.ExchangeCodec;
import okhttp3.internal.http2.ConnectionShutdownException;
import okhttp3.internal.http2.ErrorCode;
import okhttp3.internal.http2.StreamResetException;
import org.jetbrains.annotations.NotNull;

/* compiled from: Exchange.kt */
@Metadata
/* loaded from: classes2.dex */
public final class Exchange {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final RealCall f26264a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final EventListener f26265b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final ExchangeFinder f26266c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final ExchangeCodec f26267d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f26268e;

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public final RealConnection f26269f;

    /* compiled from: Exchange.kt */
    @Metadata
    /* loaded from: classes2.dex */
    public final class RequestBodySink extends m {

        /* renamed from: b, reason: collision with root package name */
        public final long f26270b;

        /* renamed from: c, reason: collision with root package name */
        public boolean f26271c;

        /* renamed from: d, reason: collision with root package name */
        public long f26272d;

        /* renamed from: e, reason: collision with root package name */
        public boolean f26273e;

        /* renamed from: f, reason: collision with root package name */
        public final /* synthetic */ Exchange f26274f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RequestBodySink(@NotNull Exchange this$0, b0 delegate, long j10) {
            super(delegate);
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(delegate, "delegate");
            this.f26274f = this$0;
            this.f26270b = j10;
        }

        @Override // mt.m, mt.b0
        public final void A(@NotNull g source, long j10) {
            Intrinsics.checkNotNullParameter(source, "source");
            if (!this.f26273e) {
                long j11 = this.f26270b;
                if (j11 != -1 && this.f26272d + j10 > j11) {
                    throw new ProtocolException("expected " + j11 + " bytes but received " + (this.f26272d + j10));
                }
                try {
                    super.A(source, j10);
                    this.f26272d += j10;
                    return;
                } catch (IOException e10) {
                    throw a(e10);
                }
            }
            throw new IllegalStateException("closed".toString());
        }

        public final <E extends IOException> E a(E e10) {
            if (this.f26271c) {
                return e10;
            }
            this.f26271c = true;
            return (E) this.f26274f.a(this.f26272d, false, true, e10);
        }

        @Override // mt.m, mt.b0, java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            if (this.f26273e) {
                return;
            }
            this.f26273e = true;
            long j10 = this.f26270b;
            if (j10 != -1 && this.f26272d != j10) {
                throw new ProtocolException("unexpected end of stream");
            }
            try {
                super.close();
                a(null);
            } catch (IOException e10) {
                throw a(e10);
            }
        }

        @Override // mt.m, mt.b0, java.io.Flushable
        public final void flush() {
            try {
                super.flush();
            } catch (IOException e10) {
                throw a(e10);
            }
        }
    }

    /* compiled from: Exchange.kt */
    @Metadata
    /* loaded from: classes2.dex */
    public final class ResponseBodySource extends n {

        /* renamed from: b, reason: collision with root package name */
        public final long f26275b;

        /* renamed from: c, reason: collision with root package name */
        public long f26276c;

        /* renamed from: d, reason: collision with root package name */
        public boolean f26277d;

        /* renamed from: e, reason: collision with root package name */
        public boolean f26278e;

        /* renamed from: f, reason: collision with root package name */
        public boolean f26279f;

        /* renamed from: i, reason: collision with root package name */
        public final /* synthetic */ Exchange f26280i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ResponseBodySource(@NotNull Exchange this$0, d0 delegate, long j10) {
            super(delegate);
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(delegate, "delegate");
            this.f26280i = this$0;
            this.f26275b = j10;
            this.f26277d = true;
            if (j10 == 0) {
                a(null);
            }
        }

        @Override // mt.n, mt.d0
        public final long N(@NotNull g sink, long j10) {
            Intrinsics.checkNotNullParameter(sink, "sink");
            if (!this.f26279f) {
                try {
                    long N = this.f23750a.N(sink, j10);
                    if (this.f26277d) {
                        this.f26277d = false;
                        Exchange exchange = this.f26280i;
                        exchange.f26265b.w(exchange.f26264a);
                    }
                    if (N == -1) {
                        a(null);
                        return -1L;
                    }
                    long j11 = this.f26276c + N;
                    long j12 = this.f26275b;
                    if (j12 != -1 && j11 > j12) {
                        throw new ProtocolException("expected " + j12 + " bytes but received " + j11);
                    }
                    this.f26276c = j11;
                    if (j11 == j12) {
                        a(null);
                    }
                    return N;
                } catch (IOException e10) {
                    throw a(e10);
                }
            }
            throw new IllegalStateException("closed".toString());
        }

        public final <E extends IOException> E a(E e10) {
            if (this.f26278e) {
                return e10;
            }
            this.f26278e = true;
            if (e10 == null && this.f26277d) {
                this.f26277d = false;
                Exchange exchange = this.f26280i;
                exchange.f26265b.w(exchange.f26264a);
            }
            return (E) this.f26280i.a(this.f26276c, true, false, e10);
        }

        @Override // mt.n, mt.d0, java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            if (this.f26279f) {
                return;
            }
            this.f26279f = true;
            try {
                super.close();
                a(null);
            } catch (IOException e10) {
                throw a(e10);
            }
        }
    }

    public Exchange(@NotNull RealCall call, @NotNull EventListener eventListener, @NotNull ExchangeFinder finder, @NotNull ExchangeCodec codec) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(eventListener, "eventListener");
        Intrinsics.checkNotNullParameter(finder, "finder");
        Intrinsics.checkNotNullParameter(codec, "codec");
        this.f26264a = call;
        this.f26265b = eventListener;
        this.f26266c = finder;
        this.f26267d = codec;
        this.f26269f = codec.e();
    }

    public final <E extends IOException> E a(long j10, boolean z10, boolean z11, E e10) {
        if (e10 != null) {
            d(e10);
        }
        EventListener eventListener = this.f26265b;
        RealCall realCall = this.f26264a;
        if (z11) {
            if (e10 != null) {
                eventListener.s(realCall, e10);
            } else {
                eventListener.q(realCall, j10);
            }
        }
        if (z10) {
            if (e10 != null) {
                eventListener.x(realCall, e10);
            } else {
                eventListener.v(realCall, j10);
            }
        }
        return (E) realCall.g(this, z11, z10, e10);
    }

    @NotNull
    public final b0 b(@NotNull Request request) {
        Intrinsics.checkNotNullParameter(request, "request");
        this.f26268e = false;
        RequestBody requestBody = request.f26112d;
        Intrinsics.c(requestBody);
        long a10 = requestBody.a();
        this.f26265b.r(this.f26264a);
        return new RequestBodySink(this, this.f26267d.h(request, a10), a10);
    }

    public final Response.Builder c(boolean z10) {
        try {
            Response.Builder d5 = this.f26267d.d(z10);
            if (d5 != null) {
                Intrinsics.checkNotNullParameter(this, "deferredTrailers");
                d5.f26151m = this;
            }
            return d5;
        } catch (IOException e10) {
            this.f26265b.x(this.f26264a, e10);
            d(e10);
            throw e10;
        }
    }

    public final void d(IOException iOException) {
        boolean z10;
        this.f26266c.c(iOException);
        RealConnection e10 = this.f26267d.e();
        RealCall call = this.f26264a;
        synchronized (e10) {
            Intrinsics.checkNotNullParameter(call, "call");
            if (iOException instanceof StreamResetException) {
                if (((StreamResetException) iOException).f26553a == ErrorCode.REFUSED_STREAM) {
                    int i10 = e10.f26323n + 1;
                    e10.f26323n = i10;
                    if (i10 > 1) {
                        e10.f26319j = true;
                        e10.f26321l++;
                    }
                } else if (((StreamResetException) iOException).f26553a != ErrorCode.CANCEL || !call.f26304x) {
                    e10.f26319j = true;
                    e10.f26321l++;
                }
            } else {
                if (e10.f26317g != null) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (!z10 || (iOException instanceof ConnectionShutdownException)) {
                    e10.f26319j = true;
                    if (e10.f26322m == 0) {
                        RealConnection.d(call.f26290a, e10.f26312b, iOException);
                        e10.f26321l++;
                    }
                }
            }
        }
    }
}
