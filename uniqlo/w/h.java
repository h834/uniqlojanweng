package w;

import androidx.annotation.NonNull;
import java.util.ConcurrentModificationException;
import java.util.Map;

/* compiled from: SimpleArrayMap.java */
/* loaded from: classes.dex */
public class h<K, V> {

    /* renamed from: d, reason: collision with root package name */
    public static Object[] f33694d;

    /* renamed from: e, reason: collision with root package name */
    public static int f33695e;

    /* renamed from: f, reason: collision with root package name */
    public static Object[] f33696f;

    /* renamed from: i, reason: collision with root package name */
    public static int f33697i;

    /* renamed from: a, reason: collision with root package name */
    public int[] f33698a;

    /* renamed from: b, reason: collision with root package name */
    public Object[] f33699b;

    /* renamed from: c, reason: collision with root package name */
    public int f33700c;

    public h() {
        this.f33698a = a7.g.D;
        this.f33699b = a7.g.F;
        this.f33700c = 0;
    }

    private void a(int i10) {
        if (i10 == 8) {
            synchronized (h.class) {
                Object[] objArr = f33696f;
                if (objArr != null) {
                    this.f33699b = objArr;
                    f33696f = (Object[]) objArr[0];
                    this.f33698a = (int[]) objArr[1];
                    objArr[1] = null;
                    objArr[0] = null;
                    f33697i--;
                    return;
                }
            }
        } else if (i10 == 4) {
            synchronized (h.class) {
                Object[] objArr2 = f33694d;
                if (objArr2 != null) {
                    this.f33699b = objArr2;
                    f33694d = (Object[]) objArr2[0];
                    this.f33698a = (int[]) objArr2[1];
                    objArr2[1] = null;
                    objArr2[0] = null;
                    f33695e--;
                    return;
                }
            }
        }
        this.f33698a = new int[i10];
        this.f33699b = new Object[i10 << 1];
    }

    public static void e(int[] iArr, Object[] objArr, int i10) {
        if (iArr.length == 8) {
            synchronized (h.class) {
                if (f33697i < 10) {
                    objArr[0] = f33696f;
                    objArr[1] = iArr;
                    for (int i11 = (i10 << 1) - 1; i11 >= 2; i11--) {
                        objArr[i11] = null;
                    }
                    f33696f = objArr;
                    f33697i++;
                }
            }
            return;
        }
        if (iArr.length == 4) {
            synchronized (h.class) {
                if (f33695e < 10) {
                    objArr[0] = f33694d;
                    objArr[1] = iArr;
                    for (int i12 = (i10 << 1) - 1; i12 >= 2; i12--) {
                        objArr[i12] = null;
                    }
                    f33694d = objArr;
                    f33695e++;
                }
            }
        }
    }

    public void clear() {
        int i10 = this.f33700c;
        if (i10 > 0) {
            int[] iArr = this.f33698a;
            Object[] objArr = this.f33699b;
            this.f33698a = a7.g.D;
            this.f33699b = a7.g.F;
            this.f33700c = 0;
            e(iArr, objArr, i10);
        }
        if (this.f33700c <= 0) {
        } else {
            throw new ConcurrentModificationException();
        }
    }

    public final boolean containsKey(Object obj) {
        if (g(obj) >= 0) {
            return true;
        }
        return false;
    }

    public final boolean containsValue(Object obj) {
        if (j(obj) >= 0) {
            return true;
        }
        return false;
    }

