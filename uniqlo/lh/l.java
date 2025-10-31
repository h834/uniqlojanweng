package lh;

import java.io.Serializable;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Set;

/* compiled from: LinkedTreeMap.java */
/* loaded from: classes2.dex */
public final class l<K, V> extends AbstractMap<K, V> implements Serializable {

    /* renamed from: q, reason: collision with root package name */
    public static final a f22466q = new a();

    /* renamed from: a, reason: collision with root package name */
    public final Comparator<? super K> f22467a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f22468b;

    /* renamed from: c, reason: collision with root package name */
    public e<K, V> f22469c;

    /* renamed from: d, reason: collision with root package name */
    public int f22470d;

    /* renamed from: e, reason: collision with root package name */
    public int f22471e;

    /* renamed from: f, reason: collision with root package name */
    public final e<K, V> f22472f;

    /* renamed from: i, reason: collision with root package name */
    public l<K, V>.b f22473i;

    /* renamed from: p, reason: collision with root package name */
    public l<K, V>.c f22474p;

    /* compiled from: LinkedTreeMap.java */
    /* loaded from: classes2.dex */
    public class a implements Comparator<Comparable> {
        @Override // java.util.Comparator
        public final int compare(Comparable comparable, Comparable comparable2) {
            return comparable.compareTo(comparable2);
        }
    }

    /* compiled from: LinkedTreeMap.java */
    /* loaded from: classes2.dex */
    public class b extends AbstractSet<Map.Entry<K, V>> {

        /* compiled from: LinkedTreeMap.java */
        /* loaded from: classes2.dex */
        public class a extends l<K, V>.d<Map.Entry<K, V>> {
            public a(b bVar) {
                super();
            }

            @Override // java.util.Iterator
            public final Object next() {
                return a();
            }
        }

