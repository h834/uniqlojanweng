package np;

import io.grpc.c;
import java.io.InputStream;
import java.lang.Thread;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.logging.Logger;
import mp.f0;
import np.c3;
import np.t;

/* compiled from: RetriableStream.java */
/* loaded from: classes2.dex */
public abstract class n2<ReqT> implements np.s {
    public static final f0.b I;
    public static final f0.b J;
    public static final mp.l0 K;
    public static final Random L;
    public w A;
    public long B;
    public np.t C;
    public t D;
    public t E;
    public long F;
    public mp.l0 G;
    public boolean H;

    /* renamed from: a, reason: collision with root package name */
    public final mp.g0<ReqT, ?> f25029a;

    /* renamed from: b, reason: collision with root package name */
    public final Executor f25030b;

    /* renamed from: d, reason: collision with root package name */
    public final ScheduledExecutorService f25032d;

    /* renamed from: e, reason: collision with root package name */
    public final mp.f0 f25033e;

    /* renamed from: f, reason: collision with root package name */
    public final p2 f25034f;

    /* renamed from: i, reason: collision with root package name */
    public final x0 f25035i;

    /* renamed from: p, reason: collision with root package name */
    public final boolean f25036p;

    /* renamed from: r, reason: collision with root package name */
    public final s f25038r;

    /* renamed from: s, reason: collision with root package name */
    public final long f25039s;

    /* renamed from: t, reason: collision with root package name */
    public final long f25040t;
    public final b0 u;

    /* renamed from: c, reason: collision with root package name */
    public final mp.o0 f25031c = new mp.o0(new a());

    /* renamed from: q, reason: collision with root package name */
    public final Object f25037q = new Object();

    /* renamed from: v, reason: collision with root package name */
    public final yb.x1 f25041v = new yb.x1(6);

    /* renamed from: w, reason: collision with root package name */
    public volatile y f25042w = new y(new ArrayList(8), Collections.emptyList(), null, null, false, false, false, 0);

    /* renamed from: x, reason: collision with root package name */
    public final AtomicBoolean f25043x = new AtomicBoolean();

    /* renamed from: y, reason: collision with root package name */
    public final AtomicInteger f25044y = new AtomicInteger();

    /* renamed from: z, reason: collision with root package name */
    public final AtomicInteger f25045z = new AtomicInteger();

    /* compiled from: RetriableStream.java */
    /* loaded from: classes2.dex */
    public class a implements Thread.UncaughtExceptionHandler {
        @Override // java.lang.Thread.UncaughtExceptionHandler
        public final void uncaughtException(Thread thread, Throwable th2) {
            throw mp.l0.e(th2).h("Uncaught exception in the SynchronizationContext. Re-thrown.").a();
        }
    }

    /* compiled from: RetriableStream.java */
    /* loaded from: classes2.dex */
    public static final class a0 {

        /* renamed from: a, reason: collision with root package name */
        public np.s f25046a;

        /* renamed from: b, reason: collision with root package name */
        public boolean f25047b;

        /* renamed from: c, reason: collision with root package name */
        public boolean f25048c;

        /* renamed from: d, reason: collision with root package name */
        public final int f25049d;

        public a0(int i10) {
            this.f25049d = i10;
        }
    }

    /* compiled from: RetriableStream.java */
    /* loaded from: classes2.dex */
    public class b implements q {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f25050a;

        public b(String str) {
            this.f25050a = str;
        }

        @Override // np.n2.q
        public final void a(a0 a0Var) {
            a0Var.f25046a.m(this.f25050a);
        }
    }

    /* compiled from: RetriableStream.java */
    /* loaded from: classes2.dex */
    public static final class b0 {

        /* renamed from: a, reason: collision with root package name */
        public final int f25051a;

        /* renamed from: b, reason: collision with root package name */
        public final int f25052b;

        /* renamed from: c, reason: collision with root package name */
        public final int f25053c;

        /* renamed from: d, reason: collision with root package name */
        public final AtomicInteger f25054d;

