package np;

import io.grpc.b;
import io.grpc.c;
import io.grpc.h;
import java.io.Closeable;
import java.io.IOException;
import java.io.Serializable;
import java.net.URI;
import java.net.URISyntaxException;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.EnumSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import java.util.logging.Level;
import java.util.logging.Logger;
import mp.a0;
import mp.f0;
import mp.l0;
import np.t;
import np.w2;
import wd.c;

/* compiled from: GrpcUtil.java */
/* loaded from: classes2.dex */
public final class v0 {

    /* renamed from: a, reason: collision with root package name */
    public static final Logger f25283a = Logger.getLogger(v0.class.getName());

    /* renamed from: b, reason: collision with root package name */
    public static final Set<l0.a> f25284b = Collections.unmodifiableSet(EnumSet.of(l0.a.OK, l0.a.INVALID_ARGUMENT, l0.a.NOT_FOUND, l0.a.ALREADY_EXISTS, l0.a.FAILED_PRECONDITION, l0.a.ABORTED, l0.a.OUT_OF_RANGE, l0.a.DATA_LOSS));

    /* renamed from: c, reason: collision with root package name */
    public static final f0.b f25285c;

    /* renamed from: d, reason: collision with root package name */
    public static final f0.b f25286d;

    /* renamed from: e, reason: collision with root package name */
    public static final f0.f f25287e;

    /* renamed from: f, reason: collision with root package name */
    public static final f0.b f25288f;

    /* renamed from: g, reason: collision with root package name */
    public static final f0.f f25289g;
    public static final f0.b h;

    /* renamed from: i, reason: collision with root package name */
    public static final f0.b f25290i;

    /* renamed from: j, reason: collision with root package name */
    public static final f0.b f25291j;

    /* renamed from: k, reason: collision with root package name */
    public static final f0.b f25292k;

    /* renamed from: l, reason: collision with root package name */
    public static final long f25293l;

    /* renamed from: m, reason: collision with root package name */
    public static final i2 f25294m;

    /* renamed from: n, reason: collision with root package name */
    public static final b.C0242b<Boolean> f25295n;

    /* renamed from: o, reason: collision with root package name */
    public static final a f25296o;

    /* renamed from: p, reason: collision with root package name */
    public static final b f25297p;

    /* renamed from: q, reason: collision with root package name */
    public static final c f25298q;

    /* renamed from: r, reason: collision with root package name */
    public static final d f25299r;

    /* compiled from: GrpcUtil.java */
    /* loaded from: classes2.dex */
    public class a extends io.grpc.c {
    }

    /* compiled from: GrpcUtil.java */
    /* loaded from: classes2.dex */
    public class b implements w2.c<Executor> {
        @Override // np.w2.c
        public final void b(Executor executor) {
            ((ExecutorService) executor).shutdown();
        }

        @Override // np.w2.c
        public final Executor create() {
            return Executors.newCachedThreadPool(v0.d("grpc-default-executor-%d"));
        }

        public final String toString() {
            return "grpc-default-executor";
        }
    }

    /* compiled from: GrpcUtil.java */
    /* loaded from: classes2.dex */
    public class c implements w2.c<ScheduledExecutorService> {
        @Override // np.w2.c
        public final void b(ScheduledExecutorService scheduledExecutorService) {
            scheduledExecutorService.shutdown();
        }

        @Override // np.w2.c
        public final ScheduledExecutorService create() {
            ScheduledExecutorService newScheduledThreadPool = Executors.newScheduledThreadPool(1, v0.d("grpc-timer-%d"));
            try {
                newScheduledThreadPool.getClass().getMethod("setRemoveOnCancelPolicy", Boolean.TYPE).invoke(newScheduledThreadPool, Boolean.TRUE);
            } catch (NoSuchMethodException unused) {
            } catch (RuntimeException e10) {
                throw e10;
            } catch (Exception e11) {
                throw new RuntimeException(e11);
            }
            return Executors.unconfigurableScheduledExecutorService(newScheduledThreadPool);
        }
    }

    /* compiled from: GrpcUtil.java */
    /* loaded from: classes2.dex */
    public class d implements wd.r<wd.q> {
        @Override // wd.r
        public final wd.q get() {
            return new wd.q();
        }
    }

    /* compiled from: GrpcUtil.java */
    /* loaded from: classes2.dex */
    public class e implements u {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ c.a f25300a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ u f25301b;

