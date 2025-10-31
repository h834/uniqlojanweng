package ce;

import a2.p;
import ag.x;
import aj.t;
import com.google.j2objc.annotations.ReflectionSupport;
import java.lang.reflect.Field;
import java.security.AccessController;
import java.security.PrivilegedActionException;
import java.security.PrivilegedExceptionAction;
import java.util.Locale;
import java.util.Objects;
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
import sun.misc.Unsafe;

/* compiled from: AbstractFuture.java */
@ReflectionSupport(ReflectionSupport.Level.FULL)
/* loaded from: classes2.dex */
public abstract class a<V> extends de.a implements ce.e<V> {

    /* renamed from: d, reason: collision with root package name */
    public static final boolean f7346d;

    /* renamed from: e, reason: collision with root package name */
    public static final Logger f7347e;

    /* renamed from: f, reason: collision with root package name */
    public static final AbstractC0085a f7348f;

    /* renamed from: i, reason: collision with root package name */
    public static final Object f7349i;

    /* renamed from: a, reason: collision with root package name */
    public volatile Object f7350a;

    /* renamed from: b, reason: collision with root package name */
    public volatile d f7351b;

    /* renamed from: c, reason: collision with root package name */
    public volatile k f7352c;

    /* compiled from: AbstractFuture.java */
    /* renamed from: ce.a$a, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static abstract class AbstractC0085a {
        public abstract boolean a(a<?> aVar, d dVar, d dVar2);

        public abstract boolean b(a<?> aVar, Object obj, Object obj2);

        public abstract boolean c(a<?> aVar, k kVar, k kVar2);

        public abstract d d(a<?> aVar, d dVar);

        public abstract k e(a aVar);

        public abstract void f(k kVar, k kVar2);

        public abstract void g(k kVar, Thread thread);
    }

    /* compiled from: AbstractFuture.java */
    /* loaded from: classes2.dex */
    public static final class b {

        /* renamed from: b, reason: collision with root package name */
        public static final b f7353b;

        /* renamed from: c, reason: collision with root package name */
        public static final b f7354c;

        /* renamed from: a, reason: collision with root package name */
        public final Throwable f7355a;

        static {
            if (a.f7346d) {
                f7354c = null;
                f7353b = null;
            } else {
                f7354c = new b(null, false);
                f7353b = new b(null, true);
            }
        }

        public b(Throwable th2, boolean z10) {
            this.f7355a = th2;
        }
    }

    /* compiled from: AbstractFuture.java */
    /* loaded from: classes2.dex */
    public static final class c {

        /* renamed from: a, reason: collision with root package name */
        public final Throwable f7356a;

        /* compiled from: AbstractFuture.java */
        /* renamed from: ce.a$c$a, reason: collision with other inner class name */
        /* loaded from: classes2.dex */
        public class C0086a extends Throwable {
            public C0086a() {
                super("Failure occurred while trying to finish a future.");
            }

            @Override // java.lang.Throwable
            public final synchronized Throwable fillInStackTrace() {
                return this;
            }
        }

        static {
            new c(new C0086a());
        }

        public c(Throwable th2) {
            th2.getClass();
            this.f7356a = th2;
        }
    }

    /* compiled from: AbstractFuture.java */
    /* loaded from: classes2.dex */
    public static final class e extends AbstractC0085a {

        /* renamed from: a, reason: collision with root package name */
        public final AtomicReferenceFieldUpdater<k, Thread> f7361a;

        /* renamed from: b, reason: collision with root package name */
        public final AtomicReferenceFieldUpdater<k, k> f7362b;

        /* renamed from: c, reason: collision with root package name */
        public final AtomicReferenceFieldUpdater<a, k> f7363c;

        /* renamed from: d, reason: collision with root package name */
        public final AtomicReferenceFieldUpdater<a, d> f7364d;

        /* renamed from: e, reason: collision with root package name */
        public final AtomicReferenceFieldUpdater<a, Object> f7365e;

