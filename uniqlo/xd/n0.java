package xd;

import java.util.Objects;

/* compiled from: RegularImmutableList.java */
/* loaded from: classes2.dex */
public final class n0<E> extends t<E> {

    /* renamed from: e, reason: collision with root package name */
    public static final n0 f35468e = new n0(new Object[0], 0);

    /* renamed from: c, reason: collision with root package name */
    public final transient Object[] f35469c;

    /* renamed from: d, reason: collision with root package name */
    public final transient int f35470d;

    public n0(Object[] objArr, int i10) {
        this.f35469c = objArr;
        this.f35470d = i10;
    }

    @Override // java.util.List
    public final E get(int i10) {
        aj.t.s(i10, this.f35470d);
        E e10 = (E) this.f35469c[i10];
        Objects.requireNonNull(e10);
        return e10;
    }

    @Override // xd.t, xd.r
    public final int h(int i10, Object[] objArr) {
        Object[] objArr2 = this.f35469c;
        int i11 = this.f35470d;
        System.arraycopy(objArr2, 0, objArr, i10, i11);
        return i10 + i11;
    }

    @Override // xd.r
    public final Object[] i() {
        return this.f35469c;
    }

    @Override // xd.r
    public final int j() {
        return this.f35470d;
    }

    @Override // xd.r
    public final int l() {
        return 0;
    }

    @Override // xd.r
    public final boolean m() {
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f35470d;
    }
}
