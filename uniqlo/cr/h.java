package cr;

import wq.n;

/* compiled from: DeferredScalarDisposable.java */
/* loaded from: classes2.dex */
public class h<T> extends b<T> {

    /* renamed from: a, reason: collision with root package name */
    public final n<? super T> f11262a;

    /* renamed from: b, reason: collision with root package name */
    public T f11263b;

    public h(n<? super T> nVar) {
        this.f11262a = nVar;
    }

    @Override // br.f
    public final void clear() {
        lazySet(32);
        this.f11263b = null;
    }

    public final void d(T t7) {
        int i10 = get();
        if ((i10 & 54) != 0) {
            return;
        }
        n<? super T> nVar = this.f11262a;
        if (i10 == 8) {
            this.f11263b = t7;
            lazySet(16);
            nVar.c(null);
        } else {
            lazySet(2);
            nVar.c(t7);
        }
        if (get() != 4) {
            nVar.a();
        }
    }

    @Override // xq.b
    public void dispose() {
        set(4);
        this.f11263b = null;
    }

    public final boolean e() {
        if (get() == 4) {
            return true;
        }
        return false;
    }

    @Override // br.f
    public final boolean isEmpty() {
        if (get() != 16) {
            return true;
        }
        return false;
    }

    @Override // br.f
    public final T poll() {
        if (get() != 16) {
            return null;
        }
        T t7 = this.f11263b;
        this.f11263b = null;
        lazySet(32);
        return t7;
    }

    @Override // br.c
    public final int requestFusion(int i10) {
        if ((i10 & 2) != 0) {
            lazySet(8);
            return 2;
        }
        return 0;
    }
}
