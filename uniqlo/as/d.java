package as;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;
import zr.c;

/* compiled from: MapBuilder.kt */
@Metadata
/* loaded from: classes2.dex */
public final class d<K, V> implements Map<K, V>, Serializable, ns.a {

    /* renamed from: v, reason: collision with root package name */
    @NotNull
    public static final a f6252v = new a(null);

    /* renamed from: w, reason: collision with root package name */
    @NotNull
    public static final d f6253w;

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public K[] f6254a;

    /* renamed from: b, reason: collision with root package name */
    public V[] f6255b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public int[] f6256c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public int[] f6257d;

    /* renamed from: e, reason: collision with root package name */
    public int f6258e;

    /* renamed from: f, reason: collision with root package name */
    public int f6259f;

    /* renamed from: i, reason: collision with root package name */
    public int f6260i;

    /* renamed from: p, reason: collision with root package name */
    public int f6261p;

    /* renamed from: q, reason: collision with root package name */
    public int f6262q;

    /* renamed from: r, reason: collision with root package name */
    public as.f<K> f6263r;

    /* renamed from: s, reason: collision with root package name */
    public g<V> f6264s;

    /* renamed from: t, reason: collision with root package name */
    public as.e<K, V> f6265t;
    public boolean u;

    /* compiled from: MapBuilder.kt */
    @Metadata
    /* loaded from: classes2.dex */
    public static final class a {
        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* compiled from: MapBuilder.kt */
    /* loaded from: classes2.dex */
    public static final class b<K, V> extends C0064d<K, V> implements Iterator<Map.Entry<K, V>>, ns.a {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(@NotNull d<K, V> map) {
            super(map);
            Intrinsics.checkNotNullParameter(map, "map");
        }

        @Override // java.util.Iterator
        public final Object next() {
            a();
            int i10 = this.f6269b;
            d<K, V> dVar = this.f6268a;
            if (i10 < dVar.f6259f) {
                this.f6269b = i10 + 1;
                this.f6270c = i10;
                c cVar = new c(dVar, i10);
                b();
                return cVar;
            }
            throw new NoSuchElementException();
        }
    }

    /* compiled from: MapBuilder.kt */
    /* loaded from: classes2.dex */
    public static final class c<K, V> implements Map.Entry<K, V>, ns.a {

        /* renamed from: a, reason: collision with root package name */
        @NotNull
        public final d<K, V> f6266a;

        /* renamed from: b, reason: collision with root package name */
        public final int f6267b;

        public c(@NotNull d<K, V> map, int i10) {
            Intrinsics.checkNotNullParameter(map, "map");
            this.f6266a = map;
            this.f6267b = i10;
        }

        @Override // java.util.Map.Entry
        public final boolean equals(Object obj) {
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                if (Intrinsics.a(entry.getKey(), getKey()) && Intrinsics.a(entry.getValue(), getValue())) {
                    return true;
                }
            }
            return false;
        }

        @Override // java.util.Map.Entry
        public final K getKey() {
            return this.f6266a.f6254a[this.f6267b];
        }

        @Override // java.util.Map.Entry
        public final V getValue() {
            V[] vArr = this.f6266a.f6255b;
            Intrinsics.c(vArr);
            return vArr[this.f6267b];
        }

        @Override // java.util.Map.Entry
        public final int hashCode() {
            int i10;
            K key = getKey();
            int i11 = 0;
            if (key != null) {
                i10 = key.hashCode();
            } else {
                i10 = 0;
            }
            V value = getValue();
            if (value != null) {
                i11 = value.hashCode();
            }
            return i10 ^ i11;
        }

        @Override // java.util.Map.Entry
        public final V setValue(V v4) {
            d<K, V> dVar = this.f6266a;
            dVar.d();
            V[] vArr = dVar.f6255b;
            if (vArr == null) {
                vArr = (V[]) as.c.a(dVar.f6254a.length);
                dVar.f6255b = vArr;
            }
            int i10 = this.f6267b;
            V v10 = vArr[i10];
            vArr[i10] = v4;
            return v10;
        }

