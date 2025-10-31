package rq;

import bq.h;
import hq.a;
import io.reactivex.exceptions.CompositeException;
import java.util.concurrent.atomic.AtomicReference;
import lq.o;
import sq.g;

/* compiled from: LambdaSubscriber.java */
/* loaded from: classes2.dex */
public final class c<T> extends AtomicReference<qt.c> implements h<T>, qt.c, dq.b {

    /* renamed from: a, reason: collision with root package name */
    public final fq.b<? super T> f30045a;

    /* renamed from: b, reason: collision with root package name */
    public final fq.b<? super Throwable> f30046b;

    /* renamed from: c, reason: collision with root package name */
    public final fq.a f30047c;

    /* renamed from: d, reason: collision with root package name */
    public final fq.b<? super qt.c> f30048d;

    public c(a1.a aVar, o oVar) {
        a.i iVar = hq.a.f16139e;
        a.b bVar = hq.a.f16137c;
        this.f30045a = aVar;
        this.f30046b = iVar;
        this.f30047c = bVar;
        this.f30048d = oVar;
    }

    @Override // qt.b
    public final void a() {
        qt.c cVar = get();
        g gVar = g.CANCELLED;
        if (cVar != gVar) {
            lazySet(gVar);
            try {
                this.f30047c.run();
            } catch (Throwable th2) {
                a7.g.P(th2);
                uq.a.b(th2);
            }
        }
    }

    public final boolean b() {
        if (get() == g.CANCELLED) {
            return true;
        }
        return false;
    }

    @Override // qt.b
    public final void c(T t7) {
        if (!b()) {
            try {
                this.f30045a.accept(t7);
            } catch (Throwable th2) {
                a7.g.P(th2);
                get().cancel();
                onError(th2);
            }
        }
    }

    @Override // qt.c
    public final void cancel() {
        g.cancel(this);
    }

    @Override // bq.h, qt.b
    public final void d(qt.c cVar) {
        if (g.setOnce(this, cVar)) {
            try {
                this.f30048d.accept(this);
            } catch (Throwable th2) {
                a7.g.P(th2);
                cVar.cancel();
                onError(th2);
            }
        }
    }

    @Override // dq.b
    public final void dispose() {
        g.cancel(this);
    }

    @Override // qt.b
    public final void onError(Throwable th2) {
        qt.c cVar = get();
        g gVar = g.CANCELLED;
        if (cVar != gVar) {
            lazySet(gVar);
            try {
                this.f30046b.accept(th2);
                return;
            } catch (Throwable th3) {
                a7.g.P(th3);
                uq.a.b(new CompositeException(th2, th3));
                return;
            }
        }
        uq.a.b(th2);
    }

    @Override // qt.c
    public final void request(long j10) {
        get().request(j10);
    }
}