        public e(AtomicReferenceFieldUpdater<k, Thread> atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater<k, k> atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater<a, k> atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater<a, d> atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater<a, Object> atomicReferenceFieldUpdater5) {
            this.f7361a = atomicReferenceFieldUpdater;
            this.f7362b = atomicReferenceFieldUpdater2;
            this.f7363c = atomicReferenceFieldUpdater3;
            this.f7364d = atomicReferenceFieldUpdater4;
            this.f7365e = atomicReferenceFieldUpdater5;
        }

        @Override // ce.a.AbstractC0085a
        public final boolean a(a<?> aVar, d dVar, d dVar2) {
            AtomicReferenceFieldUpdater<a, d> atomicReferenceFieldUpdater;
            do {
                atomicReferenceFieldUpdater = this.f7364d;
                if (atomicReferenceFieldUpdater.compareAndSet(aVar, dVar, dVar2)) {
                    return true;
                }
            } while (atomicReferenceFieldUpdater.get(aVar) == dVar);
            return false;
        }

        @Override // ce.a.AbstractC0085a
        public final boolean b(a<?> aVar, Object obj, Object obj2) {
            AtomicReferenceFieldUpdater<a, Object> atomicReferenceFieldUpdater;
            do {
                atomicReferenceFieldUpdater = this.f7365e;
                if (atomicReferenceFieldUpdater.compareAndSet(aVar, obj, obj2)) {
                    return true;
                }
            } while (atomicReferenceFieldUpdater.get(aVar) == obj);
            return false;
        }

        @Override // ce.a.AbstractC0085a
        public final boolean c(a<?> aVar, k kVar, k kVar2) {
            AtomicReferenceFieldUpdater<a, k> atomicReferenceFieldUpdater;
            do {
                atomicReferenceFieldUpdater = this.f7363c;
                if (atomicReferenceFieldUpdater.compareAndSet(aVar, kVar, kVar2)) {
                    return true;
                }
            } while (atomicReferenceFieldUpdater.get(aVar) == kVar);
            return false;
        }

        @Override // ce.a.AbstractC0085a
        public final d d(a<?> aVar, d dVar) {
            return this.f7364d.getAndSet(aVar, dVar);
        }

        @Override // ce.a.AbstractC0085a
        public final k e(a aVar) {
            return this.f7363c.getAndSet(aVar, k.f7372c);
        }

        @Override // ce.a.AbstractC0085a
        public final void f(k kVar, k kVar2) {
            this.f7362b.lazySet(kVar, kVar2);
        }

        @Override // ce.a.AbstractC0085a
        public final void g(k kVar, Thread thread) {
            this.f7361a.lazySet(kVar, thread);
        }
    }

    /* compiled from: AbstractFuture.java */
    /* loaded from: classes2.dex */
    public static final class f<V> implements Runnable {
        @Override // java.lang.Runnable
        public final void run() {
            throw null;
        }
    }

    /* compiled from: AbstractFuture.java */
    /* loaded from: classes2.dex */
    public static final class g extends AbstractC0085a {
        @Override // ce.a.AbstractC0085a
        public final boolean a(a<?> aVar, d dVar, d dVar2) {
            synchronized (aVar) {
                if (aVar.f7351b == dVar) {
                    aVar.f7351b = dVar2;
                    return true;
                }
                return false;
            }
        }

        @Override // ce.a.AbstractC0085a
        public final boolean b(a<?> aVar, Object obj, Object obj2) {
            synchronized (aVar) {
                if (aVar.f7350a == obj) {
                    aVar.f7350a = obj2;
                    return true;
                }
                return false;
            }
        }

        @Override // ce.a.AbstractC0085a
        public final boolean c(a<?> aVar, k kVar, k kVar2) {
            synchronized (aVar) {
                if (aVar.f7352c == kVar) {
                    aVar.f7352c = kVar2;
                    return true;
                }
                return false;
            }
        }

        @Override // ce.a.AbstractC0085a
        public final d d(a<?> aVar, d dVar) {
            d dVar2;
            synchronized (aVar) {
                dVar2 = aVar.f7351b;
                if (dVar2 != dVar) {
                    aVar.f7351b = dVar;
                }
            }
            return dVar2;
        }

        @Override // ce.a.AbstractC0085a
        public final k e(a aVar) {
            k kVar;
            k kVar2 = k.f7372c;
            synchronized (aVar) {
                kVar = aVar.f7352c;
                if (kVar != kVar2) {
                    aVar.f7352c = kVar2;
                }
            }
            return kVar;
        }

