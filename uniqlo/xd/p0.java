package xd;

/* compiled from: RegularImmutableSet.java */
/* loaded from: classes2.dex */
public final class p0<E> extends x<E> {

    /* renamed from: q, reason: collision with root package name */
    public static final Object[] f35486q;

    /* renamed from: r, reason: collision with root package name */
    public static final p0<Object> f35487r;

    /* renamed from: d, reason: collision with root package name */
    public final transient Object[] f35488d;

    /* renamed from: e, reason: collision with root package name */
    public final transient int f35489e;

    /* renamed from: f, reason: collision with root package name */
    public final transient Object[] f35490f;

    /* renamed from: i, reason: collision with root package name */
    public final transient int f35491i;

    /* renamed from: p, reason: collision with root package name */
    public final transient int f35492p;

    static {
        Object[] objArr = new Object[0];
        f35486q = objArr;
        f35487r = new p0<>(objArr, 0, objArr, 0, 0);
    }

    public p0(Object[] objArr, int i10, Object[] objArr2, int i11, int i12) {
        this.f35488d = objArr;
        this.f35489e = i10;
        this.f35490f = objArr2;
        this.f35491i = i11;
        this.f35492p = i12;
    }

    @Override // xd.r, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj != null) {
            Object[] objArr = this.f35490f;
            if (objArr.length != 0) {
                int D = ac.g.D(obj);
                while (true) {
                    int i10 = D & this.f35491i;
                    Object obj2 = objArr[i10];
                    if (obj2 == null) {
                        return false;
                    }
                    if (obj2.equals(obj)) {
                        return true;
                    }
                    D = i10 + 1;
                }
            }
        }
        return false;
    }

    @Override // xd.r
    public final int h(int i10, Object[] objArr) {
        Object[] objArr2 = this.f35488d;
        int i11 = this.f35492p;
        System.arraycopy(objArr2, 0, objArr, i10, i11);
        return i10 + i11;
    }

    @Override // xd.x, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.f35489e;
    }

    @Override // xd.r
    public final Object[] i() {
        return this.f35488d;
    }

    @Override // xd.r
    public final int j() {
        return this.f35492p;
    }

    @Override // xd.r
    public final int l() {
        return 0;
    }

    @Override // xd.r
    public final boolean m() {
        return false;
    }

    @Override // xd.x, xd.r, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* renamed from: n */
    public final z0<E> iterator() {
        return a().listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f35492p;
    }

    @Override // xd.x
    public final t<E> t() {
        return t.p(this.f35492p, this.f35488d);
    }
}
