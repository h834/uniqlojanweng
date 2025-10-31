package xd;

import java.util.Iterator;
import java.util.Map;

/* compiled from: TransformedIterator.java */
/* loaded from: classes2.dex */
public abstract class y0<F, T> implements Iterator<T> {

    /* renamed from: a, reason: collision with root package name */
    public final Iterator<? extends F> f35531a;

    public y0(Iterator<? extends F> it) {
        it.getClass();
        this.f35531a = it;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f35531a.hasNext();
    }

    @Override // java.util.Iterator
    public final T next() {
        return (T) ((Map.Entry) this.f35531a.next()).getValue();
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.f35531a.remove();
    }
}
