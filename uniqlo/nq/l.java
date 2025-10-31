package nq;

import bq.o;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: ObservableScalarXMap.java */
/* loaded from: classes2.dex */
public final class l<T> extends AtomicInteger implements iq.e<T>, Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final o<? super T> f25500a;

    /* renamed from: b, reason: collision with root package name */
    public final T f25501b;

    /* JADX WARN: Multi-variable type inference failed */
    public l(Object obj, o oVar) {
        this.f25500a = oVar;
        this.f25501b = obj;
    }

    @Override // iq.j
    public final void clear() {
        lazySet(3);
    }

    @Override // dq.b
    public final void dispose() {
        set(3);
    }

    @Override // iq.j
    public final boolean isEmpty() {
        if (get() != 1) {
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
        if (get() == 1) {
            lazySet(3);
            return this.f25501b;
        }
        return null;
    }

    @Override // iq.f
    public final int requestFusion(int i10) {
        if ((i10 & 1) != 0) {
            lazySet(1);
            return 1;
        }
        return 0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (get() == 0 && compareAndSet(0, 2)) {
            T t7 = this.f25501b;
            o<? super T> oVar = this.f25500a;
            oVar.c(t7);
            if (get() == 2) {
                lazySet(3);
                oVar.a();
            }
        }
    }
}
