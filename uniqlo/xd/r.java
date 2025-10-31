package xd;

import com.google.android.gms.common.api.a;
import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.Arrays;
import java.util.Collection;
import xd.t;

/* compiled from: ImmutableCollection.java */
/* loaded from: classes2.dex */
public abstract class r<E> extends AbstractCollection<E> implements Serializable {

    /* renamed from: a, reason: collision with root package name */
    public static final Object[] f35494a = new Object[0];

    /* compiled from: ImmutableCollection.java */
    /* loaded from: classes2.dex */
    public static abstract class a<E> extends b<E> {

        /* renamed from: a, reason: collision with root package name */
        public Object[] f35495a;

        /* renamed from: b, reason: collision with root package name */
        public int f35496b;

        /* renamed from: c, reason: collision with root package name */
        public boolean f35497c;

        public a() {
            c0.b(4, "initialCapacity");
            this.f35495a = new Object[4];
            this.f35496b = 0;
        }

        public final void b(Object obj) {
            obj.getClass();
            c(this.f35496b + 1);
            Object[] objArr = this.f35495a;
            int i10 = this.f35496b;
            this.f35496b = i10 + 1;
            objArr[i10] = obj;
        }

        public final void c(int i10) {
            Object[] objArr = this.f35495a;
            if (objArr.length < i10) {
                this.f35495a = Arrays.copyOf(objArr, b.a(objArr.length, i10));
                this.f35497c = false;
            } else if (this.f35497c) {
                this.f35495a = (Object[]) objArr.clone();
                this.f35497c = false;
            }
        }
    }

    /* compiled from: ImmutableCollection.java */
    /* loaded from: classes2.dex */
    public static abstract class b<E> {
        public static int a(int i10, int i11) {
            if (i11 >= 0) {
                int i12 = i10 + (i10 >> 1) + 1;
                if (i12 < i11) {
                    i12 = Integer.highestOneBit(i11 - 1) << 1;
                }
                if (i12 < 0) {
                    return a.e.API_PRIORITY_OTHER;
                }
                return i12;
            }
            throw new AssertionError("cannot store more than MAX_VALUE elements");
        }
    }

    public t<E> a() {
        if (isEmpty()) {
            t.b bVar = t.f35504b;
            return n0.f35468e;
        }
        Object[] array = toArray();
        t.b bVar2 = t.f35504b;
        return t.p(array.length, array);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @Deprecated
    public final boolean add(E e10) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @Deprecated
    public final boolean addAll(Collection<? extends E> collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @Deprecated
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public abstract boolean contains(Object obj);

    public int h(int i10, Object[] objArr) {
        z0<E> it = iterator();
        while (it.hasNext()) {
            objArr[i10] = it.next();
            i10++;
        }
        return i10;
    }

    public Object[] i() {
        return null;
    }

    public int j() {
        throw new UnsupportedOperationException();
    }

    public int l() {
        throw new UnsupportedOperationException();
    }

    public abstract boolean m();

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public abstract z0<E> iterator();

    @Override // java.util.AbstractCollection, java.util.Collection
    @Deprecated
    public final boolean remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @Deprecated
    public final boolean removeAll(Collection<?> collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @Deprecated
    public final boolean retainAll(Collection<?> collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final Object[] toArray() {
        return toArray(f35494a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final <T> T[] toArray(T[] tArr) {
        tArr.getClass();
        int size = size();
        if (tArr.length < size) {
            Object[] i10 = i();
            if (i10 != null) {
                return (T[]) Arrays.copyOfRange(i10, l(), j(), tArr.getClass());
            }
            if (tArr.length != 0) {
                tArr = (T[]) Arrays.copyOf(tArr, 0);
            }
            tArr = (T[]) Arrays.copyOf(tArr, size);
        } else if (tArr.length > size) {
            tArr[size] = null;
        }
        h(0, tArr);
        return tArr;
    }
}
