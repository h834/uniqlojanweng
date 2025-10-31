package okhttp3.internal.connection;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.net.Socket;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import mt.c;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Dispatcher;
import okhttp3.EventListener;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.internal.Util;
import okhttp3.internal.cache.CacheInterceptor;
import okhttp3.internal.concurrent.TaskQueue;
import okhttp3.internal.http.BridgeInterceptor;
import okhttp3.internal.http.CallServerInterceptor;
import okhttp3.internal.http.RealInterceptorChain;
import okhttp3.internal.http.RetryAndFollowUpInterceptor;
import okhttp3.internal.platform.Platform;
import org.jetbrains.annotations.NotNull;
import ug.g;
import yr.a;
import zr.u;

/* compiled from: RealCall.kt */
@Metadata
/* loaded from: classes2.dex */
public final class RealCall implements Call {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final OkHttpClient f26290a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final Request f26291b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f26292c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final RealConnectionPool f26293d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final EventListener f26294e;

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public final RealCall$timeout$1 f26295f;

    /* renamed from: i, reason: collision with root package name */
    @NotNull
    public final AtomicBoolean f26296i;

    /* renamed from: p, reason: collision with root package name */
    public Object f26297p;

    /* renamed from: q, reason: collision with root package name */
    public ExchangeFinder f26298q;

    /* renamed from: r, reason: collision with root package name */
    public RealConnection f26299r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f26300s;

    /* renamed from: t, reason: collision with root package name */
    public Exchange f26301t;
    public boolean u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f26302v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f26303w;

    /* renamed from: x, reason: collision with root package name */
    public volatile boolean f26304x;

    /* renamed from: y, reason: collision with root package name */
    public volatile Exchange f26305y;

    /* renamed from: z, reason: collision with root package name */
    public volatile RealConnection f26306z;

    /* compiled from: RealCall.kt */
    @Metadata
    /* loaded from: classes2.dex */
    public final class AsyncCall implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        @NotNull
        public final Callback f26307a;

        /* renamed from: b, reason: collision with root package name */
        @NotNull
        public volatile AtomicInteger f26308b;

        /* renamed from: c, reason: collision with root package name */
        public final /* synthetic */ RealCall f26309c;

