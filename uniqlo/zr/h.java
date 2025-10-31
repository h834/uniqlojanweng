package zr;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import zr.c;

/* compiled from: ArrayDeque.kt */
@Metadata
/* loaded from: classes2.dex */
public final class h<E> extends e<E> {

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public static final a f39244d = new a(null);

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public static final Object[] f39245e = new Object[0];

    /* renamed from: a, reason: collision with root package name */
    public int f39246a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public Object[] f39247b = f39245e;

    /* renamed from: c, reason: collision with root package name */
    public int f39248c;

    /* compiled from: ArrayDeque.kt */
    @Metadata
    /* loaded from: classes2.dex */
    public static final class a {
        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    @Override // zr.e
    public final int a() {
        return this.f39248c;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(E e10) {
        addLast(e10);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(@NotNull Collection<? extends E> elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        if (elements.isEmpty()) {
            return false;
        }
        l(elements.size() + a());
        j(n(a() + this.f39246a), elements);
        return true;
    }

    public final void addFirst(E e10) {
        l(this.f39248c + 1);
        int i10 = this.f39246a;
        if (i10 == 0) {
            Object[] objArr = this.f39247b;
            Intrinsics.checkNotNullParameter(objArr, "<this>");
            i10 = objArr.length;
        }
        int i11 = i10 - 1;
        this.f39246a = i11;
        this.f39247b[i11] = e10;
        this.f39248c++;
    }

    public final void addLast(E e10) {
        l(a() + 1);
        this.f39247b[n(a() + this.f39246a)] = e10;
        this.f39248c = a() + 1;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        int n10 = n(this.f39248c + this.f39246a);
        int i10 = this.f39246a;
        if (i10 < n10) {
            k.e(this.f39247b, i10, n10);
        } else if (!isEmpty()) {
            Object[] objArr = this.f39247b;
            k.e(objArr, this.f39246a, objArr.length);
            k.e(this.f39247b, 0, n10);
        }
        this.f39246a = 0;
        this.f39248c = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        if (indexOf(obj) != -1) {
            return true;
        }
        return false;
    }

    @Override // java.util.AbstractList, java.util.List
    public final E get(int i10) {
        c.a aVar = c.f39230a;
        int i11 = this.f39248c;
        aVar.getClass();
        c.a.a(i10, i11);
        return (E) this.f39247b[n(this.f39246a + i10)];
    }

    @Override // zr.e
    public final E h(int i10) {
        c.a aVar = c.f39230a;
        int i11 = this.f39248c;
        aVar.getClass();
        c.a.a(i10, i11);
        if (i10 == p.d(this)) {
            return removeLast();
        }
        if (i10 == 0) {
            return removeFirst();
        }
        int n10 = n(this.f39246a + i10);
        Object[] objArr = this.f39247b;
        E e10 = (E) objArr[n10];
        if (i10 < (this.f39248c >> 1)) {
            int i12 = this.f39246a;
            if (n10 >= i12) {
                k.d(objArr, i12 + 1, objArr, i12, n10);
            } else {
                k.d(objArr, 1, objArr, 0, n10);
                Object[] objArr2 = this.f39247b;
                objArr2[0] = objArr2[objArr2.length - 1];
                int i13 = this.f39246a;
                k.d(objArr2, i13 + 1, objArr2, i13, objArr2.length - 1);
            }
            Object[] objArr3 = this.f39247b;
            int i14 = this.f39246a;
            objArr3[i14] = null;
            this.f39246a = m(i14);
        } else {
            int n11 = n(p.d(this) + this.f39246a);
            if (n10 <= n11) {
                Object[] objArr4 = this.f39247b;
                k.d(objArr4, n10, objArr4, n10 + 1, n11 + 1);
            } else {
                Object[] objArr5 = this.f39247b;
                k.d(objArr5, n10, objArr5, n10 + 1, objArr5.length);
                Object[] objArr6 = this.f39247b;
                objArr6[objArr6.length - 1] = objArr6[0];
                k.d(objArr6, 0, objArr6, 1, n11 + 1);
            }
            this.f39247b[n11] = null;
        }
        this.f39248c--;
        return e10;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        int i10;
        int n10 = n(a() + this.f39246a);
        int i11 = this.f39246a;
        if (i11 < n10) {
            while (i11 < n10) {
                if (Intrinsics.a(obj, this.f39247b[i11])) {
                    i10 = this.f39246a;
                } else {
                    i11++;
                }
            }
            return -1;
        }
        if (i11 >= n10) {
            int length = this.f39247b.length;
            while (true) {
                if (i11 < length) {
                    if (Intrinsics.a(obj, this.f39247b[i11])) {
                        i10 = this.f39246a;
                        break;
                    }
                    i11++;
                } else {
                    for (int i12 = 0; i12 < n10; i12++) {
                        if (Intrinsics.a(obj, this.f39247b[i12])) {
                            i11 = i12 + this.f39247b.length;
                            i10 = this.f39246a;
                        }
                    }
                    return -1;
                }
            }
        } else {
            return -1;
        }
        return i11 - i10;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        if (a() == 0) {
            return true;
        }
        return false;
    }

    public final void j(int i10, Collection<? extends E> collection) {
        Iterator<? extends E> it = collection.iterator();
        int length = this.f39247b.length;
        while (i10 < length && it.hasNext()) {
            this.f39247b[i10] = it.next();
            i10++;
        }
        int i11 = this.f39246a;
        for (int i12 = 0; i12 < i11 && it.hasNext(); i12++) {
            this.f39247b[i12] = it.next();
        }
        this.f39248c = collection.size() + a();
    }

    public final void l(int i10) {
        if (i10 >= 0) {
            Object[] objArr = this.f39247b;
            if (i10 <= objArr.length) {
                return;
            }
            if (objArr == f39245e) {
                if (i10 < 10) {
                    i10 = 10;
                }
                this.f39247b = new Object[i10];
                return;
            }
            c.a aVar = c.f39230a;
            int length = objArr.length;
            aVar.getClass();
            Object[] objArr2 = new Object[c.a.d(length, i10)];
            Object[] objArr3 = this.f39247b;
            k.d(objArr3, 0, objArr2, this.f39246a, objArr3.length);
            Object[] objArr4 = this.f39247b;
            int length2 = objArr4.length;
            int i11 = this.f39246a;
            k.d(objArr4, length2 - i11, objArr2, 0, i11);
            this.f39246a = 0;
            this.f39247b = objArr2;
            return;
        }
        throw new IllegalStateException("Deque is too big.");
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        int length;
        int i10;
        int n10 = n(this.f39248c + this.f39246a);
        int i11 = this.f39246a;
        if (i11 < n10) {
            length = n10 - 1;
            if (i11 <= length) {
                while (!Intrinsics.a(obj, this.f39247b[length])) {
                    if (length != i11) {
                        length--;
                    }
                }
                i10 = this.f39246a;
                return length - i10;
            }
            return -1;
        }
        if (i11 > n10) {
            int i12 = n10 - 1;
            while (true) {
                if (-1 < i12) {
                    if (Intrinsics.a(obj, this.f39247b[i12])) {
                        length = i12 + this.f39247b.length;
                        i10 = this.f39246a;
                        break;
                    }
                    i12--;
                } else {
                    Object[] objArr = this.f39247b;
                    Intrinsics.checkNotNullParameter(objArr, "<this>");
                    length = objArr.length - 1;
                    int i13 = this.f39246a;
                    if (i13 <= length) {
                        while (!Intrinsics.a(obj, this.f39247b[length])) {
                            if (length != i13) {
                                length--;
                            }
                        }
                        i10 = this.f39246a;
                    }
                }
            }
        }
        return -1;
    }

    public final int m(int i10) {
        Intrinsics.checkNotNullParameter(this.f39247b, "<this>");
        if (i10 == r0.length - 1) {
            return 0;
        }
        return i10 + 1;
    }

    public final int n(int i10) {
        Object[] objArr = this.f39247b;
        if (i10 >= objArr.length) {
            return i10 - objArr.length;
        }
        return i10;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        int indexOf = indexOf(obj);
        if (indexOf == -1) {
            return false;
        }
        h(indexOf);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(@NotNull Collection<? extends Object> elements) {
        Object[] objArr;
        int n10;
        Intrinsics.checkNotNullParameter(elements, "elements");
        boolean z10 = false;
        z10 = false;
        z10 = false;
        if (!isEmpty()) {
            if (this.f39247b.length == 0) {
                objArr = true;
            } else {
                objArr = false;
            }
            if (objArr == false) {
                int n11 = n(this.f39248c + this.f39246a);
                int i10 = this.f39246a;
                if (i10 < n11) {
                    n10 = i10;
                    while (i10 < n11) {
                        Object obj = this.f39247b[i10];
                        if (!elements.contains(obj)) {
                            this.f39247b[n10] = obj;
                            n10++;
                        } else {
                            z10 = true;
                        }
                        i10++;
                    }
                    k.e(this.f39247b, n10, n11);
                } else {
                    int length = this.f39247b.length;
                    boolean z11 = false;
                    int i11 = i10;
                    while (i10 < length) {
                        Object[] objArr2 = this.f39247b;
                        Object obj2 = objArr2[i10];
                        objArr2[i10] = null;
                        if (!elements.contains(obj2)) {
                            this.f39247b[i11] = obj2;
                            i11++;
                        } else {
                            z11 = true;
                        }
                        i10++;
                    }
                    n10 = n(i11);
                    for (int i12 = 0; i12 < n11; i12++) {
                        Object[] objArr3 = this.f39247b;
                        Object obj3 = objArr3[i12];
                        objArr3[i12] = null;
                        if (!elements.contains(obj3)) {
                            this.f39247b[n10] = obj3;
                            n10 = m(n10);
                        } else {
                            z11 = true;
                        }
                    }
                    z10 = z11;
                }
                if (z10) {
                    int i13 = n10 - this.f39246a;
                    if (i13 < 0) {
                        i13 += this.f39247b.length;
                    }
                    this.f39248c = i13;
                }
            }
        }
        return z10;
    }

    public final E removeFirst() {
        if (!isEmpty()) {
            Object[] objArr = this.f39247b;
            int i10 = this.f39246a;
            E e10 = (E) objArr[i10];
            objArr[i10] = null;
            this.f39246a = m(i10);
            this.f39248c = a() - 1;
            return e10;
        }
        throw new NoSuchElementException("ArrayDeque is empty.");
    }

    public final E removeLast() {
        if (!isEmpty()) {
            int n10 = n(p.d(this) + this.f39246a);
            Object[] objArr = this.f39247b;
            E e10 = (E) objArr[n10];
            objArr[n10] = null;
            this.f39248c = a() - 1;
            return e10;
        }
        throw new NoSuchElementException("ArrayDeque is empty.");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(@NotNull Collection<? extends Object> elements) {
        Object[] objArr;
        int n10;
        Intrinsics.checkNotNullParameter(elements, "elements");
        boolean z10 = false;
        z10 = false;
        z10 = false;
        if (!isEmpty()) {
            if (this.f39247b.length == 0) {
                objArr = true;
            } else {
                objArr = false;
            }
            if (objArr == false) {
                int n11 = n(this.f39248c + this.f39246a);
                int i10 = this.f39246a;
                if (i10 < n11) {
                    n10 = i10;
                    while (i10 < n11) {
                        Object obj = this.f39247b[i10];
                        if (elements.contains(obj)) {
                            this.f39247b[n10] = obj;
                            n10++;
                        } else {
                            z10 = true;
                        }
                        i10++;
                    }
                    k.e(this.f39247b, n10, n11);
                } else {
                    int length = this.f39247b.length;
                    boolean z11 = false;
                    int i11 = i10;
                    while (i10 < length) {
                        Object[] objArr2 = this.f39247b;
                        Object obj2 = objArr2[i10];
                        objArr2[i10] = null;
                        if (elements.contains(obj2)) {
                            this.f39247b[i11] = obj2;
                            i11++;
                        } else {
                            z11 = true;
                        }
                        i10++;
                    }
                    n10 = n(i11);
                    for (int i12 = 0; i12 < n11; i12++) {
                        Object[] objArr3 = this.f39247b;
                        Object obj3 = objArr3[i12];
                        objArr3[i12] = null;
                        if (elements.contains(obj3)) {
                            this.f39247b[n10] = obj3;
                            n10 = m(n10);
                        } else {
                            z11 = true;
                        }
                    }
                    z10 = z11;
                }
                if (z10) {
                    int i13 = n10 - this.f39246a;
                    if (i13 < 0) {
                        i13 += this.f39247b.length;
                    }
                    this.f39248c = i13;
                }
            }
        }
        return z10;
    }

    @Override // java.util.AbstractList, java.util.List
    public final E set(int i10, E e10) {
        c.a aVar = c.f39230a;
        int i11 = this.f39248c;
        aVar.getClass();
        c.a.a(i10, i11);
        int n10 = n(this.f39246a + i10);
        Object[] objArr = this.f39247b;
        E e11 = (E) objArr[n10];
        objArr[n10] = e10;
        return e11;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    @NotNull
    public final Object[] toArray() {
        return toArray(new Object[a()]);
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i10, E e10) {
        c.a aVar = c.f39230a;
        int i11 = this.f39248c;
        aVar.getClass();
        c.a.b(i10, i11);
        int i12 = this.f39248c;
        if (i10 == i12) {
            addLast(e10);
            return;
        }
        if (i10 == 0) {
            addFirst(e10);
            return;
        }
        l(i12 + 1);
        int n10 = n(this.f39246a + i10);
        int i13 = this.f39248c;
        if (i10 < ((i13 + 1) >> 1)) {
            if (n10 == 0) {
                Object[] objArr = this.f39247b;
                Intrinsics.checkNotNullParameter(objArr, "<this>");
                n10 = objArr.length;
            }
            int i14 = n10 - 1;
            int i15 = this.f39246a;
            if (i15 == 0) {
                Object[] objArr2 = this.f39247b;
                Intrinsics.checkNotNullParameter(objArr2, "<this>");
                i15 = objArr2.length;
            }
            int i16 = i15 - 1;
            int i17 = this.f39246a;
            if (i14 >= i17) {
                Object[] objArr3 = this.f39247b;
                objArr3[i16] = objArr3[i17];
                k.d(objArr3, i17, objArr3, i17 + 1, i14 + 1);
            } else {
                Object[] objArr4 = this.f39247b;
                k.d(objArr4, i17 - 1, objArr4, i17, objArr4.length);
                Object[] objArr5 = this.f39247b;
                objArr5[objArr5.length - 1] = objArr5[0];
                k.d(objArr5, 0, objArr5, 1, i14 + 1);
            }
            this.f39247b[i14] = e10;
            this.f39246a = i16;
        } else {
            int n11 = n(i13 + this.f39246a);
            if (n10 < n11) {
                Object[] objArr6 = this.f39247b;
                k.d(objArr6, n10 + 1, objArr6, n10, n11);
            } else {
                Object[] objArr7 = this.f39247b;
                k.d(objArr7, 1, objArr7, 0, n11);
                Object[] objArr8 = this.f39247b;
                objArr8[0] = objArr8[objArr8.length - 1];
                k.d(objArr8, n10 + 1, objArr8, n10, objArr8.length - 1);
            }
            this.f39247b[n10] = e10;
        }
        this.f39248c++;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    @NotNull
    public final <T> T[] toArray(@NotNull T[] reference) {
        Intrinsics.checkNotNullParameter(reference, "array");
        int length = reference.length;
        int i10 = this.f39248c;
        if (length < i10) {
            Intrinsics.checkNotNullParameter(reference, "reference");
            Object newInstance = Array.newInstance(reference.getClass().getComponentType(), i10);
            Intrinsics.d(newInstance, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.arrayOfNulls>");
            reference = (T[]) ((Object[]) newInstance);
        }
        int n10 = n(this.f39248c + this.f39246a);
        int i11 = this.f39246a;
        if (i11 < n10) {
            k.d(this.f39247b, 0, reference, i11, n10);
        } else if (!isEmpty()) {
            Object[] objArr = this.f39247b;
            k.d(objArr, 0, reference, this.f39246a, objArr.length);
            Object[] objArr2 = this.f39247b;
            k.d(objArr2, objArr2.length - this.f39246a, reference, 0, n10);
        }
        int i12 = this.f39248c;
        T[] array = reference;
        Intrinsics.checkNotNullParameter(array, "array");
        if (i12 < reference.length) {
            reference[i12] = null;
        }
        return reference;
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i10, @NotNull Collection<? extends E> elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        c.a aVar = c.f39230a;
        int i11 = this.f39248c;
        aVar.getClass();
        c.a.b(i10, i11);
        if (elements.isEmpty()) {
            return false;
        }
        int i12 = this.f39248c;
        if (i10 == i12) {
            return addAll(elements);
        }
        l(elements.size() + i12);
        int n10 = n(this.f39248c + this.f39246a);
        int n11 = n(this.f39246a + i10);
        int size = elements.size();
        if (i10 < ((this.f39248c + 1) >> 1)) {
            int i13 = this.f39246a;
            int i14 = i13 - size;
            if (n11 < i13) {
                Object[] objArr = this.f39247b;
                k.d(objArr, i14, objArr, i13, objArr.length);
                if (size >= n11) {
                    Object[] objArr2 = this.f39247b;
                    k.d(objArr2, objArr2.length - size, objArr2, 0, n11);
                } else {
                    Object[] objArr3 = this.f39247b;
                    k.d(objArr3, objArr3.length - size, objArr3, 0, size);
                    Object[] objArr4 = this.f39247b;
                    k.d(objArr4, 0, objArr4, size, n11);
                }
            } else if (i14 >= 0) {
                Object[] objArr5 = this.f39247b;
                k.d(objArr5, i14, objArr5, i13, n11);
            } else {
                Object[] objArr6 = this.f39247b;
                i14 += objArr6.length;
                int i15 = n11 - i13;
                int length = objArr6.length - i14;
                if (length >= i15) {
                    k.d(objArr6, i14, objArr6, i13, n11);
                } else {
                    k.d(objArr6, i14, objArr6, i13, i13 + length);
                    Object[] objArr7 = this.f39247b;
                    k.d(objArr7, 0, objArr7, this.f39246a + length, n11);
                }
            }
            this.f39246a = i14;
            int i16 = n11 - size;
            if (i16 < 0) {
                i16 += this.f39247b.length;
            }
            j(i16, elements);
        } else {
            int i17 = n11 + size;
            if (n11 < n10) {
                int i18 = size + n10;
                Object[] objArr8 = this.f39247b;
                if (i18 <= objArr8.length) {
                    k.d(objArr8, i17, objArr8, n11, n10);
                } else if (i17 >= objArr8.length) {
                    k.d(objArr8, i17 - objArr8.length, objArr8, n11, n10);
                } else {
                    int length2 = n10 - (i18 - objArr8.length);
                    k.d(objArr8, 0, objArr8, length2, n10);
                    Object[] objArr9 = this.f39247b;
                    k.d(objArr9, i17, objArr9, n11, length2);
                }
            } else {
                Object[] objArr10 = this.f39247b;
                k.d(objArr10, size, objArr10, 0, n10);
                Object[] objArr11 = this.f39247b;
                if (i17 >= objArr11.length) {
                    k.d(objArr11, i17 - objArr11.length, objArr11, n11, objArr11.length);
                } else {
                    k.d(objArr11, 0, objArr11, objArr11.length - size, objArr11.length);
                    Object[] objArr12 = this.f39247b;
                    k.d(objArr12, i17, objArr12, n11, objArr12.length - size);
                }
            }
            j(n11, elements);
        }
        return true;
    }
}
