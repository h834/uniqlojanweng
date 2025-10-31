package xd;

import java.io.Serializable;

/* compiled from: ReverseOrdering.java */
/* loaded from: classes2.dex */
public final class r0<T> extends m0<T> implements Serializable {

    /* renamed from: a, reason: collision with root package name */
    public final m0<? super T> f35498a;

    public r0(m0<? super T> m0Var) {
        m0Var.getClass();
        this.f35498a = m0Var;
    }

    @Override // xd.m0
    public final <S extends T> m0<S> a() {
        return this.f35498a;
    }

    @Override // xd.m0, java.util.Comparator
    public final int compare(T t7, T t10) {
        return this.f35498a.compare(t10, t7);
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof r0) {
            return this.f35498a.equals(((r0) obj).f35498a);
        }
        return false;
    }

    public final int hashCode() {
        return -this.f35498a.hashCode();
    }

    public final String toString() {
        return this.f35498a + ".reverse()";
    }
}