        public b0(float f10, float f11) {
            AtomicInteger atomicInteger = new AtomicInteger();
            this.f25054d = atomicInteger;
            this.f25053c = (int) (f11 * 1000.0f);
            int i10 = (int) (f10 * 1000.0f);
            this.f25051a = i10;
            this.f25052b = i10 / 2;
            atomicInteger.set(i10);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b0)) {
                return false;
            }
            b0 b0Var = (b0) obj;
            if (this.f25051a == b0Var.f25051a && this.f25053c == b0Var.f25053c) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return Arrays.hashCode(new Object[]{Integer.valueOf(this.f25051a), Integer.valueOf(this.f25053c)});
        }
    }

    /* compiled from: RetriableStream.java */
    /* loaded from: classes2.dex */
    public class c implements q {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ mp.j f25055a;

        public c(mp.j jVar) {
            this.f25055a = jVar;
        }

        @Override // np.n2.q
        public final void a(a0 a0Var) {
            a0Var.f25046a.c(this.f25055a);
        }
    }

    /* compiled from: RetriableStream.java */
    /* loaded from: classes2.dex */
    public class d implements q {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ mp.o f25056a;

        public d(mp.o oVar) {
            this.f25056a = oVar;
        }

        @Override // np.n2.q
        public final void a(a0 a0Var) {
            a0Var.f25046a.j(this.f25056a);
        }
    }

    /* compiled from: RetriableStream.java */
    /* loaded from: classes2.dex */
    public class e implements q {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ mp.q f25057a;

        public e(mp.q qVar) {
            this.f25057a = qVar;
        }

        @Override // np.n2.q
        public final void a(a0 a0Var) {
            a0Var.f25046a.p(this.f25057a);
        }
    }

    /* compiled from: RetriableStream.java */
    /* loaded from: classes2.dex */
    public class f implements q {
        @Override // np.n2.q
        public final void a(a0 a0Var) {
            a0Var.f25046a.flush();
        }
    }

    /* compiled from: RetriableStream.java */
    /* loaded from: classes2.dex */
    public class g implements q {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ boolean f25058a;

        public g(boolean z10) {
            this.f25058a = z10;
        }

        @Override // np.n2.q
        public final void a(a0 a0Var) {
            a0Var.f25046a.z(this.f25058a);
        }
    }

    /* compiled from: RetriableStream.java */
    /* loaded from: classes2.dex */
    public class h implements q {
        @Override // np.n2.q
        public final void a(a0 a0Var) {
            a0Var.f25046a.n();
        }
    }

    /* compiled from: RetriableStream.java */
    /* loaded from: classes2.dex */
    public class i implements q {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f25059a;

        public i(int i10) {
            this.f25059a = i10;
        }

        @Override // np.n2.q
        public final void a(a0 a0Var) {
            a0Var.f25046a.h(this.f25059a);
        }
    }

    /* compiled from: RetriableStream.java */
    /* loaded from: classes2.dex */
    public class j implements q {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f25060a;

        public j(int i10) {
            this.f25060a = i10;
        }

        @Override // np.n2.q
        public final void a(a0 a0Var) {
            a0Var.f25046a.i(this.f25060a);
        }
    }

    /* compiled from: RetriableStream.java */
    /* loaded from: classes2.dex */
    public class k implements q {
        @Override // np.n2.q
        public final void a(a0 a0Var) {
            a0Var.f25046a.x();
        }
    }

    /* compiled from: RetriableStream.java */
    /* loaded from: classes2.dex */
    public class l implements q {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f25061a;

        public l(int i10) {
            this.f25061a = i10;
        }

        @Override // np.n2.q
        public final void a(a0 a0Var) {
            a0Var.f25046a.a(this.f25061a);
        }
    }

    /* compiled from: RetriableStream.java */
    /* loaded from: classes2.dex */
    public class m implements q {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f25062a;

        public m(Object obj) {
            this.f25062a = obj;
        }

        @Override // np.n2.q
        public final void a(a0 a0Var) {
            a0Var.f25046a.s(n2.this.f25029a.f23490d.b(this.f25062a));
            a0Var.f25046a.flush();
        }
    }

    /* compiled from: RetriableStream.java */
    /* loaded from: classes2.dex */
    public class n extends c.a {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ io.grpc.c f25064a;

        public n(r rVar) {
            this.f25064a = rVar;
        }

        @Override // io.grpc.c.a
        public final io.grpc.c a(c.b bVar, mp.f0 f0Var) {
            return this.f25064a;
        }
    }

    /* compiled from: RetriableStream.java */
    /* loaded from: classes2.dex */
    public class o implements Runnable {
        public o() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            n2 n2Var = n2.this;
            if (!n2Var.H) {
                n2Var.C.d();
            }
        }
    }

    /* compiled from: RetriableStream.java */
    /* loaded from: classes2.dex */
    public class p implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ mp.l0 f25066a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ t.a f25067b;

        /* renamed from: c, reason: collision with root package name */
        public final /* synthetic */ mp.f0 f25068c;

        public p(mp.l0 l0Var, t.a aVar, mp.f0 f0Var) {
            this.f25066a = l0Var;
            this.f25067b = aVar;
            this.f25068c = f0Var;
        }

        @Override // java.lang.Runnable
        public final void run() {
            n2 n2Var = n2.this;
            n2Var.H = true;
            n2Var.C.c(this.f25066a, this.f25067b, this.f25068c);
        }
    }

    /* compiled from: RetriableStream.java */
    /* loaded from: classes2.dex */
    public interface q {
        void a(a0 a0Var);
    }

    /* compiled from: RetriableStream.java */
    /* loaded from: classes2.dex */
    public class r extends io.grpc.c {

        /* renamed from: c, reason: collision with root package name */
        public final a0 f25070c;

        /* renamed from: d, reason: collision with root package name */
        public long f25071d;

        public r(a0 a0Var) {
            this.f25070c = a0Var;
        }

        @Override // androidx.datastore.preferences.protobuf.f
        public final void b0(long j10) {
            o2 o2Var;
            if (n2.this.f25042w.f25092f != null) {
                return;
            }
            synchronized (n2.this.f25037q) {
                if (n2.this.f25042w.f25092f == null) {
                    a0 a0Var = this.f25070c;
                    if (!a0Var.f25047b) {
                        long j11 = this.f25071d + j10;
                        this.f25071d = j11;
                        n2 n2Var = n2.this;
                        long j12 = n2Var.B;
                        if (j11 <= j12) {
                            return;
                        }
                        if (j11 > n2Var.f25039s) {
                            a0Var.f25048c = true;
                        } else {
                            long addAndGet = n2Var.f25038r.f25073a.addAndGet(j11 - j12);
                            n2 n2Var2 = n2.this;
                            n2Var2.B = this.f25071d;
                            if (addAndGet > n2Var2.f25040t) {
                                this.f25070c.f25048c = true;
                            }
                        }
                        a0 a0Var2 = this.f25070c;
                        if (a0Var2.f25048c) {
                            o2Var = n2.this.e(a0Var2);
                        } else {
                            o2Var = null;
                        }
                        if (o2Var != null) {
                            o2Var.run();
                        }
                    }
                }
            }
        }
    }

    /* compiled from: RetriableStream.java */
    /* loaded from: classes2.dex */
    public static final class s {

        /* renamed from: a, reason: collision with root package name */
        public final AtomicLong f25073a = new AtomicLong();
    }

    /* compiled from: RetriableStream.java */
    /* loaded from: classes2.dex */
    public static final class t {

        /* renamed from: a, reason: collision with root package name */
        public final Object f25074a;

        /* renamed from: b, reason: collision with root package name */
        public Future<?> f25075b;

        /* renamed from: c, reason: collision with root package name */
        public boolean f25076c;

        public t(Object obj) {
            this.f25074a = obj;
        }

        public final void a(ScheduledFuture scheduledFuture) {
            synchronized (this.f25074a) {
                if (!this.f25076c) {
                    this.f25075b = scheduledFuture;
                }
            }
        }
    }

    /* compiled from: RetriableStream.java */
    /* loaded from: classes2.dex */
    public final class u implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final t f25077a;

        /* compiled from: RetriableStream.java */
        /* loaded from: classes2.dex */
        public class a implements Runnable {

            /* renamed from: a, reason: collision with root package name */
            public final /* synthetic */ a0 f25079a;

            public a(a0 a0Var) {
                this.f25079a = a0Var;
            }

            @Override // java.lang.Runnable
            public final void run() {
                boolean z10;
                t tVar;
                synchronized (n2.this.f25037q) {
                    try {
                        u uVar = u.this;
                        z10 = true;
                        tVar = null;
                        if (!uVar.f25077a.f25076c) {
                            n2 n2Var = n2.this;
                            n2Var.f25042w = n2Var.f25042w.a(this.f25079a);
                            n2 n2Var2 = n2.this;
                            if (n2Var2.o(n2Var2.f25042w)) {
                                b0 b0Var = n2.this.u;
                                if (b0Var != null) {
                                    if (b0Var.f25054d.get() <= b0Var.f25052b) {
                                        z10 = false;
                                    }
                                    if (z10) {
                                    }
                                }
                                n2 n2Var3 = n2.this;
                                t tVar2 = new t(n2Var3.f25037q);
                                n2Var3.E = tVar2;
                                tVar = tVar2;
                                z10 = false;
                            }
                            n2 n2Var4 = n2.this;
                            y yVar = n2Var4.f25042w;
                            if (!yVar.h) {
                                yVar = new y(yVar.f25088b, yVar.f25089c, yVar.f25090d, yVar.f25092f, yVar.f25093g, yVar.f25087a, true, yVar.f25091e);
                            }
                            n2Var4.f25042w = yVar;
                            n2.this.E = null;
                            z10 = false;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                if (z10) {
                    a0 a0Var = this.f25079a;
                    a0Var.f25046a.v(new z(a0Var));
                    this.f25079a.f25046a.q(mp.l0.f23501f.h("Unneeded hedging"));
                } else {
                    if (tVar != null) {
                        n2 n2Var5 = n2.this;
                        tVar.a(n2Var5.f25032d.schedule(new u(tVar), n2Var5.f25035i.f25373b, TimeUnit.NANOSECONDS));
                    }
                    n2.this.k(this.f25079a);
                }
            }
        }

        public u(t tVar) {
            this.f25077a = tVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            n2 n2Var = n2.this;
            a0 f10 = n2Var.f(n2Var.f25042w.f25091e, false);
            if (f10 == null) {
                return;
            }
            n2.this.f25030b.execute(new a(f10));
        }
    }

    /* compiled from: RetriableStream.java */
    /* loaded from: classes2.dex */
    public static final class v {

        /* renamed from: a, reason: collision with root package name */
        public final boolean f25081a;

        /* renamed from: b, reason: collision with root package name */
        public final long f25082b;

        public v(long j10, boolean z10) {
            this.f25081a = z10;
            this.f25082b = j10;
        }
    }

    /* compiled from: RetriableStream.java */
    /* loaded from: classes2.dex */
    public static final class w {

        /* renamed from: a, reason: collision with root package name */
        public final mp.l0 f25083a;

        /* renamed from: b, reason: collision with root package name */
        public final t.a f25084b;

        /* renamed from: c, reason: collision with root package name */
        public final mp.f0 f25085c;

        public w(mp.l0 l0Var, t.a aVar, mp.f0 f0Var) {
            this.f25083a = l0Var;
            this.f25084b = aVar;
            this.f25085c = f0Var;
        }
    }

    /* compiled from: RetriableStream.java */
    /* loaded from: classes2.dex */
    public class x implements q {
        public x() {
        }

        @Override // np.n2.q
        public final void a(a0 a0Var) {
            a0Var.f25046a.v(new z(a0Var));
        }
    }

    /* compiled from: RetriableStream.java */
    /* loaded from: classes2.dex */
    public static final class y {

        /* renamed from: a, reason: collision with root package name */
        public final boolean f25087a;

        /* renamed from: b, reason: collision with root package name */
        public final List<q> f25088b;

        /* renamed from: c, reason: collision with root package name */
        public final Collection<a0> f25089c;

        /* renamed from: d, reason: collision with root package name */
        public final Collection<a0> f25090d;

        /* renamed from: e, reason: collision with root package name */
        public final int f25091e;

        /* renamed from: f, reason: collision with root package name */
        public final a0 f25092f;

        /* renamed from: g, reason: collision with root package name */
        public final boolean f25093g;
        public final boolean h;

        public y(List<q> list, Collection<a0> collection, Collection<a0> collection2, a0 a0Var, boolean z10, boolean z11, boolean z12, int i10) {
            boolean z13;
            boolean z14;
            boolean z15;
            this.f25088b = list;
            aj.t.t(collection, "drainedSubstreams");
            this.f25089c = collection;
            this.f25092f = a0Var;
            this.f25090d = collection2;
            this.f25093g = z10;
            this.f25087a = z11;
            this.h = z12;
            this.f25091e = i10;
            if (z11 && list != null) {
                z13 = false;
            } else {
                z13 = true;
            }
            aj.t.D("passThrough should imply buffer is null", z13);
            if (z11 && a0Var == null) {
                z14 = false;
            } else {
                z14 = true;
            }
            aj.t.D("passThrough should imply winningSubstream != null", z14);
            if (z11 && ((collection.size() != 1 || !collection.contains(a0Var)) && (collection.size() != 0 || !a0Var.f25047b))) {
                z15 = false;
            } else {
                z15 = true;
            }
            aj.t.D("passThrough should imply winningSubstream is drained", z15);
            aj.t.D("cancelled should imply committed", (z10 && a0Var == null) ? false : true);
        }

        public final y a(a0 a0Var) {
            boolean z10;
            Collection unmodifiableCollection;
            aj.t.D("hedging frozen", !this.h);
            if (this.f25092f == null) {
                z10 = true;
            } else {
                z10 = false;
            }
            aj.t.D("already committed", z10);
            Collection<a0> collection = this.f25090d;
            if (collection == null) {
                unmodifiableCollection = Collections.singleton(a0Var);
            } else {
                ArrayList arrayList = new ArrayList(collection);
                arrayList.add(a0Var);
                unmodifiableCollection = Collections.unmodifiableCollection(arrayList);
            }
            return new y(this.f25088b, this.f25089c, unmodifiableCollection, this.f25092f, this.f25093g, this.f25087a, this.h, this.f25091e + 1);
        }

        public final y b(a0 a0Var) {
            ArrayList arrayList = new ArrayList(this.f25090d);
            arrayList.remove(a0Var);
            return new y(this.f25088b, this.f25089c, Collections.unmodifiableCollection(arrayList), this.f25092f, this.f25093g, this.f25087a, this.h, this.f25091e);
        }

        public final y c(a0 a0Var, a0 a0Var2) {
            ArrayList arrayList = new ArrayList(this.f25090d);
            arrayList.remove(a0Var);
            arrayList.add(a0Var2);
            return new y(this.f25088b, this.f25089c, Collections.unmodifiableCollection(arrayList), this.f25092f, this.f25093g, this.f25087a, this.h, this.f25091e);
        }

        public final y d(a0 a0Var) {
            a0Var.f25047b = true;
            Collection<a0> collection = this.f25089c;
            if (collection.contains(a0Var)) {
                ArrayList arrayList = new ArrayList(collection);
                arrayList.remove(a0Var);
                return new y(this.f25088b, Collections.unmodifiableCollection(arrayList), this.f25090d, this.f25092f, this.f25093g, this.f25087a, this.h, this.f25091e);
            }
            return this;
        }

        public final y e(a0 a0Var) {
            boolean z10;
            List<q> list;
            boolean z11 = true;
            aj.t.D("Already passThrough", !this.f25087a);
            boolean z12 = a0Var.f25047b;
            Collection collection = this.f25089c;
            if (!z12) {
                if (collection.isEmpty()) {
                    collection = Collections.singletonList(a0Var);
                } else {
                    ArrayList arrayList = new ArrayList(collection);
                    arrayList.add(a0Var);
                    collection = Collections.unmodifiableCollection(arrayList);
                }
            }
            Collection collection2 = collection;
            a0 a0Var2 = this.f25092f;
            if (a0Var2 != null) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                if (a0Var2 != a0Var) {
                    z11 = false;
                }
                aj.t.D("Another RPC attempt has already committed", z11);
                list = null;
            } else {
                list = this.f25088b;
            }
            return new y(list, collection2, this.f25090d, this.f25092f, this.f25093g, z10, this.h, this.f25091e);
        }
    }

    /* compiled from: RetriableStream.java */
    /* loaded from: classes2.dex */
    public final class z implements np.t {

        /* renamed from: a, reason: collision with root package name */
        public final a0 f25094a;

        /* compiled from: RetriableStream.java */
        /* loaded from: classes2.dex */
        public class a implements Runnable {

            /* renamed from: a, reason: collision with root package name */
            public final /* synthetic */ mp.f0 f25096a;

            public a(mp.f0 f0Var) {
                this.f25096a = f0Var;
            }

            @Override // java.lang.Runnable
            public final void run() {
                n2.this.C.b(this.f25096a);
            }
        }

        /* compiled from: RetriableStream.java */
        /* loaded from: classes2.dex */
        public class b implements Runnable {

            /* renamed from: a, reason: collision with root package name */
            public final /* synthetic */ a0 f25098a;

            /* compiled from: RetriableStream.java */
            /* loaded from: classes2.dex */
            public class a implements Runnable {
                public a() {
                }

                @Override // java.lang.Runnable
                public final void run() {
                    b bVar = b.this;
                    n2 n2Var = n2.this;
                    a0 a0Var = bVar.f25098a;
                    f0.b bVar2 = n2.I;
                    n2Var.k(a0Var);
                }
            }

            public b(a0 a0Var) {
                this.f25098a = a0Var;
            }

            @Override // java.lang.Runnable
            public final void run() {
                n2.this.f25030b.execute(new a());
            }
        }

        /* compiled from: RetriableStream.java */
        /* loaded from: classes2.dex */
        public class c implements Runnable {
            public c() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                n2 n2Var = n2.this;
                n2Var.H = true;
                np.t tVar = n2Var.C;
                w wVar = n2Var.A;
                tVar.c(wVar.f25083a, wVar.f25084b, wVar.f25085c);
            }
        }

        /* compiled from: RetriableStream.java */
        /* loaded from: classes2.dex */
        public class d implements Runnable {

            /* renamed from: a, reason: collision with root package name */
            public final /* synthetic */ a0 f25102a;

            public d(a0 a0Var) {
                this.f25102a = a0Var;
            }

            @Override // java.lang.Runnable
            public final void run() {
                n2 n2Var = n2.this;
                f0.b bVar = n2.I;
                n2Var.k(this.f25102a);
            }
        }

        /* compiled from: RetriableStream.java */
        /* loaded from: classes2.dex */
        public class e implements Runnable {

            /* renamed from: a, reason: collision with root package name */
            public final /* synthetic */ c3.a f25104a;

            public e(c3.a aVar) {
                this.f25104a = aVar;
            }

            @Override // java.lang.Runnable
            public final void run() {
                n2.this.C.a(this.f25104a);
            }
        }

        /* compiled from: RetriableStream.java */
        /* loaded from: classes2.dex */
        public class f implements Runnable {
            public f() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                n2 n2Var = n2.this;
                if (!n2Var.H) {
                    n2Var.C.d();
                }
            }
        }

        public z(a0 a0Var) {
            this.f25094a = a0Var;
        }

        @Override // np.c3
        public final void a(c3.a aVar) {
            boolean z10;
            y yVar = n2.this.f25042w;
            if (yVar.f25092f != null) {
                z10 = true;
            } else {
                z10 = false;
            }
            aj.t.D("Headers should be received prior to messages.", z10);
            if (yVar.f25092f != this.f25094a) {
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
                n2.this.f25031c.execute(new e(aVar));
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:10:0x0035, code lost:
        
            if (r0 != null) goto L12;
         */
        /* JADX WARN: Code restructure failed: missing block: B:11:0x0037, code lost:
        
            r1 = r0.f25054d;
            r2 = r1.get();
            r3 = r0.f25051a;
         */
        /* JADX WARN: Code restructure failed: missing block: B:12:0x003f, code lost:
        
            if (r2 != r3) goto L15;
         */
        /* JADX WARN: Code restructure failed: missing block: B:14:0x004d, code lost:
        
            if (r1.compareAndSet(r2, java.lang.Math.min(r0.f25053c + r2, r3)) == false) goto L21;
         */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x004f, code lost:
        
            r5.f25095b.f25031c.execute(new np.n2.z.a(r5, r6));
         */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x005b, code lost:
        
            return;
         */
        @Override // np.t
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void b(mp.f0 f0Var) {
            if (this.f25094a.f25049d > 0) {
                f0.b bVar = n2.I;
                f0Var.a(bVar);
                f0Var.e(bVar, String.valueOf(this.f25094a.f25049d));
            }
            n2 n2Var = n2.this;
            a0 a0Var = this.f25094a;
            f0.b bVar2 = n2.I;
            o2 e10 = n2Var.e(a0Var);
            if (e10 != null) {
                n2Var.f25030b.execute(e10);
            }
            if (n2.this.f25042w.f25092f == this.f25094a) {
                b0 b0Var = n2.this.u;
            }
        }

        @Override // np.t
        public final void c(mp.l0 l0Var, t.a aVar, mp.f0 f0Var) {
            boolean z10;
            boolean z11;
            v vVar;
            long nanos;
            boolean z12;
            n2 n2Var;
            t tVar;
            boolean z13;
            boolean z14;
            synchronized (n2.this.f25037q) {
                n2 n2Var2 = n2.this;
                n2Var2.f25042w = n2Var2.f25042w.d(this.f25094a);
                n2.this.f25041v.f(l0Var.f23511a);
            }
            if (n2.this.f25045z.decrementAndGet() == Integer.MIN_VALUE) {
                n2.this.f25031c.execute(new c());
                return;
            }
            a0 a0Var = this.f25094a;
            if (a0Var.f25048c) {
                n2 n2Var3 = n2.this;
                o2 e10 = n2Var3.e(a0Var);
                if (e10 != null) {
                    n2Var3.f25030b.execute(e10);
                }
                if (n2.this.f25042w.f25092f == this.f25094a) {
                    n2.this.y(l0Var, aVar, f0Var);
                    return;
                }
                return;
            }
            t.a aVar2 = t.a.MISCARRIED;
            if (aVar == aVar2 && n2.this.f25044y.incrementAndGet() > 1000) {
                n2 n2Var4 = n2.this;
                o2 e11 = n2Var4.e(this.f25094a);
                if (e11 != null) {
                    n2Var4.f25030b.execute(e11);
                }
                if (n2.this.f25042w.f25092f == this.f25094a) {
                    n2.this.y(mp.l0.f23507m.h("Too many transparent retries. Might be a bug in gRPC").g(l0Var.a()), aVar, f0Var);
                    return;
                }
                return;
            }
            if (n2.this.f25042w.f25092f == null) {
                boolean z15 = true;
                if (aVar != aVar2 && (aVar != t.a.REFUSED || !n2.this.f25043x.compareAndSet(false, true))) {
                    if (aVar == t.a.DROPPED) {
                        n2 n2Var5 = n2.this;
                        if (n2Var5.f25036p) {
                            n2Var5.l();
                        }
                    } else {
                        n2.this.f25043x.set(true);
                        n2 n2Var6 = n2.this;
                        Integer num = null;
                        if (n2Var6.f25036p) {
                            String str = (String) f0Var.c(n2.J);
                            if (str != null) {
                                try {
                                    num = Integer.valueOf(str);
                                } catch (NumberFormatException unused) {
                                    num = -1;
                                }
                            }
                            n2 n2Var7 = n2.this;
                            boolean z16 = !n2Var7.f25035i.f25374c.contains(l0Var.f23511a);
                            if (n2Var7.u != null && (!z16 || (num != null && num.intValue() < 0))) {
                                b0 b0Var = n2Var7.u;
                                while (true) {
                                    AtomicInteger atomicInteger = b0Var.f25054d;
                                    int i10 = atomicInteger.get();
                                    if (i10 == 0) {
                                        break;
                                    }
                                    int i11 = i10 - 1000;
                                    if (atomicInteger.compareAndSet(i10, Math.max(i11, 0))) {
                                        if (i11 > b0Var.f25052b) {
                                            z14 = true;
                                        }
                                    }
                                }
                                z14 = false;
                                z13 = !z14;
                            } else {
                                z13 = false;
                            }
                            if (!z16 && !z13 && !l0Var.f() && num != null && num.intValue() > 0) {
                                num = 0;
                            }
                            if (z16 || z13) {
                                z15 = false;
                            }
                            if (z15) {
                                n2.d(n2.this, num);
                            }
                            synchronized (n2.this.f25037q) {
                                n2 n2Var8 = n2.this;
                                n2Var8.f25042w = n2Var8.f25042w.b(this.f25094a);
                                if (z15) {
                                    n2 n2Var9 = n2.this;
                                    if (n2Var9.o(n2Var9.f25042w) || !n2.this.f25042w.f25090d.isEmpty()) {
                                        return;
                                    }
                                }
                            }
                        } else {
                            p2 p2Var = n2Var6.f25034f;
                            long j10 = 0;
                            if (p2Var == null) {
                                vVar = new v(0L, false);
                            } else {
                                boolean contains = p2Var.f25213f.contains(l0Var.f23511a);
                                String str2 = (String) f0Var.c(n2.J);
                                if (str2 != null) {
                                    try {
                                        num = Integer.valueOf(str2);
                                    } catch (NumberFormatException unused2) {
                                        num = -1;
                                    }
                                }
                                if (n2Var6.u != null && (contains || (num != null && num.intValue() < 0))) {
                                    b0 b0Var2 = n2Var6.u;
                                    while (true) {
                                        AtomicInteger atomicInteger2 = b0Var2.f25054d;
                                        int i12 = atomicInteger2.get();
                                        if (i12 == 0) {
                                            break;
                                        }
                                        int i13 = i12 - 1000;
                                        if (atomicInteger2.compareAndSet(i12, Math.max(i13, 0))) {
                                            if (i13 > b0Var2.f25052b) {
                                                z12 = true;
                                            }
                                        }
                                    }
                                    z12 = false;
                                    z10 = !z12;
                                } else {
                                    z10 = false;
                                }
                                if (n2Var6.f25034f.f25208a > this.f25094a.f25049d + 1 && !z10) {
                                    if (num == null) {
                                        if (contains) {
                                            nanos = (long) (n2.L.nextDouble() * n2Var6.F);
                                            double d5 = n2Var6.F;
                                            p2 p2Var2 = n2Var6.f25034f;
                                            n2Var6.F = Math.min((long) (d5 * p2Var2.f25211d), p2Var2.f25210c);
                                            j10 = nanos;
                                            z11 = true;
                                        }
                                    } else if (num.intValue() >= 0) {
                                        nanos = TimeUnit.MILLISECONDS.toNanos(num.intValue());
                                        n2Var6.F = n2Var6.f25034f.f25209b;
                                        j10 = nanos;
                                        z11 = true;
                                    }
                                    vVar = new v(j10, z11);
                                }
                                z11 = false;
                                vVar = new v(j10, z11);
                            }
                            if (vVar.f25081a) {
                                a0 f10 = n2.this.f(this.f25094a.f25049d + 1, false);
                                if (f10 == null) {
                                    return;
                                }
                                synchronized (n2.this.f25037q) {
                                    n2Var = n2.this;
                                    tVar = new t(n2Var.f25037q);
                                    n2Var.D = tVar;
                                }
                                tVar.a(n2Var.f25032d.schedule(new b(f10), vVar.f25082b, TimeUnit.NANOSECONDS));
                                return;
                            }
                        }
                    }
                } else {
                    a0 f11 = n2.this.f(this.f25094a.f25049d, true);
                    if (f11 == null) {
                        return;
                    }
                    n2 n2Var10 = n2.this;
                    if (n2Var10.f25036p) {
                        synchronized (n2Var10.f25037q) {
                            n2 n2Var11 = n2.this;
                            n2Var11.f25042w = n2Var11.f25042w.c(this.f25094a, f11);
                        }
                    }
                    n2.this.f25030b.execute(new d(f11));
                    return;
                }
            }
            n2 n2Var12 = n2.this;
            o2 e12 = n2Var12.e(this.f25094a);
            if (e12 != null) {
                n2Var12.f25030b.execute(e12);
            }
            if (n2.this.f25042w.f25092f == this.f25094a) {
                n2.this.y(l0Var, aVar, f0Var);
            }
        }

        @Override // np.c3
        public final void d() {
            n2 n2Var = n2.this;
            if (!n2Var.b()) {
                return;
            }
            n2Var.f25031c.execute(new f());
        }
    }

    static {
        f0.a aVar = mp.f0.f23477d;
        BitSet bitSet = f0.d.f23482d;
        I = new f0.b("grpc-previous-rpc-attempts", aVar);
        J = new f0.b("grpc-retry-pushback-ms", aVar);
        K = mp.l0.f23501f.h("Stream thrown away because RetriableStream committed");
        L = new Random();
    }

    public n2(mp.g0<ReqT, ?> g0Var, mp.f0 f0Var, s sVar, long j10, long j11, Executor executor, ScheduledExecutorService scheduledExecutorService, p2 p2Var, x0 x0Var, b0 b0Var) {
        boolean z10;
        this.f25029a = g0Var;
        this.f25038r = sVar;
        this.f25039s = j10;
        this.f25040t = j11;
        this.f25030b = executor;
        this.f25032d = scheduledExecutorService;
        this.f25033e = f0Var;
        this.f25034f = p2Var;
        if (p2Var != null) {
            this.F = p2Var.f25209b;
        }
        this.f25035i = x0Var;
        if (p2Var != null && x0Var != null) {
            z10 = false;
        } else {
            z10 = true;
        }
        aj.t.n("Should not provide both retryPolicy and hedgingPolicy", z10);
        this.f25036p = x0Var != null;
        this.u = b0Var;
    }

    public static void d(n2 n2Var, Integer num) {
        n2Var.getClass();
        if (num != null) {
            if (num.intValue() < 0) {
                n2Var.l();
                return;
            }
            synchronized (n2Var.f25037q) {
                t tVar = n2Var.E;
                if (tVar != null) {
                    tVar.f25076c = true;
                    Future<?> future = tVar.f25075b;
                    t tVar2 = new t(n2Var.f25037q);
                    n2Var.E = tVar2;
                    if (future != null) {
                        future.cancel(false);
                    }
                    tVar2.a(n2Var.f25032d.schedule(new u(tVar2), num.intValue(), TimeUnit.MILLISECONDS));
                }
            }
        }
    }

    public final void A(ReqT reqt) {
        y yVar = this.f25042w;
        if (yVar.f25087a) {
            yVar.f25092f.f25046a.s(this.f25029a.f23490d.b(reqt));
        } else {
            g(new m(reqt));
        }
    }

    @Override // np.b3
    public final void a(int i10) {
        y yVar = this.f25042w;
        if (yVar.f25087a) {
            yVar.f25092f.f25046a.a(i10);
        } else {
            g(new l(i10));
        }
    }

    @Override // np.b3
    public final boolean b() {
        Iterator<a0> it = this.f25042w.f25089c.iterator();
        while (it.hasNext()) {
            if (it.next().f25046a.b()) {
                return true;
            }
        }
        return false;
    }

    @Override // np.b3
    public final void c(mp.j jVar) {
        g(new c(jVar));
    }

    public final o2 e(a0 a0Var) {
        boolean z10;
        Collection emptyList;
        boolean z11;
        List<q> list;
        Future<?> future;
        Future<?> future2;
        synchronized (this.f25037q) {
            if (this.f25042w.f25092f != null) {
                return null;
            }
            Collection<a0> collection = this.f25042w.f25089c;
            y yVar = this.f25042w;
            if (yVar.f25092f == null) {
                z10 = true;
            } else {
                z10 = false;
            }
            aj.t.D("Already committed", z10);
            if (yVar.f25089c.contains(a0Var)) {
                list = null;
                emptyList = Collections.singleton(a0Var);
                z11 = true;
            } else {
                emptyList = Collections.emptyList();
                z11 = false;
                list = yVar.f25088b;
            }
            this.f25042w = new y(list, emptyList, yVar.f25090d, a0Var, yVar.f25093g, z11, yVar.h, yVar.f25091e);
            this.f25038r.f25073a.addAndGet(-this.B);
            t tVar = this.D;
            if (tVar != null) {
                tVar.f25076c = true;
                Future<?> future3 = tVar.f25075b;
                this.D = null;
                future = future3;
            } else {
                future = null;
            }
            t tVar2 = this.E;
            if (tVar2 != null) {
                tVar2.f25076c = true;
                future2 = tVar2.f25075b;
                this.E = null;
            } else {
                future2 = null;
            }
            return new o2(this, collection, a0Var, future, future2);
        }
    }

    public final a0 f(int i10, boolean z10) {
        AtomicInteger atomicInteger;
        int i11;
        do {
            atomicInteger = this.f25045z;
            i11 = atomicInteger.get();
            if (i11 < 0) {
                return null;
            }
        } while (!atomicInteger.compareAndSet(i11, i11 + 1));
        a0 a0Var = new a0(i10);
        n nVar = new n(new r(a0Var));
        mp.f0 f0Var = new mp.f0();
        f0Var.d(this.f25033e);
        if (i10 > 0) {
            f0Var.e(I, String.valueOf(i10));
        }
        a0Var.f25046a = r(f0Var, nVar, i10, z10);
        return a0Var;
    }

    @Override // np.b3
    public final void flush() {
        y yVar = this.f25042w;
        if (yVar.f25087a) {
            yVar.f25092f.f25046a.flush();
        } else {
            g(new f());
        }
    }

    public final void g(q qVar) {
        Collection<a0> collection;
        synchronized (this.f25037q) {
            if (!this.f25042w.f25087a) {
                this.f25042w.f25088b.add(qVar);
            }
            collection = this.f25042w.f25089c;
        }
        Iterator<a0> it = collection.iterator();
        while (it.hasNext()) {
            qVar.a(it.next());
        }
    }

    @Override // np.s
    public final void h(int i10) {
        g(new i(i10));
    }

    @Override // np.s
    public final void i(int i10) {
        g(new j(i10));
    }

    @Override // np.s
    public final void j(mp.o oVar) {
        g(new d(oVar));
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0033, code lost:
    
        if (r1 == null) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0035, code lost:
    
        r8.f25031c.execute(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x003a, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x003b, code lost:
    
        if (r2 != false) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x003d, code lost:
    
        r9.f25046a.v(new np.n2.z(r8, r9));
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0047, code lost:
    
        r0 = r9.f25046a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x004d, code lost:
    
        if (r8.f25042w.f25092f != r9) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x004f, code lost:
    
        r9 = r8.G;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0054, code lost:
    
        r0.q(r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0057, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0052, code lost:
    
        r9 = np.n2.K;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0085, code lost:
    
        r0 = r3.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x008d, code lost:
    
        if (r0.hasNext() == false) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x008f, code lost:
    
        r4 = (np.n2.q) r0.next();
        r4.a(r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x009a, code lost:
    
        if ((r4 instanceof np.n2.x) == false) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x009c, code lost:
    
        r2 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x009d, code lost:
    
        r4 = r8.f25042w;
        r5 = r4.f25092f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00a1, code lost:
    
        if (r5 == null) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00a3, code lost:
    
        if (r5 == r9) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00a8, code lost:
    
        if (r4.f25093g == false) goto L66;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void k(a0 a0Var) {
        int min;
        int i10 = 0;
        o oVar = null;
        boolean z10 = false;
        ArrayList arrayList = null;
        while (true) {
            synchronized (this.f25037q) {
                y yVar = this.f25042w;
                a0 a0Var2 = yVar.f25092f;
                if (a0Var2 == null || a0Var2 == a0Var) {
                    if (!yVar.f25093g) {
                        if (i10 == yVar.f25088b.size()) {
                            this.f25042w = yVar.e(a0Var);
                            if (!b()) {
                                return;
                            } else {
                                oVar = new o();
                            }
                        } else {
                            if (a0Var.f25047b) {
                                return;
                            }
                            min = Math.min(i10 + 128, yVar.f25088b.size());
                            if (arrayList == null) {
                                arrayList = new ArrayList(yVar.f25088b.subList(i10, min));
                            } else {
                                arrayList.clear();
                                arrayList.addAll(yVar.f25088b.subList(i10, min));
                            }
                        }
                    }
                }
            }
            i10 = min;
        }
    }

    public final void l() {
        Future<?> future;
        synchronized (this.f25037q) {
            t tVar = this.E;
            future = null;
            if (tVar != null) {
                tVar.f25076c = true;
                Future<?> future2 = tVar.f25075b;
                this.E = null;
                future = future2;
            }
            y yVar = this.f25042w;
            if (!yVar.h) {
                yVar = new y(yVar.f25088b, yVar.f25089c, yVar.f25090d, yVar.f25092f, yVar.f25093g, yVar.f25087a, true, yVar.f25091e);
            }
            this.f25042w = yVar;
        }
        if (future != null) {
            future.cancel(false);
        }
    }

    @Override // np.s
    public final void m(String str) {
        g(new b(str));
    }

    @Override // np.s
    public final void n() {
        g(new h());
    }

    public final boolean o(y yVar) {
        if (yVar.f25092f == null) {
            if (yVar.f25091e < this.f25035i.f25372a && !yVar.h) {
                return true;
            }
        }
        return false;
    }

    @Override // np.s
    public final void p(mp.q qVar) {
        g(new e(qVar));
    }

    @Override // np.s
    public final void q(mp.l0 l0Var) {
        a0 a0Var;
        a0 a0Var2 = new a0(0);
        a0Var2.f25046a = new a7.g();
        o2 e10 = e(a0Var2);
        if (e10 != null) {
            synchronized (this.f25037q) {
                this.f25042w = this.f25042w.e(a0Var2);
            }
            e10.run();
            y(l0Var, t.a.PROCESSED, new mp.f0());
            return;
        }
        synchronized (this.f25037q) {
            if (this.f25042w.f25089c.contains(this.f25042w.f25092f)) {
                a0Var = this.f25042w.f25092f;
            } else {
                this.G = l0Var;
                a0Var = null;
            }
            y yVar = this.f25042w;
            this.f25042w = new y(yVar.f25088b, yVar.f25089c, yVar.f25090d, yVar.f25092f, true, yVar.f25087a, yVar.h, yVar.f25091e);
        }
        if (a0Var != null) {
            a0Var.f25046a.q(l0Var);
        }
    }

    public abstract np.s r(mp.f0 f0Var, n nVar, int i10, boolean z10);

    @Override // np.b3
    public final void s(InputStream inputStream) {
        throw new IllegalStateException("RetriableStream.writeMessage() should not be called directly");
    }

    public abstract void t();

    @Override // np.s
    public final void u(yb.x1 x1Var) {
        y yVar;
        synchronized (this.f25037q) {
            x1Var.g(this.f25041v, "closed");
            yVar = this.f25042w;
        }
        if (yVar.f25092f != null) {
            yb.x1 x1Var2 = new yb.x1(6);
            yVar.f25092f.f25046a.u(x1Var2);
            x1Var.g(x1Var2, "committed");
            return;
        }
        yb.x1 x1Var3 = new yb.x1(6);
        for (a0 a0Var : yVar.f25089c) {
            yb.x1 x1Var4 = new yb.x1(6);
            a0Var.f25046a.u(x1Var4);
            x1Var3.f(x1Var4);
        }
        x1Var.g(x1Var3, "open");
    }

    @Override // np.s
    public final void v(np.t tVar) {
        t tVar2;
        this.C = tVar;
        mp.l0 w10 = w();
        if (w10 != null) {
            q(w10);
            return;
        }
        synchronized (this.f25037q) {
            this.f25042w.f25088b.add(new x());
        }
        boolean z10 = false;
        a0 f10 = f(0, false);
        if (f10 == null) {
            return;
        }
        if (this.f25036p) {
            synchronized (this.f25037q) {
                try {
                    this.f25042w = this.f25042w.a(f10);
                    if (o(this.f25042w)) {
                        b0 b0Var = this.u;
                        if (b0Var != null) {
                            if (b0Var.f25054d.get() > b0Var.f25052b) {
                                z10 = true;
                            }
                            if (z10) {
                            }
                        }
                        tVar2 = new t(this.f25037q);
                        this.E = tVar2;
                    }
                    tVar2 = null;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            if (tVar2 != null) {
                tVar2.a(this.f25032d.schedule(new u(tVar2), this.f25035i.f25373b, TimeUnit.NANOSECONDS));
            }
        }
        k(f10);
    }

    public abstract mp.l0 w();

    @Override // np.b3
    public final void x() {
        g(new k());
    }

    public final void y(mp.l0 l0Var, t.a aVar, mp.f0 f0Var) {
        this.A = new w(l0Var, aVar, f0Var);
        if (this.f25045z.addAndGet(Integer.MIN_VALUE) == Integer.MIN_VALUE) {
            this.f25031c.execute(new p(l0Var, aVar, f0Var));
        }
    }

    @Override // np.s
    public final void z(boolean z10) {
        g(new g(z10));
    }
}
