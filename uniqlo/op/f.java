package op;

import aj.t;
import com.google.android.gms.common.api.a;
import io.grpc.okhttp.internal.b;
import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.security.GeneralSecurityException;
import java.util.Collection;
import java.util.Collections;
import java.util.EnumSet;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.logging.Logger;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;
import mp.q0;
import np.c1;
import np.c2;
import np.g3;
import np.h;
import np.v;
import np.v0;
import np.v1;
import np.w2;
import np.x;
import np.y2;

/* compiled from: OkHttpChannelBuilder.java */
/* loaded from: classes2.dex */
public final class f extends io.grpc.e<f> {

    /* renamed from: m, reason: collision with root package name */
    public static final io.grpc.okhttp.internal.b f26778m;

    /* renamed from: n, reason: collision with root package name */
    public static final y2 f26779n;

    /* renamed from: a, reason: collision with root package name */
    public final v1 f26780a;

    /* renamed from: e, reason: collision with root package name */
    public SSLSocketFactory f26784e;

    /* renamed from: b, reason: collision with root package name */
    public final g3.a f26781b = g3.f24894c;

    /* renamed from: c, reason: collision with root package name */
    public final y2 f26782c = f26779n;

    /* renamed from: d, reason: collision with root package name */
    public final y2 f26783d = new y2(v0.f25298q);

    /* renamed from: f, reason: collision with root package name */
    public final io.grpc.okhttp.internal.b f26785f = f26778m;

    /* renamed from: g, reason: collision with root package name */
    public final c f26786g = c.TLS;
    public final long h = Long.MAX_VALUE;

    /* renamed from: i, reason: collision with root package name */
    public final long f26787i = v0.f25293l;

    /* renamed from: j, reason: collision with root package name */
    public final int f26788j = 65535;

    /* renamed from: k, reason: collision with root package name */
    public final int f26789k = 4194304;

    /* renamed from: l, reason: collision with root package name */
    public final int f26790l = a.e.API_PRIORITY_OTHER;

    /* compiled from: OkHttpChannelBuilder.java */
    /* loaded from: classes2.dex */
    public class a implements w2.c<Executor> {
        @Override // np.w2.c
        public final void b(Executor executor) {
            ((ExecutorService) executor).shutdown();
        }

        @Override // np.w2.c
        public final Executor create() {
            return Executors.newCachedThreadPool(v0.d("grpc-okhttp-%d"));
        }
    }

