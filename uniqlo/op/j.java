package op;

import aj.t;
import com.google.android.gms.common.api.a;
import io.grpc.StatusException;
import io.grpc.a;
import java.io.EOFException;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.IDN;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.SocketAddress;
import java.net.URI;
import java.net.UnknownHostException;
import java.util.Arrays;
import java.util.Collections;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import mp.f0;
import mp.g0;
import mp.k0;
import mp.l0;
import mp.u;
import mp.w;
import mp.y;
import mt.d0;
import mt.e0;
import mt.s;
import mt.w;
import np.a1;
import np.a3;
import np.b1;
import np.g3;
import np.m1;
import np.t;
import np.u;
import np.u0;
import np.u2;
import np.v0;
import np.x;
import np.y1;
import np.z0;
import op.a;
import op.b;
import op.f;
import op.i;
import op.q;
import pp.b;
import pp.g;
import qp.a;
import qp.b;
import wd.h;

/* compiled from: OkHttpClientTransport.java */
/* loaded from: classes2.dex */
public final class j implements x, b.a, q.c {
    public static final Map<pp.a, l0> S;
    public static final Logger T;
    public final SocketFactory A;
    public final SSLSocketFactory B;
    public final HostnameVerifier C;
    public int D;
    public final LinkedList E;
    public final io.grpc.okhttp.internal.b F;
    public m1 G;
    public boolean H;
    public long I;
    public long J;
    public boolean K;
    public final Runnable L;
    public final int M;
    public final boolean N;
    public final g3 O;
    public final a P;
    public final u Q;
    public final int R;

    /* renamed from: a, reason: collision with root package name */
    public final InetSocketAddress f26826a;

    /* renamed from: b, reason: collision with root package name */
    public final String f26827b;

    /* renamed from: c, reason: collision with root package name */
    public final String f26828c;

    /* renamed from: d, reason: collision with root package name */
    public final Random f26829d;

    /* renamed from: e, reason: collision with root package name */
    public final wd.r<wd.q> f26830e;

    /* renamed from: f, reason: collision with root package name */
    public final int f26831f;

    /* renamed from: g, reason: collision with root package name */
    public final pp.j f26832g;
    public y1.a h;

    /* renamed from: i, reason: collision with root package name */
    public op.b f26833i;

    /* renamed from: j, reason: collision with root package name */
    public q f26834j;

    /* renamed from: k, reason: collision with root package name */
    public final Object f26835k;

    /* renamed from: l, reason: collision with root package name */
    public final y f26836l;

    /* renamed from: m, reason: collision with root package name */
    public int f26837m;

    /* renamed from: n, reason: collision with root package name */
    public final HashMap f26838n;

    /* renamed from: o, reason: collision with root package name */
    public final Executor f26839o;

    /* renamed from: p, reason: collision with root package name */
    public final u2 f26840p;

    /* renamed from: q, reason: collision with root package name */
    public final ScheduledExecutorService f26841q;

    /* renamed from: r, reason: collision with root package name */
    public final int f26842r;

    /* renamed from: s, reason: collision with root package name */
    public int f26843s;

    /* renamed from: t, reason: collision with root package name */
    public d f26844t;
    public io.grpc.a u;

    /* renamed from: v, reason: collision with root package name */
    public l0 f26845v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f26846w;

    /* renamed from: x, reason: collision with root package name */
    public b1 f26847x;

    /* renamed from: y, reason: collision with root package name */
    public boolean f26848y;

    /* renamed from: z, reason: collision with root package name */
    public boolean f26849z;

    /* compiled from: OkHttpClientTransport.java */
    /* loaded from: classes2.dex */
    public class a extends be.a {
        public a() {
            super(1);
        }

        @Override // be.a
        public final void a() {
            j.this.h.d(true);
        }

        @Override // be.a
        public final void c() {
            j.this.h.d(false);
        }
    }

