package qq;

import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* compiled from: ScheduledRunnable.java */
/* loaded from: classes2.dex */
public final class g extends AtomicReferenceArray<Object> implements Runnable, Callable<Object>, dq.b {

    /* renamed from: b, reason: collision with root package name */
    public static final Object f28848b = new Object();

    /* renamed from: c, reason: collision with root package name */
    public static final Object f28849c = new Object();

    /* renamed from: d, reason: collision with root package name */
    public static final Object f28850d = new Object();

    /* renamed from: e, reason: collision with root package name */
    public static final Object f28851e = new Object();

    /* renamed from: a, reason: collision with root package name */
    public final Runnable f28852a;

    public g(Runnable runnable, gq.a aVar) {
        super(3);
        this.f28852a = runnable;
        lazySet(0, aVar);
    }

    public final void a(Future<?> future) {
        Object obj;
        do {
            obj = get(1);
            if (obj == f28851e) {
                return;
            }
            if (obj == f28849c) {
                future.cancel(false);
                return;
            } else if (obj == f28850d) {
                future.cancel(true);
                return;
            }
        } while (!compareAndSet(1, obj, future));
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        run();
        return null;
    }

    @Override // dq.b
    public final void dispose() {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        boolean z10;
        while (true) {
            Object obj6 = get(1);
            obj = f28851e;
            if (obj6 == obj || obj6 == (obj4 = f28849c) || obj6 == (obj5 = f28850d)) {
                break;
            }
            if (get(2) != Thread.currentThread()) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                obj4 = obj5;
            }
            if (compareAndSet(1, obj6, obj4)) {
                if (obj6 != null) {
                    ((Future) obj6).cancel(z10);
                }
            }
        }
        do {
            obj2 = get(0);
            if (obj2 == obj || obj2 == (obj3 = f28848b) || obj2 == null) {
                return;
            }
        } while (!compareAndSet(0, obj2, obj3));
        ((gq.a) obj2).c(this);
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        boolean compareAndSet;
        Object obj2;
        Object obj3;
        Object obj4 = f28850d;
        Object obj5 = f28849c;
        Object obj6 = f28848b;
        Object obj7 = f28851e;
        lazySet(2, Thread.currentThread());
        try {
            this.f28852a.run();
        } finally {
            try {
                lazySet(2, null);
                obj2 = get(0);
                if (obj2 != obj6) {
                    ((gq.a) obj2).c(this);
                }
                do {
                    obj3 = get(1);
                    if (obj3 != obj5) {
                        return;
                    } else {
                        return;
                    }
                } while (!compareAndSet(1, obj3, obj7));
            } catch (Throwable th2) {
                do {
                    if (obj == obj5 || obj == obj4) {
                        break;
                    }
                } while (!compareAndSet);
            }
        }
        lazySet(2, null);
        obj2 = get(0);
        if (obj2 != obj6 && compareAndSet(0, obj2, obj7) && obj2 != null) {
            ((gq.a) obj2).c(this);
        }
        do {
            obj3 = get(1);
            if (obj3 != obj5 || obj3 == obj4) {
                return;
            }
        } while (!compareAndSet(1, obj3, obj7));
    }
}
