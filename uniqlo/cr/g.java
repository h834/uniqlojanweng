package cr;

import io.reactivex.rxjava3.exceptions.CompositeException;
import java.util.concurrent.atomic.AtomicReference;
import wq.r;

/* compiled from: ConsumerSingleObserver.java */
/* loaded from: classes2.dex */
public final class g<T> extends AtomicReference<xq.b> implements r<T>, xq.b {

    /* renamed from: a, reason: collision with root package name */
    public final yq.e<? super T> f11260a;

    /* renamed from: b, reason: collision with root package name */
    public final yq.e<? super Throwable> f11261b;

    public g(yq.e<? super T> eVar, yq.e<? super Throwable> eVar2) {
        this.f11260a = eVar;
        this.f11261b = eVar2;
    }

    @Override // wq.r
    public final void b(xq.b bVar) {
        zq.b.setOnce(this, bVar);
    }

    @Override // xq.b
    public final void dispose() {
        zq.b.dispose(this);
    }

    @Override // wq.r
    public final void onError(Throwable th2) {
        lazySet(zq.b.DISPOSED);
        try {
            this.f11261b.accept(th2);
        } catch (Throwable th3) {
            fe.b.o(th3);
            rr.a.a(new CompositeException(th2, th3));
        }
    }

    @Override // wq.r
    public final void onSuccess(T t7) {
        lazySet(zq.b.DISPOSED);
        try {
            this.f11260a.accept(t7);
        } catch (Throwable th2) {
            fe.b.o(th2);
            rr.a.a(th2);
        }
    }
}