        @NotNull
        public final String toString() {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(getKey());
            sb2.append('=');
            sb2.append(getValue());
            return sb2.toString();
        }
    }

    /* compiled from: MapBuilder.kt */
    /* renamed from: as.d$d, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static class C0064d<K, V> {

        /* renamed from: a, reason: collision with root package name */
        @NotNull
        public final d<K, V> f6268a;

        /* renamed from: b, reason: collision with root package name */
        public int f6269b;

        /* renamed from: c, reason: collision with root package name */
        public int f6270c;

        /* renamed from: d, reason: collision with root package name */
        public int f6271d;

        public C0064d(@NotNull d<K, V> map) {
            Intrinsics.checkNotNullParameter(map, "map");
            this.f6268a = map;
            this.f6270c = -1;
            this.f6271d = map.f6261p;
            b();
        }

        public final void a() {
            if (this.f6268a.f6261p == this.f6271d) {
            } else {
                throw new ConcurrentModificationException();
            }
        }

        public final void b() {
            while (true) {
                int i10 = this.f6269b;
                d<K, V> dVar = this.f6268a;
                if (i10 < dVar.f6259f && dVar.f6256c[i10] < 0) {
                    this.f6269b = i10 + 1;
                } else {
                    return;
                }
            }
        }

        public final boolean hasNext() {
            if (this.f6269b < this.f6268a.f6259f) {
                return true;
            }
            return false;
        }

