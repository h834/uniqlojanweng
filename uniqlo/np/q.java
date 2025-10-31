package np;

import io.grpc.b;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
import mp.d;
import mp.f0;
import mp.g0;
import mp.h;
import mp.l0;
import mp.o;
import np.c3;
import np.p1;
import np.t;
import np.x1;
import wd.h;

/* compiled from: ClientCallImpl.java */
/* loaded from: classes2.dex */
public final class q<ReqT, RespT> extends mp.d<ReqT, RespT> {

    /* renamed from: t, reason: collision with root package name */
    public static final Logger f25214t = Logger.getLogger(q.class.getName());
    public static final byte[] u = "gzip".getBytes(Charset.forName("US-ASCII"));

    /* renamed from: v, reason: collision with root package name */
    public static final double f25215v = TimeUnit.SECONDS.toNanos(1) * 1.0d;

    /* renamed from: a, reason: collision with root package name */
    public final mp.g0<ReqT, RespT> f25216a;

    /* renamed from: b, reason: collision with root package name */
    public final aq.c f25217b;

    /* renamed from: c, reason: collision with root package name */
    public final Executor f25218c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f25219d;

    /* renamed from: e, reason: collision with root package name */
    public final m f25220e;

    /* renamed from: f, reason: collision with root package name */
    public final mp.n f25221f;

    /* renamed from: g, reason: collision with root package name */
    public volatile ScheduledFuture<?> f25222g;
    public final boolean h;

    /* renamed from: i, reason: collision with root package name */
    public io.grpc.b f25223i;

    /* renamed from: j, reason: collision with root package name */
    public s f25224j;

    /* renamed from: k, reason: collision with root package name */
    public volatile boolean f25225k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f25226l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f25227m;

    /* renamed from: n, reason: collision with root package name */
    public final c f25228n;

    /* renamed from: p, reason: collision with root package name */
    public final ScheduledExecutorService f25230p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f25231q;

    /* renamed from: o, reason: collision with root package name */
    public final q<ReqT, RespT>.d f25229o = new d(this);

    /* renamed from: r, reason: collision with root package name */
    public mp.q f25232r = mp.q.f23545d;

    /* renamed from: s, reason: collision with root package name */
    public mp.k f25233s = mp.k.f23497b;

    /* compiled from: ClientCallImpl.java */
    /* loaded from: classes2.dex */
    public class a extends z {

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ d.a f25234b;

        /* renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f25235c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(d.a aVar, String str) {
            super(q.this.f25221f);
            this.f25234b = aVar;
            this.f25235c = str;
        }

        @Override // np.z
        public final void a() {
            mp.l0 h = mp.l0.f23507m.h(String.format("Unable to find compressor by name %s", this.f25235c));
            mp.f0 f0Var = new mp.f0();
            q.this.getClass();
            this.f25234b.a(f0Var, h);
        }
    }

    /* compiled from: ClientCallImpl.java */
    /* loaded from: classes2.dex */
    public class b implements t {

        /* renamed from: a, reason: collision with root package name */
        public final d.a<RespT> f25237a;

        /* renamed from: b, reason: collision with root package name */
        public mp.l0 f25238b;

        /* compiled from: ClientCallImpl.java */
        /* loaded from: classes2.dex */
        public final class a extends z {

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ mp.f0 f25240b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(mp.f0 f0Var) {
                super(q.this.f25221f);
                this.f25240b = f0Var;
            }

            @Override // np.z
            public final void a() {
                b bVar = b.this;
                aq.b.c();
                try {
                    aq.c cVar = q.this.f25217b;
                    aq.b.a();
                    aq.b.f6223a.getClass();
                    if (bVar.f25238b == null) {
                        try {
                            bVar.f25237a.b(this.f25240b);
                        } catch (Throwable th2) {
                            mp.l0 h = mp.l0.f23501f.g(th2).h("Failed to read headers");
                            bVar.f25238b = h;
                            q.this.f25224j.q(h);
                        }
                    }
                    aq.b.f6223a.getClass();
                } catch (Throwable th3) {
                    try {
                        aq.b.f6223a.getClass();
                    } catch (Throwable th4) {
                        th3.addSuppressed(th4);
                    }
                    throw th3;
                }
            }
        }

