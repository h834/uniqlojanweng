package rq;

import a0.f;
import bq.h;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import sq.g;
import tq.e;

/* compiled from: StrictSubscriber.java */
/* loaded from: classes2.dex */
public final class d<T> extends AtomicInteger implements h<T>, qt.c {

    /* renamed from: a, reason: collision with root package name */
    public final qt.b<? super T> f30049a;

    /* renamed from: b, reason: collision with root package name */
    public final nr.c f30050b = new nr.c();

    /* renamed from: c, reason: collision with root package name */
    public final AtomicLong f30051c = new AtomicLong();

    /* renamed from: d, reason: collision with root package name */
    public final AtomicReference<qt.c> f30052d = new AtomicReference<>();

    /* renamed from: e, reason: collision with root package name */
    public final AtomicBoolean f30053e = new AtomicBoolean();

    /* renamed from: f, reason: collision with root package name */
    public volatile boolean f30054f;

    public d(qt.b<? super T> bVar) {
        this.f30049a = bVar;
    }

    @Override // qt.b
    public final void a() {
        this.f30054f = true;
        qt.b<? super T> bVar = this.f30049a;
        nr.c cVar = this.f30050b;
        if (getAndIncrement() == 0) {
            cVar.getClass();
            Throwable b9 = e.b(cVar);
            if (b9 != null) {
                bVar.onError(b9);
            } else {
                bVar.a();
            }
        }
    }

    @Override // qt.b
    public final void c(T t7) {
        if (get() == 0 && compareAndSet(0, 1)) {
            qt.b<? super T> bVar = this.f30049a;
            bVar.c(t7);
            if (decrementAndGet() != 0) {
                nr.c cVar = this.f30050b;
                cVar.getClass();
                Throwable b9 = e.b(cVar);
                if (b9 != null) {
                    bVar.onError(b9);
                } else {
                    bVar.a();
                }
            }
        }
    }

    @Override // qt.c
    public final void cancel() {
        if (!this.f30054f) {
            g.cancel(this.f30052d);
        }
    }

    @Override // bq.h, qt.b
    public final void d(qt.c cVar) {
        if (this.f30053e.compareAndSet(false, true)) {
            this.f30049a.d(this);
            g.deferredSetOnce(this.f30052d, this.f30051c, cVar);
        } else {
            cVar.cancel();
            cancel();
            onError(new IllegalStateException("§2.12 violated: onSubscribe must be called at most once"));
        }
    }

    @Override // qt.b
    public final void onError(Throwable th2) {
        this.f30054f = true;
        qt.b<? super T> bVar = this.f30049a;
        nr.c cVar = this.f30050b;
        cVar.getClass();
        if (e.a(cVar, th2)) {
            if (getAndIncrement() == 0) {
                bVar.onError(e.b(cVar));
                return;
            }
            return;
        }
        uq.a.b(th2);
    }

    @Override // qt.c
    public final void request(long j10) {
        if (j10 <= 0) {
            cancel();
            onError(new IllegalArgumentException(f.g("§3.9 violated: positive request amount required but it was ", j10)));
        } else {
            g.deferredRequest(this.f30052d, this.f30051c, j10);
        }
    }
}
