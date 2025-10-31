package xd;

import java.util.Iterator;
import java.util.Set;
import xd.w0;

/* compiled from: Sets.java */
/* loaded from: classes2.dex */
public final class t0 extends w0.d<Object> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Set f35509a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Set f35510b;

    public t0(Set set, Set set2) {
        this.f35509a = set;
        this.f35510b = set2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (!this.f35509a.contains(obj) && !this.f35510b.contains(obj)) {
            return false;
        }
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        if (this.f35509a.isEmpty() && this.f35510b.isEmpty()) {
            return true;
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new s0(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        Set set = this.f35509a;
        int size = set.size();
        Iterator it = this.f35510b.iterator();
        while (it.hasNext()) {
            if (!set.contains(it.next())) {
                size++;
            }
        }
        return size;
    }
}
