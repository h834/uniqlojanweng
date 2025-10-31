package as;

import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import zr.c;
import zr.i;
import zr.k;

/* compiled from: ListBuilder.kt */
/* loaded from: classes2.dex */
public final class b<E> extends zr.e<E> implements RandomAccess, Serializable {

    /* renamed from: i, reason: collision with root package name */
    @NotNull
    public static final b f6241i;

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public E[] f6242a;

    /* renamed from: b, reason: collision with root package name */
    public final int f6243b;

    /* renamed from: c, reason: collision with root package name */
    public int f6244c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f6245d;

    /* renamed from: e, reason: collision with root package name */
    public final b<E> f6246e;

    /* renamed from: f, reason: collision with root package name */
    public final b<E> f6247f;

    /* compiled from: ListBuilder.kt */
    /* loaded from: classes2.dex */
    public static final class a<E> implements ListIterator<E>, ns.a {

        /* renamed from: a, reason: collision with root package name */
        @NotNull
        public final b<E> f6248a;

        /* renamed from: b, reason: collision with root package name */
        public int f6249b;

        /* renamed from: c, reason: collision with root package name */
        public int f6250c;

        /* renamed from: d, reason: collision with root package name */
        public int f6251d;

        public a(@NotNull b<E> list, int i10) {
            Intrinsics.checkNotNullParameter(list, "list");
            this.f6248a = list;
            this.f6249b = i10;
            this.f6250c = -1;
            this.f6251d = ((AbstractList) list).modCount;
        }

        public final void a() {
            if (((AbstractList) this.f6248a).modCount == this.f6251d) {
            } else {
                throw new ConcurrentModificationException();
            }
        }

        @Override // java.util.ListIterator
        public final void add(E e10) {
            a();
            int i10 = this.f6249b;
            this.f6249b = i10 + 1;
            b<E> bVar = this.f6248a;
            bVar.add(i10, e10);
            this.f6250c = -1;
            this.f6251d = ((AbstractList) bVar).modCount;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public final boolean hasNext() {
            if (this.f6249b < this.f6248a.f6244c) {
                return true;
            }
            return false;
        }

        @Override // java.util.ListIterator
        public final boolean hasPrevious() {
            if (this.f6249b > 0) {
                return true;
            }
            return false;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public final E next() {
            a();
            int i10 = this.f6249b;
            b<E> bVar = this.f6248a;
            if (i10 < bVar.f6244c) {
                this.f6249b = i10 + 1;
                this.f6250c = i10;
                return bVar.f6242a[bVar.f6243b + i10];
            }
            throw new NoSuchElementException();
        }

        @Override // java.util.ListIterator
        public final int nextIndex() {
            return this.f6249b;
        }

        @Override // java.util.ListIterator
        public final E previous() {
            a();
            int i10 = this.f6249b;
            if (i10 > 0) {
                int i11 = i10 - 1;
                this.f6249b = i11;
                this.f6250c = i11;
                b<E> bVar = this.f6248a;
                return bVar.f6242a[bVar.f6243b + i11];
            }
            throw new NoSuchElementException();
        }

        @Override // java.util.ListIterator
        public final int previousIndex() {
            return this.f6249b - 1;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public final void remove() {
            boolean z10;
            a();
            int i10 = this.f6250c;
            if (i10 != -1) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                b<E> bVar = this.f6248a;
                bVar.h(i10);
                this.f6249b = this.f6250c;
                this.f6250c = -1;
                this.f6251d = ((AbstractList) bVar).modCount;
                return;
            }
            throw new IllegalStateException("Call next() or previous() before removing element from the iterator.".toString());
        }

        @Override // java.util.ListIterator
        public final void set(E e10) {
            boolean z10;
            a();
            int i10 = this.f6250c;
            if (i10 != -1) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                this.f6248a.set(i10, e10);
                return;
            }
            throw new IllegalStateException("Call next() or previous() before replacing element from the iterator.".toString());
        }
    }

    static {
        b bVar = new b(0);
        bVar.f6245d = true;
        f6241i = bVar;
    }