    public final void d(int i10) {
        int i11 = this.f33700c;
        int[] iArr = this.f33698a;
        if (iArr.length < i10) {
            Object[] objArr = this.f33699b;
            a(i10);
            if (this.f33700c > 0) {
                System.arraycopy(iArr, 0, this.f33698a, 0, i11);
                System.arraycopy(objArr, 0, this.f33699b, 0, i11 << 1);
            }
            e(iArr, objArr, i11);
        }
        if (this.f33700c == i11) {
        } else {
            throw new ConcurrentModificationException();
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof h) {
            h hVar = (h) obj;
            if (this.f33700c != hVar.f33700c) {
                return false;
            }
            for (int i10 = 0; i10 < this.f33700c; i10++) {
                try {
                    K k10 = k(i10);
                    V o10 = o(i10);
                    Object orDefault = hVar.getOrDefault(k10, null);
                    if (o10 == null) {
                        if (orDefault != null || !hVar.containsKey(k10)) {
                            return false;
                        }
                    } else if (!o10.equals(orDefault)) {
                        return false;
                    }
                } catch (ClassCastException | NullPointerException unused) {
                    return false;
                }
            }
            return true;
        }
        if (obj instanceof Map) {
            Map map = (Map) obj;
            if (this.f33700c != map.size()) {
                return false;
            }
            for (int i11 = 0; i11 < this.f33700c; i11++) {
                try {
                    K k11 = k(i11);
                    V o11 = o(i11);
                    Object obj2 = map.get(k11);
                    if (o11 == null) {
                        if (obj2 != null || !map.containsKey(k11)) {
                            return false;
                        }
                    } else if (!o11.equals(obj2)) {
                        return false;
                    }
                } catch (ClassCastException | NullPointerException unused2) {
                }
            }
            return true;
        }
        return false;
    }

    public final int f(int i10, Object obj) {
        int i11 = this.f33700c;
        if (i11 == 0) {
            return -1;
        }
        try {
            int B = a7.g.B(i11, i10, this.f33698a);
            if (B < 0) {
                return B;
            }
            if (obj.equals(this.f33699b[B << 1])) {
                return B;
            }
            int i12 = B + 1;
            while (i12 < i11 && this.f33698a[i12] == i10) {
                if (obj.equals(this.f33699b[i12 << 1])) {
                    return i12;
                }
                i12++;
            }
            for (int i13 = B - 1; i13 >= 0 && this.f33698a[i13] == i10; i13--) {
                if (obj.equals(this.f33699b[i13 << 1])) {
                    return i13;
                }
            }
            return ~i12;
        } catch (ArrayIndexOutOfBoundsException unused) {
            throw new ConcurrentModificationException();
        }
    }

    public final int g(Object obj) {
        if (obj == null) {
            return h();
        }
        return f(obj.hashCode(), obj);
    }

    public final V get(Object obj) {
        return getOrDefault(obj, null);
    }

    public final V getOrDefault(Object obj, V v4) {
        int g4 = g(obj);
        if (g4 >= 0) {
            return (V) this.f33699b[(g4 << 1) + 1];
        }
        return v4;
    }

    public final int h() {
        int i10 = this.f33700c;
        if (i10 == 0) {
            return -1;
        }
        try {
            int B = a7.g.B(i10, 0, this.f33698a);
            if (B < 0) {
                return B;
            }
            if (this.f33699b[B << 1] == null) {
                return B;
            }
            int i11 = B + 1;
            while (i11 < i10 && this.f33698a[i11] == 0) {
                if (this.f33699b[i11 << 1] == null) {
                    return i11;
                }
                i11++;
            }
            for (int i12 = B - 1; i12 >= 0 && this.f33698a[i12] == 0; i12--) {
                if (this.f33699b[i12 << 1] == null) {
                    return i12;
                }
            }
            return ~i11;
        } catch (ArrayIndexOutOfBoundsException unused) {
            throw new ConcurrentModificationException();
        }
    }

    public int hashCode() {
        int hashCode;
        int[] iArr = this.f33698a;
        Object[] objArr = this.f33699b;
        int i10 = this.f33700c;
        int i11 = 1;
        int i12 = 0;
        int i13 = 0;
        while (i12 < i10) {
            Object obj = objArr[i11];
            int i14 = iArr[i12];
            if (obj == null) {
                hashCode = 0;
            } else {
                hashCode = obj.hashCode();
            }
            i13 += hashCode ^ i14;
            i12++;
            i11 += 2;
        }
        return i13;
    }

