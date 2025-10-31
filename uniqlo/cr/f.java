package cr;

import io.reactivex.rxjava3.exceptions.OnErrorNotImplementedException;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: CallbackCompletableObserver.java */
/* loaded from: classes2.dex */
public final class f extends AtomicReference<xq.b> implements wq.c, xq.b, yq.e<Throwable> {

    /* renamed from: a, reason: collision with root package name */
    public final yq.e<? super Throwable> f11258a;

    /* renamed from: b, reason: collision with root package name */
    public final yq.a f11259b;

    public f(yq.a aVar) {
        this.f11258a = this;
        this.f11259b = aVar;
    }

    @Override // wq.c, wq.h
    public final void a() {
        try {
            this.f11259b.run();
        } catch (Throwable th2) {
            fe.b.o(th2);
            rr.a.a(th2);
        }
        lazySet(zq.b.DISPOSED);
    }

    @Override // yq.e
    public final void accept(Throwable th2) {
        rr.a.a(new OnErrorNotImplementedException(th2));
    }

    @Override // wq.c
    public final void b(xq.b bVar) {
        zq.b.setOnce(this, bVar);
    }

    @Override // xq.b
    public final void dispose() {
        zq.b.dispose(this);
    }

    @Override // wq.c
    public final void onError(Throwable th2) {
        try {
            this.f11258a.accept(th2);
        } catch (Throwable th3) {
            fe.b.o(th3);
            rr.a.a(th3);
        }
        lazySet(zq.b.DISPOSED);
    }

    public f(yq.a aVar, or.e eVar) {
        this.f11258a = eVar;
        this.f11259b = aVar;
    }
}