        @Override // ce.a.AbstractC0085a
        public final void f(k kVar, k kVar2) {
            kVar.f7374b = kVar2;
        }

        @Override // ce.a.AbstractC0085a
        public final void g(k kVar, Thread thread) {
            kVar.f7373a = thread;
        }
    }

    /* compiled from: AbstractFuture.java */
    /* loaded from: classes2.dex */
    public interface h<V> extends ce.e<V> {
    }

    /* compiled from: AbstractFuture.java */
    /* loaded from: classes2.dex */
    public static abstract class i<V> extends a<V> implements h<V> {
        @Override // ce.a, java.util.concurrent.Future
        public final boolean cancel(boolean z10) {
            return super.cancel(z10);
        }

        @Override // ce.a, ce.e
        public final void d(Runnable runnable, Executor executor) {
            super.d(runnable, executor);
        }

        @Override // ce.a, java.util.concurrent.Future
        public final V get() {
            return (V) super.get();
        }

        @Override // ce.a, java.util.concurrent.Future
        public final boolean isCancelled() {
            return this.f7350a instanceof b;
        }

        @Override // ce.a, java.util.concurrent.Future
        public final boolean isDone() {
            return super.isDone();
        }

        @Override // ce.a, java.util.concurrent.Future
        public final V get(long j10, TimeUnit timeUnit) {
            return (V) super.get(j10, timeUnit);
        }
    }

    /* compiled from: AbstractFuture.java */
    /* loaded from: classes2.dex */
    public static final class j extends AbstractC0085a {

        /* renamed from: a, reason: collision with root package name */
        public static final Unsafe f7366a;

        /* renamed from: b, reason: collision with root package name */
        public static final long f7367b;

        /* renamed from: c, reason: collision with root package name */
        public static final long f7368c;

        /* renamed from: d, reason: collision with root package name */
        public static final long f7369d;

        /* renamed from: e, reason: collision with root package name */
        public static final long f7370e;

        /* renamed from: f, reason: collision with root package name */
        public static final long f7371f;

        /* compiled from: AbstractFuture.java */
        /* renamed from: ce.a$j$a, reason: collision with other inner class name */
        /* loaded from: classes2.dex */
        public class C0087a implements PrivilegedExceptionAction<Unsafe> {
            public static Unsafe a() {
                for (Field field : Unsafe.class.getDeclaredFields()) {
                    field.setAccessible(true);
                    Object obj = field.get(null);
                    if (Unsafe.class.isInstance(obj)) {
                        return (Unsafe) Unsafe.class.cast(obj);
                    }
                }
                throw new NoSuchFieldError("the Unsafe");
            }

            @Override // java.security.PrivilegedExceptionAction
            public final /* bridge */ /* synthetic */ Unsafe run() {
                return a();
            }
        }

        static {
            Unsafe unsafe;
            try {
                try {
                    unsafe = Unsafe.getUnsafe();
                } catch (PrivilegedActionException e10) {
                    throw new RuntimeException("Could not initialize intrinsics", e10.getCause());
                }
            } catch (SecurityException unused) {
                unsafe = (Unsafe) AccessController.doPrivileged(new C0087a());
            }
            try {
                f7368c = unsafe.objectFieldOffset(a.class.getDeclaredField("c"));
                f7367b = unsafe.objectFieldOffset(a.class.getDeclaredField("b"));
                f7369d = unsafe.objectFieldOffset(a.class.getDeclaredField("a"));
                f7370e = unsafe.objectFieldOffset(k.class.getDeclaredField("a"));
                f7371f = unsafe.objectFieldOffset(k.class.getDeclaredField("b"));
                f7366a = unsafe;
            } catch (NoSuchFieldException e11) {
                throw new RuntimeException(e11);
            } catch (RuntimeException e12) {
                throw e12;
            }
        }

        @Override // ce.a.AbstractC0085a
        public final boolean a(a<?> aVar, d dVar, d dVar2) {
            return ce.b.a(f7366a, aVar, f7367b, dVar, dVar2);
        }

