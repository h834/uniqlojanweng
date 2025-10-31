package r5;

import a2.p;
import ag.x;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;

/* compiled from: AbstractFuture.java */
/* loaded from: classes.dex */
public abstract class a<V> implements ce.e<V> {

    /* renamed from: d, reason: collision with root package name */
    public static final boolean f29011d = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));

    /* renamed from: e, reason: collision with root package name */
    public static final Logger f29012e = Logger.getLogger(a.class.getName());

    /* renamed from: f, reason: collision with root package name */
    public static final AbstractC0400a f29013f;

    /* renamed from: i, reason: collision with root package name */
    public static final Object f29014i;

    /* renamed from: a, reason: collision with root package name */
    public volatile Object f29015a;

    /* renamed from: b, reason: collision with root package name */
    public volatile d f29016b;

    /* renamed from: c, reason: collision with root package name */
    public volatile h f29017c;

    /* compiled from: AbstractFuture.java */
    /* renamed from: r5.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0400a {
        public abstract boolean a(a<?> aVar, d dVar, d dVar2);

        public abstract boolean b(a<?> aVar, Object obj, Object obj2);

        public abstract boolean c(a<?> aVar, h hVar, h hVar2);

        public abstract void d(h hVar, h hVar2);

        public abstract void e(h hVar, Thread thread);
    }

    /* compiled from: AbstractFuture.java */
    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: c, reason: collision with root package name */
        public static final b f29018c;

        /* renamed from: d, reason: collision with root package name */
        public static final b f29019d;

        /* renamed from: a, reason: collision with root package name */
        public final boolean f29020a;

        /* renamed from: b, reason: collision with root package name */
        public final Throwable f29021b;

        static {
            if (a.f29011d) {
                f29019d = null;
                f29018c = null;
            } else {
                f29019d = new b(null, false);
                f29018c = new b(null, true);
            }
        }

        public b(Throwable th2, boolean z10) {
            this.f29020a = z10;
            this.f29021b = th2;
        }
    }

    /* compiled from: AbstractFuture.java */
    /* loaded from: classes.dex */
    public static final class c {

        /* renamed from: b, reason: collision with root package name */
        public static final c f29022b = new c(new C0401a());

        /* renamed from: a, reason: collision with root package name */
        public final Throwable f29023a;

        /* compiled from: AbstractFuture.java */
        /* renamed from: r5.a$c$a, reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public class C0401a extends Throwable {
            public C0401a() {
                super("Failure occurred while trying to finish a future.");
            }

            @Override // java.lang.Throwable
            public final synchronized Throwable fillInStackTrace() {
                return this;
            }
        }

        public c(Throwable th2) {
            boolean z10 = a.f29011d;
            th2.getClass();
            this.f29023a = th2;
        }
    }

    /* compiled from: AbstractFuture.java */
    /* loaded from: classes.dex */
    public static final class d {

        /* renamed from: d, reason: collision with root package name */
        public static final d f29024d = new d(null, null);

        /* renamed from: a, reason: collision with root package name */
        public final Runnable f29025a;

        /* renamed from: b, reason: collision with root package name */
        public final Executor f29026b;

        /* renamed from: c, reason: collision with root package name */
        public d f29027c;

        public d(Runnable runnable, Executor executor) {
            this.f29025a = runnable;
            this.f29026b = executor;
        }
    }

    /* compiled from: AbstractFuture.java */
    /* loaded from: classes.dex */
    public static final class e extends AbstractC0400a {

        /* renamed from: a, reason: collision with root package name */
        public final AtomicReferenceFieldUpdater<h, Thread> f29028a;

        /* renamed from: b, reason: collision with root package name */
        public final AtomicReferenceFieldUpdater<h, h> f29029b;

        /* renamed from: c, reason: collision with root package name */
        public final AtomicReferenceFieldUpdater<a, h> f29030c;

        /* renamed from: d, reason: collision with root package name */
        public final AtomicReferenceFieldUpdater<a, d> f29031d;

        /* renamed from: e, reason: collision with root package name */
        public final AtomicReferenceFieldUpdater<a, Object> f29032e;

        public e(AtomicReferenceFieldUpdater<h, Thread> atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater<h, h> atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater<a, h> atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater<a, d> atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater<a, Object> atomicReferenceFieldUpdater5) {
            this.f29028a = atomicReferenceFieldUpdater;
            this.f29029b = atomicReferenceFieldUpdater2;
            this.f29030c = atomicReferenceFieldUpdater3;
            this.f29031d = atomicReferenceFieldUpdater4;
            this.f29032e = atomicReferenceFieldUpdater5;
        }

        @Override // r5.a.AbstractC0400a
        public final boolean a(a<?> aVar, d dVar, d dVar2) {
            AtomicReferenceFieldUpdater<a, d> atomicReferenceFieldUpdater;
            do {
                atomicReferenceFieldUpdater = this.f29031d;
                if (atomicReferenceFieldUpdater.compareAndSet(aVar, dVar, dVar2)) {
                    return true;
                }
            } while (atomicReferenceFieldUpdater.get(aVar) == dVar);
            return false;
        }

        @Override // r5.a.AbstractC0400a
        public final boolean b(a<?> aVar, Object obj, Object obj2) {
            AtomicReferenceFieldUpdater<a, Object> atomicReferenceFieldUpdater;
            do {
                atomicReferenceFieldUpdater = this.f29032e;
                if (atomicReferenceFieldUpdater.compareAndSet(aVar, obj, obj2)) {
                    return true;
                }
            } while (atomicReferenceFieldUpdater.get(aVar) == obj);
            return false;
        }

        @Override // r5.a.AbstractC0400a
        public final boolean c(a<?> aVar, h hVar, h hVar2) {
            AtomicReferenceFieldUpdater<a, h> atomicReferenceFieldUpdater;
            do {
                atomicReferenceFieldUpdater = this.f29030c;
                if (atomicReferenceFieldUpdater.compareAndSet(aVar, hVar, hVar2)) {
                    return true;
                }
            } while (atomicReferenceFieldUpdater.get(aVar) == hVar);
            return false;
        }

        @Override // r5.a.AbstractC0400a
        public final void d(h hVar, h hVar2) {
            this.f29029b.lazySet(hVar, hVar2);
        }

        @Override // r5.a.AbstractC0400a
        public final void e(h hVar, Thread thread) {
            this.f29028a.lazySet(hVar, thread);
        }
    }

    /* compiled from: AbstractFuture.java */
    /* loaded from: classes.dex */
    public static final class f<V> implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final a<V> f29033a;

        /* renamed from: b, reason: collision with root package name */
        public final ce.e<? extends V> f29034b;

        public f(a<V> aVar, ce.e<? extends V> eVar) {
            this.f29033a = aVar;
            this.f29034b = eVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (this.f29033a.f29015a != this) {
                return;
            }
            if (a.f29013f.b(this.f29033a, this, a.f(this.f29034b))) {
                a.b(this.f29033a);
            }
        }
    }

    /* compiled from: AbstractFuture.java */
    /* loaded from: classes.dex */
    public static final class g extends AbstractC0400a {
        @Override // r5.a.AbstractC0400a
        public final boolean a(a<?> aVar, d dVar, d dVar2) {
            synchronized (aVar) {
                if (aVar.f29016b == dVar) {
                    aVar.f29016b = dVar2;
                    return true;
                }
                return false;
            }
        }

        @Override // r5.a.AbstractC0400a
        public final boolean b(a<?> aVar, Object obj, Object obj2) {
            synchronized (aVar) {
                if (aVar.f29015a == obj) {
                    aVar.f29015a = obj2;
                    return true;
                }
                return false;
            }
        }

        @Override // r5.a.AbstractC0400a
        public final boolean c(a<?> aVar, h hVar, h hVar2) {
            synchronized (aVar) {
                if (aVar.f29017c == hVar) {
                    aVar.f29017c = hVar2;
                    return true;
                }
                return false;
            }
        }

        @Override // r5.a.AbstractC0400a
        public final void d(h hVar, h hVar2) {
            hVar.f29037b = hVar2;
        }

        @Override // r5.a.AbstractC0400a
        public final void e(h hVar, Thread thread) {
            hVar.f29036a = thread;
        }
    }

    /* compiled from: AbstractFuture.java */
    /* loaded from: classes.dex */
    public static final class h {

        /* renamed from: c, reason: collision with root package name */
        public static final h f29035c = new h(0);

        /* renamed from: a, reason: collision with root package name */
        public volatile Thread f29036a;

        /* renamed from: b, reason: collision with root package name */
        public volatile h f29037b;

        public h(int i10) {
        }

        public h() {
            a.f29013f.e(this, Thread.currentThread());
        }
    }

    static {
        AbstractC0400a gVar;
        try {
            gVar = new e(AtomicReferenceFieldUpdater.newUpdater(h.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(h.class, h.class, "b"), AtomicReferenceFieldUpdater.newUpdater(a.class, h.class, "c"), AtomicReferenceFieldUpdater.newUpdater(a.class, d.class, "b"), AtomicReferenceFieldUpdater.newUpdater(a.class, Object.class, "a"));
            th = null;
        } catch (Throwable th2) {
            th = th2;
            gVar = new g();
        }
        f29013f = gVar;
        if (th != null) {
            f29012e.log(Level.SEVERE, "SafeAtomicHelper is broken!", th);
        }
        f29014i = new Object();
    }

    public static void b(a<?> aVar) {
        d dVar;
        d dVar2;
        d dVar3 = null;
        while (true) {
            h hVar = aVar.f29017c;
            if (f29013f.c(aVar, hVar, h.f29035c)) {
                while (hVar != null) {
                    Thread thread = hVar.f29036a;
                    if (thread != null) {
                        hVar.f29036a = null;
                        LockSupport.unpark(thread);
                    }
                    hVar = hVar.f29037b;
                }
                do {
                    dVar = aVar.f29016b;
                } while (!f29013f.a(aVar, dVar, d.f29024d));
                while (true) {
                    dVar2 = dVar3;
                    dVar3 = dVar;
                    if (dVar3 == null) {
                        break;
                    }
                    dVar = dVar3.f29027c;
                    dVar3.f29027c = dVar2;
                }
                while (dVar2 != null) {
                    dVar3 = dVar2.f29027c;
                    Runnable runnable = dVar2.f29025a;
                    if (runnable instanceof f) {
                        f fVar = (f) runnable;
                        aVar = fVar.f29033a;
                        if (aVar.f29015a == fVar) {
                            if (f29013f.b(aVar, fVar, f(fVar.f29034b))) {
                                break;
                            }
                        } else {
                            continue;
                        }
                    } else {
                        c(runnable, dVar2.f29026b);
                    }
                    dVar2 = dVar3;
                }
                return;
            }
        }
    }

    public static void c(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e10) {
            f29012e.log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e10);
        }
    }

    public static Object f(ce.e<?> eVar) {
        Object obj;
        if (eVar instanceof a) {
            Object obj2 = ((a) eVar).f29015a;
            if (obj2 instanceof b) {
                b bVar = (b) obj2;
                if (bVar.f29020a) {
                    if (bVar.f29021b != null) {
                        return new b(bVar.f29021b, false);
                    }
                    return b.f29019d;
                }
                return obj2;
            }
            return obj2;
        }
        boolean isCancelled = eVar.isCancelled();
        boolean z10 = true;
        if ((!f29011d) & isCancelled) {
            return b.f29019d;
        }
        boolean z11 = false;
        while (true) {
            try {
                try {
                    obj = eVar.get();
                    break;
                } catch (InterruptedException unused) {
                    z11 = z10;
                } catch (Throwable th2) {
                    if (z11) {
                        Thread.currentThread().interrupt();
                    }
                    throw th2;
                }
            } catch (CancellationException e10) {
                if (!isCancelled) {
                    return new c(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: " + eVar, e10));
                }
                return new b(e10, false);
            } catch (ExecutionException e11) {
                return new c(e11.getCause());
            } catch (Throwable th3) {
                return new c(th3);
            }
        }
        if (z11) {
            Thread.currentThread().interrupt();
        }
        if (obj == null) {
            return f29014i;
        }
        return obj;
    }

    public final void a(StringBuilder sb2) {
        V v4;
        String valueOf;
        boolean z10 = false;
        while (true) {
            try {
                try {
                    v4 = get();
                    break;
                } catch (InterruptedException unused) {
                    z10 = true;
                } catch (Throwable th2) {
                    if (z10) {
                        Thread.currentThread().interrupt();
                    }
                    throw th2;
                }
            } catch (CancellationException unused2) {
                sb2.append("CANCELLED");
                return;
            } catch (RuntimeException e10) {
                sb2.append("UNKNOWN, cause=[");
                sb2.append(e10.getClass());
                sb2.append(" thrown from get()]");
                return;
            } catch (ExecutionException e11) {
                sb2.append("FAILURE, cause=[");
                sb2.append(e11.getCause());
                sb2.append("]");
                return;
            }
        }
        if (z10) {
            Thread.currentThread().interrupt();
        }
        sb2.append("SUCCESS, result=[");
        if (v4 == this) {
            valueOf = "this future";
        } else {
            valueOf = String.valueOf(v4);
        }
        sb2.append(valueOf);
        sb2.append("]");
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z10) {
        boolean z11;
        b bVar;
        boolean z12;
        Object obj = this.f29015a;
        if (obj == null) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (!(z11 | (obj instanceof f))) {
            return false;
        }
        if (f29011d) {
            bVar = new b(new CancellationException("Future.cancel() was called."), z10);
        } else if (z10) {
            bVar = b.f29018c;
        } else {
            bVar = b.f29019d;
        }
        a<V> aVar = this;
        boolean z13 = false;
        while (true) {
            if (f29013f.b(aVar, obj, bVar)) {
                b(aVar);
                if (!(obj instanceof f)) {
                    return true;
                }
                ce.e<? extends V> eVar = ((f) obj).f29034b;
                if (eVar instanceof a) {
                    aVar = (a) eVar;
                    obj = aVar.f29015a;
                    if (obj == null) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    if (!(z12 | (obj instanceof f))) {
                        return true;
                    }
                    z13 = true;
                } else {
                    eVar.cancel(z10);
                    return true;
                }
            } else {
                obj = aVar.f29015a;
                if (!(obj instanceof f)) {
                    return z13;
                }
            }
        }
    }

    @Override // ce.e
    public final void d(Runnable runnable, Executor executor) {
        runnable.getClass();
        executor.getClass();
        d dVar = this.f29016b;
        d dVar2 = d.f29024d;
        if (dVar != dVar2) {
            d dVar3 = new d(runnable, executor);
            do {
                dVar3.f29027c = dVar;
                if (f29013f.a(this, dVar, dVar3)) {
                    return;
                } else {
                    dVar = this.f29016b;
                }
            } while (dVar != dVar2);
        }
        c(runnable, executor);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final V e(Object obj) {
        if (!(obj instanceof b)) {
            if (!(obj instanceof c)) {
                if (obj == f29014i) {
                    return null;
                }
                return obj;
            }
            throw new ExecutionException(((c) obj).f29023a);
        }
        Throwable th2 = ((b) obj).f29021b;
        CancellationException cancellationException = new CancellationException("Task was cancelled.");
        cancellationException.initCause(th2);
        throw cancellationException;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String g() {
        String valueOf;
        Object obj = this.f29015a;
        if (obj instanceof f) {
            StringBuilder sb2 = new StringBuilder("setFuture=[");
            ce.e<? extends V> eVar = ((f) obj).f29034b;
            if (eVar == this) {
                valueOf = "this future";
            } else {
                valueOf = String.valueOf(eVar);
            }
            return a0.a.n(sb2, valueOf, "]");
        }
        if (this instanceof ScheduledFuture) {
            return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00bc  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:45:0x00ad -> B:33:0x00b3). Please report as a decompilation issue!!! */
    @Override // java.util.concurrent.Future
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final V get(long j10, TimeUnit timeUnit) {
        a<V> aVar;
        a<V> aVar2;
        long j11;
        TimeUnit timeUnit2;
        long nanos = timeUnit.toNanos(j10);
        if (!Thread.interrupted()) {
            Object obj = this.f29015a;
            boolean z10 = true;
            if ((obj != null) & (!(obj instanceof f))) {
                return e(obj);
            }
            long j12 = 0;
            long nanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
            if (nanos >= 1000) {
                h hVar = this.f29017c;
                h hVar2 = h.f29035c;
                if (hVar != hVar2) {
                    h hVar3 = new h();
                    do {
                        AbstractC0400a abstractC0400a = f29013f;
                        abstractC0400a.d(hVar3, hVar);
                        if (abstractC0400a.c(this, hVar, hVar3)) {
                            do {
                                LockSupport.parkNanos(this, nanos);
                                if (!Thread.interrupted()) {
                                    Object obj2 = this.f29015a;
                                    if ((obj2 != null) & (!(obj2 instanceof f))) {
                                        return e(obj2);
                                    }
                                    nanos = nanoTime - System.nanoTime();
                                } else {
                                    h(hVar3);
                                    throw new InterruptedException();
                                }
                            } while (nanos >= 1000);
                            h(hVar3);
                            aVar = this;
                            aVar2 = aVar;
                            j11 = nanos;
                            timeUnit2 = timeUnit;
                            j12 = 0;
                            if (j11 > j12) {
                                Object obj3 = aVar2.f29015a;
                                if ((obj3 != null) & (!(obj3 instanceof f))) {
                                    return aVar2.e(obj3);
                                }
                                if (!Thread.interrupted()) {
                                    j11 = nanoTime - System.nanoTime();
                                    j12 = 0;
                                    if (j11 > j12) {
                                    }
                                } else {
                                    throw new InterruptedException();
                                }
                            } else {
                                String aVar3 = aVar.toString();
                                String obj4 = timeUnit.toString();
                                Locale locale = Locale.ROOT;
                                String lowerCase = obj4.toLowerCase(locale);
                                String str = "Waited " + j10 + " " + timeUnit.toString().toLowerCase(locale);
                                if (j11 + 1000 < 0) {
                                    String h10 = a0.f.h(str, " (plus ");
                                    long j13 = -j11;
                                    long convert = timeUnit2.convert(j13, TimeUnit.NANOSECONDS);
                                    long nanos2 = j13 - timeUnit2.toNanos(convert);
                                    if (convert != 0 && nanos2 <= 1000) {
                                        z10 = false;
                                    }
                                    if (convert > 0) {
                                        String str2 = h10 + convert + " " + lowerCase;
                                        if (z10) {
                                            str2 = a0.f.h(str2, ",");
                                        }
                                        h10 = a0.f.h(str2, " ");
                                    }
                                    if (z10) {
                                        h10 = h10 + nanos2 + " nanoseconds ";
                                    }
                                    str = a0.f.h(h10, "delay)");
                                }
                                if (aVar.isDone()) {
                                    throw new TimeoutException(a0.f.h(str, " but future completed as timeout expired"));
                                }
                                throw new TimeoutException(x.h(str, " for ", aVar3));
                            }
                        } else {
                            hVar = this.f29017c;
                        }
                    } while (hVar != hVar2);
                }
                return e(this.f29015a);
            }
            aVar = this;
            aVar2 = aVar;
            j11 = nanos;
            timeUnit2 = timeUnit;
            if (j11 > j12) {
            }
        } else {
            throw new InterruptedException();
        }
    }

    public final void h(h hVar) {
        hVar.f29036a = null;
        while (true) {
            h hVar2 = this.f29017c;
            if (hVar2 == h.f29035c) {
                return;
            }
            h hVar3 = null;
            while (hVar2 != null) {
                h hVar4 = hVar2.f29037b;
                if (hVar2.f29036a != null) {
                    hVar3 = hVar2;
                } else if (hVar3 != null) {
                    hVar3.f29037b = hVar4;
                    if (hVar3.f29036a == null) {
                        break;
                    }
                } else if (!f29013f.c(this, hVar2, hVar4)) {
                    break;
                }
                hVar2 = hVar4;
            }
            return;
        }
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f29015a instanceof b;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        boolean z10;
        if (this.f29015a != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        return (!(r0 instanceof f)) & z10;
    }

    public final String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.toString());
        sb2.append("[status=");
        if (this.f29015a instanceof b) {
            sb2.append("CANCELLED");
        } else if (isDone()) {
            a(sb2);
        } else {
            try {
                str = g();
            } catch (RuntimeException e10) {
                str = "Exception thrown from implementation: " + e10.getClass();
            }
            if (str != null && !str.isEmpty()) {
                p.q(sb2, "PENDING, info=[", str, "]");
            } else if (isDone()) {
                a(sb2);
            } else {
                sb2.append("PENDING");
            }
        }
        sb2.append("]");
        return sb2.toString();
    }

    @Override // java.util.concurrent.Future
    public final V get() {
        Object obj;
        if (!Thread.interrupted()) {
            Object obj2 = this.f29015a;
            if ((obj2 != null) & (!(obj2 instanceof f))) {
                return e(obj2);
            }
            h hVar = this.f29017c;
            h hVar2 = h.f29035c;
            if (hVar != hVar2) {
                h hVar3 = new h();
                do {
                    AbstractC0400a abstractC0400a = f29013f;
                    abstractC0400a.d(hVar3, hVar);
                    if (abstractC0400a.c(this, hVar, hVar3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.f29015a;
                            } else {
                                h(hVar3);
                                throw new InterruptedException();
                            }
                        } while (!((obj != null) & (!(obj instanceof f))));
                        return e(obj);
                    }
                    hVar = this.f29017c;
                } while (hVar != hVar2);
            }
            return e(this.f29015a);
        }
        throw new InterruptedException();
    }
}