    public final boolean isEmpty() {
        if (this.f33700c <= 0) {
            return true;
        }
        return false;
    }

    public final int j(Object obj) {
        int i10 = this.f33700c * 2;
        Object[] objArr = this.f33699b;
        if (obj == null) {
            for (int i11 = 1; i11 < i10; i11 += 2) {
                if (objArr[i11] == null) {
                    return i11 >> 1;
                }
            }
            return -1;
        }
        for (int i12 = 1; i12 < i10; i12 += 2) {
            if (obj.equals(objArr[i12])) {
                return i12 >> 1;
            }
        }
        return -1;
    }

    public final K k(int i10) {
        return (K) this.f33699b[i10 << 1];
    }

    public void l(@NonNull b bVar) {
        int i10 = bVar.f33700c;
        d(this.f33700c + i10);
        if (this.f33700c == 0) {
            if (i10 > 0) {
                System.arraycopy(bVar.f33698a, 0, this.f33698a, 0, i10);
                System.arraycopy(bVar.f33699b, 0, this.f33699b, 0, i10 << 1);
                this.f33700c = i10;
                return;
            }
            return;
        }
        for (int i11 = 0; i11 < i10; i11++) {
            put(bVar.k(i11), bVar.o(i11));
        }
    }

    public V m(int i10) {
        Object[] objArr = this.f33699b;
        int i11 = i10 << 1;
        V v4 = (V) objArr[i11 + 1];
        int i12 = this.f33700c;
        int i13 = 0;
        if (i12 <= 1) {
            e(this.f33698a, objArr, i12);
            this.f33698a = a7.g.D;
            this.f33699b = a7.g.F;
        } else {
            int i14 = i12 - 1;
            int[] iArr = this.f33698a;
            int i15 = 8;
            if (iArr.length > 8 && i12 < iArr.length / 3) {
                if (i12 > 8) {
                    i15 = i12 + (i12 >> 1);
                }
                a(i15);
                if (i12 == this.f33700c) {
                    if (i10 > 0) {
                        System.arraycopy(iArr, 0, this.f33698a, 0, i10);
                        System.arraycopy(objArr, 0, this.f33699b, 0, i11);
                    }
                    if (i10 < i14) {
                        int i16 = i10 + 1;
                        int i17 = i14 - i10;
                        System.arraycopy(iArr, i16, this.f33698a, i10, i17);
                        System.arraycopy(objArr, i16 << 1, this.f33699b, i11, i17 << 1);
                    }
                } else {
                    throw new ConcurrentModificationException();
                }
            } else {
                if (i10 < i14) {
                    int i18 = i10 + 1;
                    int i19 = i14 - i10;
                    System.arraycopy(iArr, i18, iArr, i10, i19);
                    Object[] objArr2 = this.f33699b;
                    System.arraycopy(objArr2, i18 << 1, objArr2, i11, i19 << 1);
                }
                Object[] objArr3 = this.f33699b;
                int i20 = i14 << 1;
                objArr3[i20] = null;
                objArr3[i20 + 1] = null;
            }
            i13 = i14;
        }
        if (i12 == this.f33700c) {
            this.f33700c = i13;
            return v4;
        }
        throw new ConcurrentModificationException();
    }

    public V n(int i10, V v4) {
        int i11 = (i10 << 1) + 1;
        Object[] objArr = this.f33699b;
        V v10 = (V) objArr[i11];
        objArr[i11] = v4;
        return v10;
    }

    public final V o(int i10) {
        return (V) this.f33699b[(i10 << 1) + 1];
    }

