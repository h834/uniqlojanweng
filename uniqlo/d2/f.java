package d2;

import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* compiled from: CopyOnWriteMultiset.java */
/* loaded from: classes.dex */
public final class f<E> implements Iterable<E> {

    /* renamed from: a, reason: collision with root package name */
    public final Object f11305a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f11306b = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    public Set<E> f11307c = Collections.emptySet();

    /* renamed from: d, reason: collision with root package name */
    public List<E> f11308d = Collections.emptyList();

    public final int a(E e10) {
        int i10;
        synchronized (this.f11305a) {
            if (this.f11306b.containsKey(e10)) {
                i10 = ((Integer) this.f11306b.get(e10)).intValue();
            } else {
                i10 = 0;
            }
        }
        return i10;
    }

    @Override // java.lang.Iterable
    public final Iterator<E> iterator() {
        Iterator<E> it;
        synchronized (this.f11305a) {
            it = this.f11308d.iterator();
        }
        return it;
    }
}