        public e(c.a aVar, u uVar) {
            this.f25300a = aVar;
            this.f25301b = uVar;
        }

        @Override // np.u
        public final s c(mp.g0<?, ?> g0Var, mp.f0 f0Var, io.grpc.b bVar, io.grpc.c[] cVarArr) {
            io.grpc.b bVar2 = io.grpc.b.f17179k;
            aj.t.t(bVar, "callOptions cannot be null");
            boolean z10 = false;
            io.grpc.c a10 = this.f25300a.a(new c.b(bVar, 0, false), f0Var);
            if (cVarArr[cVarArr.length - 1] == v0.f25296o) {
                z10 = true;
            }
            aj.t.D("lb tracer already assigned", z10);
            cVarArr[cVarArr.length - 1] = a10;
            return this.f25301b.c(g0Var, f0Var, bVar, cVarArr);
        }

        @Override // mp.x
        public final mp.y g() {
            return this.f25301b.g();
        }
    }

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'NO_ERROR' uses external variables
    	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
    	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* compiled from: GrpcUtil.java */
    /* loaded from: classes2.dex */
    public static final class g {
        private static final /* synthetic */ g[] $VALUES;
        public static final g CANCEL;
        public static final g COMPRESSION_ERROR;
        public static final g CONNECT_ERROR;
        public static final g ENHANCE_YOUR_CALM;
        public static final g FLOW_CONTROL_ERROR;
        public static final g FRAME_SIZE_ERROR;
        public static final g HTTP_1_1_REQUIRED;
        public static final g INADEQUATE_SECURITY;
        public static final g INTERNAL_ERROR;
        public static final g NO_ERROR;
        public static final g PROTOCOL_ERROR;
        public static final g REFUSED_STREAM;
        public static final g SETTINGS_TIMEOUT;
        public static final g STREAM_CLOSED;
        private static final g[] codeMap;
        private final int code;
        private final mp.l0 status;

        static {
            mp.l0 l0Var = mp.l0.f23508n;
            g gVar = new g("NO_ERROR", 0, 0, l0Var);
            NO_ERROR = gVar;
            mp.l0 l0Var2 = mp.l0.f23507m;
            g gVar2 = new g("PROTOCOL_ERROR", 1, 1, l0Var2);
            PROTOCOL_ERROR = gVar2;
            g gVar3 = new g("INTERNAL_ERROR", 2, 2, l0Var2);
            INTERNAL_ERROR = gVar3;
            g gVar4 = new g("FLOW_CONTROL_ERROR", 3, 3, l0Var2);
            FLOW_CONTROL_ERROR = gVar4;
            g gVar5 = new g("SETTINGS_TIMEOUT", 4, 4, l0Var2);
            SETTINGS_TIMEOUT = gVar5;
            g gVar6 = new g("STREAM_CLOSED", 5, 5, l0Var2);
            STREAM_CLOSED = gVar6;
            g gVar7 = new g("FRAME_SIZE_ERROR", 6, 6, l0Var2);
            FRAME_SIZE_ERROR = gVar7;
            g gVar8 = new g("REFUSED_STREAM", 7, 7, l0Var);
            REFUSED_STREAM = gVar8;
            g gVar9 = new g("CANCEL", 8, 8, mp.l0.f23501f);
            CANCEL = gVar9;
            g gVar10 = new g("COMPRESSION_ERROR", 9, 9, l0Var2);
            COMPRESSION_ERROR = gVar10;
            g gVar11 = new g("CONNECT_ERROR", 10, 10, l0Var2);
            CONNECT_ERROR = gVar11;
            g gVar12 = new g("ENHANCE_YOUR_CALM", 11, 11, mp.l0.f23505k.h("Bandwidth exhausted"));
            ENHANCE_YOUR_CALM = gVar12;
            g gVar13 = new g("INADEQUATE_SECURITY", 12, 12, mp.l0.f23503i.h("Permission denied as protocol is not secure enough to call"));
            INADEQUATE_SECURITY = gVar13;
            g gVar14 = new g("HTTP_1_1_REQUIRED", 13, 13, mp.l0.f23502g);
            HTTP_1_1_REQUIRED = gVar14;
            $VALUES = new g[]{gVar, gVar2, gVar3, gVar4, gVar5, gVar6, gVar7, gVar8, gVar9, gVar10, gVar11, gVar12, gVar13, gVar14};
            codeMap = buildHttp2CodeMap();
        }

