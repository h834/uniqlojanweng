package jq;

import bq.o;

/* compiled from: DeferredScalarDisposable.java */
/* loaded from: classes2.dex */
public class d<T> extends b<T> {

    /* renamed from: a, reason: collision with root package name */
    public final o<? super T> f20511a;

    /* renamed from: b, reason: collision with root package name */
    public T f20512b;

    public d(o<? super T> oVar) {
        this.f20511a = oVar;
    }

    @Override // iq.j
    public final void clear() {
        lazySet(32);
        this.f20512b = null;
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
        T t7 = this.f20512b;
        this.f20512b = null;
        lazySet(32);
        return t7;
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
