package xd;

import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import xd.w0;

/* compiled from: Sets.java */
/* loaded from: classes2.dex */
public final class v0 extends w0.d<Object> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Set f35524a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Set f35525b;

    public v0(x xVar, x xVar2) {
        this.f35524a = xVar;
        this.f35525b = xVar2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (this.f35524a.contains(obj) && this.f35525b.contains(obj)) {
            return true;
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean containsAll(Collection<?> collection) {
        if (this.f35524a.containsAll(collection) && this.f35525b.containsAll(collection)) {
            return true;
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        return Collections.disjoint(this.f35525b, this.f35524a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new u0(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        Iterator it = this.f35524a.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            if (this.f35525b.contains(it.next())) {
                i10++;
            }
        }
        return i10;
    }
}