        private g(String str, int i10, int i11, mp.l0 l0Var) {
            this.code = i11;
            String str2 = "HTTP/2 error code: " + name();
            this.status = l0Var.h(l0Var.f23512b != null ? a0.a.n(a2.p.m(str2, " ("), l0Var.f23512b, ")") : str2);
        }

        private static g[] buildHttp2CodeMap() {
            g[] values = values();
            g[] gVarArr = new g[((int) values[values.length - 1].code()) + 1];
            for (g gVar : values) {
                gVarArr[(int) gVar.code()] = gVar;
            }
            return gVarArr;
        }

        public static g forCode(long j10) {
            g[] gVarArr = codeMap;
            if (j10 < gVarArr.length && j10 >= 0) {
                return gVarArr[(int) j10];
            }
            return null;
        }

        public static mp.l0 statusForCode(long j10) {
            g forCode = forCode(j10);
            if (forCode == null) {
                return mp.l0.d(INTERNAL_ERROR.status().f23511a.value()).h("Unrecognized HTTP/2 error code: " + j10);
            }
            return forCode.status();
        }

        public static g valueOf(String str) {
            return (g) Enum.valueOf(g.class, str);
        }

        public static g[] values() {
            return (g[]) $VALUES.clone();
        }

        public long code() {
            return this.code;
        }

        public mp.l0 status() {
            return this.status;
        }
    }

    /* compiled from: GrpcUtil.java */
    /* loaded from: classes2.dex */
    public static class h implements f0.c<Long> {
        @Override // mp.f0.c
        public final String a(Serializable serializable) {
            Long l10 = (Long) serializable;
            TimeUnit timeUnit = TimeUnit.NANOSECONDS;
            if (l10.longValue() >= 0) {
                if (l10.longValue() < 100000000) {
                    return l10 + "n";
                }
                if (l10.longValue() < 100000000000L) {
                    return timeUnit.toMicros(l10.longValue()) + "u";
                }
                if (l10.longValue() < 100000000000000L) {
                    return timeUnit.toMillis(l10.longValue()) + "m";
                }
                if (l10.longValue() < 100000000000000000L) {
                    return timeUnit.toSeconds(l10.longValue()) + "S";
                }
                if (l10.longValue() < 6000000000000000000L) {
                    return timeUnit.toMinutes(l10.longValue()) + "M";
                }
                return timeUnit.toHours(l10.longValue()) + "H";
            }
            throw new IllegalArgumentException("Timeout too small");
        }

        @Override // mp.f0.c
        public final Long b(String str) {
            boolean z10;
            boolean z11;
            if (str.length() > 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            aj.t.n("empty timeout", z10);
            if (str.length() <= 9) {
                z11 = true;
            } else {
                z11 = false;
            }
            aj.t.n("bad timeout format", z11);
            long parseLong = Long.parseLong(str.substring(0, str.length() - 1));
            char charAt = str.charAt(str.length() - 1);
            if (charAt != 'H') {
                if (charAt != 'M') {
                    if (charAt != 'S') {
                        if (charAt != 'u') {
                            if (charAt != 'm') {
                                if (charAt == 'n') {
                                    return Long.valueOf(parseLong);
                                }
                                throw new IllegalArgumentException(String.format("Invalid timeout unit: %s", Character.valueOf(charAt)));
                            }
                            return Long.valueOf(TimeUnit.MILLISECONDS.toNanos(parseLong));
                        }
                        return Long.valueOf(TimeUnit.MICROSECONDS.toNanos(parseLong));
                    }
                    return Long.valueOf(TimeUnit.SECONDS.toNanos(parseLong));
                }
                return Long.valueOf(TimeUnit.MINUTES.toNanos(parseLong));
            }
            return Long.valueOf(TimeUnit.HOURS.toNanos(parseLong));
        }
    }

    static {
        Charset.forName("US-ASCII");
        f25285c = new f0.b("grpc-timeout", new h());
        f0.a aVar = mp.f0.f23477d;
        f25286d = new f0.b("grpc-encoding", aVar);
        f25287e = mp.a0.a("grpc-accept-encoding", new f());
        f25288f = new f0.b("content-encoding", aVar);
        f25289g = mp.a0.a("accept-encoding", new f());
        h = new f0.b("content-length", aVar);
        f25290i = new f0.b("content-type", aVar);
        f25291j = new f0.b("te", aVar);
        f25292k = new f0.b("user-agent", aVar);
        wd.p.a(',');
        c.e.f34167c.getClass();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        f25293l = timeUnit.toNanos(20L);
        TimeUnit.HOURS.toNanos(2L);
        timeUnit.toNanos(20L);
        f25294m = new i2();
        f25295n = new b.C0242b<>("io.grpc.internal.CALL_OPTIONS_RPC_OWNED_BY_BALANCER");
        f25296o = new a();
        f25297p = new b();
        f25298q = new c();
        f25299r = new d();
    }

