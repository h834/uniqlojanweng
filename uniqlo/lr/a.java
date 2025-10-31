package lr;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import qt.b;
import qt.c;
import wq.f;

/* compiled from: StrictSubscriber.java */
/* loaded from: classes2.dex */
public final class a<T> extends AtomicInteger implements f<T>, c {

    /* renamed from: a, reason: collision with root package name */
    public final b<? super T> f22943a;

    /* renamed from: b, reason: collision with root package name */
    public final nr.c f22944b = new nr.c();

    /* renamed from: c, reason: collision with root package name */
    public final AtomicLong f22945c = new AtomicLong();

    /* renamed from: d, reason: collision with root package name */
    public final AtomicReference<c> f22946d = new AtomicReference<>();

    /* renamed from: e, reason: collision with root package name */
    public final AtomicBoolean f22947e = new AtomicBoolean();

    /* renamed from: f, reason: collision with root package name */
    public volatile boolean f22948f;

    public a(b<? super T> bVar) {
        this.f22943a = bVar;
    }

    @Override // qt.b
    public final void a() {
        this.f22948f = true;
        b<? super T> bVar = this.f22943a;
        nr.c cVar = this.f22944b;
        if (getAndIncrement() == 0) {
            cVar.e(bVar);
        }
    }

    @Override // qt.b
    public final void c(T t7) {
        if (get() == 0 && compareAndSet(0, 1)) {
            b<? super T> bVar = this.f22943a;
            bVar.c(t7);
            if (decrementAndGet() != 0) {
                this.f22944b.e(bVar);
            }
        }
    }

    @Override // qt.c
    public final void cancel() {
        if (!this.f22948f) {
            mr.b.cancel(this.f22946d);
        }
    }

    @Override // qt.b
    public final void d(c cVar) {
        if (this.f22947e.compareAndSet(false, true)) {
            this.f22943a.d(this);
            mr.b.deferredSetOnce(this.f22946d, this.f22945c, cVar);
        } else {
            cVar.cancel();
            cancel();
            onError(new IllegalStateException("§2.12 violated: onSubscribe must be called at most once"));
        }
    }

    @Override // qt.b
    public final void onError(Throwable th2) {
        this.f22948f = true;
        b<? super T> bVar = this.f22943a;
        nr.c cVar = this.f22944b;
        if (cVar.c(th2) && getAndIncrement() == 0) {
            cVar.e(bVar);
        }
    }

    @Override // qt.c
    public final void request(long j10) {
        if (j10 <= 0) {
            cancel();
            onError(new IllegalArgumentException(a0.f.g("§3.9 violated: positive request amount required but it was ", j10)));
        } else {
            mr.b.deferredRequest(this.f22946d, this.f22945c, j10);
        }
    }
}