        @Override // ce.a.AbstractC0085a
        public final boolean b(a<?> aVar, Object obj, Object obj2) {
            return ce.b.a(f7366a, aVar, f7369d, obj, obj2);
        }

        @Override // ce.a.AbstractC0085a
        public final boolean c(a<?> aVar, k kVar, k kVar2) {
            return ce.b.a(f7366a, aVar, f7368c, kVar, kVar2);
        }

        @Override // ce.a.AbstractC0085a
        public final d d(a<?> aVar, d dVar) {
            d dVar2;
            do {
                dVar2 = aVar.f7351b;
                if (dVar == dVar2) {
                    return dVar2;
                }
            } while (!a(aVar, dVar2, dVar));
            return dVar2;
        }

        @Override // ce.a.AbstractC0085a
        public final k e(a aVar) {
            k kVar;
            k kVar2 = k.f7372c;
            do {
                kVar = aVar.f7352c;
                if (kVar2 == kVar) {
                    return kVar;
                }
            } while (!c(aVar, kVar, kVar2));
            return kVar;
        }

        @Override // ce.a.AbstractC0085a
        public final void f(k kVar, k kVar2) {
            f7366a.putObject(kVar, f7371f, kVar2);
        }

        @Override // ce.a.AbstractC0085a
        public final void g(k kVar, Thread thread) {
            f7366a.putObject(kVar, f7370e, thread);
        }
    }

    /* compiled from: AbstractFuture.java */
    /* loaded from: classes2.dex */
    public static final class k {

        /* renamed from: c, reason: collision with root package name */
        public static final k f7372c = new k(0);

        /* renamed from: a, reason: collision with root package name */
        public volatile Thread f7373a;

        /* renamed from: b, reason: collision with root package name */
        public volatile k f7374b;

        public k() {
            a.f7348f.g(this, Thread.currentThread());
        }

        public k(int i10) {
        }
    }