        public final void remove() {
            boolean z10;
            a();
            if (this.f6270c != -1) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                d<K, V> dVar = this.f6268a;
                dVar.d();
                dVar.l(this.f6270c);
                this.f6270c = -1;
                this.f6271d = dVar.f6261p;
                return;
            }
            throw new IllegalStateException("Call next() before removing element from the iterator.".toString());
        }
    }

    /* compiled from: MapBuilder.kt */
    /* loaded from: classes2.dex */
    public static final class e<K, V> extends C0064d<K, V> implements Iterator<K>, ns.a {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(@NotNull d<K, V> map) {
            super(map);
            Intrinsics.checkNotNullParameter(map, "map");
        }

        @Override // java.util.Iterator
        public final K next() {
            a();
            int i10 = this.f6269b;
            d<K, V> dVar = this.f6268a;
            if (i10 < dVar.f6259f) {
                this.f6269b = i10 + 1;
                this.f6270c = i10;
                K k10 = dVar.f6254a[i10];
                b();
                return k10;
            }
            throw new NoSuchElementException();
        }
    }

    /* compiled from: MapBuilder.kt */
    /* loaded from: classes2.dex */
    public static final class f<K, V> extends C0064d<K, V> implements Iterator<V>, ns.a {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(@NotNull d<K, V> map) {
            super(map);
            Intrinsics.checkNotNullParameter(map, "map");
        }

        @Override // java.util.Iterator
        public final V next() {
            a();
            int i10 = this.f6269b;
            d<K, V> dVar = this.f6268a;
            if (i10 < dVar.f6259f) {
                this.f6269b = i10 + 1;
                this.f6270c = i10;
                V[] vArr = dVar.f6255b;
                Intrinsics.c(vArr);
                V v4 = vArr[this.f6270c];
                b();
                return v4;
            }
            throw new NoSuchElementException();
        }
    }

    static {
        d dVar = new d(0);
        dVar.u = true;
        f6253w = dVar;
    }

    public d() {
        this(8);
    }

    public final int a(K k10) {
        d();
        while (true) {
            int j10 = j(k10);
            int i10 = this.f6258e * 2;
            int length = this.f6257d.length / 2;
            if (i10 > length) {
                i10 = length;
            }
            int i11 = 0;
            while (true) {
                int[] iArr = this.f6257d;
                int i12 = iArr[j10];
                if (i12 <= 0) {
                    int i13 = this.f6259f;
                    K[] kArr = this.f6254a;
                    if (i13 >= kArr.length) {
                        g(1);
                    } else {
                        int i14 = i13 + 1;
                        this.f6259f = i14;
                        kArr[i13] = k10;
                        this.f6256c[i13] = j10;
                        iArr[j10] = i14;
                        this.f6262q++;
                        this.f6261p++;
                        if (i11 > this.f6258e) {
                            this.f6258e = i11;
                        }
                        return i13;
                    }
                } else {
                    if (Intrinsics.a(this.f6254a[i12 - 1], k10)) {
                        return -i12;
                    }
                    i11++;
                    if (i11 > i10) {
                        k(this.f6257d.length * 2);
                        break;
                    }
                    int i15 = j10 - 1;
                    if (j10 == 0) {
                        j10 = this.f6257d.length - 1;
                    } else {
                        j10 = i15;
                    }
                }
            }
        }
    }

    @Override // java.util.Map
    public final void clear() {
        d();
        ss.b it = new IntRange(0, this.f6259f - 1).iterator();
        while (it.f31349c) {
            int nextInt = it.nextInt();
            int[] iArr = this.f6256c;
            int i10 = iArr[nextInt];
            if (i10 >= 0) {
                this.f6257d[i10] = 0;
                iArr[nextInt] = -1;
            }
        }
        as.c.b(0, this.f6259f, this.f6254a);
        V[] vArr = this.f6255b;
        if (vArr != null) {
            as.c.b(0, this.f6259f, vArr);
        }
        this.f6262q = 0;
        this.f6259f = 0;
        this.f6261p++;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        if (h(obj) >= 0) {
            return true;
        }
        return false;
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        int i10;
        int i11 = this.f6259f;
        while (true) {
            i10 = -1;
            i11--;
            if (i11 < 0) {
                break;
            }
            if (this.f6256c[i11] >= 0) {
                V[] vArr = this.f6255b;
                Intrinsics.c(vArr);
                if (Intrinsics.a(vArr[i11], obj)) {
                    i10 = i11;
                    break;
                }
            }
        }
        if (i10 >= 0) {
            return true;
        }
        return false;
    }

    public final void d() {
        if (!this.u) {
        } else {
            throw new UnsupportedOperationException();
        }
    }

    public final boolean e(@NotNull Collection<?> m4) {
        Intrinsics.checkNotNullParameter(m4, "m");
        for (Object obj : m4) {
            if (obj != null) {
                try {
                    if (!f((Map.Entry) obj)) {
                    }
                } catch (ClassCastException unused) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // java.util.Map
    public final Set<Map.Entry<K, V>> entrySet() {
        as.e<K, V> eVar = this.f6265t;
        if (eVar == null) {
            as.e<K, V> eVar2 = new as.e<>(this);
            this.f6265t = eVar2;
            return eVar2;
        }
        return eVar;
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        boolean z10;
        if (obj == this) {
            return true;
        }
        if (obj instanceof Map) {
            Map map = (Map) obj;
            if (this.f6262q == map.size() && e(map.entrySet())) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                return true;
            }
        }
        return false;
    }

    public final boolean f(@NotNull Map.Entry<? extends K, ? extends V> entry) {
        Intrinsics.checkNotNullParameter(entry, "entry");
        int h = h(entry.getKey());
        if (h < 0) {
            return false;
        }
        V[] vArr = this.f6255b;
        Intrinsics.c(vArr);
        return Intrinsics.a(vArr[h], entry.getValue());
    }

    public final void g(int i10) {
        boolean z10;
        V[] vArr;
        K[] kArr = this.f6254a;
        int length = kArr.length;
        int i11 = this.f6259f;
        int i12 = length - i11;
        int i13 = i11 - this.f6262q;
        int i14 = 1;
        if (i12 < i10 && i12 + i13 >= i10 && i13 >= kArr.length / 4) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            k(this.f6257d.length);
            return;
        }
        int i15 = i11 + i10;
        if (i15 >= 0) {
            if (i15 > kArr.length) {
                c.a aVar = zr.c.f39230a;
                int length2 = kArr.length;
                aVar.getClass();
                int d5 = c.a.d(length2, i15);
                K[] kArr2 = this.f6254a;
                Intrinsics.checkNotNullParameter(kArr2, "<this>");
                K[] kArr3 = (K[]) Arrays.copyOf(kArr2, d5);
                Intrinsics.checkNotNullExpressionValue(kArr3, "copyOf(...)");
                this.f6254a = kArr3;
                V[] vArr2 = this.f6255b;
                if (vArr2 != null) {
                    Intrinsics.checkNotNullParameter(vArr2, "<this>");
                    vArr = (V[]) Arrays.copyOf(vArr2, d5);
                    Intrinsics.checkNotNullExpressionValue(vArr, "copyOf(...)");
                } else {
                    vArr = null;
                }
                this.f6255b = vArr;
                int[] copyOf = Arrays.copyOf(this.f6256c, d5);
                Intrinsics.checkNotNullExpressionValue(copyOf, "copyOf(...)");
                this.f6256c = copyOf;
                f6252v.getClass();
                if (d5 >= 1) {
                    i14 = d5;
                }
                int highestOneBit = Integer.highestOneBit(i14 * 3);
                if (highestOneBit > this.f6257d.length) {
                    k(highestOneBit);
                    return;
                }
                return;
            }
            return;
        }
        throw new OutOfMemoryError();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Map
    public final V get(Object obj) {
        int h = h(obj);
        if (h < 0) {
            return null;
        }
        V[] vArr = this.f6255b;
        Intrinsics.c(vArr);
        return vArr[h];
    }

    public final int h(K k10) {
        int j10 = j(k10);
        int i10 = this.f6258e;
        while (true) {
            int i11 = this.f6257d[j10];
            if (i11 == 0) {
                return -1;
            }
            if (i11 > 0) {
                int i12 = i11 - 1;
                if (Intrinsics.a(this.f6254a[i12], k10)) {
                    return i12;
                }
            }
            i10--;
            if (i10 < 0) {
                return -1;
            }
            int i13 = j10 - 1;
            if (j10 == 0) {
                j10 = this.f6257d.length - 1;
            } else {
                j10 = i13;
            }
        }
    }

    @Override // java.util.Map
    public final int hashCode() {
        int i10;
        int i11;
        b bVar = new b(this);
        int i12 = 0;
        while (bVar.hasNext()) {
            int i13 = bVar.f6269b;
            d<K, V> dVar = bVar.f6268a;
            if (i13 < dVar.f6259f) {
                bVar.f6269b = i13 + 1;
                bVar.f6270c = i13;
                K k10 = dVar.f6254a[i13];
                if (k10 != null) {
                    i10 = k10.hashCode();
                } else {
                    i10 = 0;
                }
                V[] vArr = dVar.f6255b;
                Intrinsics.c(vArr);
                V v4 = vArr[bVar.f6270c];
                if (v4 != null) {
                    i11 = v4.hashCode();
                } else {
                    i11 = 0;
                }
                bVar.b();
                i12 += i10 ^ i11;
            } else {
                throw new NoSuchElementException();
            }
        }
        return i12;
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        if (this.f6262q == 0) {
            return true;
        }
        return false;
    }

    public final int j(K k10) {
        int i10;
        if (k10 != null) {
            i10 = k10.hashCode();
        } else {
            i10 = 0;
        }
        return (i10 * (-1640531527)) >>> this.f6260i;
    }

    public final void k(int i10) {
        boolean z10;
        int i11;
        this.f6261p++;
        if (this.f6259f > this.f6262q) {
            V[] vArr = this.f6255b;
            int i12 = 0;
            int i13 = 0;
            while (true) {
                i11 = this.f6259f;
                if (i12 >= i11) {
                    break;
                }
                if (this.f6256c[i12] >= 0) {
                    K[] kArr = this.f6254a;
                    kArr[i13] = kArr[i12];
                    if (vArr != null) {
                        vArr[i13] = vArr[i12];
                    }
                    i13++;
                }
                i12++;
            }
            as.c.b(i13, i11, this.f6254a);
            if (vArr != null) {
                as.c.b(i13, this.f6259f, vArr);
            }
            this.f6259f = i13;
        }
        int[] iArr = this.f6257d;
        if (i10 != iArr.length) {
            this.f6257d = new int[i10];
            f6252v.getClass();
            this.f6260i = Integer.numberOfLeadingZeros(i10) + 1;
        } else {
            int length = iArr.length;
            Intrinsics.checkNotNullParameter(iArr, "<this>");
            Arrays.fill(iArr, 0, length, 0);
        }
        int i14 = 0;
        while (i14 < this.f6259f) {
            int i15 = i14 + 1;
            int j10 = j(this.f6254a[i14]);
            int i16 = this.f6258e;
            while (true) {
                int[] iArr2 = this.f6257d;
                if (iArr2[j10] == 0) {
                    iArr2[j10] = i15;
                    this.f6256c[i14] = j10;
                    z10 = true;
                    break;
                }
                i16--;
                if (i16 < 0) {
                    z10 = false;
                    break;
                }
                int i17 = j10 - 1;
                if (j10 == 0) {
                    j10 = iArr2.length - 1;
                } else {
                    j10 = i17;
                }
            }
            if (z10) {
                i14 = i15;
            } else {
                throw new IllegalStateException("This cannot happen with fixed magic multiplier and grow-only hash array. Have object hashCodes changed?");
            }
        }
    }

    @Override // java.util.Map
    public final Set<K> keySet() {
        as.f<K> fVar = this.f6263r;
        if (fVar == null) {
            as.f<K> fVar2 = new as.f<>(this);
            this.f6263r = fVar2;
            return fVar2;
        }
        return fVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x005f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:22:? A[LOOP:0: B:5:0x001e->B:22:?, LOOP_END, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void l(int i10) {
        K[] kArr = this.f6254a;
        Intrinsics.checkNotNullParameter(kArr, "<this>");
        kArr[i10] = null;
        int i11 = this.f6256c[i10];
        int i12 = this.f6258e * 2;
        int length = this.f6257d.length / 2;
        if (i12 > length) {
            i12 = length;
        }
        int i13 = i12;
        int i14 = 0;
        int i15 = i11;
        while (true) {
            int i16 = i11 - 1;
            if (i11 == 0) {
                i11 = this.f6257d.length - 1;
            } else {
                i11 = i16;
            }
            i14++;
            if (i14 > this.f6258e) {
                this.f6257d[i15] = 0;
                break;
            }
            int[] iArr = this.f6257d;
            int i17 = iArr[i11];
            if (i17 == 0) {
                iArr[i15] = 0;
                break;
            }
            if (i17 < 0) {
                iArr[i15] = -1;
            } else {
                int i18 = i17 - 1;
                int j10 = j(this.f6254a[i18]) - i11;
                int[] iArr2 = this.f6257d;
                if ((j10 & (iArr2.length - 1)) >= i14) {
                    iArr2[i15] = i17;
                    this.f6256c[i18] = i15;
                }
                i13--;
                if (i13 >= 0) {
                    this.f6257d[i15] = -1;
                    break;
                }
            }
            i15 = i11;
            i14 = 0;
            i13--;
            if (i13 >= 0) {
            }
        }
        this.f6256c[i10] = -1;
        this.f6262q--;
        this.f6261p++;
    }

    @Override // java.util.Map
    public final V put(K k10, V v4) {
        d();
        int a10 = a(k10);
        V[] vArr = this.f6255b;
        if (vArr == null) {
            vArr = (V[]) as.c.a(this.f6254a.length);
            this.f6255b = vArr;
        }
        if (a10 < 0) {
            int i10 = (-a10) - 1;
            V v10 = vArr[i10];
            vArr[i10] = v4;
            return v10;
        }
        vArr[a10] = v4;
        return null;
    }

    @Override // java.util.Map
    public final void putAll(@NotNull Map<? extends K, ? extends V> from) {
        Intrinsics.checkNotNullParameter(from, "from");
        d();
        Set<Map.Entry<? extends K, ? extends V>> entrySet = from.entrySet();
        if (!entrySet.isEmpty()) {
            g(entrySet.size());
            for (Map.Entry<? extends K, ? extends V> entry : entrySet) {
                int a10 = a(entry.getKey());
                V[] vArr = this.f6255b;
                if (vArr == null) {
                    vArr = (V[]) as.c.a(this.f6254a.length);
                    this.f6255b = vArr;
                }
                if (a10 >= 0) {
                    vArr[a10] = entry.getValue();
                } else {
                    int i10 = (-a10) - 1;
                    if (!Intrinsics.a(entry.getValue(), vArr[i10])) {
                        vArr[i10] = entry.getValue();
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Map
    public final V remove(Object obj) {
        d();
        int h = h(obj);
        if (h < 0) {
            h = -1;
        } else {
            l(h);
        }
        if (h < 0) {
            return null;
        }
        V[] vArr = this.f6255b;
        Intrinsics.c(vArr);
        V v4 = vArr[h];
        Intrinsics.checkNotNullParameter(vArr, "<this>");
        vArr[h] = null;
        return v4;
    }

    @Override // java.util.Map
    public final int size() {
        return this.f6262q;
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder((this.f6262q * 3) + 2);
        sb2.append("{");
        b bVar = new b(this);
        int i10 = 0;
        while (bVar.hasNext()) {
            if (i10 > 0) {
                sb2.append(", ");
            }
            Intrinsics.checkNotNullParameter(sb2, "sb");
            int i11 = bVar.f6269b;
            d<K, V> dVar = bVar.f6268a;
            if (i11 < dVar.f6259f) {
                bVar.f6269b = i11 + 1;
                bVar.f6270c = i11;
                K k10 = dVar.f6254a[i11];
                if (k10 == dVar) {
                    sb2.append("(this Map)");
                } else {
                    sb2.append(k10);
                }
                sb2.append('=');
                V[] vArr = dVar.f6255b;
                Intrinsics.c(vArr);
                V v4 = vArr[bVar.f6270c];
                if (v4 == dVar) {
                    sb2.append("(this Map)");
                } else {
                    sb2.append(v4);
                }
                bVar.b();
                i10++;
            } else {
                throw new NoSuchElementException();
            }
        }
        sb2.append("}");
        String sb3 = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(sb3, "toString(...)");
        return sb3;
    }

    @Override // java.util.Map
    public final Collection<V> values() {
        g<V> gVar = this.f6264s;
        if (gVar == null) {
            g<V> gVar2 = new g<>(this);
            this.f6264s = gVar2;
            return gVar2;
        }
        return gVar;
    }

    public d(int i10) {
        K[] kArr = (K[]) as.c.a(i10);
        int[] iArr = new int[i10];
        f6252v.getClass();
        int highestOneBit = Integer.highestOneBit((i10 < 1 ? 1 : i10) * 3);
        this.f6254a = kArr;
        this.f6255b = null;
        this.f6256c = iArr;
        this.f6257d = new int[highestOneBit];
        this.f6258e = 2;
        this.f6259f = 0;
        this.f6260i = Integer.numberOfLeadingZeros(highestOneBit) + 1;
    }
}