        public b() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final void clear() {
            l.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean contains(Object obj) {
            if ((obj instanceof Map.Entry) && l.this.d((Map.Entry) obj) != null) {
                return true;
            }
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public final Iterator<Map.Entry<K, V>> iterator() {
            return new a(this);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean remove(Object obj) {
            l lVar;
            e<K, V> d5;
            if (!(obj instanceof Map.Entry) || (d5 = (lVar = l.this).d((Map.Entry) obj)) == null) {
                return false;
            }
            lVar.f(d5, true);
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final int size() {
            return l.this.f22470d;
        }
    }

    /* compiled from: LinkedTreeMap.java */
    /* loaded from: classes2.dex */
    public final class c extends AbstractSet<K> {

        /* compiled from: LinkedTreeMap.java */
        /* loaded from: classes2.dex */
        public class a extends l<K, V>.d<K> {
            public a(c cVar) {
                super();
            }

            @Override // java.util.Iterator
            public final K next() {
                return a().f22486f;
            }
        }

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
            return new a(this);
        }

        /* JADX WARN: Removed duplicated region for block: B:11:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:6:0x0011  */
        /* JADX WARN: Removed duplicated region for block: B:8:0x0016  */
        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final boolean remove(Object obj) {
            e<K, V> a10;
            l lVar = l.this;
            lVar.getClass();
            if (obj != null) {
                try {
                    a10 = lVar.a(obj, false);
                } catch (ClassCastException unused) {
                }
                if (a10 != null) {
                    lVar.f(a10, true);
                }
                if (a10 != null) {
                    return false;
                }
                return true;
            }
            a10 = null;
            if (a10 != null) {
            }
            if (a10 != null) {
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final int size() {
            return l.this.f22470d;
        }
    }

    /* compiled from: LinkedTreeMap.java */
    /* loaded from: classes2.dex */
    public abstract class d<T> implements Iterator<T> {

        /* renamed from: a, reason: collision with root package name */
        public e<K, V> f22477a;

        /* renamed from: b, reason: collision with root package name */
        public e<K, V> f22478b = null;

        /* renamed from: c, reason: collision with root package name */
        public int f22479c;

        public d() {
            this.f22477a = l.this.f22472f.f22484d;
            this.f22479c = l.this.f22471e;
        }

        public final e<K, V> a() {
            e<K, V> eVar = this.f22477a;
            l lVar = l.this;
            if (eVar != lVar.f22472f) {
                if (lVar.f22471e == this.f22479c) {
                    this.f22477a = eVar.f22484d;
                    this.f22478b = eVar;
                    return eVar;
                }
                throw new ConcurrentModificationException();
            }
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            if (this.f22477a != l.this.f22472f) {
                return true;
            }
            return false;
        }

        @Override // java.util.Iterator
        public final void remove() {
            e<K, V> eVar = this.f22478b;
            if (eVar != null) {
                l lVar = l.this;
                lVar.f(eVar, true);
                this.f22478b = null;
                this.f22479c = lVar.f22471e;
                return;
            }
            throw new IllegalStateException();
        }
    }

    public l(boolean z10) {
        a aVar = f22466q;
        this.f22470d = 0;
        this.f22471e = 0;
        this.f22467a = aVar;
        this.f22468b = z10;
        this.f22472f = new e<>(z10);
    }

    public final e<K, V> a(K k10, boolean z10) {
        int i10;
        e<K, V> eVar;
        Comparable comparable;
        e<K, V> eVar2;
        e<K, V> eVar3 = this.f22469c;
        a aVar = f22466q;
        Comparator<? super K> comparator = this.f22467a;
        if (eVar3 != null) {
            if (comparator == aVar) {
                comparable = (Comparable) k10;
            } else {
                comparable = null;
            }
            while (true) {
                K k11 = eVar3.f22486f;
                if (comparable != null) {
                    i10 = comparable.compareTo(k11);
                } else {
                    i10 = comparator.compare(k10, k11);
                }
                if (i10 == 0) {
                    return eVar3;
                }
                if (i10 < 0) {
                    eVar2 = eVar3.f22482b;
                } else {
                    eVar2 = eVar3.f22483c;
                }
                if (eVar2 == null) {
                    break;
                }
                eVar3 = eVar2;
            }
        } else {
            i10 = 0;
        }
        if (!z10) {
            return null;
        }
        e<K, V> eVar4 = this.f22472f;
        if (eVar3 == null) {
            if (comparator == aVar && !(k10 instanceof Comparable)) {
                throw new ClassCastException(k10.getClass().getName().concat(" is not Comparable"));
            }
            eVar = new e<>(this.f22468b, eVar3, k10, eVar4, eVar4.f22485e);
            this.f22469c = eVar;
        } else {
            eVar = new e<>(this.f22468b, eVar3, k10, eVar4, eVar4.f22485e);
            if (i10 < 0) {
                eVar3.f22482b = eVar;
            } else {
                eVar3.f22483c = eVar;
            }
            e(eVar3, true);
        }
        this.f22470d++;
        this.f22471e++;
        return eVar;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        this.f22469c = null;
        this.f22470d = 0;
        this.f22471e++;
        e<K, V> eVar = this.f22472f;
        eVar.f22485e = eVar;
        eVar.f22484d = eVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:5:0x000b A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:? A[RETURN, SYNTHETIC] */
    @Override // java.util.AbstractMap, java.util.Map
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean containsKey(Object obj) {
        e<K, V> a10;
        if (obj != 0) {
            try {
                a10 = a(obj, false);
            } catch (ClassCastException unused) {
            }
            if (a10 != null) {
                return false;
            }
            return true;
        }
        a10 = null;
        if (a10 != null) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final e<K, V> d(Map.Entry<?, ?> entry) {
        e<K, V> a10;
        Object key = entry.getKey();
        boolean z10 = false;
        if (key != null) {
            try {
                a10 = a(key, false);
            } catch (ClassCastException unused) {
            }
            if (a10 != null && Objects.equals(a10.f22488p, entry.getValue())) {
                z10 = true;
            }
            if (z10) {
                return null;
            }
            return a10;
        }
        a10 = null;
        if (a10 != null) {
            z10 = true;
        }
        if (z10) {
        }
    }

    public final void e(e<K, V> eVar, boolean z10) {
        int i10;
        int i11;
        int i12;
        int i13;
        while (eVar != null) {
            e<K, V> eVar2 = eVar.f22482b;
            e<K, V> eVar3 = eVar.f22483c;
            int i14 = 0;
            if (eVar2 != null) {
                i10 = eVar2.f22489q;
            } else {
                i10 = 0;
            }
            if (eVar3 != null) {
                i11 = eVar3.f22489q;
            } else {
                i11 = 0;
            }
            int i15 = i10 - i11;
            if (i15 == -2) {
                e<K, V> eVar4 = eVar3.f22482b;
                e<K, V> eVar5 = eVar3.f22483c;
                if (eVar5 != null) {
                    i13 = eVar5.f22489q;
                } else {
                    i13 = 0;
                }
                if (eVar4 != null) {
                    i14 = eVar4.f22489q;
                }
                int i16 = i14 - i13;
                if (i16 != -1 && (i16 != 0 || z10)) {
                    j(eVar3);
                    h(eVar);
                } else {
                    h(eVar);
                }
                if (z10) {
                    return;
                }
            } else if (i15 == 2) {
                e<K, V> eVar6 = eVar2.f22482b;
                e<K, V> eVar7 = eVar2.f22483c;
                if (eVar7 != null) {
                    i12 = eVar7.f22489q;
                } else {
                    i12 = 0;
                }
                if (eVar6 != null) {
                    i14 = eVar6.f22489q;
                }
                int i17 = i14 - i12;
                if (i17 != 1 && (i17 != 0 || z10)) {
                    h(eVar2);
                    j(eVar);
                } else {
                    j(eVar);
                }
                if (z10) {
                    return;
                }
            } else if (i15 == 0) {
                eVar.f22489q = i10 + 1;
                if (z10) {
                    return;
                }
            } else {
                eVar.f22489q = Math.max(i10, i11) + 1;
                if (!z10) {
                    return;
                }
            }
            eVar = eVar.f22481a;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set<Map.Entry<K, V>> entrySet() {
        l<K, V>.b bVar = this.f22473i;
        if (bVar == null) {
            l<K, V>.b bVar2 = new b();
            this.f22473i = bVar2;
            return bVar2;
        }
        return bVar;
    }

    public final void f(e<K, V> eVar, boolean z10) {
        e<K, V> eVar2;
        e<K, V> eVar3;
        int i10;
        if (z10) {
            e<K, V> eVar4 = eVar.f22485e;
            eVar4.f22484d = eVar.f22484d;
            eVar.f22484d.f22485e = eVar4;
        }
        e<K, V> eVar5 = eVar.f22482b;
        e<K, V> eVar6 = eVar.f22483c;
        e<K, V> eVar7 = eVar.f22481a;
        int i11 = 0;
        if (eVar5 != null && eVar6 != null) {
            if (eVar5.f22489q > eVar6.f22489q) {
                e<K, V> eVar8 = eVar5.f22483c;
                while (true) {
                    e<K, V> eVar9 = eVar8;
                    eVar3 = eVar5;
                    eVar5 = eVar9;
                    if (eVar5 == null) {
                        break;
                    } else {
                        eVar8 = eVar5.f22483c;
                    }
                }
            } else {
                e<K, V> eVar10 = eVar6.f22482b;
                while (true) {
                    eVar2 = eVar6;
                    eVar6 = eVar10;
                    if (eVar6 == null) {
                        break;
                    } else {
                        eVar10 = eVar6.f22482b;
                    }
                }
                eVar3 = eVar2;
            }
            f(eVar3, false);
            e<K, V> eVar11 = eVar.f22482b;
            if (eVar11 != null) {
                i10 = eVar11.f22489q;
                eVar3.f22482b = eVar11;
                eVar11.f22481a = eVar3;
                eVar.f22482b = null;
            } else {
                i10 = 0;
            }
            e<K, V> eVar12 = eVar.f22483c;
            if (eVar12 != null) {
                i11 = eVar12.f22489q;
                eVar3.f22483c = eVar12;
                eVar12.f22481a = eVar3;
                eVar.f22483c = null;
            }
            eVar3.f22489q = Math.max(i10, i11) + 1;
            g(eVar, eVar3);
            return;
        }
        if (eVar5 != null) {
            g(eVar, eVar5);
            eVar.f22482b = null;
        } else if (eVar6 != null) {
            g(eVar, eVar6);
            eVar.f22483c = null;
        } else {
            g(eVar, null);
        }
        e(eVar7, false);
        this.f22470d--;
        this.f22471e++;
    }

    public final void g(e<K, V> eVar, e<K, V> eVar2) {
        e<K, V> eVar3 = eVar.f22481a;
        eVar.f22481a = null;
        if (eVar2 != null) {
            eVar2.f22481a = eVar3;
        }
        if (eVar3 != null) {
            if (eVar3.f22482b == eVar) {
                eVar3.f22482b = eVar2;
                return;
            } else {
                eVar3.f22483c = eVar2;
                return;
            }
        }
        this.f22469c = eVar2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x000c  */
    @Override // java.util.AbstractMap, java.util.Map
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final V get(Object obj) {
        e<K, V> eVar;
        if (obj != 0) {
            try {
                eVar = a(obj, false);
            } catch (ClassCastException unused) {
            }
            if (eVar != null) {
                return null;
            }
            return eVar.f22488p;
        }
        eVar = null;
        if (eVar != null) {
        }
    }

    public final void h(e<K, V> eVar) {
        int i10;
        int i11;
        e<K, V> eVar2 = eVar.f22482b;
        e<K, V> eVar3 = eVar.f22483c;
        e<K, V> eVar4 = eVar3.f22482b;
        e<K, V> eVar5 = eVar3.f22483c;
        eVar.f22483c = eVar4;
        if (eVar4 != null) {
            eVar4.f22481a = eVar;
        }
        g(eVar, eVar3);
        eVar3.f22482b = eVar;
        eVar.f22481a = eVar3;
        int i12 = 0;
        if (eVar2 != null) {
            i10 = eVar2.f22489q;
        } else {
            i10 = 0;
        }
        if (eVar4 != null) {
            i11 = eVar4.f22489q;
        } else {
            i11 = 0;
        }
        int max = Math.max(i10, i11) + 1;
        eVar.f22489q = max;
        if (eVar5 != null) {
            i12 = eVar5.f22489q;
        }
        eVar3.f22489q = Math.max(max, i12) + 1;
    }

    public final void j(e<K, V> eVar) {
        int i10;
        int i11;
        e<K, V> eVar2 = eVar.f22482b;
        e<K, V> eVar3 = eVar.f22483c;
        e<K, V> eVar4 = eVar2.f22482b;
        e<K, V> eVar5 = eVar2.f22483c;
        eVar.f22482b = eVar5;
        if (eVar5 != null) {
            eVar5.f22481a = eVar;
        }
        g(eVar, eVar2);
        eVar2.f22483c = eVar;
        eVar.f22481a = eVar2;
        int i12 = 0;
        if (eVar3 != null) {
            i10 = eVar3.f22489q;
        } else {
            i10 = 0;
        }
        if (eVar5 != null) {
            i11 = eVar5.f22489q;
        } else {
            i11 = 0;
        }
        int max = Math.max(i10, i11) + 1;
        eVar.f22489q = max;
        if (eVar4 != null) {
            i12 = eVar4.f22489q;
        }
        eVar2.f22489q = Math.max(max, i12) + 1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set<K> keySet() {
        l<K, V>.c cVar = this.f22474p;
        if (cVar == null) {
            l<K, V>.c cVar2 = new c();
            this.f22474p = cVar2;
            return cVar2;
        }
        return cVar;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final V put(K k10, V v4) {
        if (k10 != null) {
            if (v4 == null && !this.f22468b) {
                throw new NullPointerException("value == null");
            }
            e<K, V> a10 = a(k10, true);
            V v10 = a10.f22488p;
            a10.f22488p = v4;
            return v10;
        }
        throw new NullPointerException("key == null");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x000c  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0012  */
    @Override // java.util.AbstractMap, java.util.Map
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final V remove(Object obj) {
        e<K, V> eVar;
        if (obj != 0) {
            try {
                eVar = a(obj, false);
            } catch (ClassCastException unused) {
            }
            if (eVar != null) {
                f(eVar, true);
            }
            if (eVar != null) {
                return null;
            }
            return eVar.f22488p;
        }
        eVar = null;
        if (eVar != null) {
        }
        if (eVar != null) {
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.f22470d;
    }

    /* compiled from: LinkedTreeMap.java */
    /* loaded from: classes2.dex */
    public static final class e<K, V> implements Map.Entry<K, V> {

        /* renamed from: a, reason: collision with root package name */
        public e<K, V> f22481a;

        /* renamed from: b, reason: collision with root package name */
        public e<K, V> f22482b;

        /* renamed from: c, reason: collision with root package name */
        public e<K, V> f22483c;

        /* renamed from: d, reason: collision with root package name */
        public e<K, V> f22484d;

        /* renamed from: e, reason: collision with root package name */
        public e<K, V> f22485e;

        /* renamed from: f, reason: collision with root package name */
        public final K f22486f;

        /* renamed from: i, reason: collision with root package name */
        public final boolean f22487i;

        /* renamed from: p, reason: collision with root package name */
        public V f22488p;

        /* renamed from: q, reason: collision with root package name */
        public int f22489q;

        public e(boolean z10) {
            this.f22486f = null;
            this.f22487i = z10;
            this.f22485e = this;
            this.f22484d = this;
        }

        @Override // java.util.Map.Entry
        public final boolean equals(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            K k10 = this.f22486f;
            if (k10 == null) {
                if (entry.getKey() != null) {
                    return false;
                }
            } else if (!k10.equals(entry.getKey())) {
                return false;
            }
            V v4 = this.f22488p;
            if (v4 == null) {
                if (entry.getValue() != null) {
                    return false;
                }
            } else if (!v4.equals(entry.getValue())) {
                return false;
            }
            return true;
        }

        @Override // java.util.Map.Entry
        public final K getKey() {
            return this.f22486f;
        }

        @Override // java.util.Map.Entry
        public final V getValue() {
            return this.f22488p;
        }

        @Override // java.util.Map.Entry
        public final int hashCode() {
            int hashCode;
            int i10 = 0;
            K k10 = this.f22486f;
            if (k10 == null) {
                hashCode = 0;
            } else {
                hashCode = k10.hashCode();
            }
            V v4 = this.f22488p;
            if (v4 != null) {
                i10 = v4.hashCode();
            }
            return i10 ^ hashCode;
        }

        @Override // java.util.Map.Entry
        public final V setValue(V v4) {
            if (v4 == null && !this.f22487i) {
                throw new NullPointerException("value == null");
            }
            V v10 = this.f22488p;
            this.f22488p = v4;
            return v10;
        }

        public final String toString() {
            return this.f22486f + "=" + this.f22488p;
        }

        public e(boolean z10, e<K, V> eVar, K k10, e<K, V> eVar2, e<K, V> eVar3) {
            this.f22481a = eVar;
            this.f22486f = k10;
            this.f22487i = z10;
            this.f22489q = 1;
            this.f22484d = eVar2;
            this.f22485e = eVar3;
            eVar3.f22484d = this;
            eVar2.f22485e = this;
        }
    }

    public l() {
        this(true);
    }
}