    static {
        boolean z10;
        AbstractC0085a gVar;
        try {
            z10 = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
        } catch (SecurityException unused) {
            z10 = false;
        }
        f7346d = z10;
        f7347e = Logger.getLogger(a.class.getName());
        Throwable th2 = null;
        try {
            gVar = new j();
            e = null;
        } catch (Error | RuntimeException e10) {
            e = e10;
            try {
                gVar = new e(AtomicReferenceFieldUpdater.newUpdater(k.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(k.class, k.class, "b"), AtomicReferenceFieldUpdater.newUpdater(a.class, k.class, "c"), AtomicReferenceFieldUpdater.newUpdater(a.class, d.class, "b"), AtomicReferenceFieldUpdater.newUpdater(a.class, Object.class, "a"));
            } catch (Error | RuntimeException e11) {
                th2 = e11;
                gVar = new g();
            }
        }
        f7348f = gVar;
        if (th2 != null) {
            Logger logger = f7347e;
            Level level = Level.SEVERE;
            logger.log(level, "UnsafeAtomicHelper is broken!", e);
            logger.log(level, "SafeAtomicHelper is broken!", th2);
        }
        f7349i = new Object();
    }

    private void b(StringBuilder sb2) {
        V v4;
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
        c(v4, sb2);
        sb2.append("]");
    }

    public static void e(a<?> aVar, boolean z10) {
        aVar.getClass();
        for (k e10 = f7348f.e(aVar); e10 != null; e10 = e10.f7374b) {
            Thread thread = e10.f7373a;
            if (thread != null) {
                e10.f7373a = null;
                LockSupport.unpark(thread);
            }
        }
        if (z10) {
            aVar.h();
        }
        d d5 = f7348f.d(aVar, d.f7357d);
        d dVar = null;
        while (d5 != null) {
            d dVar2 = d5.f7360c;
            d5.f7360c = dVar;
            dVar = d5;
            d5 = dVar2;
        }
        while (dVar != null) {
            d dVar3 = dVar.f7360c;
            Runnable runnable = dVar.f7358a;
            Objects.requireNonNull(runnable);
            if (!(runnable instanceof f)) {
                Executor executor = dVar.f7359b;
                Objects.requireNonNull(executor);
                f(runnable, executor);
                dVar = dVar3;
            } else {
                throw null;
            }
        }
    }

    public static void f(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e10) {
            f7347e.log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e10);
        }
    }

    private static Object g(Object obj) {
        if (!(obj instanceof b)) {
            if (!(obj instanceof c)) {
                if (obj == f7349i) {
                    return null;
                }
                return obj;
            }
            throw new ExecutionException(((c) obj).f7356a);
        }
        Throwable th2 = ((b) obj).f7355a;
        CancellationException cancellationException = new CancellationException("Task was cancelled.");
        cancellationException.initCause(th2);
        throw cancellationException;
    }

    @Override // de.a
    public final Throwable a() {
        if (this instanceof h) {
            Object obj = this.f7350a;
            if (obj instanceof c) {
                return ((c) obj).f7356a;
            }
            return null;
        }
        return null;
    }

    public final void c(Object obj, StringBuilder sb2) {
        if (obj == null) {
            sb2.append("null");
        } else {
            if (obj == this) {
                sb2.append("this future");
                return;
            }
            sb2.append(obj.getClass().getName());
            sb2.append("@");
            sb2.append(Integer.toHexString(System.identityHashCode(obj)));
        }
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z10) {
        boolean z11;
        b bVar;
        Object obj = this.f7350a;
        if (obj == null) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (z11 | (obj instanceof f)) {
            if (f7346d) {
                bVar = new b(new CancellationException("Future.cancel() was called."), z10);
            } else {
                if (z10) {
                    bVar = b.f7353b;
                } else {
                    bVar = b.f7354c;
                }
                Objects.requireNonNull(bVar);
            }
            while (!f7348f.b(this, obj, bVar)) {
                obj = this.f7350a;
                if (!(obj instanceof f)) {
                }
            }
            e(this, z10);
            if (!(obj instanceof f)) {
                return true;
            }
            ((f) obj).getClass();
            throw null;
        }
        return false;
    }

    @Override // ce.e
    public void d(Runnable runnable, Executor executor) {
        d dVar;
        t.t(executor, "Executor was null.");
        if (!isDone() && (dVar = this.f7351b) != d.f7357d) {
            d dVar2 = new d(runnable, executor);
            do {
                dVar2.f7360c = dVar;
                if (f7348f.a(this, dVar, dVar2)) {
                    return;
                } else {
                    dVar = this.f7351b;
                }
            } while (dVar != d.f7357d);
        }
        f(runnable, executor);
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00c8  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:45:0x00b9 -> B:33:0x00bf). Please report as a decompilation issue!!! */
    @Override // java.util.concurrent.Future
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public V get(long j10, TimeUnit timeUnit) {
        a<V> aVar;
        a<V> aVar2;
        long j11;
        TimeUnit timeUnit2;
        long nanos = timeUnit.toNanos(j10);
        if (!Thread.interrupted()) {
            Object obj = this.f7350a;
            boolean z10 = true;
            if ((obj != null) & (!(obj instanceof f))) {
                return (V) g(obj);
            }
            long j12 = 0;
            long nanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
            if (nanos >= 1000) {
                k kVar = this.f7352c;
                k kVar2 = k.f7372c;
                if (kVar != kVar2) {
                    k kVar3 = new k();
                    do {
                        AbstractC0085a abstractC0085a = f7348f;
                        abstractC0085a.f(kVar3, kVar);
                        if (abstractC0085a.c(this, kVar, kVar3)) {
                            do {
                                LockSupport.parkNanos(this, Math.min(nanos, 2147483647999999999L));
                                if (!Thread.interrupted()) {
                                    Object obj2 = this.f7350a;
                                    if ((obj2 != null) & (!(obj2 instanceof f))) {
                                        return (V) g(obj2);
                                    }
                                    nanos = nanoTime - System.nanoTime();
                                } else {
                                    j(kVar3);
                                    throw new InterruptedException();
                                }
                            } while (nanos >= 1000);
                            j(kVar3);
                            aVar = this;
                            aVar2 = aVar;
                            j11 = nanos;
                            timeUnit2 = timeUnit;
                            j12 = 0;
                            if (j11 > j12) {
                                Object obj3 = aVar2.f7350a;
                                if ((obj3 != null) & (!(obj3 instanceof f))) {
                                    return (V) g(obj3);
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
                            kVar = this.f7352c;
                        }
                    } while (kVar != kVar2);
                }
                Object obj5 = this.f7350a;
                Objects.requireNonNull(obj5);
                return (V) g(obj5);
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

    /* JADX WARN: Multi-variable type inference failed */
    public String i() {
        if (this instanceof ScheduledFuture) {
            return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
        }
        return null;
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return this.f7350a instanceof b;
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        boolean z10;
        if (this.f7350a != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        return (!(r0 instanceof f)) & z10;
    }

    public final void j(k kVar) {
        kVar.f7373a = null;
        while (true) {
            k kVar2 = this.f7352c;
            if (kVar2 == k.f7372c) {
                return;
            }
            k kVar3 = null;
            while (kVar2 != null) {
                k kVar4 = kVar2.f7374b;
                if (kVar2.f7373a != null) {
                    kVar3 = kVar2;
                } else if (kVar3 != null) {
                    kVar3.f7374b = kVar4;
                    if (kVar3.f7373a == null) {
                        break;
                    }
                } else if (!f7348f.c(this, kVar2, kVar4)) {
                    break;
                }
                kVar2 = kVar4;
            }
            return;
        }
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        if (getClass().getName().startsWith("com.google.common.util.concurrent.")) {
            sb2.append(getClass().getSimpleName());
        } else {
            sb2.append(getClass().getName());
        }
        sb2.append('@');
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        sb2.append("[status=");
        if (isCancelled()) {
            sb2.append("CANCELLED");
        } else if (isDone()) {
            b(sb2);
        } else {
            int length = sb2.length();
            sb2.append("PENDING");
            Object obj = this.f7350a;
            String str = null;
            if (obj instanceof f) {
                sb2.append(", setFuture=[");
                ((f) obj).getClass();
                try {
                    sb2.append((Object) null);
                } catch (RuntimeException | StackOverflowError e10) {
                    sb2.append("Exception thrown from implementation: ");
                    sb2.append(e10.getClass());
                }
                sb2.append("]");
            } else {
                try {
                    String i10 = i();
                    if (!wd.j.a(i10)) {
                        str = i10;
                    }
                } catch (RuntimeException | StackOverflowError e11) {
                    str = "Exception thrown from implementation: " + e11.getClass();
                }
                if (str != null) {
                    p.q(sb2, ", info=[", str, "]");
                }
            }
            if (isDone()) {
                sb2.delete(length, sb2.length());
                b(sb2);
            }
        }
        sb2.append("]");
        return sb2.toString();
    }

    /* compiled from: AbstractFuture.java */
    /* loaded from: classes2.dex */
    public static final class d {

        /* renamed from: d, reason: collision with root package name */
        public static final d f7357d = new d();

        /* renamed from: a, reason: collision with root package name */
        public final Runnable f7358a;

        /* renamed from: b, reason: collision with root package name */
        public final Executor f7359b;

        /* renamed from: c, reason: collision with root package name */
        public d f7360c;

        public d(Runnable runnable, Executor executor) {
            this.f7358a = runnable;
            this.f7359b = executor;
        }

        public d() {
            this.f7358a = null;
            this.f7359b = null;
        }
    }

    public void h() {
    }

    @Override // java.util.concurrent.Future
    public V get() {
        Object obj;
        if (!Thread.interrupted()) {
            Object obj2 = this.f7350a;
            if ((obj2 != null) & (!(obj2 instanceof f))) {
                return (V) g(obj2);
            }
            k kVar = this.f7352c;
            k kVar2 = k.f7372c;
            if (kVar != kVar2) {
                k kVar3 = new k();
                do {
                    AbstractC0085a abstractC0085a = f7348f;
                    abstractC0085a.f(kVar3, kVar);
                    if (abstractC0085a.c(this, kVar, kVar3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.f7350a;
                            } else {
                                j(kVar3);
                                throw new InterruptedException();
                            }
                        } while (!((obj != null) & (!(obj instanceof f))));
                        return (V) g(obj);
                    }
                    kVar = this.f7352c;
                } while (kVar != kVar2);
            }
            Object obj3 = this.f7350a;
            Objects.requireNonNull(obj3);
            return (V) g(obj3);
        }
        throw new InterruptedException();
    }
}
