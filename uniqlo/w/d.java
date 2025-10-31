package w;

import androidx.annotation.NonNull;
import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import w.g;

/* compiled from: ArraySet.java */
/* loaded from: classes.dex */
public final class d<E> implements Collection<E>, Set<E> {

    /* renamed from: e, reason: collision with root package name */
    public static final int[] f33664e = new int[0];

    /* renamed from: f, reason: collision with root package name */
    public static final Object[] f33665f = new Object[0];

    /* renamed from: i, reason: collision with root package name */
    public static Object[] f33666i;

    /* renamed from: p, reason: collision with root package name */
    public static int f33667p;

    /* renamed from: q, reason: collision with root package name */
    public static Object[] f33668q;

    /* renamed from: r, reason: collision with root package name */
    public static int f33669r;

    /* renamed from: a, reason: collision with root package name */
    public int[] f33670a;

    /* renamed from: b, reason: collision with root package name */
    public Object[] f33671b;

    /* renamed from: c, reason: collision with root package name */
    public int f33672c;

    /* renamed from: d, reason: collision with root package name */
    public c f33673d;

    public d() {
        this(0);
    }

    public static void h(int[] iArr, Object[] objArr, int i10) {
        if (iArr.length == 8) {
            synchronized (d.class) {
                if (f33669r < 10) {
                    objArr[0] = f33668q;
                    objArr[1] = iArr;
                    for (int i11 = i10 - 1; i11 >= 2; i11--) {
                        objArr[i11] = null;
                    }
                    f33668q = objArr;
                    f33669r++;
                }
            }
            return;
        }
        if (iArr.length == 4) {
            synchronized (d.class) {
                if (f33667p < 10) {
                    objArr[0] = f33666i;
                    objArr[1] = iArr;
                    for (int i12 = i10 - 1; i12 >= 2; i12--) {
                        objArr[i12] = null;
                    }
                    f33666i = objArr;
                    f33667p++;
                }
            }
        }
    }