        /* compiled from: ClientCallImpl.java */
        /* renamed from: np.q$b$b, reason: collision with other inner class name */
        /* loaded from: classes2.dex */
        public final class C0337b extends z {

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ c3.a f25242b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0337b(c3.a aVar) {
                super(q.this.f25221f);
                this.f25242b = aVar;
            }

            @Override // np.z
            public final void a() {
                aq.b.c();
                try {
                    aq.c cVar = q.this.f25217b;
                    aq.b.a();
                    aq.a aVar = aq.b.f6223a;
                    aVar.getClass();
                    b();
                    aVar.getClass();
                } catch (Throwable th2) {
                    try {
                        aq.b.f6223a.getClass();
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                    }
                    throw th2;
                }
            }

            public final void b() {
                b bVar = b.this;
                mp.l0 l0Var = bVar.f25238b;
                q qVar = q.this;
                c3.a aVar = this.f25242b;
                if (l0Var != null) {
                    Logger logger = v0.f25283a;
                    while (true) {
                        InputStream next = aVar.next();
                        if (next != null) {
                            v0.b(next);
                        } else {
                            return;
                        }
                    }
                } else {
                    while (true) {
                        try {
                            InputStream next2 = aVar.next();
                            if (next2 != null) {
                                try {
                                    bVar.f25237a.c(qVar.f25216a.f23491e.a(next2));
                                    next2.close();
                                } catch (Throwable th2) {
                                    v0.b(next2);
                                    throw th2;
                                }
                            } else {
                                return;
                            }
                        } catch (Throwable th3) {
                            Logger logger2 = v0.f25283a;
                            while (true) {
                                InputStream next3 = aVar.next();
                                if (next3 != null) {
                                    v0.b(next3);
                                } else {
                                    mp.l0 h = mp.l0.f23501f.g(th3).h("Failed to read message.");
                                    bVar.f25238b = h;
                                    qVar.f25224j.q(h);
                                    return;
                                }
                            }
                        }
                    }
                }
            }
        }

        /* compiled from: ClientCallImpl.java */
        /* loaded from: classes2.dex */
        public final class c extends z {
            public c() {
                super(q.this.f25221f);
            }

            @Override // np.z
            public final void a() {
                b bVar = b.this;
                aq.b.c();
                try {
                    aq.c cVar = q.this.f25217b;
                    aq.b.a();
                    aq.b.f6223a.getClass();
                    if (bVar.f25238b == null) {
                        try {
                            bVar.f25237a.d();
                        } catch (Throwable th2) {
                            mp.l0 h = mp.l0.f23501f.g(th2).h("Failed to call onReady.");
                            bVar.f25238b = h;
                            q.this.f25224j.q(h);
                        }
                    }
                    aq.b.f6223a.getClass();
                } catch (Throwable th3) {
                    try {
                        aq.b.f6223a.getClass();
                    } catch (Throwable th4) {
                        th3.addSuppressed(th4);
                    }
                    throw th3;
                }
            }
        }

        public b(d.a<RespT> aVar) {
            aj.t.t(aVar, "observer");
            this.f25237a = aVar;
        }