    public b(E[] eArr, int i10, int i11, boolean z10, b<E> bVar, b<E> bVar2) {
        this.f6242a = eArr;
        this.f6243b = i10;
        this.f6244c = i11;
        this.f6245d = z10;
        this.f6246e = bVar;
        this.f6247f = bVar2;
        if (bVar != null) {
            ((AbstractList) this).modCount = ((AbstractList) bVar).modCount;
        }
    }

    @Override // zr.e
    public final int a() {
        n();
        return this.f6244c;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(E e10) {
        p();
        n();
        m(this.f6243b + this.f6244c, e10);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(@NotNull Collection<? extends E> elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        p();
        n();
        int size = elements.size();
        l(this.f6243b + this.f6244c, elements, size);
        return size > 0;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        p();
        n();
        t(this.f6243b, this.f6244c);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:? A[RETURN, SYNTHETIC] */
    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean equals(Object obj) {
        boolean z10;
        n();
        if (obj == this) {
            return true;
        }
        if (obj instanceof List) {
            List list = (List) obj;
            E[] eArr = this.f6242a;
            int i10 = this.f6244c;
            if (i10 == list.size()) {
                for (int i11 = 0; i11 < i10; i11++) {
                    if (Intrinsics.a(eArr[this.f6243b + i11], list.get(i11))) {
                    }
                }
                z10 = true;
                if (z10) {
                    return true;
                }
            }
            z10 = false;
            if (z10) {
            }
        }
        return false;
    }

    @Override // java.util.AbstractList, java.util.List
    public final E get(int i10) {
        n();
        c.a aVar = zr.c.f39230a;
        int i11 = this.f6244c;
        aVar.getClass();
        c.a.a(i10, i11);
        return this.f6242a[this.f6243b + i10];
    }

    @Override // zr.e
    public final E h(int i10) {
        p();
        n();
        c.a aVar = zr.c.f39230a;
        int i11 = this.f6244c;
        aVar.getClass();
        c.a.a(i10, i11);
        return r(this.f6243b + i10);
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i10;
        n();
        E[] eArr = this.f6242a;
        int i11 = this.f6244c;
        int i12 = 1;
        for (int i13 = 0; i13 < i11; i13++) {
            E e10 = eArr[this.f6243b + i13];
            int i14 = i12 * 31;
            if (e10 != null) {
                i10 = e10.hashCode();
            } else {
                i10 = 0;
            }
            i12 = i14 + i10;
        }
        return i12;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        n();
        for (int i10 = 0; i10 < this.f6244c; i10++) {
            if (Intrinsics.a(this.f6242a[this.f6243b + i10], obj)) {
                return i10;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        n();
        if (this.f6244c == 0) {
            return true;
        }
        return false;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    @NotNull
    public final Iterator<E> iterator() {
        return listIterator(0);
    }

    public final void l(int i10, Collection<? extends E> collection, int i11) {
        ((AbstractList) this).modCount++;
        b<E> bVar = this.f6246e;
        if (bVar != null) {
            bVar.l(i10, collection, i11);
            this.f6242a = bVar.f6242a;
            this.f6244c += i11;
        } else {
            q(i10, i11);
            Iterator<? extends E> it = collection.iterator();
            for (int i12 = 0; i12 < i11; i12++) {
                this.f6242a[i10 + i12] = it.next();
            }
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        n();
        for (int i10 = this.f6244c - 1; i10 >= 0; i10--) {
            if (Intrinsics.a(this.f6242a[this.f6243b + i10], obj)) {
                return i10;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    @NotNull
    public final ListIterator<E> listIterator() {
        return listIterator(0);
    }

    public final void m(int i10, E e10) {
        ((AbstractList) this).modCount++;
        b<E> bVar = this.f6246e;
        if (bVar != null) {
            bVar.m(i10, e10);
            this.f6242a = bVar.f6242a;
            this.f6244c++;
        } else {
            q(i10, 1);
            this.f6242a[i10] = e10;
        }
    }

    public final void n() {
        b<E> bVar = this.f6247f;
        if (bVar != null && ((AbstractList) bVar).modCount != ((AbstractList) this).modCount) {
            throw new ConcurrentModificationException();
        }
    }

    public final void p() {
        boolean z10;
        b<E> bVar;
        if (!this.f6245d && ((bVar = this.f6247f) == null || !bVar.f6245d)) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (!z10) {
        } else {
            throw new UnsupportedOperationException();
        }
    }

    public final void q(int i10, int i11) {
        int i12 = this.f6244c + i11;
        if (i12 >= 0) {
            E[] eArr = this.f6242a;
            if (i12 > eArr.length) {
                c.a aVar = zr.c.f39230a;
                int length = eArr.length;
                aVar.getClass();
                int d5 = c.a.d(length, i12);
                E[] eArr2 = this.f6242a;
                Intrinsics.checkNotNullParameter(eArr2, "<this>");
                E[] eArr3 = (E[]) Arrays.copyOf(eArr2, d5);
                Intrinsics.checkNotNullExpressionValue(eArr3, "copyOf(...)");
                this.f6242a = eArr3;
            }
            E[] eArr4 = this.f6242a;
            k.d(eArr4, i10 + i11, eArr4, i10, this.f6243b + this.f6244c);
            this.f6244c += i11;
            return;
        }
        throw new OutOfMemoryError();
    }

    public final E r(int i10) {
        ((AbstractList) this).modCount++;
        b<E> bVar = this.f6246e;
        if (bVar != null) {
            this.f6244c--;
            return bVar.r(i10);
        }
        E[] eArr = this.f6242a;
        E e10 = eArr[i10];
        int i11 = this.f6244c;
        int i12 = this.f6243b;
        k.d(eArr, i10, eArr, i10 + 1, i11 + i12);
        E[] eArr2 = this.f6242a;
        int i13 = (i12 + this.f6244c) - 1;
        Intrinsics.checkNotNullParameter(eArr2, "<this>");
        eArr2[i13] = null;
        this.f6244c--;
        return e10;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        p();
        n();
        int indexOf = indexOf(obj);
        if (indexOf >= 0) {
            h(indexOf);
        }
        if (indexOf >= 0) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(@NotNull Collection<? extends Object> elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        p();
        n();
        if (v(this.f6243b, this.f6244c, elements, false) <= 0) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(@NotNull Collection<? extends Object> elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        p();
        n();
        if (v(this.f6243b, this.f6244c, elements, true) > 0) {
            return true;
        }
        return false;
    }

    @Override // java.util.AbstractList, java.util.List
    public final E set(int i10, E e10) {
        p();
        n();
        c.a aVar = zr.c.f39230a;
        int i11 = this.f6244c;
        aVar.getClass();
        c.a.a(i10, i11);
        E[] eArr = this.f6242a;
        int i12 = this.f6243b + i10;
        E e11 = eArr[i12];
        eArr[i12] = e10;
        return e11;
    }

    @Override // java.util.AbstractList, java.util.List
    @NotNull
    public final List<E> subList(int i10, int i11) {
        b<E> bVar;
        c.a aVar = zr.c.f39230a;
        int i12 = this.f6244c;
        aVar.getClass();
        c.a.c(i10, i11, i12);
        E[] eArr = this.f6242a;
        int i13 = this.f6243b + i10;
        int i14 = i11 - i10;
        boolean z10 = this.f6245d;
        b<E> bVar2 = this.f6247f;
        if (bVar2 == null) {
            bVar = this;
        } else {
            bVar = bVar2;
        }
        return new b(eArr, i13, i14, z10, this, bVar);
    }

    public final void t(int i10, int i11) {
        if (i11 > 0) {
            ((AbstractList) this).modCount++;
        }
        b<E> bVar = this.f6246e;
        if (bVar != null) {
            bVar.t(i10, i11);
        } else {
            E[] eArr = this.f6242a;
            k.d(eArr, i10, eArr, i10 + i11, this.f6244c);
            E[] eArr2 = this.f6242a;
            int i12 = this.f6244c;
            c.b(i12 - i11, i12, eArr2);
        }
        this.f6244c -= i11;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    @NotNull
    public final <T> T[] toArray(@NotNull T[] array) {
        Intrinsics.checkNotNullParameter(array, "destination");
        n();
        int length = array.length;
        int i10 = this.f6244c;
        int i11 = this.f6243b;
        if (length < i10) {
            T[] tArr = (T[]) Arrays.copyOfRange(this.f6242a, i11, i10 + i11, array.getClass());
            Intrinsics.checkNotNullExpressionValue(tArr, "copyOfRange(...)");
            return tArr;
        }
        k.d(this.f6242a, 0, array, i11, i10 + i11);
        int i12 = this.f6244c;
        Intrinsics.checkNotNullParameter(array, "array");
        if (i12 < array.length) {
            array[i12] = null;
        }
        return array;
    }

    @Override // java.util.AbstractCollection
    @NotNull
    public final String toString() {
        n();
        E[] eArr = this.f6242a;
        int i10 = this.f6244c;
        StringBuilder sb2 = new StringBuilder((i10 * 3) + 2);
        sb2.append("[");
        for (int i11 = 0; i11 < i10; i11++) {
            if (i11 > 0) {
                sb2.append(", ");
            }
            E e10 = eArr[this.f6243b + i11];
            if (e10 == this) {
                sb2.append("(this Collection)");
            } else {
                sb2.append(e10);
            }
        }
        sb2.append("]");
        String sb3 = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(sb3, "toString(...)");
        return sb3;
    }

    public final int v(int i10, int i11, Collection<? extends E> collection, boolean z10) {
        int i12;
        b<E> bVar = this.f6246e;
        if (bVar != null) {
            i12 = bVar.v(i10, i11, collection, z10);
        } else {
            int i13 = 0;
            int i14 = 0;
            while (i13 < i11) {
                int i15 = i10 + i13;
                if (collection.contains(this.f6242a[i15]) == z10) {
                    E[] eArr = this.f6242a;
                    i13++;
                    eArr[i14 + i10] = eArr[i15];
                    i14++;
                } else {
                    i13++;
                }
            }
            int i16 = i11 - i14;
            E[] eArr2 = this.f6242a;
            k.d(eArr2, i10 + i14, eArr2, i11 + i10, this.f6244c);
            E[] eArr3 = this.f6242a;
            int i17 = this.f6244c;
            c.b(i17 - i16, i17, eArr3);
            i12 = i16;
        }
        if (i12 > 0) {
            ((AbstractList) this).modCount++;
        }
        this.f6244c -= i12;
        return i12;
    }

    @Override // java.util.AbstractList, java.util.List
    @NotNull
    public final ListIterator<E> listIterator(int i10) {
        n();
        c.a aVar = zr.c.f39230a;
        int i11 = this.f6244c;
        aVar.getClass();
        c.a.b(i10, i11);
        return new a(this, i10);
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i10, E e10) {
        p();
        n();
        c.a aVar = zr.c.f39230a;
        int i11 = this.f6244c;
        aVar.getClass();
        c.a.b(i10, i11);
        m(this.f6243b + i10, e10);
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i10, @NotNull Collection<? extends E> elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        p();
        n();
        c.a aVar = zr.c.f39230a;
        int i11 = this.f6244c;
        aVar.getClass();
        c.a.b(i10, i11);
        int size = elements.size();
        l(this.f6243b + i10, elements, size);
        return size > 0;
    }

    public b() {
        this(10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    @NotNull
    public final Object[] toArray() {
        n();
        E[] eArr = this.f6242a;
        int i10 = this.f6244c;
        int i11 = this.f6243b;
        int i12 = i10 + i11;
        Intrinsics.checkNotNullParameter(eArr, "<this>");
        i.a(i12, eArr.length);
        Object[] copyOfRange = Arrays.copyOfRange(eArr, i11, i12);
        Intrinsics.checkNotNullExpressionValue(copyOfRange, "copyOfRange(...)");
        return copyOfRange;
    }

    public b(int i10) {
        this(c.a(i10), 0, 0, false, null, null);
    }
}
