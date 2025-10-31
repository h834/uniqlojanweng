package sq;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: SubscriptionArbiter.java */
/* loaded from: classes2.dex */
public class f extends AtomicInteger implements qt.c {

    /* renamed from: a, reason: collision with root package name */
    public qt.c f31328a;

    /* renamed from: b, reason: collision with root package name */
    public long f31329b;

    /* renamed from: c, reason: collision with root package name */
    public final AtomicReference<qt.c> f31330c = new AtomicReference<>();

    /* renamed from: d, reason: collision with root package name */
    public final AtomicLong f31331d = new AtomicLong();

    /* renamed from: e, reason: collision with root package name */
    public final AtomicLong f31332e = new AtomicLong();

    /* renamed from: f, reason: collision with root package name */
    public volatile boolean f31333f;

    /* renamed from: i, reason: collision with root package name */
    public boolean f31334i;

    final void b() {
        if (getAndIncrement() != 0) {
            return;
        }
        f();
    }

    @Override // qt.c
    public final void cancel() {
        if (!this.f31333f) {
            this.f31333f = true;
            b();
        }
    }

    final void f() {
        int i10 = 1;
        long j10 = 0;
        qt.c cVar = null;
        do {
            qt.c cVar2 = this.f31330c.get();
            if (cVar2 != null) {
                cVar2 = this.f31330c.getAndSet(null);
            }
            long j11 = this.f31331d.get();
            if (j11 != 0) {
                j11 = this.f31331d.getAndSet(0L);
            }
            long j12 = this.f31332e.get();
            if (j12 != 0) {
                j12 = this.f31332e.getAndSet(0L);
            }
            qt.c cVar3 = this.f31328a;
            if (this.f31333f) {
                if (cVar3 != null) {
                    cVar3.cancel();
                    this.f31328a = null;
                }
                if (cVar2 != null) {
                    cVar2.cancel();
                }
            } else {
                long j13 = this.f31329b;
                if (j13 != Long.MAX_VALUE) {
                    j13 = fe.b.g(j13, j11);
                    if (j13 != Long.MAX_VALUE) {
                        j13 -= j12;
                        if (j13 < 0) {
                            g.reportMoreProduced(j13);
                            j13 = 0;
                        }
                    }
                    this.f31329b = j13;
                }
                if (cVar2 != null) {
                    if (cVar3 != null) {
                        cVar3.cancel();
                    }
                    this.f31328a = cVar2;
                    if (j13 != 0) {
                        j10 = fe.b.g(j10, j13);
                        cVar = cVar2;
                    }
                } else if (cVar3 != null && j11 != 0) {
                    j10 = fe.b.g(j10, j11);
                    cVar = cVar3;
                }
            }
            i10 = addAndGet(-i10);
        } while (i10 != 0);
        if (j10 != 0) {
            cVar.request(j10);
        }
    }

    public final void g(long j10) {
        if (this.f31334i) {
            return;
        }
        if (get() == 0 && compareAndSet(0, 1)) {
            long j11 = this.f31329b;
            if (j11 != Long.MAX_VALUE) {
                long j12 = j11 - j10;
                if (j12 < 0) {
                    g.reportMoreProduced(j12);
                    j12 = 0;
                }
                this.f31329b = j12;
            }
            if (decrementAndGet() == 0) {
                return;
            }
            f();
            return;
        }
        fe.b.d(this.f31332e, j10);
        b();
    }

    public final void h(qt.c cVar) {
        if (this.f31333f) {
            cVar.cancel();
            return;
        }
        if (cVar != null) {
            if (get() == 0 && compareAndSet(0, 1)) {
                qt.c cVar2 = this.f31328a;
                if (cVar2 != null) {
                    cVar2.cancel();
                }
                this.f31328a = cVar;
                long j10 = this.f31329b;
                if (decrementAndGet() != 0) {
                    f();
                }
                if (j10 != 0) {
                    cVar.request(j10);
                    return;
                }
                return;
            }
            qt.c andSet = this.f31330c.getAndSet(cVar);
            if (andSet != null) {
                andSet.cancel();
            }
            b();
            return;
        }
        throw new NullPointerException("s is null");
    }

    @Override // qt.c
    public final void request(long j10) {
        if (!g.validate(j10) || this.f31334i) {
            return;
        }
        if (get() == 0 && compareAndSet(0, 1)) {
            long j11 = this.f31329b;
            if (j11 != Long.MAX_VALUE) {
                long g4 = fe.b.g(j11, j10);
                this.f31329b = g4;
                if (g4 == Long.MAX_VALUE) {
                    this.f31334i = true;
                }
            }
            qt.c cVar = this.f31328a;
            if (decrementAndGet() != 0) {
                f();
            }
            if (cVar != null) {
                cVar.request(j10);
                return;
            }
            return;
        }
        fe.b.d(this.f31331d, j10);
        b();
    }
}