        @Override // np.c3
        public final void a(c3.a aVar) {
            q qVar = q.this;
            aq.b.c();
            try {
                aq.c cVar = qVar.f25217b;
                aq.b.a();
                aq.b.b();
                qVar.f25218c.execute(new C0337b(aVar));
                aq.b.f6223a.getClass();
            } catch (Throwable th2) {
                try {
                    aq.b.f6223a.getClass();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        }

        @Override // np.t
        public final void b(mp.f0 f0Var) {
            q qVar = q.this;
            aq.b.c();
            try {
                aq.c cVar = qVar.f25217b;
                aq.b.a();
                aq.b.b();
                qVar.f25218c.execute(new a(f0Var));
                aq.b.f6223a.getClass();
            } catch (Throwable th2) {
                try {
                    aq.b.f6223a.getClass();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        }

        @Override // np.t
        public final void c(mp.l0 l0Var, t.a aVar, mp.f0 f0Var) {
            aq.b.c();
            try {
                aq.c cVar = q.this.f25217b;
                aq.b.a();
                e(l0Var, f0Var);
                aq.b.f6223a.getClass();
            } catch (Throwable th2) {
                try {
                    aq.b.f6223a.getClass();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        }

        @Override // np.c3
        public final void d() {
            q qVar = q.this;
            if (qVar.f25216a.f23487a.clientSendsOneMessage()) {
                return;
            }
            aq.b.c();
            try {
                aq.b.a();
                aq.b.b();
                qVar.f25218c.execute(new c());
                aq.b.f6223a.getClass();
            } catch (Throwable th2) {
                try {
                    aq.b.f6223a.getClass();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        }

        public final void e(mp.l0 l0Var, mp.f0 f0Var) {
            q qVar = q.this;
            mp.o oVar = qVar.f25223i.f17180a;
            qVar.f25221f.getClass();
            if (oVar == null) {
                oVar = null;
            }
            if (l0Var.f23511a == l0.a.CANCELLED && oVar != null && oVar.e()) {
                yb.x1 x1Var = new yb.x1(6);
                qVar.f25224j.u(x1Var);
                l0Var = mp.l0.h.b("ClientCall was cancelled at or after deadline. " + x1Var);
                f0Var = new mp.f0();
            }
            aq.b.b();
            qVar.f25218c.execute(new r(this, l0Var, f0Var));
        }
    }

    /* compiled from: ClientCallImpl.java */
    /* loaded from: classes2.dex */
    public interface c {
    }

    /* compiled from: ClientCallImpl.java */
    /* loaded from: classes2.dex */
    public final class d {
        public d(q qVar) {
        }
    }

    /* compiled from: ClientCallImpl.java */
    /* loaded from: classes2.dex */
    public class e implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final long f25245a;

        public e(long j10) {
            this.f25245a = j10;
        }

        @Override // java.lang.Runnable
        public final void run() {
            double longValue;
            yb.x1 x1Var = new yb.x1(6);
            q qVar = q.this;
            qVar.f25224j.u(x1Var);
            long j10 = this.f25245a;
            long abs = Math.abs(j10);
            TimeUnit timeUnit = TimeUnit.SECONDS;
            long nanos = abs / timeUnit.toNanos(1L);
            long abs2 = Math.abs(j10) % timeUnit.toNanos(1L);
            StringBuilder sb2 = new StringBuilder("deadline exceeded after ");
            if (j10 < 0) {
                sb2.append('-');
            }
            sb2.append(nanos);
            Locale locale = Locale.US;
            sb2.append(String.format(locale, ".%09d", Long.valueOf(abs2)));
            sb2.append("s. ");
            Object[] objArr = new Object[1];
            if (((Long) qVar.f25223i.a(io.grpc.c.f17199b)) == null) {
                longValue = 0.0d;
            } else {
                longValue = r4.longValue() / q.f25215v;
            }
            objArr[0] = Double.valueOf(longValue);
            sb2.append(String.format(locale, "Name resolution delay %.9f seconds. ", objArr));
            sb2.append(x1Var);
            qVar.f25224j.q(mp.l0.h.b(sb2.toString()));
        }
    }

    public q(mp.g0 g0Var, Executor executor, io.grpc.b bVar, p1.d dVar, ScheduledExecutorService scheduledExecutorService, m mVar) {
        this.f25216a = g0Var;
        String str = g0Var.f23488b;
        System.identityHashCode(this);
        aq.a aVar = aq.b.f6223a;
        aVar.getClass();
        this.f25217b = aq.a.f6221a;
        boolean z10 = true;
        if (executor == ce.c.INSTANCE) {
            this.f25218c = new t2();
            this.f25219d = true;
        } else {
            this.f25218c = new u2(executor);
            this.f25219d = false;
        }
        this.f25220e = mVar;
        this.f25221f = mp.n.b();
        g0.b bVar2 = g0.b.UNARY;
        g0.b bVar3 = g0Var.f23487a;
        if (bVar3 != bVar2 && bVar3 != g0.b.SERVER_STREAMING) {
            z10 = false;
        }
        this.h = z10;
        this.f25223i = bVar;
        this.f25228n = dVar;
        this.f25230p = scheduledExecutorService;
        aVar.getClass();
    }

    @Override // mp.d
    public final void a(String str, Throwable th2) {
        aq.b.c();
        try {
            aq.b.a();
            f(str, th2);
            aq.b.f6223a.getClass();
        } catch (Throwable th3) {
            try {
                aq.b.f6223a.getClass();
            } catch (Throwable th4) {
                th3.addSuppressed(th4);
            }
            throw th3;
        }
    }

    @Override // mp.d
    public final void b() {
        boolean z10;
        aq.b.c();
        try {
            aq.b.a();
            if (this.f25224j != null) {
                z10 = true;
            } else {
                z10 = false;
            }
            aj.t.D("Not started", z10);
            aj.t.D("call was cancelled", !this.f25226l);
            aj.t.D("call already half-closed", !this.f25227m);
            this.f25227m = true;
            this.f25224j.n();
            aq.b.f6223a.getClass();
        } catch (Throwable th2) {
            try {
                aq.b.f6223a.getClass();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    @Override // mp.d
    public final void c(int i10) {
        boolean z10;
        aq.b.c();
        try {
            aq.b.a();
            boolean z11 = true;
            if (this.f25224j != null) {
                z10 = true;
            } else {
                z10 = false;
            }
            aj.t.D("Not started", z10);
            if (i10 < 0) {
                z11 = false;
            }
            aj.t.n("Number requested must be non-negative", z11);
            this.f25224j.a(i10);
            aq.b.f6223a.getClass();
        } catch (Throwable th2) {
            try {
                aq.b.f6223a.getClass();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    @Override // mp.d
    public final void d(ReqT reqt) {
        aq.b.c();
        try {
            aq.b.a();
            h(reqt);
            aq.b.f6223a.getClass();
        } catch (Throwable th2) {
            try {
                aq.b.f6223a.getClass();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    @Override // mp.d
    public final void e(d.a<RespT> aVar, mp.f0 f0Var) {
        aq.b.c();
        try {
            aq.b.a();
            i(aVar, f0Var);
            aq.b.f6223a.getClass();
        } catch (Throwable th2) {
            try {
                aq.b.f6223a.getClass();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    public final void f(String str, Throwable th2) {
        mp.l0 h;
        if (str == null && th2 == null) {
            th2 = new CancellationException("Cancelled without a message or cause");
            f25214t.log(Level.WARNING, "Cancelling without a message or cause is suboptimal", th2);
        }
        if (this.f25226l) {
            return;
        }
        this.f25226l = true;
        try {
            if (this.f25224j != null) {
                mp.l0 l0Var = mp.l0.f23501f;
                if (str != null) {
                    h = l0Var.h(str);
                } else {
                    h = l0Var.h("Call cancelled without message");
                }
                if (th2 != null) {
                    h = h.g(th2);
                }
                this.f25224j.q(h);
            }
        } finally {
            g();
        }
    }

    public final void g() {
        this.f25221f.getClass();
        ScheduledFuture<?> scheduledFuture = this.f25222g;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
    }

    public final void h(ReqT reqt) {
        boolean z10;
        if (this.f25224j != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        aj.t.D("Not started", z10);
        aj.t.D("call was cancelled", !this.f25226l);
        aj.t.D("call was half-closed", !this.f25227m);
        try {
            s sVar = this.f25224j;
            if (sVar instanceof n2) {
                ((n2) sVar).A(reqt);
            } else {
                sVar.s(this.f25216a.f23490d.b(reqt));
            }
            if (!this.h) {
                this.f25224j.flush();
            }
        } catch (Error e10) {
            this.f25224j.q(mp.l0.f23501f.h("Client sendMessage() failed with Error"));
            throw e10;
        } catch (RuntimeException e11) {
            this.f25224j.q(mp.l0.f23501f.g(e11).h("Failed to stream message"));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0069, code lost:
    
        if (r9 < 0) goto L22;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v14, types: [byte[], java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r9v8, types: [byte[], java.io.Serializable] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(d.a<RespT> aVar, mp.f0 f0Var) {
        boolean z10;
        mp.j jVar;
        mp.o oVar;
        boolean z11;
        boolean z12;
        String str;
        double longValue;
        p2 p2Var;
        x0 x0Var;
        s t1Var;
        boolean z13;
        boolean z14;
        boolean z15;
        boolean z16;
        io.grpc.b bVar;
        char c10;
        if (this.f25224j == null) {
            z10 = true;
        } else {
            z10 = false;
        }
        aj.t.D("Already started", z10);
        aj.t.D("call was cancelled", !this.f25226l);
        aj.t.t(aVar, "observer");
        aj.t.t(f0Var, "headers");
        this.f25221f.getClass();
        io.grpc.b bVar2 = this.f25223i;
        b.C0242b<x1.a> c0242b = x1.a.f25381g;
        x1.a aVar2 = (x1.a) bVar2.a(c0242b);
        if (aVar2 != null) {
            Long l10 = aVar2.f25382a;
            if (l10 != null) {
                long longValue2 = l10.longValue();
                TimeUnit timeUnit = TimeUnit.NANOSECONDS;
                if (timeUnit != null) {
                    mp.o oVar2 = new mp.o(timeUnit.toNanos(longValue2));
                    mp.o oVar3 = this.f25223i.f17180a;
                    if (oVar3 != null) {
                        oVar2.d(oVar3);
                        long j10 = oVar2.f23532b - oVar3.f23532b;
                        if (j10 < 0) {
                            c10 = 65535;
                        } else if (j10 > 0) {
                            c10 = 1;
                        } else {
                            c10 = 0;
                        }
                    }
                    io.grpc.b bVar3 = this.f25223i;
                    bVar3.getClass();
                    b.a b9 = io.grpc.b.b(bVar3);
                    b9.f17189a = oVar2;
                    this.f25223i = new io.grpc.b(b9);
                } else {
                    o.a aVar3 = mp.o.f23527d;
                    throw new NullPointerException("units");
                }
            }
            Boolean bool = aVar2.f25383b;
            if (bool != null) {
                if (bool.booleanValue()) {
                    io.grpc.b bVar4 = this.f25223i;
                    bVar4.getClass();
                    b.a b10 = io.grpc.b.b(bVar4);
                    b10.h = Boolean.TRUE;
                    bVar = new io.grpc.b(b10);
                } else {
                    io.grpc.b bVar5 = this.f25223i;
                    bVar5.getClass();
                    b.a b11 = io.grpc.b.b(bVar5);
                    b11.h = Boolean.FALSE;
                    bVar = new io.grpc.b(b11);
                }
                this.f25223i = bVar;
            }
            Integer num = aVar2.f25384c;
            if (num != null) {
                io.grpc.b bVar6 = this.f25223i;
                Integer num2 = bVar6.f17187i;
                if (num2 != null) {
                    int min = Math.min(num2.intValue(), num.intValue());
                    if (min >= 0) {
                        z16 = true;
                    } else {
                        z16 = false;
                    }
                    aj.t.l("invalid maxsize %s", min, z16);
                    b.a b12 = io.grpc.b.b(bVar6);
                    b12.f17196i = Integer.valueOf(min);
                    this.f25223i = new io.grpc.b(b12);
                } else {
                    int intValue = num.intValue();
                    if (intValue >= 0) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    aj.t.l("invalid maxsize %s", intValue, z15);
                    b.a b13 = io.grpc.b.b(bVar6);
                    b13.f17196i = Integer.valueOf(intValue);
                    this.f25223i = new io.grpc.b(b13);
                }
            }
            Integer num3 = aVar2.f25385d;
            if (num3 != null) {
                io.grpc.b bVar7 = this.f25223i;
                Integer num4 = bVar7.f17188j;
                if (num4 != null) {
                    int min2 = Math.min(num4.intValue(), num3.intValue());
                    if (min2 >= 0) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    aj.t.l("invalid maxsize %s", min2, z14);
                    b.a b14 = io.grpc.b.b(bVar7);
                    b14.f17197j = Integer.valueOf(min2);
                    this.f25223i = new io.grpc.b(b14);
                } else {
                    int intValue2 = num3.intValue();
                    if (intValue2 >= 0) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    aj.t.l("invalid maxsize %s", intValue2, z13);
                    b.a b15 = io.grpc.b.b(bVar7);
                    b15.f17197j = Integer.valueOf(intValue2);
                    this.f25223i = new io.grpc.b(b15);
                }
            }
        }
        String str2 = this.f25223i.f17184e;
        h.b bVar8 = h.b.f23495a;
        if (str2 != null) {
            jVar = (mp.j) this.f25233s.f23498a.get(str2);
            if (jVar == null) {
                this.f25224j = a7.g.f357x;
                this.f25218c.execute(new a(aVar, str2));
                return;
            }
        } else {
            jVar = bVar8;
        }
        mp.q qVar = this.f25232r;
        boolean z17 = this.f25231q;
        f0Var.a(v0.h);
        f0.b bVar9 = v0.f25286d;
        f0Var.a(bVar9);
        if (jVar != bVar8) {
            f0Var.e(bVar9, jVar.a());
        }
        f0.f fVar = v0.f25287e;
        f0Var.a(fVar);
        ?? r22 = qVar.f23547b;
        if (r22.length != 0) {
            f0Var.e(fVar, r22);
        }
        f0Var.a(v0.f25288f);
        f0.f fVar2 = v0.f25289g;
        f0Var.a(fVar2);
        if (z17) {
            f0Var.e(fVar2, u);
        }
        mp.o oVar4 = this.f25223i.f17180a;
        this.f25221f.getClass();
        if (oVar4 == null) {
            oVar = null;
        } else {
            oVar = oVar4;
        }
        if (oVar != null && oVar.e()) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (!z11) {
            this.f25221f.getClass();
            mp.o oVar5 = this.f25223i.f17180a;
            Level level = Level.FINE;
            Logger logger = f25214t;
            if (logger.isLoggable(level) && oVar != null && oVar.equals(null)) {
                TimeUnit timeUnit2 = TimeUnit.NANOSECONDS;
                long max = Math.max(0L, oVar.h(timeUnit2));
                Locale locale = Locale.US;
                StringBuilder sb2 = new StringBuilder(String.format(locale, "Call timeout set to '%d' ns, due to context deadline.", Long.valueOf(max)));
                if (oVar5 == null) {
                    sb2.append(" Explicit call timeout was not set.");
                } else {
                    sb2.append(String.format(locale, " Explicit call timeout was '%d' ns.", Long.valueOf(oVar5.h(timeUnit2))));
                }
                logger.fine(sb2.toString());
            }
            c cVar = this.f25228n;
            mp.g0<ReqT, RespT> g0Var = this.f25216a;
            io.grpc.b bVar10 = this.f25223i;
            mp.n nVar = this.f25221f;
            p1.d dVar = (p1.d) cVar;
            if (!p1.this.X) {
                u a10 = dVar.a(new h2(g0Var, f0Var, bVar10));
                mp.n a11 = nVar.a();
                try {
                    t1Var = a10.c(g0Var, f0Var, bVar10, v0.c(bVar10, f0Var, 0, false));
                } finally {
                    nVar.c(a11);
                }
            } else {
                x1.a aVar4 = (x1.a) bVar10.a(c0242b);
                if (aVar4 == null) {
                    p2Var = null;
                } else {
                    p2Var = aVar4.f25386e;
                }
                if (aVar4 == null) {
                    x0Var = null;
                } else {
                    x0Var = aVar4.f25387f;
                }
                t1Var = new t1(dVar, g0Var, f0Var, bVar10, p2Var, x0Var, nVar);
            }
            this.f25224j = t1Var;
        } else {
            io.grpc.c[] c11 = v0.c(this.f25223i, f0Var, 0, false);
            mp.o oVar6 = this.f25223i.f17180a;
            this.f25221f.getClass();
            if (oVar6 == null) {
                z12 = false;
            } else {
                z12 = true;
            }
            if (z12) {
                str = "CallOptions";
            } else {
                str = "Context";
            }
            Long l11 = (Long) this.f25223i.a(io.grpc.c.f17199b);
            Object[] objArr = new Object[3];
            objArr[0] = str;
            double h = oVar.h(TimeUnit.NANOSECONDS);
            double d5 = f25215v;
            objArr[1] = Double.valueOf(h / d5);
            if (l11 == null) {
                longValue = 0.0d;
            } else {
                longValue = l11.longValue() / d5;
            }
            objArr[2] = Double.valueOf(longValue);
            this.f25224j = new l0(mp.l0.h.h(String.format("ClientCall started after %s deadline was exceeded %.9f seconds ago. Name resolution delay %.9f seconds.", objArr)), c11);
        }
        if (this.f25219d) {
            this.f25224j.x();
        }
        String str3 = this.f25223i.f17182c;
        if (str3 != null) {
            this.f25224j.m(str3);
        }
        Integer num5 = this.f25223i.f17187i;
        if (num5 != null) {
            this.f25224j.h(num5.intValue());
        }
        Integer num6 = this.f25223i.f17188j;
        if (num6 != null) {
            this.f25224j.i(num6.intValue());
        }
        if (oVar != null) {
            this.f25224j.j(oVar);
        }
        this.f25224j.c(jVar);
        boolean z18 = this.f25231q;
        if (z18) {
            this.f25224j.z(z18);
        }
        this.f25224j.p(this.f25232r);
        m mVar = this.f25220e;
        mVar.f24996b.b();
        mVar.f24995a.a();
        this.f25224j.v(new b(aVar));
        mp.n nVar2 = this.f25221f;
        q<ReqT, RespT>.d dVar2 = this.f25229o;
        ce.c cVar2 = ce.c.INSTANCE;
        nVar2.getClass();
        if (dVar2 != null) {
            if (cVar2 != null) {
                if (oVar != null) {
                    this.f25221f.getClass();
                    if (!oVar.equals(null) && this.f25230p != null) {
                        TimeUnit timeUnit3 = TimeUnit.NANOSECONDS;
                        long h10 = oVar.h(timeUnit3);
                        this.f25222g = this.f25230p.schedule(new n1(new e(h10)), h10, timeUnit3);
                    }
                }
                if (this.f25225k) {
                    g();
                    return;
                }
                return;
            }
            throw new NullPointerException("executor");
        }
        throw new NullPointerException("cancellationListener");
    }

    public final String toString() {
        h.a c10 = wd.h.c(this);
        c10.b(this.f25216a, "method");
        return c10.toString();
    }
}
