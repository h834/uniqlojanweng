package sq;

import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: ScalarSubscription.java */
/* loaded from: classes2.dex */
public final class e<T> extends AtomicInteger implements iq.g<T> {

    /* renamed from: a, reason: collision with root package name */
    public final T f31326a;

    /* renamed from: b, reason: collision with root package name */
    public final qt.b<? super T> f31327b;

    /* JADX WARN: Multi-variable type inference failed */
    public e(Object obj, qt.b bVar) {
        this.f31327b = bVar;
        this.f31326a = obj;
    }

    @Override // qt.c
    public final void cancel() {
        lazySet(2);
    }

    @Override // iq.j
    public final void clear() {
        lazySet(1);
    }

    @Override // iq.j
    public final boolean isEmpty() {
        if (get() != 0) {
            return true;
        }
        return false;
    }

    @Override // iq.j
    public final boolean offer(T t7) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // iq.j
    public final T poll() {
        if (get() == 0) {
            lazySet(1);
            return this.f31326a;
        }
        return null;
    }

    @Override // qt.c
    public final void request(long j10) {
        if (g.validate(j10) && compareAndSet(0, 1)) {
            T t7 = this.f31326a;
            qt.b<? super T> bVar = this.f31327b;
            bVar.c(t7);
            if (get() != 2) {
                bVar.a();
            }
        }
    }

    @Override // iq.f
    public final int requestFusion(int i10) {
        return i10 & 1;
    }
}
