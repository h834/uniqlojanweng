package np;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.logging.Logger;
import mp.d;
import np.p1;
import wd.h;

/* compiled from: DelayedClientCall.java */
/* loaded from: classes2.dex */
public class d0<ReqT, RespT> extends mp.d<ReqT, RespT> {

    /* renamed from: j, reason: collision with root package name */
    public static final g f24725j;

    /* renamed from: a, reason: collision with root package name */
    public final ScheduledFuture<?> f24726a;

    /* renamed from: b, reason: collision with root package name */
    public final Executor f24727b;

    /* renamed from: c, reason: collision with root package name */
    public final mp.n f24728c;

    /* renamed from: d, reason: collision with root package name */
    public volatile boolean f24729d;

    /* renamed from: e, reason: collision with root package name */
    public d.a<RespT> f24730e;

    /* renamed from: f, reason: collision with root package name */
    public mp.d<ReqT, RespT> f24731f;

    /* renamed from: g, reason: collision with root package name */
    public mp.l0 f24732g;
    public List<Runnable> h = new ArrayList();

    /* renamed from: i, reason: collision with root package name */
    public i<RespT> f24733i;

    /* compiled from: DelayedClientCall.java */
    /* loaded from: classes2.dex */
    public class a extends z {

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ i f24734b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(d0 d0Var, i iVar) {
            super(d0Var.f24728c);
            this.f24734b = iVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // np.z
        public final void a() {
            List list;
            i iVar = this.f24734b;
            iVar.getClass();
            List arrayList = new ArrayList();
            while (true) {
                synchronized (iVar) {
                    if (iVar.f24749c.isEmpty()) {
                        iVar.f24749c = null;
                        iVar.f24748b = true;
                        return;
                    } else {
                        list = iVar.f24749c;
                        iVar.f24749c = arrayList;
                    }
                }
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((Runnable) it.next()).run();
                }
                list.clear();
                arrayList = list;
            }
        }
    }

    /* compiled from: DelayedClientCall.java */
    /* loaded from: classes2.dex */
    public class b implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ d.a f24735a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ mp.f0 f24736b;

        public b(d.a aVar, mp.f0 f0Var) {
            this.f24735a = aVar;
            this.f24736b = f0Var;
        }