    /* compiled from: OkHttpClientTransport.java */
    /* loaded from: classes2.dex */
    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            j.this.getClass();
            j jVar = j.this;
            jVar.f26839o.execute(jVar.f26844t);
            synchronized (j.this.f26835k) {
                j jVar2 = j.this;
                jVar2.D = a.e.API_PRIORITY_OTHER;
                jVar2.t();
            }
            j.this.getClass();
        }
    }

    /* compiled from: OkHttpClientTransport.java */
    /* loaded from: classes2.dex */
    public class d implements b.a, Runnable {

        /* renamed from: b, reason: collision with root package name */
        public final pp.b f26856b;

        /* renamed from: a, reason: collision with root package name */
        public final k f26855a = new k(Level.FINE);

        /* renamed from: c, reason: collision with root package name */
        public boolean f26857c = true;

        public d(pp.b bVar) {
            this.f26856b = bVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            j jVar;
            l0 l0Var;
            String name = Thread.currentThread().getName();
            Thread.currentThread().setName("OkHttpClientTransport");
            while (((g.c) this.f26856b).a(this)) {
                try {
                    m1 m1Var = j.this.G;
                    if (m1Var != null) {
                        m1Var.a();
                    }
                } catch (Throwable th2) {
                    try {
                        j jVar2 = j.this;
                        pp.a aVar = pp.a.PROTOCOL_ERROR;
                        l0 g4 = l0.f23507m.h("error in frame handler").g(th2);
                        Map<pp.a, l0> map = j.S;
                        jVar2.s(0, aVar, g4);
                        try {
                            ((g.c) this.f26856b).close();
                        } catch (IOException e10) {
                            j.T.log(Level.INFO, "Exception closing frame reader", (Throwable) e10);
                        } catch (RuntimeException e11) {
                            if (!"bio == null".equals(e11.getMessage())) {
                                throw e11;
                            }
                        }
                        jVar = j.this;
                    } catch (Throwable th3) {
                        try {
                            ((g.c) this.f26856b).close();
                        } catch (IOException e12) {
                            j.T.log(Level.INFO, "Exception closing frame reader", (Throwable) e12);
                        } catch (RuntimeException e13) {
                            if (!"bio == null".equals(e13.getMessage())) {
                                throw e13;
                            }
                        }
                        j.this.h.c();
                        Thread.currentThread().setName(name);
                        throw th3;
                    }
                }
            }
            synchronized (j.this.f26835k) {
                l0Var = j.this.f26845v;
            }
            if (l0Var == null) {
                l0Var = l0.f23508n.h("End of stream or IOException");
            }
            j.this.s(0, pp.a.INTERNAL_ERROR, l0Var);
            try {
                ((g.c) this.f26856b).close();
            } catch (IOException e14) {
                j.T.log(Level.INFO, "Exception closing frame reader", (Throwable) e14);
            } catch (RuntimeException e15) {
                if (!"bio == null".equals(e15.getMessage())) {
                    throw e15;
                }
            }
            jVar = j.this;
            jVar.h.c();
            Thread.currentThread().setName(name);
        }
    }

    static {
        EnumMap enumMap = new EnumMap(pp.a.class);
        pp.a aVar = pp.a.NO_ERROR;
        l0 l0Var = l0.f23507m;
        enumMap.put((EnumMap) aVar, (pp.a) l0Var.h("No error: A GRPC status of OK should have been sent"));
        enumMap.put((EnumMap) pp.a.PROTOCOL_ERROR, (pp.a) l0Var.h("Protocol error"));
        enumMap.put((EnumMap) pp.a.INTERNAL_ERROR, (pp.a) l0Var.h("Internal error"));
        enumMap.put((EnumMap) pp.a.FLOW_CONTROL_ERROR, (pp.a) l0Var.h("Flow control error"));
        enumMap.put((EnumMap) pp.a.STREAM_CLOSED, (pp.a) l0Var.h("Stream closed"));
        enumMap.put((EnumMap) pp.a.FRAME_TOO_LARGE, (pp.a) l0Var.h("Frame too large"));
        enumMap.put((EnumMap) pp.a.REFUSED_STREAM, (pp.a) l0.f23508n.h("Refused stream"));
        enumMap.put((EnumMap) pp.a.CANCEL, (pp.a) l0.f23501f.h("Cancelled"));
        enumMap.put((EnumMap) pp.a.COMPRESSION_ERROR, (pp.a) l0Var.h("Compression error"));
        enumMap.put((EnumMap) pp.a.CONNECT_ERROR, (pp.a) l0Var.h("Connect error"));
        enumMap.put((EnumMap) pp.a.ENHANCE_YOUR_CALM, (pp.a) l0.f23505k.h("Enhance your calm"));
        enumMap.put((EnumMap) pp.a.INADEQUATE_SECURITY, (pp.a) l0.f23503i.h("Inadequate security"));
        S = Collections.unmodifiableMap(enumMap);
        T = Logger.getLogger(j.class.getName());
    }

    public j() {
        throw null;
    }

    public j(f.C0352f c0352f, InetSocketAddress inetSocketAddress, String str, String str2, io.grpc.a aVar, u uVar, g gVar) {
        v0.d dVar = v0.f25299r;
        pp.g gVar2 = new pp.g();
        this.f26829d = new Random();
        Object obj = new Object();
        this.f26835k = obj;
        this.f26838n = new HashMap();
        this.D = 0;
        this.E = new LinkedList();
        this.P = new a();
        this.R = 30000;
        t.t(inetSocketAddress, "address");
        this.f26826a = inetSocketAddress;
        this.f26827b = str;
        this.f26842r = c0352f.f26804r;
        this.f26831f = c0352f.f26807v;
        Executor executor = c0352f.f26796b;
        t.t(executor, "executor");
        this.f26839o = executor;
        this.f26840p = new u2(c0352f.f26796b);
        ScheduledExecutorService scheduledExecutorService = c0352f.f26798d;
        t.t(scheduledExecutorService, "scheduledExecutorService");
        this.f26841q = scheduledExecutorService;
        this.f26837m = 3;
        SocketFactory socketFactory = c0352f.f26800f;
        this.A = socketFactory == null ? SocketFactory.getDefault() : socketFactory;
        this.B = c0352f.f26801i;
        this.C = c0352f.f26802p;
        io.grpc.okhttp.internal.b bVar = c0352f.f26803q;
        t.t(bVar, "connectionSpec");
        this.F = bVar;
        t.t(dVar, "stopwatchFactory");
        this.f26830e = dVar;
        this.f26832g = gVar2;
        StringBuilder sb2 = new StringBuilder();
        if (str2 != null) {
            sb2.append(str2);
            sb2.append(' ');
        }
        sb2.append("grpc-java-okhttp/1.62.2");
        this.f26828c = sb2.toString();
        this.Q = uVar;
        this.L = gVar;
        this.M = c0352f.f26809x;
        g3.a aVar2 = c0352f.f26799e;
        aVar2.getClass();
        this.O = new g3(aVar2.f24897a);
        this.f26836l = y.a(j.class, inetSocketAddress.toString());
        io.grpc.a aVar3 = io.grpc.a.f17174b;
        a.b<io.grpc.a> bVar2 = u0.f25270b;
        IdentityHashMap identityHashMap = new IdentityHashMap(1);
        identityHashMap.put(bVar2, aVar);
        for (Map.Entry<a.b<?>, Object> entry : aVar3.f17175a.entrySet()) {
            if (!identityHashMap.containsKey(entry.getKey())) {
                identityHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        this.u = new io.grpc.a(identityHashMap);
        this.N = c0352f.f26810y;
        synchronized (obj) {
        }
    }

    public static void i(j jVar, pp.a aVar, String str) {
        jVar.getClass();
        jVar.s(0, aVar, w(aVar).b(str));
    }

    public static Socket j(j jVar, InetSocketAddress inetSocketAddress, InetSocketAddress inetSocketAddress2, String str, String str2) {
        Socket createSocket;
        String str3;
        int i10;
        String str4;
        jVar.getClass();
        Socket socket = null;
        try {
            InetAddress address = inetSocketAddress2.getAddress();
            SocketFactory socketFactory = jVar.A;
            if (address != null) {
                createSocket = socketFactory.createSocket(inetSocketAddress2.getAddress(), inetSocketAddress2.getPort());
            } else {
                createSocket = socketFactory.createSocket(inetSocketAddress2.getHostName(), inetSocketAddress2.getPort());
            }
        } catch (IOException e10) {
            e = e10;
        }
        try {
            createSocket.setTcpNoDelay(true);
            createSocket.setSoTimeout(jVar.R);
            mt.e f10 = s.f(createSocket);
            w a10 = s.a(s.d(createSocket));
            qp.b k10 = jVar.k(inetSocketAddress, str, str2);
            io.grpc.okhttp.internal.d dVar = k10.f28804b;
            qp.a aVar = k10.f28803a;
            a10.Q(String.format(Locale.US, "CONNECT %s:%d HTTP/1.1", aVar.f28797a, Integer.valueOf(aVar.f28798b)));
            a10.Q("\r\n");
            int length = dVar.f17274a.length / 2;
            for (int i11 = 0; i11 < length; i11++) {
                int i12 = i11 * 2;
                String[] strArr = dVar.f17274a;
                if (i12 >= 0 && i12 < strArr.length) {
                    str3 = strArr[i12];
                    a10.Q(str3);
                    a10.Q(": ");
                    i10 = i12 + 1;
                    if (i10 >= 0 && i10 < strArr.length) {
                        str4 = strArr[i10];
                        a10.Q(str4);
                        a10.Q("\r\n");
                    }
                    str4 = null;
                    a10.Q(str4);
                    a10.Q("\r\n");
                }
                str3 = null;
                a10.Q(str3);
                a10.Q(": ");
                i10 = i12 + 1;
                if (i10 >= 0) {
                    str4 = strArr[i10];
                    a10.Q(str4);
                    a10.Q("\r\n");
                }
                str4 = null;
                a10.Q(str4);
                a10.Q("\r\n");
            }
            a10.Q("\r\n");
            a10.flush();
            io.grpc.okhttp.internal.k a11 = io.grpc.okhttp.internal.k.a(q(f10));
            do {
            } while (!q(f10).equals(""));
            int i13 = a11.f17296b;
            if (i13 >= 200 && i13 < 300) {
                createSocket.setSoTimeout(0);
                return createSocket;
            }
            mt.g gVar = new mt.g();
            try {
                createSocket.shutdownOutput();
                f10.N(gVar, 1024L);
            } catch (IOException e11) {
                gVar.U0("Unable to read body: " + e11.toString());
            }
            try {
                createSocket.close();
            } catch (IOException unused) {
            }
            throw new StatusException(l0.f23508n.h(String.format(Locale.US, "Response returned from proxy was not successful (expected 2xx, got %d %s). Response body:\n%s", Integer.valueOf(i13), a11.f17297c, gVar.G0())));
        } catch (IOException e12) {
            e = e12;
            socket = createSocket;
            if (socket != null) {
                v0.b(socket);
            }
            throw new StatusException(l0.f23508n.h("Failed trying to connect with proxy").g(e));
        }
    }

    public static String q(mt.e eVar) {
        mt.g gVar = new mt.g();
        while (eVar.N(gVar, 1L) != -1) {
            if (gVar.m0(gVar.f23741b - 1) == 10) {
                return gVar.g0();
            }
        }
        throw new EOFException("\\n not found: " + gVar.a0().j());
    }

    public static l0 w(pp.a aVar) {
        l0 l0Var = S.get(aVar);
        if (l0Var == null) {
            return l0.f23502g.h("Unknown http2 error code: " + aVar.httpCode);
        }
        return l0Var;
    }

    @Override // op.b.a
    public final void a(Exception exc) {
        s(0, pp.a.INTERNAL_ERROR, l0.f23508n.g(exc));
    }

    @Override // op.q.c
    public final q.b[] b() {
        q.b[] bVarArr;
        q.b bVar;
        synchronized (this.f26835k) {
            bVarArr = new q.b[this.f26838n.size()];
            Iterator it = this.f26838n.values().iterator();
            int i10 = 0;
            while (it.hasNext()) {
                int i11 = i10 + 1;
                i.b bVar2 = ((i) it.next()).f26818t;
                synchronized (bVar2.f26823x) {
                    bVar = bVar2.K;
                }
                bVarArr[i10] = bVar;
                i10 = i11;
            }
        }
        return bVarArr;
    }

    @Override // np.u
    public final np.s c(g0 g0Var, f0 f0Var, io.grpc.b bVar, io.grpc.c[] cVarArr) {
        t.t(g0Var, "method");
        t.t(f0Var, "headers");
        io.grpc.a aVar = this.u;
        a3 a3Var = new a3(cVarArr);
        for (io.grpc.c cVar : cVarArr) {
            cVar.i0(aVar, f0Var);
        }
        synchronized (this.f26835k) {
            try {
                try {
                    return new i(g0Var, f0Var, this.f26833i, this, this.f26834j, this.f26835k, this.f26842r, this.f26831f, this.f26827b, this.f26828c, a3Var, this.O, bVar, this.N);
                } catch (Throwable th2) {
                    th = th2;
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        }
    }

    @Override // np.y1
    public final void d(l0 l0Var) {
        h(l0Var);
        synchronized (this.f26835k) {
            Iterator it = this.f26838n.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                it.remove();
                ((i) entry.getValue()).f26818t.i(new f0(), l0Var, false);
                p((i) entry.getValue());
            }
            for (i iVar : this.E) {
                iVar.f26818t.j(l0Var, t.a.MISCARRIED, true, new f0());
                p(iVar);
            }
            this.E.clear();
            v();
        }
    }

    @Override // np.u
    public final void e(m1.c.a aVar, ce.c cVar) {
        boolean z10;
        long nextLong;
        Runnable z0Var;
        synchronized (this.f26835k) {
            try {
                boolean z11 = true;
                if (this.f26833i != null) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                aj.t.E(z10);
                if (this.f26848y) {
                    StatusException n10 = n();
                    Logger logger = b1.f24660g;
                    try {
                        cVar.execute(new a1(aVar, n10));
                    } catch (Throwable th2) {
                        b1.f24660g.log(Level.SEVERE, "Failed to execute PingCallback", th2);
                    }
                    return;
                }
                b1 b1Var = this.f26847x;
                if (b1Var != null) {
                    nextLong = 0;
                    z11 = false;
                } else {
                    nextLong = this.f26829d.nextLong();
                    wd.q qVar = this.f26830e.get();
                    qVar.b();
                    b1 b1Var2 = new b1(nextLong, qVar);
                    this.f26847x = b1Var2;
                    this.O.getClass();
                    b1Var = b1Var2;
                }
                if (z11) {
                    this.f26833i.g((int) (nextLong >>> 32), (int) nextLong, false);
                }
                synchronized (b1Var) {
                    if (!b1Var.f24664d) {
                        b1Var.f24663c.put(aVar, cVar);
                        return;
                    }
                    Throwable th3 = b1Var.f24665e;
                    if (th3 != null) {
                        z0Var = new a1(aVar, th3);
                    } else {
                        z0Var = new z0(aVar, b1Var.f24666f);
                    }
                    try {
                        cVar.execute(z0Var);
                    } catch (Throwable th4) {
                        b1.f24660g.log(Level.SEVERE, "Failed to execute PingCallback", th4);
                    }
                }
            } finally {
            }
        }
    }

    @Override // np.y1
    public final Runnable f(y1.a aVar) {
        this.h = aVar;
        if (this.H) {
            m1 m1Var = new m1(new m1.c(this), this.f26841q, this.I, this.J, this.K);
            this.G = m1Var;
            synchronized (m1Var) {
                if (m1Var.f25004d) {
                    m1Var.b();
                }
            }
        }
        op.a aVar2 = new op.a(this.f26840p, this);
        a.d dVar = new a.d(this.f26832g.b(s.a(aVar2)));
        synchronized (this.f26835k) {
            op.b bVar = new op.b(this, dVar);
            this.f26833i = bVar;
            this.f26834j = new q(this, bVar);
        }
        CountDownLatch countDownLatch = new CountDownLatch(1);
        this.f26840p.execute(new b(countDownLatch, aVar2));
        try {
            r();
            countDownLatch.countDown();
            this.f26840p.execute(new c());
            return null;
        } catch (Throwable th2) {
            countDownLatch.countDown();
            throw th2;
        }
    }

    @Override // mp.x
    public final y g() {
        return this.f26836l;
    }

    @Override // np.x
    public final io.grpc.a getAttributes() {
        return this.u;
    }

    @Override // np.y1
    public final void h(l0 l0Var) {
        synchronized (this.f26835k) {
            if (this.f26845v != null) {
                return;
            }
            this.f26845v = l0Var;
            this.h.e(l0Var);
            v();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:220:0x0243, code lost:
    
        if (r6 != 0) goto L161;
     */
    /* JADX WARN: Removed duplicated region for block: B:44:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x01a0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final qp.b k(InetSocketAddress inetSocketAddress, String str, String str2) {
        String substring;
        String str3;
        String lowerCase;
        int i10;
        InetAddress byAddress;
        int i11;
        int i12;
        boolean z10;
        int i13;
        int i14;
        int i15;
        a.C0392a c0392a = new a.C0392a();
        c0392a.f28800a = "https";
        String hostName = inetSocketAddress.getHostName();
        if (hostName != null) {
            int length = hostName.length();
            int i16 = 0;
            int i17 = 0;
            while (true) {
                if (i17 < length) {
                    if (hostName.charAt(i17) != '%') {
                        i17++;
                    } else {
                        mt.g gVar = new mt.g();
                        gVar.T0(0, i17, hostName);
                        while (i17 < length) {
                            int codePointAt = hostName.codePointAt(i17);
                            if (codePointAt == 37 && (i15 = i17 + 2) < length) {
                                int a10 = qp.a.a(hostName.charAt(i17 + 1));
                                int a11 = qp.a.a(hostName.charAt(i15));
                                if (a10 != -1 && a11 != -1) {
                                    gVar.N0((a10 << 4) + a11);
                                    i17 = i15;
                                    i17 += Character.charCount(codePointAt);
                                }
                            }
                            gVar.V0(codePointAt);
                            i17 += Character.charCount(codePointAt);
                        }
                        substring = gVar.G0();
                    }
                } else {
                    substring = hostName.substring(0, length);
                    break;
                }
            }
            if (substring.startsWith("[") && substring.endsWith("]")) {
                int length2 = substring.length() - 1;
                byte[] bArr = new byte[16];
                int i18 = 1;
                int i19 = 16;
                int i20 = -1;
                int i21 = -1;
                int i22 = 0;
                while (i18 < length2) {
                    if (i16 != i19) {
                        int i23 = i18 + 2;
                        if (i23 <= length2) {
                            i11 = i21;
                            if (substring.regionMatches(i18, "::", i22, 2)) {
                                if (i20 == -1) {
                                    i16 += 2;
                                    str3 = hostName;
                                    i20 = i16;
                                    if (i23 != length2) {
                                        i21 = i23;
                                        i13 = 0;
                                        i18 = i21;
                                        while (i18 < length2) {
                                            int a12 = qp.a.a(substring.charAt(i18));
                                            if (a12 == -1) {
                                                break;
                                            }
                                            i13 = (i13 << 4) + a12;
                                            i18++;
                                        }
                                        i14 = i18 - i21;
                                        if (i14 != 0 || i14 > 4) {
                                            break;
                                            break;
                                        }
                                        int i24 = i16 + 1;
                                        bArr[i16] = (byte) ((i13 >>> 8) & 255);
                                        i16 = i24 + 1;
                                        bArr[i24] = (byte) (i13 & 255);
                                        i22 = 0;
                                        i19 = 16;
                                        hostName = str3;
                                    } else {
                                        i19 = 16;
                                        break;
                                    }
                                }
                            }
                        } else {
                            i11 = i21;
                        }
                        if (i16 != 0) {
                            if (substring.regionMatches(i18, ":", i22, 1)) {
                                i18++;
                            } else if (substring.regionMatches(i18, ".", i22, 1)) {
                                int i25 = i16 - 2;
                                int i26 = i25;
                                int i27 = i11;
                                loop7: while (true) {
                                    if (i27 < length2) {
                                        if (i26 == 16) {
                                            break;
                                        }
                                        if (i26 != i25) {
                                            if (substring.charAt(i27) != '.') {
                                                break;
                                            }
                                            i27++;
                                        }
                                        int i28 = 0;
                                        int i29 = i27;
                                        while (true) {
                                            if (i29 < length2) {
                                                i12 = i20;
                                                char charAt = substring.charAt(i29);
                                                str3 = hostName;
                                                if (charAt < '0' || charAt > '9') {
                                                    break;
                                                }
                                                if ((i28 == 0 && i27 != i29) || ((i28 * 10) + charAt) - 48 > 255) {
                                                    break loop7;
                                                }
                                                i29++;
                                                i20 = i12;
                                                hostName = str3;
                                            } else {
                                                str3 = hostName;
                                                i12 = i20;
                                                break;
                                            }
                                        }
                                        if (i29 - i27 == 0) {
                                            break;
                                        }
                                        bArr[i26] = (byte) i28;
                                        i26++;
                                        i27 = i29;
                                        i20 = i12;
                                        hostName = str3;
                                    } else {
                                        str3 = hostName;
                                        i12 = i20;
                                        if (i26 == i25 + 4) {
                                            z10 = true;
                                        }
                                    }
                                }
                                str3 = hostName;
                                i12 = i20;
                                z10 = false;
                                if (z10) {
                                    i16 += 2;
                                    i20 = i12;
                                    i19 = 16;
                                    break;
                                }
                            }
                        }
                        str3 = hostName;
                        i21 = i18;
                        i20 = i20;
                        i13 = 0;
                        i18 = i21;
                        while (i18 < length2) {
                        }
                        i14 = i18 - i21;
                        if (i14 != 0) {
                            break;
                        }
                        int i242 = i16 + 1;
                        bArr[i16] = (byte) ((i13 >>> 8) & 255);
                        i16 = i242 + 1;
                        bArr[i242] = (byte) (i13 & 255);
                        i22 = 0;
                        i19 = 16;
                        hostName = str3;
                    }
                    str3 = hostName;
                    break;
                }
                str3 = hostName;
                try {
                    if (i16 != i19) {
                        if (i20 != -1) {
                            int i30 = i16 - i20;
                            System.arraycopy(bArr, i20, bArr, 16 - i30, i30);
                            Arrays.fill(bArr, i20, (16 - i16) + i20, (byte) 0);
                            i10 = 0;
                        }
                        i10 = 0;
                        byAddress = null;
                        if (byAddress != null) {
                            byte[] address = byAddress.getAddress();
                            int i31 = 16;
                            if (address.length == 16) {
                                int i32 = -1;
                                int i33 = i10;
                                int i34 = i33;
                                while (i33 < address.length) {
                                    int i35 = i33;
                                    while (i35 < i31 && address[i35] == 0 && address[i35 + 1] == 0) {
                                        i35 += 2;
                                        i31 = 16;
                                    }
                                    int i36 = i35 - i33;
                                    if (i36 > i34) {
                                        i34 = i36;
                                        i32 = i33;
                                    }
                                    i33 = i35 + 2;
                                    i31 = 16;
                                }
                                mt.g gVar2 = new mt.g();
                                while (i10 < address.length) {
                                    if (i10 == i32) {
                                        gVar2.N0(58);
                                        i10 += i34;
                                        if (i10 == 16) {
                                            gVar2.N0(58);
                                        }
                                    } else {
                                        if (i10 > 0) {
                                            gVar2.N0(58);
                                        }
                                        gVar2.P0(((address[i10] & 255) << 8) | (address[i10 + 1] & 255));
                                        i10 += 2;
                                    }
                                }
                                lowerCase = gVar2.G0();
                            } else {
                                throw new AssertionError();
                            }
                        }
                        lowerCase = null;
                    } else {
                        i10 = 0;
                    }
                    byAddress = InetAddress.getByAddress(bArr);
                    if (byAddress != null) {
                    }
                    lowerCase = null;
                } catch (UnknownHostException unused) {
                    throw new AssertionError();
                }
            } else {
                str3 = hostName;
                try {
                    lowerCase = IDN.toASCII(substring).toLowerCase(Locale.US);
                    if (!lowerCase.isEmpty()) {
                        for (int i37 = 0; i37 < lowerCase.length(); i37++) {
                            char charAt2 = lowerCase.charAt(i37);
                            if (charAt2 > 31 && charAt2 < 127 && " #%/:?@[\\]".indexOf(charAt2) == -1) {
                            }
                            i16 = 1;
                        }
                    }
                } catch (IllegalArgumentException unused2) {
                }
                lowerCase = null;
            }
            if (lowerCase != null) {
                c0392a.f28801b = lowerCase;
                int port = inetSocketAddress.getPort();
                if (port > 0 && port <= 65535) {
                    c0392a.f28802c = port;
                    if (c0392a.f28800a != null) {
                        if (c0392a.f28801b != null) {
                            qp.a aVar = new qp.a(c0392a);
                            b.a aVar2 = new b.a();
                            aVar2.f28805a = aVar;
                            aVar2.a("Host", aVar.f28797a + ":" + aVar.f28798b);
                            aVar2.a("User-Agent", this.f26828c);
                            if (str != null && str2 != null) {
                                try {
                                    aVar2.a("Proxy-Authorization", "Basic " + mt.k.n((str + ":" + str2).getBytes("ISO-8859-1")).d());
                                } catch (UnsupportedEncodingException unused3) {
                                    throw new AssertionError();
                                }
                            }
                            if (aVar2.f28805a != null) {
                                return new qp.b(aVar2);
                            }
                            throw new IllegalStateException("url == null");
                        }
                        throw new IllegalStateException("host == null");
                    }
                    throw new IllegalStateException("scheme == null");
                }
                throw new IllegalArgumentException(ag.x.f("unexpected port: ", port));
            }
            throw new IllegalArgumentException("unexpected host: ".concat(str3));
        }
        throw new IllegalArgumentException("host == null");
    }

    public final void l(int i10, l0 l0Var, t.a aVar, boolean z10, pp.a aVar2, f0 f0Var) {
        synchronized (this.f26835k) {
            i iVar = (i) this.f26838n.remove(Integer.valueOf(i10));
            if (iVar != null) {
                if (aVar2 != null) {
                    this.f26833i.Z(i10, pp.a.CANCEL);
                }
                if (l0Var != null) {
                    i.b bVar = iVar.f26818t;
                    if (f0Var == null) {
                        f0Var = new f0();
                    }
                    bVar.j(l0Var, aVar, z10, f0Var);
                }
                if (!t()) {
                    v();
                    p(iVar);
                }
            }
        }
    }

    public final int m() {
        URI a10 = v0.a(this.f26827b);
        if (a10.getPort() != -1) {
            return a10.getPort();
        }
        return this.f26826a.getPort();
    }

    public final StatusException n() {
        synchronized (this.f26835k) {
            l0 l0Var = this.f26845v;
            if (l0Var != null) {
                return new StatusException(l0Var);
            }
            return new StatusException(l0.f23508n.h("Connection closed"));
        }
    }

    public final boolean o(int i10) {
        boolean z10;
        synchronized (this.f26835k) {
            if (i10 < this.f26837m) {
                z10 = true;
                if ((i10 & 1) == 1) {
                }
            }
            z10 = false;
        }
        return z10;
    }

    public final void p(i iVar) {
        if (this.f26849z && this.E.isEmpty() && this.f26838n.isEmpty()) {
            this.f26849z = false;
            m1 m1Var = this.G;
            if (m1Var != null) {
                synchronized (m1Var) {
                    if (!m1Var.f25004d) {
                        m1.e eVar = m1Var.f25005e;
                        if (eVar == m1.e.PING_SCHEDULED || eVar == m1.e.PING_DELAYED) {
                            m1Var.f25005e = m1.e.IDLE;
                        }
                        if (m1Var.f25005e == m1.e.PING_SENT) {
                            m1Var.f25005e = m1.e.IDLE_AND_PING_SENT;
                        }
                    }
                }
            }
        }
        if (iVar.f24619c) {
            this.P.d(iVar, false);
        }
    }

    public final void r() {
        synchronized (this.f26835k) {
            this.f26833i.B();
            pp.i iVar = new pp.i();
            iVar.b(7, this.f26831f);
            this.f26833i.r0(iVar);
            if (this.f26831f > 65535) {
                this.f26833i.f(0, r1 - 65535);
            }
        }
    }

    public final void s(int i10, pp.a aVar, l0 l0Var) {
        synchronized (this.f26835k) {
            if (this.f26845v == null) {
                this.f26845v = l0Var;
                this.h.e(l0Var);
            }
            if (aVar != null && !this.f26846w) {
                this.f26846w = true;
                this.f26833i.v(aVar, new byte[0]);
            }
            Iterator it = this.f26838n.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                if (((Integer) entry.getKey()).intValue() > i10) {
                    it.remove();
                    ((i) entry.getValue()).f26818t.j(l0Var, t.a.REFUSED, false, new f0());
                    p((i) entry.getValue());
                }
            }
            for (i iVar : this.E) {
                iVar.f26818t.j(l0Var, t.a.MISCARRIED, true, new f0());
                p(iVar);
            }
            this.E.clear();
            v();
        }
    }

    public final boolean t() {
        boolean z10 = false;
        while (true) {
            LinkedList linkedList = this.E;
            if (linkedList.isEmpty() || this.f26838n.size() >= this.D) {
                break;
            }
            u((i) linkedList.poll());
            z10 = true;
        }
        return z10;
    }

    public final String toString() {
        h.a c10 = wd.h.c(this);
        c10.a(this.f26836l.f23610c, "logId");
        c10.b(this.f26826a, "address");
        return c10.toString();
    }

    public final void u(i iVar) {
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13 = true;
        if (iVar.f26818t.L == -1) {
            z10 = true;
        } else {
            z10 = false;
        }
        aj.t.D("StreamId already assigned", z10);
        this.f26838n.put(Integer.valueOf(this.f26837m), iVar);
        if (!this.f26849z) {
            this.f26849z = true;
            m1 m1Var = this.G;
            if (m1Var != null) {
                m1Var.b();
            }
        }
        if (iVar.f24619c) {
            this.P.d(iVar, true);
        }
        i.b bVar = iVar.f26818t;
        int i10 = this.f26837m;
        if (bVar.L == -1) {
            z11 = true;
        } else {
            z11 = false;
        }
        aj.t.C("the stream has been started with id %s", i10, z11);
        bVar.L = i10;
        q qVar = bVar.G;
        bVar.K = new q.b(i10, qVar.f26884c, bVar);
        i.b bVar2 = i.this.f26818t;
        if (bVar2.f24629j != null) {
            z12 = true;
        } else {
            z12 = false;
        }
        aj.t.E(z12);
        synchronized (bVar2.f24719b) {
            aj.t.D("Already allocated", !bVar2.f24723f);
            bVar2.f24723f = true;
        }
        synchronized (bVar2.f24719b) {
            synchronized (bVar2.f24719b) {
                if (!bVar2.f24723f || bVar2.f24722e >= 32768 || bVar2.f24724g) {
                    z13 = false;
                }
            }
        }
        if (z13) {
            bVar2.f24629j.d();
        }
        g3 g3Var = bVar2.f24720c;
        g3Var.getClass();
        g3Var.f24895a.a();
        if (bVar.I) {
            bVar.F.E(i.this.f26820w, bVar.L, bVar.f26824y);
            for (androidx.datastore.preferences.protobuf.f fVar : i.this.f26816r.f24657a) {
                ((io.grpc.c) fVar).h0();
            }
            bVar.f26824y = null;
            mt.g gVar = bVar.f26825z;
            if (gVar.f23741b > 0) {
                bVar.G.a(bVar.A, bVar.K, gVar, bVar.B);
            }
            bVar.I = false;
        }
        g0.b bVar3 = iVar.f26814p.f23487a;
        if ((bVar3 != g0.b.UNARY && bVar3 != g0.b.SERVER_STREAMING) || iVar.f26820w) {
            this.f26833i.flush();
        }
        int i11 = this.f26837m;
        if (i11 >= 2147483645) {
            this.f26837m = a.e.API_PRIORITY_OTHER;
            s(a.e.API_PRIORITY_OTHER, pp.a.NO_ERROR, l0.f23508n.h("Stream ids exhausted"));
        } else {
            this.f26837m = i11 + 2;
        }
    }

    public final void v() {
        if (this.f26845v == null || !this.f26838n.isEmpty() || !this.E.isEmpty() || this.f26848y) {
            return;
        }
        this.f26848y = true;
        m1 m1Var = this.G;
        if (m1Var != null) {
            synchronized (m1Var) {
                m1.e eVar = m1Var.f25005e;
                m1.e eVar2 = m1.e.DISCONNECTED;
                if (eVar != eVar2) {
                    m1Var.f25005e = eVar2;
                    ScheduledFuture<?> scheduledFuture = m1Var.f25006f;
                    if (scheduledFuture != null) {
                        scheduledFuture.cancel(false);
                    }
                    ScheduledFuture<?> scheduledFuture2 = m1Var.f25007g;
                    if (scheduledFuture2 != null) {
                        scheduledFuture2.cancel(false);
                        m1Var.f25007g = null;
                    }
                }
            }
        }
        b1 b1Var = this.f26847x;
        if (b1Var != null) {
            StatusException n10 = n();
            synchronized (b1Var) {
                if (!b1Var.f24664d) {
                    b1Var.f24664d = true;
                    b1Var.f24665e = n10;
                    LinkedHashMap linkedHashMap = b1Var.f24663c;
                    b1Var.f24663c = null;
                    for (Map.Entry entry : linkedHashMap.entrySet()) {
                        try {
                            ((Executor) entry.getValue()).execute(new a1((u.a) entry.getKey(), n10));
                        } catch (Throwable th2) {
                            b1.f24660g.log(Level.SEVERE, "Failed to execute PingCallback", th2);
                        }
                    }
                }
            }
            this.f26847x = null;
        }
        if (!this.f26846w) {
            this.f26846w = true;
            this.f26833i.v(pp.a.NO_ERROR, new byte[0]);
        }
        this.f26833i.close();
    }

    /* compiled from: OkHttpClientTransport.java */
    /* loaded from: classes2.dex */
    public class b implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ CountDownLatch f26851a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ op.a f26852b;

        public b(CountDownLatch countDownLatch, op.a aVar) {
            this.f26851a = countDownLatch;
            this.f26852b = aVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            j jVar;
            d dVar;
            Socket j10;
            SSLSession sSLSession;
            Socket socket;
            k0 k0Var;
            try {
                this.f26851a.await();
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
            mt.x b9 = s.b(new a());
            try {
                try {
                    j jVar2 = j.this;
                    mp.u uVar = jVar2.Q;
                    if (uVar == null) {
                        j10 = jVar2.A.createSocket(jVar2.f26826a.getAddress(), j.this.f26826a.getPort());
                    } else {
                        SocketAddress socketAddress = uVar.f23593a;
                        if (socketAddress instanceof InetSocketAddress) {
                            j10 = j.j(jVar2, uVar.f23594b, (InetSocketAddress) socketAddress, uVar.f23595c, uVar.f23596d);
                        } else {
                            throw new StatusException(l0.f23507m.h("Unsupported SocketAddress implementation " + j.this.Q.f23593a.getClass()));
                        }
                    }
                    Socket socket2 = j10;
                    j jVar3 = j.this;
                    SSLSocketFactory sSLSocketFactory = jVar3.B;
                    if (sSLSocketFactory != null) {
                        HostnameVerifier hostnameVerifier = jVar3.C;
                        String str = jVar3.f26827b;
                        URI a10 = v0.a(str);
                        if (a10.getHost() != null) {
                            str = a10.getHost();
                        }
                        SSLSocket a11 = o.a(sSLSocketFactory, hostnameVerifier, socket2, str, j.this.m(), j.this.F);
                        sSLSession = a11.getSession();
                        socket = a11;
                    } else {
                        sSLSession = null;
                        socket = socket2;
                    }
                    socket.setTcpNoDelay(true);
                    mt.x b10 = s.b(s.f(socket));
                    this.f26852b.a(s.d(socket), socket);
                    j jVar4 = j.this;
                    io.grpc.a aVar = jVar4.u;
                    aVar.getClass();
                    a.C0241a c0241a = new a.C0241a(aVar);
                    c0241a.c(io.grpc.f.f17207a, socket.getRemoteSocketAddress());
                    c0241a.c(io.grpc.f.f17208b, socket.getLocalSocketAddress());
                    c0241a.c(io.grpc.f.f17209c, sSLSession);
                    a.b<k0> bVar = u0.f25269a;
                    if (sSLSession == null) {
                        k0Var = k0.NONE;
                    } else {
                        k0Var = k0.PRIVACY_AND_INTEGRITY;
                    }
                    c0241a.c(bVar, k0Var);
                    jVar4.u = c0241a.a();
                    j jVar5 = j.this;
                    jVar5.f26844t = new d(jVar5.f26832g.a(b10));
                    synchronized (j.this.f26835k) {
                        j.this.getClass();
                        if (sSLSession != null) {
                            j jVar6 = j.this;
                            new w.a(sSLSession);
                            jVar6.getClass();
                        }
                    }
                } catch (Throwable th2) {
                    j jVar7 = j.this;
                    jVar7.f26844t = new d(jVar7.f26832g.a(b9));
                    throw th2;
                }
            } catch (StatusException e10) {
                j.this.s(0, pp.a.INTERNAL_ERROR, e10.f17168a);
                jVar = j.this;
                dVar = new d(jVar.f26832g.a(b9));
                jVar.f26844t = dVar;
            } catch (Exception e11) {
                j.this.a(e11);
                jVar = j.this;
                dVar = new d(jVar.f26832g.a(b9));
                jVar.f26844t = dVar;
            }
        }

        /* compiled from: OkHttpClientTransport.java */
        /* loaded from: classes2.dex */
        public class a implements d0 {
            @Override // mt.d0
            public final long N(mt.g gVar, long j10) {
                return -1L;
            }

            @Override // mt.d0
            public final e0 e() {
                return e0.f23736d;
            }

            @Override // mt.d0, java.io.Closeable, java.lang.AutoCloseable
            public final void close() {
            }
        }
    }
}