    public V put(K k10, V v4) {
        int i10;
        int f10;
        int i11 = this.f33700c;
        if (k10 == null) {
            f10 = h();
            i10 = 0;
        } else {
            int hashCode = k10.hashCode();
            i10 = hashCode;
            f10 = f(hashCode, k10);
        }
        if (f10 >= 0) {
            int i12 = (f10 << 1) + 1;
            Object[] objArr = this.f33699b;
            V v10 = (V) objArr[i12];
            objArr[i12] = v4;
            return v10;
        }
        int i13 = ~f10;
        int[] iArr = this.f33698a;
        if (i11 >= iArr.length) {
            int i14 = 8;
            if (i11 >= 8) {
                i14 = (i11 >> 1) + i11;
            } else if (i11 < 4) {
                i14 = 4;
            }
            Object[] objArr2 = this.f33699b;
            a(i14);
            if (i11 == this.f33700c) {
                int[] iArr2 = this.f33698a;
                if (iArr2.length > 0) {
                    System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
                    System.arraycopy(objArr2, 0, this.f33699b, 0, objArr2.length);
                }
                e(iArr, objArr2, i11);
            } else {
                throw new ConcurrentModificationException();
            }
        }
        if (i13 < i11) {
            int[] iArr3 = this.f33698a;
            int i15 = i13 + 1;
            System.arraycopy(iArr3, i13, iArr3, i15, i11 - i13);
            Object[] objArr3 = this.f33699b;
            System.arraycopy(objArr3, i13 << 1, objArr3, i15 << 1, (this.f33700c - i13) << 1);
        }
        int i16 = this.f33700c;
        if (i11 == i16) {
            int[] iArr4 = this.f33698a;
            if (i13 < iArr4.length) {
                iArr4[i13] = i10;
                Object[] objArr4 = this.f33699b;
                int i17 = i13 << 1;
                objArr4[i17] = k10;
                objArr4[i17 + 1] = v4;
                this.f33700c = i16 + 1;
                return null;
            }
        }
        throw new ConcurrentModificationException();
    }

    public final V putIfAbsent(K k10, V v4) {
        V orDefault = getOrDefault(k10, null);
        if (orDefault == null) {
            return put(k10, v4);
        }
        return orDefault;
    }

    public final V remove(Object obj) {
        int g4 = g(obj);
        if (g4 >= 0) {
            return m(g4);
        }
        return null;
    }

    public final V replace(K k10, V v4) {
        int g4 = g(k10);
        if (g4 >= 0) {
            return n(g4, v4);
        }
        return null;
    }

    public final int size() {
        return this.f33700c;
    }

    public final String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb2 = new StringBuilder(this.f33700c * 28);
        sb2.append('{');
        for (int i10 = 0; i10 < this.f33700c; i10++) {
            if (i10 > 0) {
                sb2.append(", ");
            }
            K k10 = k(i10);
            if (k10 != this) {
                sb2.append(k10);
            } else {
                sb2.append("(this Map)");
            }
            sb2.append('=');
            V o10 = o(i10);
            if (o10 != this) {
                sb2.append(o10);
            } else {
                sb2.append("(this Map)");
            }
        }
        sb2.append('}');
        return sb2.toString();
    }

    public final boolean remove(Object obj, Object obj2) {
        int g4 = g(obj);
        if (g4 < 0) {
            return false;
        }
        V o10 = o(g4);
        if (obj2 != o10 && (obj2 == null || !obj2.equals(o10))) {
            return false;
        }
        m(g4);
        return true;
    }

    public final boolean replace(K k10, V v4, V v10) {
        int g4 = g(k10);
        if (g4 < 0) {
            return false;
        }
        V o10 = o(g4);
        if (o10 != v4 && (v4 == null || !v4.equals(o10))) {
            return false;
        }
        n(g4, v10);
        return true;
    }

    public h(int i10) {
        if (i10 == 0) {
            this.f33698a = a7.g.D;
            this.f33699b = a7.g.F;
        } else {
            a(i10);
        }
        this.f33700c = 0;
    }
}
