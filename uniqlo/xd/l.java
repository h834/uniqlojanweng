package xd;

import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Set;

/* compiled from: CompactHashMap.java */
/* loaded from: classes2.dex */
public final class l<K, V> extends AbstractMap<K, V> implements Serializable {

    /* renamed from: r, reason: collision with root package name */
    public static final Object f35442r = new Object();

    /* renamed from: a, reason: collision with root package name */
    public transient Object f35443a;

    /* renamed from: b, reason: collision with root package name */
    public transient int[] f35444b;

    /* renamed from: c, reason: collision with root package name */
    public transient Object[] f35445c;

    /* renamed from: d, reason: collision with root package name */
    public transient Object[] f35446d;

    /* renamed from: e, reason: collision with root package name */
    public transient int f35447e;

    /* renamed from: f, reason: collision with root package name */
    public transient int f35448f;

    /* renamed from: i, reason: collision with root package name */
    public transient c f35449i;

    /* renamed from: p, reason: collision with root package name */
    public transient a f35450p;

    /* renamed from: q, reason: collision with root package name */
    public transient e f35451q;

    /* compiled from: CompactHashMap.java */
    /* loaded from: classes2.dex */
    public class a extends AbstractSet<Map.Entry<K, V>> {
        public a() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final void clear() {
            l.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean contains(Object obj) {
            l lVar = l.this;
            Map<K, V> a10 = lVar.a();
            if (a10 != null) {
                return a10.entrySet().contains(obj);
            }
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            int d5 = lVar.d(entry.getKey());
            if (d5 == -1 || !a7.g.I(lVar.n(d5), entry.getValue())) {
                return false;
            }
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public final Iterator<Map.Entry<K, V>> iterator() {
            l lVar = l.this;
            Map<K, V> a10 = lVar.a();
            if (a10 != null) {
                return a10.entrySet().iterator();
            }
            return new j(lVar);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean remove(Object obj) {
            l lVar = l.this;
            Map<K, V> a10 = lVar.a();
            if (a10 != null) {
                return a10.entrySet().remove(obj);
            }
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            if (lVar.g()) {
                return false;
            }
            int i10 = (1 << (lVar.f35447e & 31)) - 1;
            Object key = entry.getKey();
            Object value = entry.getValue();
            Object obj2 = lVar.f35443a;
            Objects.requireNonNull(obj2);
            int Y = aj.t.Y(key, value, i10, obj2, lVar.j(), lVar.k(), lVar.l());
            if (Y == -1) {
                return false;
            }
            lVar.f(Y, i10);
            lVar.f35448f--;
            lVar.f35447e += 32;
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final int size() {
            return l.this.size();
        }
    }

    /* compiled from: CompactHashMap.java */
    /* loaded from: classes2.dex */
    public abstract class b<T> implements Iterator<T> {

        /* renamed from: a, reason: collision with root package name */
        public int f35453a;

        /* renamed from: b, reason: collision with root package name */
        public int f35454b;

        /* renamed from: c, reason: collision with root package name */
        public int f35455c;

        public b() {
            int i10;
            this.f35453a = l.this.f35447e;
            if (l.this.isEmpty()) {
                i10 = -1;
            } else {
                i10 = 0;
            }
            this.f35454b = i10;
            this.f35455c = -1;
        }

        public abstract T a(int i10);

        @Override // java.util.Iterator
        public final boolean hasNext() {
            if (this.f35454b >= 0) {
                return true;
            }
            return false;
        }

        @Override // java.util.Iterator
        public final T next() {
            l lVar = l.this;
            if (lVar.f35447e == this.f35453a) {
                if (hasNext()) {
                    int i10 = this.f35454b;
                    this.f35455c = i10;
                    T a10 = a(i10);
                    int i11 = this.f35454b + 1;
                    if (i11 >= lVar.f35448f) {
                        i11 = -1;
                    }
                    this.f35454b = i11;
                    return a10;
                }
                throw new NoSuchElementException();
            }
            throw new ConcurrentModificationException();
        }

        @Override // java.util.Iterator
        public final void remove() {
            boolean z10;
            l lVar = l.this;
            if (lVar.f35447e == this.f35453a) {
                if (this.f35455c >= 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                aj.t.D("no calls to next() since the last call to remove()", z10);
                this.f35453a += 32;
                lVar.remove(lVar.e(this.f35455c));
                this.f35454b--;
                this.f35455c = -1;
                return;
            }
            throw new ConcurrentModificationException();
        }
    }

    /* compiled from: CompactHashMap.java */
    /* loaded from: classes2.dex */
    public class c extends AbstractSet<K> {
        public c() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final void clear() {
            l.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean contains(Object obj) {
            return l.this.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public final Iterator<K> iterator() {
            l lVar = l.this;
            Map<K, V> a10 = lVar.a();
            if (a10 != null) {
                return a10.keySet().iterator();
            }
            return new i(lVar);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean remove(Object obj) {
            l lVar = l.this;
            Map<K, V> a10 = lVar.a();
            if (a10 != null) {
                return a10.keySet().remove(obj);
            }
            if (lVar.h(obj) != l.f35442r) {
                return true;
            }
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final int size() {
            return l.this.size();
        }
    }

    /* compiled from: CompactHashMap.java */
    /* loaded from: classes2.dex */
    public final class d extends xd.e<K, V> {

        /* renamed from: a, reason: collision with root package name */
        public final K f35458a;

        /* renamed from: b, reason: collision with root package name */
        public int f35459b;

        public d(int i10) {
            Object obj = l.f35442r;
            this.f35458a = (K) l.this.e(i10);
            this.f35459b = i10;
        }

        public final void a() {
            int i10 = this.f35459b;
            K k10 = this.f35458a;
            l lVar = l.this;
            if (i10 == -1 || i10 >= lVar.size() || !a7.g.I(k10, lVar.e(this.f35459b))) {
                Object obj = l.f35442r;
                this.f35459b = lVar.d(k10);
            }
        }

        @Override // xd.e, java.util.Map.Entry
        public final K getKey() {
            return this.f35458a;
        }

        @Override // xd.e, java.util.Map.Entry
        public final V getValue() {
            l lVar = l.this;
            Map<K, V> a10 = lVar.a();
            if (a10 != null) {
                return a10.get(this.f35458a);
            }
            a();
            int i10 = this.f35459b;
            if (i10 == -1) {
                return null;
            }
            return (V) lVar.n(i10);
        }

        @Override // java.util.Map.Entry
        public final V setValue(V v4) {
            l lVar = l.this;
            Map<K, V> a10 = lVar.a();
            K k10 = this.f35458a;
            if (a10 != null) {
                return a10.put(k10, v4);
            }
            a();
            int i10 = this.f35459b;
            if (i10 == -1) {
                lVar.put(k10, v4);
                return null;
            }
            V v10 = (V) lVar.n(i10);
            lVar.l()[this.f35459b] = v4;
            return v10;
        }
    }

    /* compiled from: CompactHashMap.java */
    /* loaded from: classes2.dex */
    public class e extends AbstractCollection<V> {
        public e() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final void clear() {
            l.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public final Iterator<V> iterator() {
            l lVar = l.this;
            Map<K, V> a10 = lVar.a();
            if (a10 != null) {
                return a10.values().iterator();
            }
            return new k(lVar);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final int size() {
            return l.this.size();
        }
    }

    public l() {
        this.f35447e = ae.a.b(3, 1);
    }

    public final Map<K, V> a() {
        Object obj = this.f35443a;
        if (obj instanceof Map) {
            return (Map) obj;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        if (g()) {
            return;
        }
        this.f35447e += 32;
        Map<K, V> a10 = a();
        if (a10 != null) {
            this.f35447e = ae.a.b(size(), 3);
            a10.clear();
            this.f35443a = null;
            this.f35448f = 0;
            return;
        }
        Arrays.fill(k(), 0, this.f35448f, (Object) null);
        Arrays.fill(l(), 0, this.f35448f, (Object) null);
        Object obj = this.f35443a;
        Objects.requireNonNull(obj);
        if (obj instanceof byte[]) {
            Arrays.fill((byte[]) obj, (byte) 0);
        } else if (obj instanceof short[]) {
            Arrays.fill((short[]) obj, (short) 0);
        } else {
            Arrays.fill((int[]) obj, 0);
        }
        Arrays.fill(j(), 0, this.f35448f, 0);
        this.f35448f = 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Map<K, V> a10 = a();
        if (a10 != null) {
            return a10.containsKey(obj);
        }
        if (d(obj) != -1) {
            return true;
        }
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsValue(Object obj) {
        Map<K, V> a10 = a();
        if (a10 != null) {
            return a10.containsValue(obj);
        }
        for (int i10 = 0; i10 < this.f35448f; i10++) {
            if (a7.g.I(obj, n(i10))) {
                return true;
            }
        }
        return false;
    }

    public final int d(Object obj) {
        if (g()) {
            return -1;
        }
        int D = ac.g.D(obj);
        int i10 = (1 << (this.f35447e & 31)) - 1;
        Object obj2 = this.f35443a;
        Objects.requireNonNull(obj2);
        int c02 = aj.t.c0(D & i10, obj2);
        if (c02 == 0) {
            return -1;
        }
        int i11 = ~i10;
        int i12 = D & i11;
        do {
            int i13 = c02 - 1;
            int i14 = j()[i13];
            if ((i14 & i11) == i12 && a7.g.I(obj, e(i13))) {
                return i13;
            }
            c02 = i14 & i10;
        } while (c02 != 0);
        return -1;
    }

    public final K e(int i10) {
        return (K) k()[i10];
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set<Map.Entry<K, V>> entrySet() {
        a aVar = this.f35450p;
        if (aVar == null) {
            a aVar2 = new a();
            this.f35450p = aVar2;
            return aVar2;
        }
        return aVar;
    }

    public final void f(int i10, int i11) {
        Object obj = this.f35443a;
        Objects.requireNonNull(obj);
        int[] j10 = j();
        Object[] k10 = k();
        Object[] l10 = l();
        int size = size() - 1;
        if (i10 < size) {
            Object obj2 = k10[size];
            k10[i10] = obj2;
            l10[i10] = l10[size];
            k10[size] = null;
            l10[size] = null;
            j10[i10] = j10[size];
            j10[size] = 0;
            int D = ac.g.D(obj2) & i11;
            int c02 = aj.t.c0(D, obj);
            int i12 = size + 1;
            if (c02 == i12) {
                aj.t.d0(obj, D, i10 + 1);
                return;
            }
            while (true) {
                int i13 = c02 - 1;
                int i14 = j10[i13];
                int i15 = i14 & i11;
                if (i15 == i12) {
                    j10[i13] = ((i10 + 1) & i11) | (i14 & (~i11));
                    return;
                }
                c02 = i15;
            }
        } else {
            k10[i10] = null;
            l10[i10] = null;
            j10[i10] = 0;
        }
    }

    public final boolean g() {
        if (this.f35443a == null) {
            return true;
        }
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final V get(Object obj) {
        Map<K, V> a10 = a();
        if (a10 != null) {
            return a10.get(obj);
        }
        int d5 = d(obj);
        if (d5 == -1) {
            return null;
        }
        return n(d5);
    }

    public final Object h(Object obj) {
        boolean g4 = g();
        Object obj2 = f35442r;
        if (g4) {
            return obj2;
        }
        int i10 = (1 << (this.f35447e & 31)) - 1;
        Object obj3 = this.f35443a;
        Objects.requireNonNull(obj3);
        int Y = aj.t.Y(obj, null, i10, obj3, j(), k(), null);
        if (Y == -1) {
            return obj2;
        }
        V n10 = n(Y);
        f(Y, i10);
        this.f35448f--;
        this.f35447e += 32;
        return n10;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean isEmpty() {
        if (size() == 0) {
            return true;
        }
        return false;
    }

    public final int[] j() {
        int[] iArr = this.f35444b;
        Objects.requireNonNull(iArr);
        return iArr;
    }

    public final Object[] k() {
        Object[] objArr = this.f35445c;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set<K> keySet() {
        c cVar = this.f35449i;
        if (cVar == null) {
            c cVar2 = new c();
            this.f35449i = cVar2;
            return cVar2;
        }
        return cVar;
    }

    public final Object[] l() {
        Object[] objArr = this.f35446d;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    public final int m(int i10, int i11, int i12, int i13) {
        Object I = aj.t.I(i11);
        int i14 = i11 - 1;
        if (i13 != 0) {
            aj.t.d0(I, i12 & i14, i13 + 1);
        }
        Object obj = this.f35443a;
        Objects.requireNonNull(obj);
        int[] j10 = j();
        for (int i15 = 0; i15 <= i10; i15++) {
            int c02 = aj.t.c0(i15, obj);
            while (c02 != 0) {
                int i16 = c02 - 1;
                int i17 = j10[i16];
                int i18 = ((~i10) & i17) | i15;
                int i19 = i18 & i14;
                int c03 = aj.t.c0(i19, I);
                aj.t.d0(I, i19, c02);
                j10[i16] = ((~i14) & i18) | (c03 & i14);
                c02 = i17 & i10;
            }
        }
        this.f35443a = I;
        this.f35447e = ((32 - Integer.numberOfLeadingZeros(i14)) & 31) | (this.f35447e & (-32));
        return i14;
    }

    public final V n(int i10) {
        return (V) l()[i10];
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final V put(K k10, V v4) {
        int i10;
        int min;
        int i11;
        if (g()) {
            aj.t.D("Arrays already allocated", g());
            int i12 = this.f35447e;
            int max = Math.max(i12 + 1, 2);
            int highestOneBit = Integer.highestOneBit(max);
            if (max > ((int) (highestOneBit * 1.0d))) {
                int i13 = highestOneBit << 1;
                if (i13 <= 0) {
                    i13 = 1073741824;
                }
                highestOneBit = i13;
            }
            int max2 = Math.max(4, highestOneBit);
            this.f35443a = aj.t.I(max2);
            this.f35447e = ((32 - Integer.numberOfLeadingZeros(max2 - 1)) & 31) | (this.f35447e & (-32));
            this.f35444b = new int[i12];
            this.f35445c = new Object[i12];
            this.f35446d = new Object[i12];
        }
        Map<K, V> a10 = a();
        if (a10 != null) {
            return a10.put(k10, v4);
        }
        int[] j10 = j();
        Object[] k11 = k();
        Object[] l10 = l();
        int i14 = this.f35448f;
        int i15 = i14 + 1;
        int D = ac.g.D(k10);
        int i16 = (1 << (this.f35447e & 31)) - 1;
        int i17 = D & i16;
        Object obj = this.f35443a;
        Objects.requireNonNull(obj);
        int c02 = aj.t.c0(i17, obj);
        int i18 = 0;
        if (c02 == 0) {
            if (i15 > i16) {
                if (i16 < 32) {
                    i11 = 4;
                } else {
                    i11 = 2;
                }
                i16 = m(i16, (i16 + 1) * i11, D, i14);
            } else {
                Object obj2 = this.f35443a;
                Objects.requireNonNull(obj2);
                aj.t.d0(obj2, i17, i15);
            }
        } else {
            int i19 = ~i16;
            int i20 = D & i19;
            int i21 = 0;
            while (true) {
                int i22 = c02 - 1;
                int i23 = j10[i22];
                int i24 = i23 & i19;
                if (i24 == i20 && a7.g.I(k10, k11[i22])) {
                    V v10 = (V) l10[i22];
                    l10[i22] = v4;
                    return v10;
                }
                int i25 = i23 & i16;
                int i26 = i20;
                int i27 = i21 + 1;
                if (i25 == 0) {
                    if (i27 >= 9) {
                        LinkedHashMap linkedHashMap = new LinkedHashMap(((1 << (this.f35447e & 31)) - 1) + 1, 1.0f);
                        if (isEmpty()) {
                            i18 = -1;
                        }
                        int i28 = i18;
                        while (i28 >= 0) {
                            linkedHashMap.put(e(i28), n(i28));
                            i28++;
                            if (i28 >= this.f35448f) {
                                i28 = -1;
                            }
                        }
                        this.f35443a = linkedHashMap;
                        this.f35444b = null;
                        this.f35445c = null;
                        this.f35446d = null;
                        this.f35447e += 32;
                        return (V) linkedHashMap.put(k10, v4);
                    }
                    if (i15 > i16) {
                        if (i16 < 32) {
                            i10 = 4;
                        } else {
                            i10 = 2;
                        }
                        i16 = m(i16, (i16 + 1) * i10, D, i14);
                    } else {
                        j10[i22] = (i15 & i16) | i24;
                    }
                } else {
                    c02 = i25;
                    i21 = i27;
                    i20 = i26;
                }
            }
        }
        int length = j().length;
        if (i15 > length && (min = Math.min(1073741823, (Math.max(1, length >>> 1) + length) | 1)) != length) {
            this.f35444b = Arrays.copyOf(j(), min);
            this.f35445c = Arrays.copyOf(k(), min);
            this.f35446d = Arrays.copyOf(l(), min);
        }
        j()[i14] = ((~i16) & D) | (i16 & 0);
        k()[i14] = k10;
        l()[i14] = v4;
        this.f35448f = i15;
        this.f35447e += 32;
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final V remove(Object obj) {
        Map<K, V> a10 = a();
        if (a10 != null) {
            return a10.remove(obj);
        }
        V v4 = (V) h(obj);
        if (v4 == f35442r) {
            return null;
        }
        return v4;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        Map<K, V> a10 = a();
        if (a10 != null) {
            return a10.size();
        }
        return this.f35448f;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection<V> values() {
        e eVar = this.f35451q;
        if (eVar == null) {
            e eVar2 = new e();
            this.f35451q = eVar2;
            return eVar2;
        }
        return eVar;
    }

    public l(int i10) {
        aj.t.n("Expected size must be >= 0", i10 >= 0);
        this.f35447e = ae.a.b(i10, 1);
    }
}
