package er;

import aj.t;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: AbstractBackpressureThrottlingSubscriber.java */
/* loaded from: classes2.dex */
public abstract class a<T, R> extends AtomicInteger implements wq.f<T>, qt.c {

    /* renamed from: a, reason: collision with root package name */
    public final qt.b<? super R> f13370a;

    /* renamed from: b, reason: collision with root package name */
    public qt.c f13371b;

    /* renamed from: c, reason: collision with root package name */
    public volatile boolean f13372c;

    /* renamed from: d, reason: collision with root package name */
    public Throwable f13373d;

    /* renamed from: e, reason: collision with root package name */
    public volatile boolean f13374e;

    /* renamed from: f, reason: collision with root package name */
    public final AtomicLong f13375f = new AtomicLong();

    /* renamed from: i, reason: collision with root package name */
    public final AtomicReference<R> f13376i = new AtomicReference<>();

    public a(qt.b<? super R> bVar) {
        this.f13370a = bVar;
    }

    @Override // qt.b
    public final void a() {
        this.f13372c = true;
        f();
    }

    public final boolean b(boolean z10, boolean z11, qt.b<?> bVar, AtomicReference<R> atomicReference) {
        if (this.f13374e) {
            atomicReference.lazySet(null);
            return true;
        }
        if (z10) {
            Throwable th2 = this.f13373d;
            if (th2 != null) {
                atomicReference.lazySet(null);
                bVar.onError(th2);
                return true;
            }
            if (z11) {
                bVar.a();
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // qt.c
    public final void cancel() {
        if (!this.f13374e) {
            this.f13374e = true;
            this.f13371b.cancel();
            if (getAndIncrement() == 0) {
                this.f13376i.lazySet(null);
            }
        }
    }

    @Override // qt.b
    public final void d(qt.c cVar) {
        if (mr.b.validate(this.f13371b, cVar)) {
            this.f13371b = cVar;
            this.f13370a.d(this);
            cVar.request(Long.MAX_VALUE);
        }
    }

    public final void f() {
        boolean z10;
        boolean z11;
        if (getAndIncrement() != 0) {
            return;
        }
        qt.b<? super R> bVar = this.f13370a;
        AtomicLong atomicLong = this.f13375f;
        AtomicReference<R> atomicReference = this.f13376i;
        int i10 = 1;
        do {
            long j10 = 0;
            while (true) {
                z10 = false;
                if (j10 == atomicLong.get()) {
                    break;
                }
                boolean z12 = this.f13372c;
                R andSet = atomicReference.getAndSet(null);
                if (andSet == null) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (b(z12, z11, bVar, atomicReference)) {
                    return;
                }
                if (z11) {
                    break;
                }
                bVar.c(andSet);
                j10++;
            }
            if (j10 == atomicLong.get()) {
                boolean z13 = this.f13372c;
                if (atomicReference.get() == null) {
                    z10 = true;
                }
                if (b(z13, z10, bVar, atomicReference)) {
                    return;
                }
            }
            if (j10 != 0) {
                t.X(atomicLong, j10);
            }
            i10 = addAndGet(-i10);
        } while (i10 != 0);
    }

    @Override // qt.b
    public final void onError(Throwable th2) {
        this.f13373d = th2;
        this.f13372c = true;
        f();
    }

    @Override // qt.c
    public final void request(long j10) {
        if (mr.b.validate(j10)) {
            t.g(this.f13375f, j10);
            f();
        }
    }
}
