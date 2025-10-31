package mq;

import hq.a;
import io.reactivex.exceptions.CompositeException;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: MaybeCallbackObserver.java */
/* loaded from: classes2.dex */
public final class b<T> extends AtomicReference<dq.b> implements bq.k<T>, dq.b {

    /* renamed from: a, reason: collision with root package name */
    public final fq.b<? super T> f23612a;

    /* renamed from: b, reason: collision with root package name */
    public final fq.b<? super Throwable> f23613b;

    /* renamed from: c, reason: collision with root package name */
    public final fq.a f23614c;

    public b() {
        a.c cVar = hq.a.f16138d;
        a.i iVar = hq.a.f16139e;
        a.b bVar = hq.a.f16137c;
        this.f23612a = cVar;
        this.f23613b = iVar;
        this.f23614c = bVar;
    }

    @Override // bq.k
    public final void a() {
        lazySet(gq.b.DISPOSED);
        try {
            this.f23614c.run();
        } catch (Throwable th2) {
            a7.g.P(th2);
            uq.a.b(th2);
        }
    }

    @Override // bq.k
    public final void b(dq.b bVar) {
        gq.b.setOnce(this, bVar);
    }

    @Override // dq.b
    public final void dispose() {
        gq.b.dispose(this);
    }

    @Override // bq.k
    public final void onError(Throwable th2) {
        lazySet(gq.b.DISPOSED);
        try {
            this.f23613b.accept(th2);
        } catch (Throwable th3) {
            a7.g.P(th3);
            uq.a.b(new CompositeException(th2, th3));
        }
    }

    @Override // bq.k
    public final void onSuccess(T t7) {
        lazySet(gq.b.DISPOSED);
        try {
            this.f23612a.accept(t7);
        } catch (Throwable th2) {
            a7.g.P(th2);
            uq.a.b(th2);
        }
    }
}
