package x;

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

/* compiled from: AbstractResolvableFuture.java */
/* loaded from: classes.dex */
public abstract class a<V> implements ce.e<V> {

    /* renamed from: d, reason: collision with root package name */
    public static final boolean f35021d = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));

    /* renamed from: e, reason: collision with root package name */
    public static final Logger f35022e = Logger.getLogger(a.class.getName());

    /* renamed from: f, reason: collision with root package name */
    public static final AbstractC0503a f35023f;

    /* renamed from: i, reason: collision with root package name */
    public static final Object f35024i;

    /* renamed from: a, reason: collision with root package name */
    public volatile Object f35025a;

    /* renamed from: b, reason: collision with root package name */
    public volatile d f35026b;

    /* renamed from: c, reason: collision with root package name */
    public volatile h f35027c;

    /* compiled from: AbstractResolvableFuture.java */
    /* renamed from: x.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0503a {
        public abstract boolean a(a<?> aVar, d dVar, d dVar2);

        public abstract boolean b(a<?> aVar, Object obj, Object obj2);

        public abstract boolean c(a<?> aVar, h hVar, h hVar2);

        public abstract void d(h hVar, h hVar2);

        public abstract void e(h hVar, Thread thread);
    }

    /* compiled from: AbstractResolvableFuture.java */
    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: c, reason: collision with root package name */
        public static final b f35028c;

        /* renamed from: d, reason: collision with root package name */
        public static final b f35029d;

        /* renamed from: a, reason: collision with root package name */
        public final boolean f35030a;

        /* renamed from: b, reason: collision with root package name */
        public final Throwable f35031b;

        static {
            if (a.f35021d) {
                f35029d = null;
                f35028c = null;
            } else {
                f35029d = new b(null, false);
                f35028c = new b(null, true);
            }
        }

        public b(Throwable th2, boolean z10) {
            this.f35030a = z10;
            this.f35031b = th2;
        }
    }

    /* compiled from: AbstractResolvableFuture.java */
    /* loaded from: classes.dex */
    public static final class c {

        /* renamed from: a, reason: collision with root package name */
        public final Throwable f35032a;

        /* compiled from: AbstractResolvableFuture.java */
        /* renamed from: x.a$c$a, reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public class C0504a extends Throwable {
            public C0504a() {
                super("Failure occurred while trying to finish a future.");
            }

            @Override // java.lang.Throwable
            public final synchronized Throwable fillInStackTrace() {
                return this;
            }
        }

        static {
            new c(new C0504a());
        }

        public c(Throwable th2) {
            boolean z10 = a.f35021d;
            th2.getClass();
            this.f35032a = th2;
        }
    }

    /* compiled from: AbstractResolvableFuture.java */
    /* loaded from: classes.dex */
    public static final class d {

        /* renamed from: d, reason: collision with root package name */
        public static final d f35033d = new d(null, null);

        /* renamed from: a, reason: collision with root package name */
        public final Runnable f35034a;

        /* renamed from: b, reason: collision with root package name */
        public final Executor f35035b;

        /* renamed from: c, reason: collision with root package name */
        public d f35036c;

        public d(Runnable runnable, Executor executor) {
            this.f35034a = runnable;
            this.f35035b = executor;
        }
    }

    /* compiled from: AbstractResolvableFuture.java */
    /* loaded from: classes.dex */
    public static final class e extends AbstractC0503a {

        /* renamed from: a, reason: collision with root package name */
        public final AtomicReferenceFieldUpdater<h, Thread> f35037a;

        /* renamed from: b, reason: collision with root package name */
        public final AtomicReferenceFieldUpdater<h, h> f35038b;

        /* renamed from: c, reason: collision with root package name */
        public final AtomicReferenceFieldUpdater<a, h> f35039c;

        /* renamed from: d, reason: collision with root package name */
        public final AtomicReferenceFieldUpdater<a, d> f35040d;

        /* renamed from: e, reason: collision with root package name */
        public final AtomicReferenceFieldUpdater<a, Object> f35041e;

        public e(AtomicReferenceFieldUpdater<h, Thread> atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater<h, h> atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater<a, h> atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater<a, d> atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater<a, Object> atomicReferenceFieldUpdater5) {
            this.f35037a = atomicReferenceFieldUpdater;
            this.f35038b = atomicReferenceFieldUpdater2;
            this.f35039c = atomicReferenceFieldUpdater3;
            this.f35040d = atomicReferenceFieldUpdater4;
            this.f35041e = atomicReferenceFieldUpdater5;
        }

        @Override // x.a.AbstractC0503a
        public final boolean a(a<?> aVar, d dVar, d dVar2) {
            AtomicReferenceFieldUpdater<a, d> atomicReferenceFieldUpdater;
            do {
                atomicReferenceFieldUpdater = this.f35040d;
                if (atomicReferenceFieldUpdater.compareAndSet(aVar, dVar, dVar2)) {
                    return true;
                }
            } while (atomicReferenceFieldUpdater.get(aVar) == dVar);
            return false;
        }

        @Override // x.a.AbstractC0503a
        public final boolean b(a<?> aVar, Object obj, Object obj2) {
            AtomicReferenceFieldUpdater<a, Object> atomicReferenceFieldUpdater;
            do {
                atomicReferenceFieldUpdater = this.f35041e;
                if (atomicReferenceFieldUpdater.compareAndSet(aVar, obj, obj2)) {
                    return true;
                }
            } while (atomicReferenceFieldUpdater.get(aVar) == obj);
            return false;
        }

        @Override // x.a.AbstractC0503a
        public final boolean c(a<?> aVar, h hVar, h hVar2) {
            AtomicReferenceFieldUpdater<a, h> atomicReferenceFieldUpdater;
            do {
                atomicReferenceFieldUpdater = this.f35039c;
                if (atomicReferenceFieldUpdater.compareAndSet(aVar, hVar, hVar2)) {
                    return true;
                }
            } while (atomicReferenceFieldUpdater.get(aVar) == hVar);
            return false;
        }

        @Override // x.a.AbstractC0503a
        public final void d(h hVar, h hVar2) {
            this.f35038b.lazySet(hVar, hVar2);
        }

        @Override // x.a.AbstractC0503a
        public final void e(h hVar, Thread thread) {
            this.f35037a.lazySet(hVar, thread);
        }
    }

    /* compiled from: AbstractResolvableFuture.java */
    /* loaded from: classes.dex */
    public static final class f<V> implements Runnable {
        @Override // java.lang.Runnable
        public final void run() {
            throw null;
        }
    }

    /* compiled from: AbstractResolvableFuture.java */
    /* loaded from: classes.dex */
    public static final class g extends AbstractC0503a {
        @Override // x.a.AbstractC0503a
        public final boolean a(a<?> aVar, d dVar, d dVar2) {
            synchronized (aVar) {
                if (aVar.f35026b == dVar) {
                    aVar.f35026b = dVar2;
                    return true;
                }
                return false;
            }
        }

        @Override // x.a.AbstractC0503a
        public final boolean b(a<?> aVar, Object obj, Object obj2) {
            synchronized (aVar) {
                if (aVar.f35025a == obj) {
                    aVar.f35025a = obj2;
                    return true;
                }
                return false;
            }
        }

        @Override // x.a.AbstractC0503a
        public final boolean c(a<?> aVar, h hVar, h hVar2) {
            synchronized (aVar) {
                if (aVar.f35027c == hVar) {
                    aVar.f35027c = hVar2;
                    return true;
                }
                return false;
            }
        }

        @Override // x.a.AbstractC0503a
        public final void d(h hVar, h hVar2) {
            hVar.f35044b = hVar2;
        }

        @Override // x.a.AbstractC0503a
        public final void e(h hVar, Thread thread) {
            hVar.f35043a = thread;
        }
    }

    /* compiled from: AbstractResolvableFuture.java */
    /* loaded from: classes.dex */
    public static final class h {

        /* renamed from: c, reason: collision with root package name */
        public static final h f35042c = new h(0);

        /* renamed from: a, reason: collision with root package name */
        public volatile Thread f35043a;

        /* renamed from: b, reason: collision with root package name */
        public volatile h f35044b;

        public h(int i10) {
        }

        public h() {
            a.f35023f.e(this, Thread.currentThread());
        }
    }

    static {
        AbstractC0503a gVar;
        try {
            gVar = new e(AtomicReferenceFieldUpdater.newUpdater(h.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(h.class, h.class, "b"), AtomicReferenceFieldUpdater.newUpdater(a.class, h.class, "c"), AtomicReferenceFieldUpdater.newUpdater(a.class, d.class, "b"), AtomicReferenceFieldUpdater.newUpdater(a.class, Object.class, "a"));
            th = null;
        } catch (Throwable th2) {
            th = th2;
            gVar = new g();
        }
        f35023f = gVar;
        if (th != null) {
            f35022e.log(Level.SEVERE, "SafeAtomicHelper is broken!", th);
        }
        f35024i = new Object();
    }

    public static void i(a<?> aVar) {
        h hVar;
        d dVar;
        do {
            hVar = aVar.f35027c;
        } while (!f35023f.c(aVar, hVar, h.f35042c));
        while (hVar != null) {
            Thread thread = hVar.f35043a;
            if (thread != null) {
                hVar.f35043a = null;
                LockSupport.unpark(thread);
            }
            hVar = hVar.f35044b;
        }
        aVar.h();
        do {
            dVar = aVar.f35026b;
        } while (!f35023f.a(aVar, dVar, d.f35033d));
        d dVar2 = null;
        while (dVar != null) {
            d dVar3 = dVar.f35036c;
            dVar.f35036c = dVar2;
            dVar2 = dVar;
            dVar = dVar3;
        }
        while (dVar2 != null) {
            d dVar4 = dVar2.f35036c;
            Runnable runnable = dVar2.f35034a;
            if (!(runnable instanceof f)) {
                j(runnable, dVar2.f35035b);
                dVar2 = dVar4;
            } else {
                ((f) runnable).getClass();
                throw null;
            }
        }
    }

    public static void j(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e10) {
            f35022e.log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e10);
        }
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z10) {
        boolean z11;
        b bVar;
        Object obj = this.f35025a;
        if (obj == null) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (z11 | (obj instanceof f)) {
            if (f35021d) {
                bVar = new b(new CancellationException("Future.cancel() was called."), z10);
            } else if (z10) {
                bVar = b.f35028c;
            } else {
                bVar = b.f35029d;
            }
            while (!f35023f.b(this, obj, bVar)) {
                obj = this.f35025a;
                if (!(obj instanceof f)) {
                }
            }
            i(this);
            if (!(obj instanceof f)) {
                return true;
            }
            ((f) obj).getClass();
            throw null;
        }
        return false;
    }

    @Override // ce.e
    public final void d(Runnable runnable, Executor executor) {
        executor.getClass();
        d dVar = this.f35026b;
        d dVar2 = d.f35033d;
        if (dVar != dVar2) {
            d dVar3 = new d(runnable, executor);
            do {
                dVar3.f35036c = dVar;
                if (f35023f.a(this, dVar, dVar3)) {
                    return;
                } else {
                    dVar = this.f35026b;
                }
            } while (dVar != dVar2);
        }
        j(runnable, executor);
    }

    public final void e(StringBuilder sb2) {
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
            Object obj = this.f35025a;
            boolean z10 = true;
            if ((obj != null) & (!(obj instanceof f))) {
                return l(obj);
            }
            long j12 = 0;
            long nanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
            if (nanos >= 1000) {
                h hVar = this.f35027c;
                h hVar2 = h.f35042c;
                if (hVar != hVar2) {
                    h hVar3 = new h();
                    do {
                        AbstractC0503a abstractC0503a = f35023f;
                        abstractC0503a.d(hVar3, hVar);
                        if (abstractC0503a.c(this, hVar, hVar3)) {
                            do {
                                LockSupport.parkNanos(this, nanos);
                                if (!Thread.interrupted()) {
                                    Object obj2 = this.f35025a;
                                    if ((obj2 != null) & (!(obj2 instanceof f))) {
                                        return l(obj2);
                                    }
                                    nanos = nanoTime - System.nanoTime();
                                } else {
                                    n(hVar3);
                                    throw new InterruptedException();
                                }
                            } while (nanos >= 1000);
                            n(hVar3);
                            aVar = this;
                            aVar2 = aVar;
                            j11 = nanos;
                            timeUnit2 = timeUnit;
                            j12 = 0;
                            if (j11 > j12) {
                                Object obj3 = aVar2.f35025a;
                                if ((obj3 != null) & (!(obj3 instanceof f))) {
                                    return aVar2.l(obj3);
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
                            hVar = this.f35027c;
                        }
                    } while (hVar != hVar2);
                }
                return l(this.f35025a);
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

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f35025a instanceof b;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        boolean z10;
        if (this.f35025a != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        return (!(r0 instanceof f)) & z10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final V l(Object obj) {
        if (!(obj instanceof b)) {
            if (!(obj instanceof c)) {
                if (obj == f35024i) {
                    return null;
                }
                return obj;
            }
            throw new ExecutionException(((c) obj).f35032a);
        }
        Throwable th2 = ((b) obj).f35031b;
        CancellationException cancellationException = new CancellationException("Task was cancelled.");
        cancellationException.initCause(th2);
        throw cancellationException;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String m() {
        Object obj = this.f35025a;
        if (obj instanceof f) {
            StringBuilder sb2 = new StringBuilder("setFuture=[");
            ((f) obj).getClass();
            sb2.append("null");
            sb2.append("]");
            return sb2.toString();
        }
        if (this instanceof ScheduledFuture) {
            return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
        }
        return null;
    }

    public final void n(h hVar) {
        hVar.f35043a = null;
        while (true) {
            h hVar2 = this.f35027c;
            if (hVar2 == h.f35042c) {
                return;
            }
            h hVar3 = null;
            while (hVar2 != null) {
                h hVar4 = hVar2.f35044b;
                if (hVar2.f35043a != null) {
                    hVar3 = hVar2;
                } else if (hVar3 != null) {
                    hVar3.f35044b = hVar4;
                    if (hVar3.f35043a == null) {
                        break;
                    }
                } else if (!f35023f.c(this, hVar2, hVar4)) {
                    break;
                }
                hVar2 = hVar4;
            }
            return;
        }
    }

    public boolean o(V v4) {
        if (v4 == null) {
            v4 = (V) f35024i;
        }
        if (f35023f.b(this, null, v4)) {
            i(this);
            return true;
        }
        return false;
    }

    public boolean p(Throwable th2) {
        th2.getClass();
        if (f35023f.b(this, null, new c(th2))) {
            i(this);
            return true;
        }
        return false;
    }

    public final String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.toString());
        sb2.append("[status=");
        if (this.f35025a instanceof b) {
            sb2.append("CANCELLED");
        } else if (isDone()) {
            e(sb2);
        } else {
            try {
                str = m();
            } catch (RuntimeException e10) {
                str = "Exception thrown from implementation: " + e10.getClass();
            }
            if (str != null && !str.isEmpty()) {
                p.q(sb2, "PENDING, info=[", str, "]");
            } else if (isDone()) {
                e(sb2);
            } else {
                sb2.append("PENDING");
            }
        }
        sb2.append("]");
        return sb2.toString();
    }

    public void h() {
    }

    @Override // java.util.concurrent.Future
    public final V get() {
        Object obj;
        if (!Thread.interrupted()) {
            Object obj2 = this.f35025a;
            if ((obj2 != null) & (!(obj2 instanceof f))) {
                return l(obj2);
            }
            h hVar = this.f35027c;
            h hVar2 = h.f35042c;
            if (hVar != hVar2) {
                h hVar3 = new h();
                do {
                    AbstractC0503a abstractC0503a = f35023f;
                    abstractC0503a.d(hVar3, hVar);
                    if (abstractC0503a.c(this, hVar, hVar3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.f35025a;
                            } else {
                                n(hVar3);
                                throw new InterruptedException();
                            }
                        } while (!((obj != null) & (!(obj instanceof f))));
                        return l(obj);
                    }
                    hVar = this.f35027c;
                } while (hVar != hVar2);
            }
            return l(this.f35025a);
        }
        throw new InterruptedException();
    }
}