    public static URI a(String str) {
        aj.t.t(str, "authority");
        try {
            return new URI(null, str, null, null, null);
        } catch (URISyntaxException e10) {
            throw new IllegalArgumentException("Invalid authority: ".concat(str), e10);
        }
    }

    public static void b(Closeable closeable) {
        if (closeable == null) {
            return;
        }
        try {
            closeable.close();
        } catch (IOException e10) {
            f25283a.log(Level.WARNING, "exception caught in closeQuietly", (Throwable) e10);
        }
    }

    public static io.grpc.c[] c(io.grpc.b bVar, mp.f0 f0Var, int i10, boolean z10) {
        List<c.a> list = bVar.f17186g;
        int size = list.size() + 1;
        io.grpc.c[] cVarArr = new io.grpc.c[size];
        io.grpc.b bVar2 = io.grpc.b.f17179k;
        c.b bVar3 = new c.b(bVar, i10, z10);
        for (int i11 = 0; i11 < list.size(); i11++) {
            cVarArr[i11] = list.get(i11).a(bVar3, f0Var);
        }
        cVarArr[size - 1] = f25296o;
        return cVarArr;
    }

    public static ce.g d(String str) {
        Boolean bool = Boolean.TRUE;
        String.format(Locale.ROOT, str, 0);
        return new ce.g(Executors.defaultThreadFactory(), str, new AtomicLong(0L), bool);
    }

    public static u e(h.f fVar, boolean z10) {
        y1 y1Var;
        h.i iVar = fVar.f17228a;
        if (iVar != null) {
            y1Var = ((f3) iVar.e()).a();
        } else {
            y1Var = null;
        }
        if (y1Var != null) {
            c.a aVar = fVar.f17229b;
            if (aVar == null) {
                return y1Var;
            }
            return new e(aVar, y1Var);
        }
        mp.l0 l0Var = fVar.f17230c;
        if (!l0Var.f()) {
            if (fVar.f17231d) {
                return new m0(g(l0Var), t.a.DROPPED);
            }
            if (!z10) {
                return new m0(g(l0Var), t.a.PROCESSED);
            }
        }
        return null;
    }

    public static mp.l0 f(int i10) {
        l0.a aVar;
        if (i10 >= 100 && i10 < 200) {
            aVar = l0.a.INTERNAL;
        } else {
            if (i10 != 400) {
                if (i10 != 401) {
                    if (i10 != 403) {
                        if (i10 != 404) {
                            if (i10 != 429) {
                                if (i10 != 431) {
                                    switch (i10) {
                                        case 502:
                                        case 503:
                                        case 504:
                                            break;
                                        default:
                                            aVar = l0.a.UNKNOWN;
                                            break;
                                    }
                                }
                            }
                            aVar = l0.a.UNAVAILABLE;
                        } else {
                            aVar = l0.a.UNIMPLEMENTED;
                        }
                    } else {
                        aVar = l0.a.PERMISSION_DENIED;
                    }
                } else {
                    aVar = l0.a.UNAUTHENTICATED;
                }
            }
            aVar = l0.a.INTERNAL;
        }
        return aVar.toStatus().h("HTTP status code " + i10);
    }

    public static mp.l0 g(mp.l0 l0Var) {
        boolean z10;
        if (l0Var != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        aj.t.q(z10);
        if (f25284b.contains(l0Var.f23511a)) {
            return mp.l0.f23507m.h("Inappropriate status code from control plane: " + l0Var.f23511a + " " + l0Var.f23512b).g(l0Var.f23513c);
        }
        return l0Var;
    }

    /* compiled from: GrpcUtil.java */
    /* loaded from: classes2.dex */
    public static final class f implements a0.a<byte[]> {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // mp.f0.g
        public final byte[] a(Serializable serializable) {
            return (byte[]) serializable;
        }

        @Override // mp.f0.g
        public final Object b(byte[] bArr) {
            return bArr;
        }
    }
}
