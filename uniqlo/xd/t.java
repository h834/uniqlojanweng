package xd;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import xd.r;

/* compiled from: ImmutableList.java */
/* loaded from: classes2.dex */
public abstract class t<E> extends r<E> implements List<E>, RandomAccess {

    /* renamed from: b, reason: collision with root package name */
    public static final b f35504b = new b(0, n0.f35468e);

    /* compiled from: ImmutableList.java */
    /* loaded from: classes2.dex */
    public static final class a<E> extends r.a<E> {
        public final void d(List list) {
            if (list instanceof Collection) {
                List list2 = list;
                c(list2.size() + this.f35496b);
                if (list2 instanceof r) {
                    this.f35496b = ((r) list2).h(this.f35496b, this.f35495a);
                    return;
                }
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                b(it.next());
            }
        }

        public final n0 e() {
            this.f35497c = true;
            return t.p(this.f35496b, this.f35495a);
        }
    }

    /* compiled from: ImmutableList.java */
    /* loaded from: classes2.dex */
    public static class b<E> extends xd.a<E> {

        /* renamed from: c, reason: collision with root package name */
        public final t<E> f35505c;

        public b(int i10, t tVar) {
            super(tVar.size(), i10);
            this.f35505c = tVar;
        }

        @Override // xd.a
        public final E b(int i10) {
            return this.f35505c.get(i10);
        }
    }

    /* compiled from: ImmutableList.java */
    /* loaded from: classes2.dex */
    public class c extends t<E> {

        /* renamed from: c, reason: collision with root package name */
        public final transient int f35506c;

        /* renamed from: d, reason: collision with root package name */
        public final transient int f35507d;

        public c(int i10, int i11) {
            this.f35506c = i10;
            this.f35507d = i11;
        }

        @Override // java.util.List
        public final E get(int i10) {
            aj.t.s(i10, this.f35507d);
            return t.this.get(i10 + this.f35506c);
        }

        @Override // xd.r
        public final Object[] i() {
            return t.this.i();
        }

        @Override // xd.t, xd.r, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public final Iterator iterator() {
            return listIterator(0);
        }

        @Override // xd.r
        public final int j() {
            return t.this.l() + this.f35506c + this.f35507d;
        }

        @Override // xd.r
        public final int l() {
            return t.this.l() + this.f35506c;
        }

        @Override // xd.t, java.util.List
        public final ListIterator listIterator() {
            return listIterator(0);
        }

        @Override // xd.r
        public final boolean m() {
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public final int size() {
            return this.f35507d;
        }

        @Override // xd.t, java.util.List
        /* renamed from: y, reason: merged with bridge method [inline-methods] */
        public final t<E> subList(int i10, int i11) {
            aj.t.A(i10, i11, this.f35507d);
            int i12 = this.f35506c;
            return t.this.subList(i10 + i12, i11 + i12);
        }

        @Override // xd.t, java.util.List
        public final /* bridge */ /* synthetic */ ListIterator listIterator(int i10) {
            return listIterator(i10);
        }
    }

    public static n0 p(int i10, Object[] objArr) {
        if (i10 == 0) {
            return n0.f35468e;
        }
        return new n0(objArr, i10);
    }

    public static <E> t<E> q(Collection<? extends E> collection) {
        if (collection instanceof r) {
            t<E> a10 = ((r) collection).a();
            if (a10.m()) {
                Object[] array = a10.toArray();
                return p(array.length, array);
            }
            return a10;
        }
        Object[] array2 = collection.toArray();
        ac.g.d(array2.length, array2);
        return p(array2.length, array2);
    }

    public static n0 r(Object[] objArr) {
        if (objArr.length == 0) {
            return n0.f35468e;
        }
        Object[] objArr2 = (Object[]) objArr.clone();
        ac.g.d(objArr2.length, objArr2);
        return p(objArr2.length, objArr2);
    }

    public static n0 v(Long l10, Long l11, Long l12, Long l13, Long l14) {
        Object[] objArr = {l10, l11, l12, l13, l14};
        ac.g.d(5, objArr);
        return p(5, objArr);
    }

    public static n0 w(Object obj) {
        Object[] objArr = {obj};
        ac.g.d(1, objArr);
        return p(1, objArr);
    }

    public static n0 x(Object obj, Object obj2) {
        Object[] objArr = {obj, obj2};
        ac.g.d(2, objArr);
        return p(2, objArr);
    }

    @Override // java.util.List
    @Deprecated
    public final void add(int i10, E e10) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    @Deprecated
    public final boolean addAll(int i10, Collection<? extends E> collection) {
        throw new UnsupportedOperationException();
    }

    @Override // xd.r, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        if (indexOf(obj) >= 0) {
            return true;
        }
        return false;
    }

    @Override // java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof List) {
            List list = (List) obj;
            int size = size();
            if (size == list.size()) {
                if (list instanceof RandomAccess) {
                    for (int i10 = 0; i10 < size; i10++) {
                        if (a7.g.I(get(i10), list.get(i10))) {
                        }
                    }
                    return true;
                }
                Iterator<E> it = iterator();
                Iterator<E> it2 = list.iterator();
                while (it.hasNext()) {
                    if (it2.hasNext() && a7.g.I(it.next(), it2.next())) {
                    }
                }
                return !it2.hasNext();
            }
        }
        return false;
    }

    @Override // xd.r
    public int h(int i10, Object[] objArr) {
        int size = size();
        for (int i11 = 0; i11 < size; i11++) {
            objArr[i10 + i11] = get(i11);
        }
        return i10 + size;
    }

    @Override // java.util.Collection, java.util.List
    public final int hashCode() {
        int size = size();
        int i10 = 1;
        for (int i11 = 0; i11 < size; i11++) {
            i10 = ~(~(get(i11).hashCode() + (i10 * 31)));
        }
        return i10;
    }

    @Override // java.util.List
    public int indexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        int size = size();
        for (int i10 = 0; i10 < size; i10++) {
            if (obj.equals(get(i10))) {
                return i10;
            }
        }
        return -1;
    }

    @Override // xd.r, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator iterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    public int lastIndexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        for (int size = size() - 1; size >= 0; size--) {
            if (obj.equals(get(size))) {
                return size;
            }
        }
        return -1;
    }

    @Override // xd.r
    /* renamed from: n */
    public final z0<E> iterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    @Deprecated
    public final E remove(int i10) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    @Deprecated
    public final E set(int i10, E e10) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    /* renamed from: t, reason: merged with bridge method [inline-methods] */
    public final b listIterator(int i10) {
        aj.t.z(i10, size());
        if (isEmpty()) {
            return f35504b;
        }
        return new b(i10, this);
    }

    @Override // java.util.List
    /* renamed from: y */
    public t<E> subList(int i10, int i11) {
        aj.t.A(i10, i11, size());
        int i12 = i11 - i10;
        if (i12 == size()) {
            return this;
        }
        if (i12 == 0) {
            return n0.f35468e;
        }
        return new c(i10, i12);
    }

    @Override // java.util.List
    public ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // xd.r
    @Deprecated
    public final t<E> a() {
        return this;
    }
}