    public final void a(int i10) {
        if (i10 == 8) {
            synchronized (d.class) {
                Object[] objArr = f33668q;
                if (objArr != null) {
                    this.f33671b = objArr;
                    f33668q = (Object[]) objArr[0];
                    this.f33670a = (int[]) objArr[1];
                    objArr[1] = null;
                    objArr[0] = null;
                    f33669r--;
                    return;
                }
            }
        } else if (i10 == 4) {
            synchronized (d.class) {
                Object[] objArr2 = f33666i;
                if (objArr2 != null) {
                    this.f33671b = objArr2;
                    f33666i = (Object[]) objArr2[0];
                    this.f33670a = (int[]) objArr2[1];
                    objArr2[1] = null;
                    objArr2[0] = null;
                    f33667p--;
                    return;
                }
            }
        }
        this.f33670a = new int[i10];
        this.f33671b = new Object[i10];
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean add(E e10) {
        int i10;
        int i11;
        if (e10 == null) {
            i11 = j();
            i10 = 0;
        } else {
            int hashCode = e10.hashCode();
            i10 = hashCode;
            i11 = i(hashCode, e10);
        }
        if (i11 >= 0) {
            return false;
        }
        int i12 = ~i11;
        int i13 = this.f33672c;
        int[] iArr = this.f33670a;
        if (i13 >= iArr.length) {
            int i14 = 8;
            if (i13 >= 8) {
                i14 = (i13 >> 1) + i13;
            } else if (i13 < 4) {
                i14 = 4;
            }
            Object[] objArr = this.f33671b;
            a(i14);
            int[] iArr2 = this.f33670a;
            if (iArr2.length > 0) {
                System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
                System.arraycopy(objArr, 0, this.f33671b, 0, objArr.length);
            }
            h(iArr, objArr, this.f33672c);
        }
        int i15 = this.f33672c;
        if (i12 < i15) {
            int[] iArr3 = this.f33670a;
            int i16 = i12 + 1;
            System.arraycopy(iArr3, i12, iArr3, i16, i15 - i12);
            Object[] objArr2 = this.f33671b;
            System.arraycopy(objArr2, i12, objArr2, i16, this.f33672c - i12);
        }
        this.f33670a[i12] = i10;
        this.f33671b[i12] = e10;
        this.f33672c++;
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean addAll(@NonNull Collection<? extends E> collection) {
        int size = collection.size() + this.f33672c;
        int[] iArr = this.f33670a;
        boolean z10 = false;
        if (iArr.length < size) {
            Object[] objArr = this.f33671b;
            a(size);
            int i10 = this.f33672c;
            if (i10 > 0) {
                System.arraycopy(iArr, 0, this.f33670a, 0, i10);
                System.arraycopy(objArr, 0, this.f33671b, 0, this.f33672c);
            }
            h(iArr, objArr, this.f33672c);
        }
        Iterator<? extends E> it = collection.iterator();
        while (it.hasNext()) {
            z10 |= add(it.next());
        }
        return z10;
    }

    @Override // java.util.Collection, java.util.Set
    public final void clear() {
        int i10 = this.f33672c;
        if (i10 != 0) {
            h(this.f33670a, this.f33671b, i10);
            this.f33670a = f33664e;
            this.f33671b = f33665f;
            this.f33672c = 0;
        }
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (indexOf(obj) >= 0) {
            return true;
        }
        return false;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean containsAll(@NonNull Collection<?> collection) {
        Iterator<?> it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Set) {
            Set set = (Set) obj;
            if (this.f33672c != set.size()) {
                return false;
            }
            for (int i10 = 0; i10 < this.f33672c; i10++) {
                try {
                    if (!set.contains(this.f33671b[i10])) {
                        return false;
                    }
                } catch (ClassCastException | NullPointerException unused) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // java.util.Collection, java.util.Set
    public final int hashCode() {
        int[] iArr = this.f33670a;
        int i10 = this.f33672c;
        int i11 = 0;
        for (int i12 = 0; i12 < i10; i12++) {
            i11 += iArr[i12];
        }
        return i11;
    }

    public final int i(int i10, Object obj) {
        int i11 = this.f33672c;
        if (i11 == 0) {
            return -1;
        }
        int B = a7.g.B(i11, i10, this.f33670a);
        if (B < 0) {
            return B;
        }
        if (obj.equals(this.f33671b[B])) {
            return B;
        }
        int i12 = B + 1;
        while (i12 < i11 && this.f33670a[i12] == i10) {
            if (obj.equals(this.f33671b[i12])) {
                return i12;
            }
            i12++;
        }
        for (int i13 = B - 1; i13 >= 0 && this.f33670a[i13] == i10; i13--) {
            if (obj.equals(this.f33671b[i13])) {
                return i13;
            }
        }
        return ~i12;
    }

    public final int indexOf(Object obj) {
        if (obj == null) {
            return j();
        }
        return i(obj.hashCode(), obj);
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        if (this.f33672c <= 0) {
            return true;
        }
        return false;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator<E> iterator() {
        if (this.f33673d == null) {
            this.f33673d = new c(this);
        }
        c cVar = this.f33673d;
        if (cVar.f33680b == null) {
            cVar.f33680b = new g.c();
        }
        return (Iterator<E>) cVar.f33680b.iterator();
    }

    public final int j() {
        int i10 = this.f33672c;
        if (i10 == 0) {
            return -1;
        }
        int B = a7.g.B(i10, 0, this.f33670a);
        if (B < 0) {
            return B;
        }
        if (this.f33671b[B] == null) {
            return B;
        }
        int i11 = B + 1;
        while (i11 < i10 && this.f33670a[i11] == 0) {
            if (this.f33671b[i11] == null) {
                return i11;
            }
            i11++;
        }
        for (int i12 = B - 1; i12 >= 0 && this.f33670a[i12] == 0; i12--) {
            if (this.f33671b[i12] == null) {
                return i12;
            }
        }
        return ~i11;
    }

    public final void l(int i10) {
        Object[] objArr = this.f33671b;
        Object obj = objArr[i10];
        int i11 = this.f33672c;
        if (i11 <= 1) {
            h(this.f33670a, objArr, i11);
            this.f33670a = f33664e;
            this.f33671b = f33665f;
            this.f33672c = 0;
            return;
        }
        int[] iArr = this.f33670a;
        int i12 = 8;
        if (iArr.length > 8 && i11 < iArr.length / 3) {
            if (i11 > 8) {
                i12 = i11 + (i11 >> 1);
            }
            a(i12);
            this.f33672c--;
            if (i10 > 0) {
                System.arraycopy(iArr, 0, this.f33670a, 0, i10);
                System.arraycopy(objArr, 0, this.f33671b, 0, i10);
            }
            int i13 = this.f33672c;
            if (i10 < i13) {
                int i14 = i10 + 1;
                System.arraycopy(iArr, i14, this.f33670a, i10, i13 - i10);
                System.arraycopy(objArr, i14, this.f33671b, i10, this.f33672c - i10);
                return;
            }
            return;
        }
        int i15 = i11 - 1;
        this.f33672c = i15;
        if (i10 < i15) {
            int i16 = i10 + 1;
            System.arraycopy(iArr, i16, iArr, i10, i15 - i10);
            Object[] objArr2 = this.f33671b;
            System.arraycopy(objArr2, i16, objArr2, i10, this.f33672c - i10);
        }
        this.f33671b[this.f33672c] = null;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        int indexOf = indexOf(obj);
        if (indexOf >= 0) {
            l(indexOf);
            return true;
        }
        return false;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean removeAll(@NonNull Collection<?> collection) {
        Iterator<?> it = collection.iterator();
        boolean z10 = false;
        while (it.hasNext()) {
            z10 |= remove(it.next());
        }
        return z10;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean retainAll(@NonNull Collection<?> collection) {
        boolean z10 = false;
        for (int i10 = this.f33672c - 1; i10 >= 0; i10--) {
            if (!collection.contains(this.f33671b[i10])) {
                l(i10);
                z10 = true;
            }
        }
        return z10;
    }

    @Override // java.util.Collection, java.util.Set
    public final int size() {
        return this.f33672c;
    }

    @Override // java.util.Collection, java.util.Set
    @NonNull
    public final Object[] toArray() {
        int i10 = this.f33672c;
        Object[] objArr = new Object[i10];
        System.arraycopy(this.f33671b, 0, objArr, 0, i10);
        return objArr;
    }

    public final String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb2 = new StringBuilder(this.f33672c * 14);
        sb2.append('{');
        for (int i10 = 0; i10 < this.f33672c; i10++) {
            if (i10 > 0) {
                sb2.append(", ");
            }
            Object obj = this.f33671b[i10];
            if (obj != this) {
                sb2.append(obj);
            } else {
                sb2.append("(this Set)");
            }
        }
        sb2.append('}');
        return sb2.toString();
    }

    public d(int i10) {
        if (i10 == 0) {
            this.f33670a = f33664e;
            this.f33671b = f33665f;
        } else {
            a(i10);
        }
        this.f33672c = 0;
    }

    @Override // java.util.Collection, java.util.Set
    @NonNull
    public final <T> T[] toArray(@NonNull T[] tArr) {
        if (tArr.length < this.f33672c) {
            tArr = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), this.f33672c));
        }
        System.arraycopy(this.f33671b, 0, tArr, 0, this.f33672c);
        int length = tArr.length;
        int i10 = this.f33672c;
        if (length > i10) {
            tArr[i10] = null;
        }
        return tArr;
    }
}
