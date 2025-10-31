package fr;

import io.reactivex.rxjava3.exceptions.CompositeException;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: MaybeCallbackObserver.java */
/* loaded from: classes2.dex */
public final class b<T> extends AtomicReference<xq.b> implements wq.h<T>, xq.b {

    /* renamed from: a, reason: collision with root package name */
    public final yq.e<? super T> f14444a;

    /* renamed from: b, reason: collision with root package name */
    public final yq.e<? super Throwable> f14445b;

    /* renamed from: c, reason: collision with root package name */
    public final yq.a f14446c;

    public b(yq.e<? super T> eVar, yq.e<? super Throwable> eVar2, yq.a aVar) {
        this.f14444a = eVar;
        this.f14445b = eVar2;
        this.f14446c = aVar;
    }

    @Override // wq.h
    public final void a() {
        lazySet(zq.b.DISPOSED);
        try {
            this.f14446c.run();
        } catch (Throwable th2) {
            fe.b.o(th2);
            rr.a.a(th2);
        }
    }

    @Override // wq.h
    public final void b(xq.b bVar) {
        zq.b.setOnce(this, bVar);
    }

    @Override // xq.b
    public final void dispose() {
        zq.b.dispose(this);
    }

    @Override // wq.h
    public final void onError(Throwable th2) {
        lazySet(zq.b.DISPOSED);
        try {
            this.f14445b.accept(th2);
        } catch (Throwable th3) {
            fe.b.o(th3);
            rr.a.a(new CompositeException(th2, th3));
        }
    }

    @Override // wq.h
    public final void onSuccess(T t7) {
        lazySet(zq.b.DISPOSED);
        try {
            this.f14444a.accept(t7);
        } catch (Throwable th2) {
            fe.b.o(th2);
            rr.a.a(th2);
        }
    }
}
