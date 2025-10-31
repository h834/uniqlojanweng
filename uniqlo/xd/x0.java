package xd;

/* compiled from: SingletonImmutableSet.java */
/* loaded from: classes2.dex */
public final class x0<E> extends x<E> {

    /* renamed from: d, reason: collision with root package name */
    public final transient E f35530d;

    public x0(E e10) {
        e10.getClass();
        this.f35530d = e10;
    }

    @Override // xd.x, xd.r
    public final t<E> a() {
        return t.w(this.f35530d);
    }

    @Override // xd.r, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.f35530d.equals(obj);
    }

    @Override // xd.r
    public final int h(int i10, Object[] objArr) {
        objArr[i10] = this.f35530d;
        return i10 + 1;
    }

    @Override // xd.x, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.f35530d.hashCode();
    }

    @Override // xd.r
    public final boolean m() {
        return false;
    }

    @Override // xd.x, xd.r, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* renamed from: n */
    public final z0<E> iterator() {
        return new a0(this.f35530d);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return 1;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return "[" + this.f35530d.toString() + ']';
    }
}