        public AsyncCall(@NotNull RealCall this$0, g responseCallback) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(responseCallback, "responseCallback");
            this.f26309c = this$0;
            this.f26307a = responseCallback;
            this.f26308b = new AtomicInteger(0);
        }

        @Override // java.lang.Runnable
        public final void run() {
            HttpUrl.Builder builder;
            OkHttpClient okHttpClient;
            HttpUrl httpUrl = this.f26309c.f26291b.f26109a;
            httpUrl.getClass();
            Intrinsics.checkNotNullParameter("/...", "link");
            try {
                builder = new HttpUrl.Builder();
                builder.f("/...", httpUrl);
            } catch (IllegalArgumentException unused) {
                builder = null;
            }
            Intrinsics.c(builder);
            Intrinsics.checkNotNullParameter("", "username");
            HttpUrl.Companion companion = HttpUrl.f26028k;
            String a10 = HttpUrl.Companion.a(companion, "", 0, 0, " \"':;<=>@[]^`{}|/\\?#", false, false, false, false, null, 251);
            Intrinsics.checkNotNullParameter(a10, "<set-?>");
            builder.f26041b = a10;
            Intrinsics.checkNotNullParameter("", "password");
            String a11 = HttpUrl.Companion.a(companion, "", 0, 0, " \"':;<=>@[]^`{}|/\\?#", false, false, false, false, null, 251);
            Intrinsics.checkNotNullParameter(a11, "<set-?>");
            builder.f26042c = a11;
            String i10 = Intrinsics.i(builder.c().f26037i, "OkHttp ");
            RealCall realCall = this.f26309c;
            Thread currentThread = Thread.currentThread();
            String name = currentThread.getName();
            currentThread.setName(i10);
            try {
                realCall.f26295f.h();
                boolean z10 = false;
                try {
                    try {
                        z10 = true;
                        this.f26307a.a(realCall, realCall.f());
                        okHttpClient = realCall.f26290a;
                    } catch (Throwable th2) {
                        realCall.f26290a.f26068a.a(this);
                        throw th2;
                    }
                } catch (IOException e10) {
                    if (z10) {
                        Platform.f26585a.getClass();
                        Platform platform = Platform.f26586b;
                        String i11 = Intrinsics.i(RealCall.b(realCall), "Callback failure for ");
                        platform.getClass();
                        Platform.i(4, i11, e10);
                    } else {
                        this.f26307a.b(realCall, e10);
                    }
                    okHttpClient = realCall.f26290a;
                } catch (Throwable th3) {
                    realCall.cancel();
                    if (!z10) {
                        IOException iOException = new IOException(Intrinsics.i(th3, "canceled due to "));
                        a.a(iOException, th3);
                        this.f26307a.b(realCall, iOException);
                    }
                    throw th3;
                }
                okHttpClient.f26068a.a(this);
            } finally {
                currentThread.setName(name);
            }
        }
    }

    /* compiled from: RealCall.kt */
    @Metadata
    /* loaded from: classes2.dex */
    public static final class CallReference extends WeakReference<RealCall> {

        /* renamed from: a, reason: collision with root package name */
        public final Object f26310a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CallReference(@NotNull RealCall referent, Object obj) {
            super(referent);
            Intrinsics.checkNotNullParameter(referent, "referent");
            this.f26310a = obj;
        }
    }

    /* JADX WARN: Type inference failed for: r4v5, types: [mt.e0, okhttp3.internal.connection.RealCall$timeout$1] */
    public RealCall(@NotNull OkHttpClient client, @NotNull Request originalRequest, boolean z10) {
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(originalRequest, "originalRequest");
        this.f26290a = client;
        this.f26291b = originalRequest;
        this.f26292c = z10;
        this.f26293d = client.f26069b.f25975a;
        this.f26294e = client.f26072e.c(this);
        ?? r42 = new c() { // from class: okhttp3.internal.connection.RealCall$timeout$1
            @Override // mt.c
            public final void k() {
                RealCall.this.cancel();
            }
        };
        r42.g(client.F, TimeUnit.MILLISECONDS);
        this.f26295f = r42;
        this.f26296i = new AtomicBoolean();
        this.f26303w = true;
    }

    public static final String b(RealCall realCall) {
        String str;
        String str2;
        HttpUrl.Builder builder;
        StringBuilder sb2 = new StringBuilder();
        if (realCall.f26304x) {
            str = "canceled ";
        } else {
            str = "";
        }
        sb2.append(str);
        if (realCall.f26292c) {
            str2 = "web socket";
        } else {
            str2 = "call";
        }
        sb2.append(str2);
        sb2.append(" to ");
        HttpUrl httpUrl = realCall.f26291b.f26109a;
        httpUrl.getClass();
        Intrinsics.checkNotNullParameter("/...", "link");
        try {
            builder = new HttpUrl.Builder();
            builder.f("/...", httpUrl);
        } catch (IllegalArgumentException unused) {
            builder = null;
        }
        Intrinsics.c(builder);
        Intrinsics.checkNotNullParameter("", "username");
        HttpUrl.Companion companion = HttpUrl.f26028k;
        String a10 = HttpUrl.Companion.a(companion, "", 0, 0, " \"':;<=>@[]^`{}|/\\?#", false, false, false, false, null, 251);
        Intrinsics.checkNotNullParameter(a10, "<set-?>");
        builder.f26041b = a10;
        Intrinsics.checkNotNullParameter("", "password");
        String a11 = HttpUrl.Companion.a(companion, "", 0, 0, " \"':;<=>@[]^`{}|/\\?#", false, false, false, false, null, 251);
        Intrinsics.checkNotNullParameter(a11, "<set-?>");
        builder.f26042c = a11;
        sb2.append(builder.c().f26037i);
        return sb2.toString();
    }

    @Override // okhttp3.Call
    @NotNull
    public final Request a() {
        return this.f26291b;
    }

    public final void c(@NotNull RealConnection connection) {
        boolean z10;
        Intrinsics.checkNotNullParameter(connection, "connection");
        byte[] bArr = Util.f26162a;
        if (this.f26299r == null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            this.f26299r = connection;
            connection.f26325p.add(new CallReference(this, this.f26297p));
            return;
        }
        throw new IllegalStateException("Check failed.".toString());
    }

    @Override // okhttp3.Call
    public final void cancel() {
        Socket socket;
        if (this.f26304x) {
            return;
        }
        this.f26304x = true;
        Exchange exchange = this.f26305y;
        if (exchange != null) {
            exchange.f26267d.cancel();
        }
        RealConnection realConnection = this.f26306z;
        if (realConnection != null && (socket = realConnection.f26313c) != null) {
            Util.d(socket);
        }
        this.f26294e.g(this);
    }

    public final Object clone() {
        return new RealCall(this.f26290a, this.f26291b, this.f26292c);
    }

    public final <E extends IOException> E d(E e10) {
        E e11;
        Socket j10;
        boolean z10;
        byte[] bArr = Util.f26162a;
        RealConnection realConnection = this.f26299r;
        if (realConnection != null) {
            synchronized (realConnection) {
                j10 = j();
            }
            if (this.f26299r == null) {
                if (j10 != null) {
                    Util.d(j10);
                }
                this.f26294e.l(this, realConnection);
            } else {
                if (j10 == null) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (!z10) {
                    throw new IllegalStateException("Check failed.".toString());
                }
            }
        }
        if (this.f26300s || !i()) {
            e11 = e10;
        } else {
            e11 = new InterruptedIOException("timeout");
            if (e10 != null) {
                e11.initCause(e10);
            }
        }
        if (e10 != null) {
            EventListener eventListener = this.f26294e;
            Intrinsics.c(e11);
            eventListener.e(this, e11);
        } else {
            this.f26294e.d(this);
        }
        return e11;
    }

    @Override // okhttp3.Call
    public final void d0(@NotNull g responseCallback) {
        AsyncCall other;
        Intrinsics.checkNotNullParameter(responseCallback, "responseCallback");
        if (this.f26296i.compareAndSet(false, true)) {
            Platform.f26585a.getClass();
            this.f26297p = Platform.f26586b.g();
            this.f26294e.f(this);
            Dispatcher dispatcher = this.f26290a.f26068a;
            AsyncCall call = new AsyncCall(this, responseCallback);
            dispatcher.getClass();
            Intrinsics.checkNotNullParameter(call, "call");
            synchronized (dispatcher) {
                dispatcher.f26005d.add(call);
                RealCall realCall = call.f26309c;
                if (!realCall.f26292c) {
                    String str = realCall.f26291b.f26109a.f26033d;
                    Iterator<AsyncCall> it = dispatcher.f26006e.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            other = it.next();
                            if (Intrinsics.a(other.f26309c.f26291b.f26109a.f26033d, str)) {
                                break;
                            }
                        } else {
                            Iterator<AsyncCall> it2 = dispatcher.f26005d.iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    other = it2.next();
                                    if (Intrinsics.a(other.f26309c.f26291b.f26109a.f26033d, str)) {
                                        break;
                                    }
                                } else {
                                    other = null;
                                    break;
                                }
                            }
                        }
                    }
                    if (other != null) {
                        Intrinsics.checkNotNullParameter(other, "other");
                        call.f26308b = other.f26308b;
                    }
                }
                Unit unit = Unit.f21786a;
            }
            dispatcher.b();
            return;
        }
        throw new IllegalStateException("Already Executed".toString());
    }

    public final void e(boolean z10) {
        Exchange exchange;
        synchronized (this) {
            if (this.f26303w) {
                Unit unit = Unit.f21786a;
            } else {
                throw new IllegalStateException("released".toString());
            }
        }
        if (z10 && (exchange = this.f26305y) != null) {
            exchange.f26267d.cancel();
            exchange.f26264a.g(exchange, true, true, null);
        }
        this.f26301t = null;
    }

    @Override // okhttp3.Call
    @NotNull
    public final Response execute() {
        if (this.f26296i.compareAndSet(false, true)) {
            h();
            Platform.f26585a.getClass();
            this.f26297p = Platform.f26586b.g();
            this.f26294e.f(this);
            try {
                Dispatcher dispatcher = this.f26290a.f26068a;
                synchronized (dispatcher) {
                    Intrinsics.checkNotNullParameter(this, "call");
                    dispatcher.f26007f.add(this);
                }
                Response f10 = f();
                Dispatcher dispatcher2 = this.f26290a.f26068a;
                dispatcher2.getClass();
                Intrinsics.checkNotNullParameter(this, "call");
                ArrayDeque<RealCall> arrayDeque = dispatcher2.f26007f;
                synchronized (dispatcher2) {
                    if (arrayDeque.remove(this)) {
                        synchronized (dispatcher2) {
                        }
                        dispatcher2.b();
                        return f10;
                    }
                    throw new AssertionError("Call wasn't in-flight!");
                }
                Unit unit = Unit.f21786a;
                dispatcher2.b();
                return f10;
            } catch (Throwable th2) {
                Dispatcher dispatcher3 = this.f26290a.f26068a;
                dispatcher3.getClass();
                Intrinsics.checkNotNullParameter(this, "call");
                ArrayDeque<RealCall> arrayDeque2 = dispatcher3.f26007f;
                synchronized (dispatcher3) {
                    if (arrayDeque2.remove(this)) {
                        synchronized (dispatcher3) {
                            Unit unit2 = Unit.f21786a;
                            dispatcher3.b();
                            throw th2;
                        }
                    }
                    throw new AssertionError("Call wasn't in-flight!");
                }
            }
        }
        throw new IllegalStateException("Already Executed".toString());
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0090  */
    @NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Response f() {
        boolean z10;
        ArrayList arrayList = new ArrayList();
        u.l(this.f26290a.f26070c, arrayList);
        arrayList.add(new RetryAndFollowUpInterceptor(this.f26290a));
        arrayList.add(new BridgeInterceptor(this.f26290a.f26077r));
        arrayList.add(new CacheInterceptor(this.f26290a.f26078s));
        arrayList.add(ConnectInterceptor.f26259a);
        if (!this.f26292c) {
            u.l(this.f26290a.f26071d, arrayList);
        }
        arrayList.add(new CallServerInterceptor(this.f26292c));
        Request request = this.f26291b;
        OkHttpClient okHttpClient = this.f26290a;
        try {
            Response b9 = new RealInterceptorChain(this, arrayList, 0, null, request, okHttpClient.G, okHttpClient.H, okHttpClient.I).b(this.f26291b);
            if (!this.f26304x) {
                i(null);
                return b9;
            }
            Util.c(b9);
            throw new IOException("Canceled");
        } catch (IOException e10) {
            try {
                IOException i10 = i(e10);
                if (i10 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Throwable");
                }
                throw i10;
            } catch (Throwable th2) {
                th = th2;
                z10 = true;
                if (!z10) {
                    i(null);
                }
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            z10 = false;
            if (!z10) {
            }
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0022 A[Catch: all -> 0x0018, TryCatch #1 {all -> 0x0018, blocks: (B:50:0x0013, B:12:0x0022, B:14:0x0026, B:15:0x0028, B:17:0x002c, B:21:0x0035, B:23:0x0039, B:27:0x0042, B:9:0x001c), top: B:49:0x0013 }] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0026 A[Catch: all -> 0x0018, TryCatch #1 {all -> 0x0018, blocks: (B:50:0x0013, B:12:0x0022, B:14:0x0026, B:15:0x0028, B:17:0x002c, B:21:0x0035, B:23:0x0039, B:27:0x0042, B:9:0x001c), top: B:49:0x0013 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final <E extends IOException> E g(@NotNull Exchange exchange, boolean z10, boolean z11, E e10) {
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        Intrinsics.checkNotNullParameter(exchange, "exchange");
        if (!Intrinsics.a(exchange, this.f26305y)) {
            return e10;
        }
        synchronized (this) {
            z12 = false;
            if (z10) {
                try {
                    if (!this.u) {
                    }
                    if (z10) {
                        this.u = false;
                    }
                    if (z11) {
                        this.f26302v = false;
                    }
                    z14 = this.u;
                    if (z14 && !this.f26302v) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    if (!z14 && !this.f26302v && !this.f26303w) {
                        z12 = true;
                    }
                    z13 = z12;
                    z12 = z15;
                    Unit unit = Unit.f21786a;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            if (!z11 || !this.f26302v) {
                z13 = false;
                Unit unit2 = Unit.f21786a;
            }
            if (z10) {
            }
            if (z11) {
            }
            z14 = this.u;
            if (z14) {
            }
            z15 = false;
            if (!z14) {
                z12 = true;
            }
            z13 = z12;
            z12 = z15;
            Unit unit22 = Unit.f21786a;
        }
        if (z12) {
            this.f26305y = null;
            RealConnection realConnection = this.f26299r;
            if (realConnection != null) {
                synchronized (realConnection) {
                    realConnection.f26322m++;
                }
            }
        }
        if (z13) {
            return (E) d(e10);
        }
        return e10;
    }

    @Override // okhttp3.Call
    public final boolean h() {
        return this.f26304x;
    }

    public final IOException i(IOException iOException) {
        boolean z10;
        synchronized (this) {
            z10 = false;
            if (this.f26303w) {
                this.f26303w = false;
                if (!this.u && !this.f26302v) {
                    z10 = true;
                }
            }
            Unit unit = Unit.f21786a;
        }
        if (z10) {
            return d(iOException);
        }
        return iOException;
    }

    public final Socket j() {
        boolean z10;
        RealConnection connection = this.f26299r;
        Intrinsics.c(connection);
        byte[] bArr = Util.f26162a;
        ArrayList arrayList = connection.f26325p;
        Iterator it = arrayList.iterator();
        boolean z11 = false;
        int i10 = 0;
        while (true) {
            if (it.hasNext()) {
                if (Intrinsics.a(((Reference) it.next()).get(), this)) {
                    break;
                }
                i10++;
            } else {
                i10 = -1;
                break;
            }
        }
        if (i10 != -1) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            arrayList.remove(i10);
            this.f26299r = null;
            if (arrayList.isEmpty()) {
                connection.f26326q = System.nanoTime();
                RealConnectionPool realConnectionPool = this.f26293d;
                realConnectionPool.getClass();
                Intrinsics.checkNotNullParameter(connection, "connection");
                byte[] bArr2 = Util.f26162a;
                boolean z12 = connection.f26319j;
                TaskQueue taskQueue = realConnectionPool.f26334c;
                if (!z12 && realConnectionPool.f26332a != 0) {
                    taskQueue.c(realConnectionPool.f26335d, 0L);
                } else {
                    connection.f26319j = true;
                    ConcurrentLinkedQueue<RealConnection> concurrentLinkedQueue = realConnectionPool.f26336e;
                    concurrentLinkedQueue.remove(connection);
                    if (concurrentLinkedQueue.isEmpty()) {
                        taskQueue.a();
                    }
                    z11 = true;
                }
                if (z11) {
                    Socket socket = connection.f26314d;
                    Intrinsics.c(socket);
                    return socket;
                }
            }
            return null;
        }
        throw new IllegalStateException("Check failed.".toString());
    }
}
