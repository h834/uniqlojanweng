package androidx.datastore.preferences.protobuf;

import java.lang.Comparable;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

/* compiled from: SmallSortedMap.java */
/* loaded from: classes.dex */
public class g1<K extends Comparable<K>, V> extends AbstractMap<K, V> {

    /* renamed from: p, reason: collision with root package name */
    public static final /* synthetic */ int f3111p = 0;

    /* renamed from: a, reason: collision with root package name */
    public final int f3112a;

    /* renamed from: d, reason: collision with root package name */
    public boolean f3115d;

    /* renamed from: e, reason: collision with root package name */
    public volatile g1<K, V>.f f3116e;

    /* renamed from: i, reason: collision with root package name */
    public volatile g1<K, V>.b f3118i;

    /* renamed from: b, reason: collision with root package name */
    public List<g1<K, V>.d> f3113b = Collections.emptyList();

    /* renamed from: c, reason: collision with root package name */
    public Map<K, V> f3114c = Collections.emptyMap();

    /* renamed from: f, reason: collision with root package name */
    public Map<K, V> f3117f = Collections.emptyMap();

    /* compiled from: SmallSortedMap.java */
    /* loaded from: classes.dex */
    public class a implements Iterator<Map.Entry<K, V>> {

        /* renamed from: a, reason: collision with root package name */
        public int f3119a;

        /* renamed from: b, reason: collision with root package name */
        public Iterator<Map.Entry<K, V>> f3120b;

        public a() {
            this.f3119a = g1.this.f3113b.size();
        }

        public final Iterator<Map.Entry<K, V>> a() {
            if (this.f3120b == null) {
                this.f3120b = g1.this.f3117f.entrySet().iterator();
            }
            return this.f3120b;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            int i10 = this.f3119a;
            if ((i10 > 0 && i10 <= g1.this.f3113b.size()) || a().hasNext()) {
                return true;
            }
            return false;
        }

        @Override // java.util.Iterator
        public final Object next() {
            if (a().hasNext()) {
                return a().next();
            }
            List<g1<K, V>.d> list = g1.this.f3113b;
            int i10 = this.f3119a - 1;
            this.f3119a = i10;
            return list.get(i10);
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException();
        }
    }

    /* compiled from: SmallSortedMap.java */
    /* loaded from: classes.dex */
    public class b extends g1<K, V>.f {
        public b() {
            super();
        }

