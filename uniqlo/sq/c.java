package sq;

/* compiled from: DeferredScalarSubscription.java */
/* loaded from: classes2.dex */
public class c<T> extends a<T> {

    /* renamed from: a, reason: collision with root package name */
    public final qt.b<? super T> f31324a;

    /* renamed from: b, reason: collision with root package name */
    public T f31325b;

    public c(qt.b<? super T> bVar) {
        this.f31324a = bVar;
    }

    @Override // iq.j
    public final void clear() {
        lazySet(32);
        this.f31325b = null;
    }

    public final void f(T t7) {
        int i10 = get();
        do {
            qt.b<? super T> bVar = this.f31324a;
            if (i10 == 8) {
                this.f31325b = t7;
                lazySet(16);
                bVar.c(t7);
                if (get() != 4) {
                    bVar.a();
                    return;
                }
                return;
            }
            if ((i10 & (-3)) != 0) {
                return;
            }
            if (i10 == 2) {
                lazySet(3);
                bVar.c(t7);
                if (get() != 4) {
                    bVar.a();
                    return;
                }
                return;
            }
            this.f31325b = t7;
            if (compareAndSet(0, 1)) {
                return;
            } else {
                i10 = get();
            }
        } while (i10 != 4);
        this.f31325b = null;
    }

    @Override // iq.j
    public final boolean isEmpty() {
        if (get() != 16) {
            return true;
        }
        return false;
    }

    @Override // iq.j
    public final T poll() {
        if (get() != 16) {
            return null;
        }
        lazySet(32);
        T t7 = this.f31325b;
        this.f31325b = null;
        return t7;
    }

    @Override // qt.c
    public final void request(long j10) {
        T t7;
        if (!g.validate(j10)) {
            return;
        }
        do {
            int i10 = get();
            if ((i10 & (-2)) != 0) {
                return;
            }
            if (i10 == 1) {
                if (compareAndSet(1, 3) && (t7 = this.f31325b) != null) {
                    this.f31325b = null;
                    qt.b<? super T> bVar = this.f31324a;
                    bVar.c(t7);
                    if (get() != 4) {
                        bVar.a();
                        return;
                    }
                    return;
                }
                return;
            }
        } while (!compareAndSet(0, 2));
    }

    @Override // iq.f
    public final int requestFusion(int i10) {
        if ((i10 & 2) != 0) {
            lazySet(8);
            return 2;
        }
        return 0;
    }
}