    /* compiled from: OkHttpChannelBuilder.java */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class b {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f26791a;

        /* renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f26792b;

        static {
            int[] iArr = new int[c.values().length];
            f26792b = iArr;
            try {
                iArr[c.PLAINTEXT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f26792b[c.TLS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[op.e.values().length];
            f26791a = iArr2;
            try {
                iArr2[op.e.TLS.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f26791a[op.e.PLAINTEXT.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* compiled from: OkHttpChannelBuilder.java */
    /* loaded from: classes2.dex */
    public enum c {
        TLS,
        PLAINTEXT
    }

    /* compiled from: OkHttpChannelBuilder.java */
    /* loaded from: classes2.dex */
    public final class d implements v1.a {
        public d() {
        }

        @Override // np.v1.a
        public final int a() {
            f fVar = f.this;
            fVar.getClass();
            int[] iArr = b.f26792b;
            c cVar = fVar.f26786g;
            int i10 = iArr[cVar.ordinal()];
            if (i10 != 1) {
                if (i10 == 2) {
                    return 443;
                }
                throw new AssertionError(cVar + " not handled");
            }
            return 80;
        }
    }

    /* compiled from: OkHttpChannelBuilder.java */
    /* loaded from: classes2.dex */
    public final class e implements v1.b {
        public e() {
        }

        @Override // np.v1.b
        public final C0352f a() {
            boolean z10;
            SSLSocketFactory sSLSocketFactory;
            f fVar = f.this;
            if (fVar.h != Long.MAX_VALUE) {
                z10 = true;
            } else {
                z10 = false;
            }
            y2 y2Var = fVar.f26782c;
            y2 y2Var2 = fVar.f26783d;
            int[] iArr = b.f26792b;
            c cVar = fVar.f26786g;
            int i10 = iArr[cVar.ordinal()];
            if (i10 != 1) {
                if (i10 == 2) {
                    try {
                        if (fVar.f26784e == null) {
                            fVar.f26784e = SSLContext.getInstance("Default", io.grpc.okhttp.internal.i.f17280d.f17281a).getSocketFactory();
                        }
                        sSLSocketFactory = fVar.f26784e;
                    } catch (GeneralSecurityException e10) {
                        throw new RuntimeException("TLS Provider failure", e10);
                    }
                } else {
                    throw new RuntimeException("Unknown negotiation type: " + cVar);
                }
            } else {
                sSLSocketFactory = null;
            }
            return new C0352f(y2Var, y2Var2, sSLSocketFactory, fVar.f26785f, fVar.f26789k, z10, fVar.h, fVar.f26787i, fVar.f26788j, fVar.f26790l, fVar.f26781b);
        }
    }

    /* compiled from: OkHttpChannelBuilder.java */
    /* renamed from: op.f$f, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0352f implements v {

        /* renamed from: a, reason: collision with root package name */
        public final c2<Executor> f26795a;

        /* renamed from: b, reason: collision with root package name */
        public final Executor f26796b;

        /* renamed from: c, reason: collision with root package name */
        public final c2<ScheduledExecutorService> f26797c;

        /* renamed from: d, reason: collision with root package name */
        public final ScheduledExecutorService f26798d;

        /* renamed from: e, reason: collision with root package name */
        public final g3.a f26799e;

        /* renamed from: i, reason: collision with root package name */
        public final SSLSocketFactory f26801i;

        /* renamed from: q, reason: collision with root package name */
        public final io.grpc.okhttp.internal.b f26803q;

        /* renamed from: r, reason: collision with root package name */
        public final int f26804r;

        /* renamed from: s, reason: collision with root package name */
        public final boolean f26805s;

        /* renamed from: t, reason: collision with root package name */
        public final np.h f26806t;
        public final long u;

        /* renamed from: v, reason: collision with root package name */
        public final int f26807v;

        /* renamed from: x, reason: collision with root package name */
        public final int f26809x;

        /* renamed from: z, reason: collision with root package name */
        public boolean f26811z;

        /* renamed from: f, reason: collision with root package name */
        public final SocketFactory f26800f = null;

        /* renamed from: p, reason: collision with root package name */
        public final HostnameVerifier f26802p = null;

        /* renamed from: w, reason: collision with root package name */
        public final boolean f26808w = false;

        /* renamed from: y, reason: collision with root package name */
        public final boolean f26810y = false;

        public C0352f(y2 y2Var, y2 y2Var2, SSLSocketFactory sSLSocketFactory, io.grpc.okhttp.internal.b bVar, int i10, boolean z10, long j10, long j11, int i11, int i12, g3.a aVar) {
            this.f26795a = y2Var;
            this.f26796b = (Executor) y2Var.b();
            this.f26797c = y2Var2;
            this.f26798d = (ScheduledExecutorService) y2Var2.b();
            this.f26801i = sSLSocketFactory;
            this.f26803q = bVar;
            this.f26804r = i10;
            this.f26805s = z10;
            this.f26806t = new np.h(j10);
            this.u = j11;
            this.f26807v = i11;
            this.f26809x = i12;
            t.t(aVar, "transportTracerFactory");
            this.f26799e = aVar;
        }

        @Override // np.v
        public final Collection<Class<? extends SocketAddress>> E0() {
            return Collections.singleton(InetSocketAddress.class);
        }

        @Override // np.v
        public final x L(SocketAddress socketAddress, v.a aVar, c1.f fVar) {
            if (!this.f26811z) {
                np.h hVar = this.f26806t;
                long j10 = hVar.f24900b.get();
                j jVar = new j(this, (InetSocketAddress) socketAddress, aVar.f25279a, aVar.f25281c, aVar.f25280b, aVar.f25282d, new g(new h.a(j10)));
                if (this.f26805s) {
                    jVar.H = true;
                    jVar.I = j10;
                    jVar.J = this.u;
                    jVar.K = this.f26808w;
                }
                return jVar;
            }
            throw new IllegalStateException("The transport factory is closed.");
        }

        @Override // np.v, java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            if (this.f26811z) {
                return;
            }
            this.f26811z = true;
            this.f26795a.a(this.f26796b);
            this.f26797c.a(this.f26798d);
        }

        @Override // np.v
        public final ScheduledExecutorService q0() {
            return this.f26798d;
        }
    }

    static {
        Logger.getLogger(f.class.getName());
        b.a aVar = new b.a(io.grpc.okhttp.internal.b.f17258e);
        aVar.a(io.grpc.okhttp.internal.a.TLS_ECDHE_ECDSA_WITH_AES_128_GCM_SHA256, io.grpc.okhttp.internal.a.TLS_ECDHE_RSA_WITH_AES_128_GCM_SHA256, io.grpc.okhttp.internal.a.TLS_ECDHE_ECDSA_WITH_AES_256_GCM_SHA384, io.grpc.okhttp.internal.a.TLS_ECDHE_RSA_WITH_AES_256_GCM_SHA384, io.grpc.okhttp.internal.a.TLS_ECDHE_ECDSA_WITH_CHACHA20_POLY1305_SHA256, io.grpc.okhttp.internal.a.TLS_ECDHE_RSA_WITH_CHACHA20_POLY1305_SHA256);
        aVar.b(io.grpc.okhttp.internal.l.TLS_1_2);
        if (aVar.f17263a) {
            aVar.f17266d = true;
            f26778m = new io.grpc.okhttp.internal.b(aVar);
            TimeUnit.DAYS.toNanos(1000L);
            f26779n = new y2(new a());
            EnumSet.of(q0.MTLS, q0.CUSTOM_MANAGERS);
            return;
        }
        throw new IllegalStateException("no TLS extensions for cleartext connections");
    }

    public f(String str) {
        this.f26780a = new v1(str, new e(), new d());
    }
}
