package kr;

import a2.p;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* compiled from: ScheduledRunnable.java */
/* loaded from: classes2.dex */
public final class l extends AtomicReferenceArray<Object> implements Runnable, Callable<Object>, xq.b {

    /* renamed from: b, reason: collision with root package name */
    public static final Object f21956b = new Object();

    /* renamed from: c, reason: collision with root package name */
    public static final Object f21957c = new Object();

    /* renamed from: d, reason: collision with root package name */
    public static final Object f21958d = new Object();

    /* renamed from: e, reason: collision with root package name */
    public static final Object f21959e = new Object();

    /* renamed from: a, reason: collision with root package name */
    public final Runnable f21960a;

    public l(Runnable runnable, xq.c cVar) {
        super(3);
        this.f21960a = runnable;
        lazySet(0, cVar);
    }

    public final void a(Future<?> future) {
        Object obj;
        do {
            obj = get(1);
            if (obj == f21959e) {
                return;
            }
            if (obj == f21957c) {
                future.cancel(false);
                return;
            } else if (obj == f21958d) {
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

    @Override // xq.b
    public final void dispose() {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        boolean z10;
        while (true) {
            Object obj6 = get(1);
            obj = f21959e;
            if (obj6 == obj || obj6 == (obj4 = f21957c) || obj6 == (obj5 = f21958d)) {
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
            if (obj2 == obj || obj2 == (obj3 = f21956b) || obj2 == null) {
                return;
            }
        } while (!compareAndSet(0, obj2, obj3));
        ((xq.c) obj2).a(this);
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        Object obj2;
        Object obj3 = f21958d;
        Object obj4 = f21957c;
        Object obj5 = f21956b;
        Object obj6 = f21959e;
        lazySet(2, Thread.currentThread());
        try {
            this.f21960a.run();
            Object obj7 = get(0);
            if (obj7 != obj5 && compareAndSet(0, obj7, obj6) && obj7 != null) {
                ((xq.c) obj7).a(this);
            }
            do {
                obj2 = get(1);
                if (obj2 == obj4 || obj2 == obj3) {
                    break;
                }
            } while (!compareAndSet(1, obj2, obj6));
            lazySet(2, null);
        } catch (Throwable th2) {
            try {
                rr.a.a(th2);
                throw th2;
            } catch (Throwable th3) {
                Object obj8 = get(0);
                if (obj8 != obj5 && compareAndSet(0, obj8, obj6) && obj8 != null) {
                    ((xq.c) obj8).a(this);
                }
                do {
                    obj = get(1);
                    if (obj == obj4 || obj == obj3) {
                        break;
                    }
                } while (!compareAndSet(1, obj, obj6));
                lazySet(2, null);
                throw th3;
            }
        }
    }

    @Override // java.util.concurrent.atomic.AtomicReferenceArray
    public final String toString() {
        String i10;
        Object obj = get(1);
        if (obj == f21959e) {
            i10 = "Finished";
        } else if (obj == f21957c) {
            i10 = "Disposed(Sync)";
        } else if (obj == f21958d) {
            i10 = "Disposed(Async)";
        } else {
            Object obj2 = get(2);
            if (obj2 == null) {
                i10 = "Waiting";
            } else {
                i10 = p.i("Running on ", obj2);
            }
        }
        return l.class.getSimpleName() + "[" + i10 + "]";
    }
}