        @Override // androidx.datastore.preferences.protobuf.g1.f, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public final Iterator<Map.Entry<K, V>> iterator() {
            return new a();
        }
    }

    /* compiled from: SmallSortedMap.java */
    /* loaded from: classes.dex */
    public static class c {

        /* renamed from: a, reason: collision with root package name */
        public static final a f3123a = new a();

        /* renamed from: b, reason: collision with root package name */
        public static final b f3124b = new b();

        /* compiled from: SmallSortedMap.java */
        /* loaded from: classes.dex */
        public static class a implements Iterator<Object> {
            @Override // java.util.Iterator
            public final boolean hasNext() {
                return false;
            }

            @Override // java.util.Iterator
            public final Object next() {
                throw new NoSuchElementException();
            }

            @Override // java.util.Iterator
            public final void remove() {
                throw new UnsupportedOperationException();
            }
        }

        /* compiled from: SmallSortedMap.java */
        /* loaded from: classes.dex */
        public static class b implements Iterable<Object> {
            @Override // java.lang.Iterable
            public final Iterator<Object> iterator() {
                return c.f3123a;
            }
        }
    }

    /* compiled from: SmallSortedMap.java */
    /* loaded from: classes.dex */
    public class d implements Map.Entry<K, V>, Comparable<g1<K, V>.d> {

        /* renamed from: a, reason: collision with root package name */
        public final K f3125a;

        /* renamed from: b, reason: collision with root package name */
        public V f3126b;

        public d() {
            throw null;
        }

        public d(K k10, V v4) {
            this.f3125a = k10;
            this.f3126b = v4;
        }

        @Override // java.lang.Comparable
        public final int compareTo(Object obj) {
            return this.f3125a.compareTo(((d) obj).f3125a);
        }

        @Override // java.util.Map.Entry
        public final boolean equals(Object obj) {
            boolean equals;
            boolean equals2;
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            K k10 = this.f3125a;
            if (k10 == null) {
                if (key == null) {
                    equals = true;
                } else {
                    equals = false;
                }
            } else {
                equals = k10.equals(key);
            }
            if (equals) {
                V v4 = this.f3126b;
                Object value = entry.getValue();
                if (v4 == null) {
                    if (value == null) {
                        equals2 = true;
                    } else {
                        equals2 = false;
                    }
                } else {
                    equals2 = v4.equals(value);
                }
                if (equals2) {
                    return true;
                }
            }
            return false;
        }

        @Override // java.util.Map.Entry
        public final Object getKey() {
            return this.f3125a;
        }

        @Override // java.util.Map.Entry
        public final V getValue() {
            return this.f3126b;
        }

        @Override // java.util.Map.Entry
        public final int hashCode() {
            int hashCode;
            int i10 = 0;
            K k10 = this.f3125a;
            if (k10 == null) {
                hashCode = 0;
            } else {
                hashCode = k10.hashCode();
            }
            V v4 = this.f3126b;
            if (v4 != null) {
                i10 = v4.hashCode();
            }
            return i10 ^ hashCode;
        }

        @Override // java.util.Map.Entry
        public final V setValue(V v4) {
            int i10 = g1.f3111p;
            g1.this.d();
            V v10 = this.f3126b;
            this.f3126b = v4;
            return v10;
        }

        public final String toString() {
            return this.f3125a + "=" + this.f3126b;
        }
    }

    /* compiled from: SmallSortedMap.java */
    /* loaded from: classes.dex */
    public class e implements Iterator<Map.Entry<K, V>> {

        /* renamed from: a, reason: collision with root package name */
        public int f3128a = -1;

        /* renamed from: b, reason: collision with root package name */
        public boolean f3129b;

        /* renamed from: c, reason: collision with root package name */
        public Iterator<Map.Entry<K, V>> f3130c;

        public e() {
        }

        public final Iterator<Map.Entry<K, V>> a() {
            if (this.f3130c == null) {
                this.f3130c = g1.this.f3114c.entrySet().iterator();
            }
            return this.f3130c;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            int i10 = this.f3128a + 1;
            g1 g1Var = g1.this;
            if (i10 < g1Var.f3113b.size()) {
                return true;
            }
            if (!g1Var.f3114c.isEmpty() && a().hasNext()) {
                return true;
            }
            return false;
        }

        @Override // java.util.Iterator
        public final Object next() {
            this.f3129b = true;
            int i10 = this.f3128a + 1;
            this.f3128a = i10;
            g1 g1Var = g1.this;
            if (i10 < g1Var.f3113b.size()) {
                return g1Var.f3113b.get(this.f3128a);
            }
            return a().next();
        }

        @Override // java.util.Iterator
        public final void remove() {
            if (this.f3129b) {
                this.f3129b = false;
                int i10 = g1.f3111p;
                g1 g1Var = g1.this;
                g1Var.d();
                if (this.f3128a < g1Var.f3113b.size()) {
                    int i11 = this.f3128a;
                    this.f3128a = i11 - 1;
                    g1Var.l(i11);
                    return;
                }
                a().remove();
                return;
            }
            throw new IllegalStateException("remove() was called before next()");
        }
    }

    /* compiled from: SmallSortedMap.java */
    /* loaded from: classes.dex */
    public class f extends AbstractSet<Map.Entry<K, V>> {
        public f() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean add(Object obj) {
            Map.Entry entry = (Map.Entry) obj;
            if (!contains(entry)) {
                g1.this.put((Comparable) entry.getKey(), entry.getValue());
                return true;
            }
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final void clear() {
            g1.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean contains(Object obj) {
            Map.Entry entry = (Map.Entry) obj;
            Object obj2 = g1.this.get(entry.getKey());
            Object value = entry.getValue();
            if (obj2 != value && (obj2 == null || !obj2.equals(value))) {
                return false;
            }
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return new e();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean remove(Object obj) {
            Map.Entry entry = (Map.Entry) obj;
            if (contains(entry)) {
                g1.this.remove(entry.getKey());
                return true;
            }
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final int size() {
            return g1.this.size();
        }
    }

    public g1(int i10) {
        this.f3112a = i10;
    }

    public final int a(K k10) {
        int size = this.f3113b.size() - 1;
        if (size >= 0) {
            int compareTo = k10.compareTo(this.f3113b.get(size).f3125a);
            if (compareTo > 0) {
                return -(size + 2);
            }
            if (compareTo == 0) {
                return size;
            }
        }
        int i10 = 0;
        while (i10 <= size) {
            int i11 = (i10 + size) / 2;
            int compareTo2 = k10.compareTo(this.f3113b.get(i11).f3125a);
            if (compareTo2 < 0) {
                size = i11 - 1;
            } else if (compareTo2 > 0) {
                i10 = i11 + 1;
            } else {
                return i11;
            }
        }
        return -(i10 + 1);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        d();
        if (!this.f3113b.isEmpty()) {
            this.f3113b.clear();
        }
        if (!this.f3114c.isEmpty()) {
            this.f3114c.clear();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        if (a(comparable) < 0 && !this.f3114c.containsKey(comparable)) {
            return false;
        }
        return true;
    }

    public final void d() {
        if (!this.f3115d) {
        } else {
            throw new UnsupportedOperationException();
        }
    }

    public final Map.Entry<K, V> e(int i10) {
        return this.f3113b.get(i10);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set<Map.Entry<K, V>> entrySet() {
        if (this.f3116e == null) {
            this.f3116e = new f();
        }
        return this.f3116e;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g1)) {
            return super.equals(obj);
        }
        g1 g1Var = (g1) obj;
        int size = size();
        if (size != g1Var.size()) {
            return false;
        }
        int f10 = f();
        if (f10 != g1Var.f()) {
            return entrySet().equals(g1Var.entrySet());
        }
        for (int i10 = 0; i10 < f10; i10++) {
            if (!e(i10).equals(g1Var.e(i10))) {
                return false;
            }
        }
        if (f10 == size) {
            return true;
        }
        return this.f3114c.equals(g1Var.f3114c);
    }

    public final int f() {
        return this.f3113b.size();
    }

    public final Iterable<Map.Entry<K, V>> g() {
        if (this.f3114c.isEmpty()) {
            return c.f3124b;
        }
        return this.f3114c.entrySet();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractMap, java.util.Map
    public final V get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int a10 = a(comparable);
        if (a10 >= 0) {
            return this.f3113b.get(a10).f3126b;
        }
        return this.f3114c.get(comparable);
    }

    public final SortedMap<K, V> h() {
        d();
        if (this.f3114c.isEmpty() && !(this.f3114c instanceof TreeMap)) {
            TreeMap treeMap = new TreeMap();
            this.f3114c = treeMap;
            this.f3117f = treeMap.descendingMap();
        }
        return (SortedMap) this.f3114c;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        int f10 = f();
        int i10 = 0;
        for (int i11 = 0; i11 < f10; i11++) {
            i10 += this.f3113b.get(i11).hashCode();
        }
        if (this.f3114c.size() > 0) {
            return i10 + this.f3114c.hashCode();
        }
        return i10;
    }

    public void j() {
        Map<K, V> unmodifiableMap;
        Map<K, V> unmodifiableMap2;
        if (!this.f3115d) {
            if (this.f3114c.isEmpty()) {
                unmodifiableMap = Collections.emptyMap();
            } else {
                unmodifiableMap = Collections.unmodifiableMap(this.f3114c);
            }
            this.f3114c = unmodifiableMap;
            if (this.f3117f.isEmpty()) {
                unmodifiableMap2 = Collections.emptyMap();
            } else {
                unmodifiableMap2 = Collections.unmodifiableMap(this.f3117f);
            }
            this.f3117f = unmodifiableMap2;
            this.f3115d = true;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public final V put(K k10, V v4) {
        d();
        int a10 = a(k10);
        if (a10 >= 0) {
            return this.f3113b.get(a10).setValue(v4);
        }
        d();
        boolean isEmpty = this.f3113b.isEmpty();
        int i10 = this.f3112a;
        if (isEmpty && !(this.f3113b instanceof ArrayList)) {
            this.f3113b = new ArrayList(i10);
        }
        int i11 = -(a10 + 1);
        if (i11 >= i10) {
            return h().put(k10, v4);
        }
        if (this.f3113b.size() == i10) {
            g1<K, V>.d remove = this.f3113b.remove(i10 - 1);
            h().put(remove.f3125a, remove.f3126b);
        }
        this.f3113b.add(i11, new d(k10, v4));
        return null;
    }

    public final V l(int i10) {
        d();
        V v4 = this.f3113b.remove(i10).f3126b;
        if (!this.f3114c.isEmpty()) {
            Iterator<Map.Entry<K, V>> it = h().entrySet().iterator();
            List<g1<K, V>.d> list = this.f3113b;
            Map.Entry<K, V> next = it.next();
            list.add(new d(next.getKey(), next.getValue()));
            it.remove();
        }
        return v4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractMap, java.util.Map
    public final V remove(Object obj) {
        d();
        Comparable comparable = (Comparable) obj;
        int a10 = a(comparable);
        if (a10 >= 0) {
            return (V) l(a10);
        }
        if (this.f3114c.isEmpty()) {
            return null;
        }
        return this.f3114c.remove(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.f3114c.size() + this.f3113b.size();
    }
}
