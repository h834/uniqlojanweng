package xd;

import java.io.Serializable;
import java.util.Comparator;

/* compiled from: ComparatorOrdering.java */
/* loaded from: classes2.dex */
public final class m<T> extends m0<T> implements Serializable {

    /* renamed from: a, reason: collision with root package name */
    public final Comparator<T> f35463a;

    public m(Comparator<T> comparator) {
        this.f35463a = comparator;
    }

    @Override // xd.m0, java.util.Comparator
    public final int compare(T t7, T t10) {
        return this.f35463a.compare(t7, t10);
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof m) {
            return this.f35463a.equals(((m) obj).f35463a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f35463a.hashCode();
    }

    public final String toString() {
        return this.f35463a.toString();
    }
}