        @Override // java.lang.Runnable
        public final void run() {
            d0.this.f24731f.e(this.f24735a, this.f24736b);
        }
    }

    /* compiled from: DelayedClientCall.java */
    /* loaded from: classes2.dex */
    public class c implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ mp.l0 f24738a;

        public c(mp.l0 l0Var) {
            this.f24738a = l0Var;
        }

        @Override // java.lang.Runnable
        public final void run() {
            mp.d<ReqT, RespT> dVar = d0.this.f24731f;
            mp.l0 l0Var = this.f24738a;
            dVar.a(l0Var.f23512b, l0Var.f23513c);
        }
    }

    /* compiled from: DelayedClientCall.java */
    /* loaded from: classes2.dex */
    public class d implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f24740a;

        public d(Object obj) {
            this.f24740a = obj;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public final void run() {
            d0.this.f24731f.d(this.f24740a);
        }
    }

    /* compiled from: DelayedClientCall.java */
    /* loaded from: classes2.dex */
    public class e implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f24742a;

        public e(int i10) {
            this.f24742a = i10;
        }

        @Override // java.lang.Runnable
        public final void run() {
            d0.this.f24731f.c(this.f24742a);
        }
    }

    /* compiled from: DelayedClientCall.java */
    /* loaded from: classes2.dex */
    public class f implements Runnable {
        public f() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            d0.this.f24731f.b();
        }
    }

    /* compiled from: DelayedClientCall.java */
    /* loaded from: classes2.dex */
    public final class h extends z {

        /* renamed from: b, reason: collision with root package name */
        public final d.a<RespT> f24745b;

        /* renamed from: c, reason: collision with root package name */
        public final mp.l0 f24746c;

        public h(d0 d0Var, d.a<RespT> aVar, mp.l0 l0Var) {
            super(d0Var.f24728c);
            this.f24745b = aVar;
            this.f24746c = l0Var;
        }

        @Override // np.z
        public final void a() {
            this.f24745b.a(new mp.f0(), this.f24746c);
        }
    }

    /* compiled from: DelayedClientCall.java */
    /* loaded from: classes2.dex */
    public static final class i<RespT> extends d.a<RespT> {

        /* renamed from: a, reason: collision with root package name */
        public final d.a<RespT> f24747a;

        /* renamed from: b, reason: collision with root package name */
        public volatile boolean f24748b;

        /* renamed from: c, reason: collision with root package name */
        public List<Runnable> f24749c = new ArrayList();

        /* compiled from: DelayedClientCall.java */
        /* loaded from: classes2.dex */
        public class a implements Runnable {

            /* renamed from: a, reason: collision with root package name */
            public final /* synthetic */ mp.f0 f24750a;

            public a(mp.f0 f0Var) {
                this.f24750a = f0Var;
            }

            @Override // java.lang.Runnable
            public final void run() {
                i.this.f24747a.b(this.f24750a);
            }
        }

        /* compiled from: DelayedClientCall.java */
        /* loaded from: classes2.dex */
        public class b implements Runnable {

            /* renamed from: a, reason: collision with root package name */
            public final /* synthetic */ Object f24752a;

            public b(Object obj) {
                this.f24752a = obj;
            }

            @Override // java.lang.Runnable
            public final void run() {
                i.this.f24747a.c(this.f24752a);
            }
        }

        /* compiled from: DelayedClientCall.java */
        /* loaded from: classes2.dex */
        public class c implements Runnable {
            public c() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                i.this.f24747a.d();
            }
        }

        public i(d.a<RespT> aVar) {
            this.f24747a = aVar;
        }

        @Override // mp.d.a
        public final void a(mp.f0 f0Var, mp.l0 l0Var) {
            e(new e0(this, l0Var, f0Var));
        }

        @Override // mp.d.a
        public final void b(mp.f0 f0Var) {
            if (this.f24748b) {
                this.f24747a.b(f0Var);
            } else {
                e(new a(f0Var));
            }
        }

        @Override // mp.d.a
        public final void c(RespT respt) {
            if (this.f24748b) {
                this.f24747a.c(respt);
            } else {
                e(new b(respt));
            }
        }

        @Override // mp.d.a
        public final void d() {
            if (this.f24748b) {
                this.f24747a.d();
            } else {
                e(new c());
            }
        }

        public final void e(Runnable runnable) {
            synchronized (this) {
                if (!this.f24748b) {
                    this.f24749c.add(runnable);
                } else {
                    runnable.run();
                }
            }
        }
    }

    static {
        Logger.getLogger(d0.class.getName());
        f24725j = new g();
    }

    public d0(Executor executor, p1.n nVar, mp.o oVar) {
        ScheduledFuture<?> schedule;
        aj.t.t(executor, "callExecutor");
        this.f24727b = executor;
        aj.t.t(nVar, "scheduler");
        mp.n b9 = mp.n.b();
        this.f24728c = b9;
        b9.getClass();
        if (oVar == null) {
            schedule = null;
        } else {
            TimeUnit timeUnit = TimeUnit.NANOSECONDS;
            long h10 = oVar.h(timeUnit);
            long abs = Math.abs(h10);
            TimeUnit timeUnit2 = TimeUnit.SECONDS;
            long nanos = abs / timeUnit2.toNanos(1L);
            long abs2 = Math.abs(h10) % timeUnit2.toNanos(1L);
            StringBuilder sb2 = new StringBuilder();
            if (h10 < 0) {
                sb2.append("ClientCall started after CallOptions deadline was exceeded. Deadline has been exceeded for ");
            } else {
                sb2.append("Deadline CallOptions will be exceeded in ");
            }
            sb2.append(nanos);
            sb2.append(String.format(Locale.US, ".%09d", Long.valueOf(abs2)));
            sb2.append("s. ");
            schedule = nVar.schedule(new c0(this, sb2), h10, timeUnit);
        }
        this.f24726a = schedule;
    }

    @Override // mp.d
    public final void a(String str, Throwable th2) {
        mp.l0 h10;
        mp.l0 l0Var = mp.l0.f23501f;
        if (str != null) {
            h10 = l0Var.h(str);
        } else {
            h10 = l0Var.h("Call cancelled without message");
        }
        if (th2 != null) {
            h10 = h10.g(th2);
        }
        g(h10, false);
    }

    @Override // mp.d
    public final void b() {
        h(new f());
    }

    @Override // mp.d
    public final void c(int i10) {
        if (this.f24729d) {
            this.f24731f.c(i10);
        } else {
            h(new e(i10));
        }
    }

    @Override // mp.d
    public final void d(ReqT reqt) {
        if (this.f24729d) {
            this.f24731f.d(reqt);
        } else {
            h(new d(reqt));
        }
    }

    @Override // mp.d
    public final void e(d.a<RespT> aVar, mp.f0 f0Var) {
        boolean z10;
        mp.l0 l0Var;
        boolean z11;
        if (this.f24730e == null) {
            z10 = true;
        } else {
            z10 = false;
        }
        aj.t.D("already started", z10);
        synchronized (this) {
            aj.t.t(aVar, "listener");
            this.f24730e = aVar;
            l0Var = this.f24732g;
            z11 = this.f24729d;
            if (!z11) {
                i<RespT> iVar = new i<>(aVar);
                this.f24733i = iVar;
                aVar = iVar;
            }
        }
        if (l0Var != null) {
            this.f24727b.execute(new h(this, aVar, l0Var));
        } else if (z11) {
            this.f24731f.e(aVar, f0Var);
        } else {
            h(new b(aVar, f0Var));
        }
    }

    public final void g(mp.l0 l0Var, boolean z10) {
        d.a<RespT> aVar;
        synchronized (this) {
            try {
                mp.d<ReqT, RespT> dVar = this.f24731f;
                boolean z11 = true;
                if (dVar == null) {
                    g gVar = f24725j;
                    if (dVar != null) {
                        z11 = false;
                    }
                    aj.t.B(dVar, "realCall already set to %s", z11);
                    ScheduledFuture<?> scheduledFuture = this.f24726a;
                    if (scheduledFuture != null) {
                        scheduledFuture.cancel(false);
                    }
                    this.f24731f = gVar;
                    aVar = this.f24730e;
                    this.f24732g = l0Var;
                    z11 = false;
                } else if (z10) {
                    return;
                } else {
                    aVar = null;
                }
                if (z11) {
                    h(new c(l0Var));
                } else {
                    if (aVar != null) {
                        this.f24727b.execute(new h(this, aVar, l0Var));
                    }
                    i();
                }
                f();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void h(Runnable runnable) {
        synchronized (this) {
            if (!this.f24729d) {
                this.h.add(runnable);
            } else {
                runnable.run();
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0031, code lost:
    
        if (r0.hasNext() == false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0033, code lost:
    
        ((java.lang.Runnable) r0.next()).run();
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0029, code lost:
    
        r0 = r1.iterator();
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0019  */
    /* JADX WARN: Removed duplicated region for block: B:21:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i() {
        i<RespT> iVar;
        List list;
        List arrayList = new ArrayList();
        while (true) {
            synchronized (this) {
                if (this.h.isEmpty()) {
                    break;
                }
                list = this.h;
                this.h = arrayList;
            }
            if (iVar == null) {
                this.f24727b.execute(new a(this, iVar));
                return;
            }
            return;
            list.clear();
            arrayList = list;
        }
        this.h = null;
        this.f24729d = true;
        iVar = this.f24733i;
        if (iVar == null) {
        }
    }

    public final String toString() {
        h.a c10 = wd.h.c(this);
        c10.b(this.f24731f, "realCall");
        return c10.toString();
    }

    /* compiled from: DelayedClientCall.java */
    /* loaded from: classes2.dex */
    public class g extends mp.d<Object, Object> {
        @Override // mp.d
        public final void b() {
        }

        @Override // mp.d
        public final void c(int i10) {
        }

        @Override // mp.d
        public final void d(Object obj) {
        }

        @Override // mp.d
        public final void a(String str, Throwable th2) {
        }

        @Override // mp.d
        public final void e(d.a<Object> aVar, mp.f0 f0Var) {
        }
    }

    public void f() {
    }
}
