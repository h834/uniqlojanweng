package com.google.protobuf;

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
/* loaded from: classes2.dex */
public class f1<K extends Comparable<K>, V> extends AbstractMap<K, V> {

    /* renamed from: p, reason: collision with root package name */
    public static final /* synthetic */ int f10357p = 0;

    /* renamed from: a, reason: collision with root package name */
    public final int f10358a;

    /* renamed from: d, reason: collision with root package name */
    public boolean f10361d;

    /* renamed from: e, reason: collision with root package name */
    public volatile f1<K, V>.f f10362e;

    /* renamed from: i, reason: collision with root package name */
    public volatile f1<K, V>.b f10364i;

    /* renamed from: b, reason: collision with root package name */
    public List<f1<K, V>.d> f10359b = Collections.emptyList();

    /* renamed from: c, reason: collision with root package name */
    public Map<K, V> f10360c = Collections.emptyMap();

    /* renamed from: f, reason: collision with root package name */
    public Map<K, V> f10363f = Collections.emptyMap();

    /* compiled from: SmallSortedMap.java */
    /* loaded from: classes2.dex */
    public class a implements Iterator<Map.Entry<K, V>> {

        /* renamed from: a, reason: collision with root package name */
        public int f10365a;

        /* renamed from: b, reason: collision with root package name */
        public Iterator<Map.Entry<K, V>> f10366b;

        public a() {
            this.f10365a = f1.this.f10359b.size();
        }

        public final Iterator<Map.Entry<K, V>> a() {
            if (this.f10366b == null) {
                this.f10366b = f1.this.f10363f.entrySet().iterator();
            }
            return this.f10366b;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            int i10 = this.f10365a;
            if ((i10 > 0 && i10 <= f1.this.f10359b.size()) || a().hasNext()) {
                return true;
            }
            return false;
        }

        @Override // java.util.Iterator
        public final Object next() {
            if (a().hasNext()) {
                return a().next();
            }
            List<f1<K, V>.d> list = f1.this.f10359b;
            int i10 = this.f10365a - 1;
            this.f10365a = i10;
            return list.get(i10);
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException();
        }
    }

    /* compiled from: SmallSortedMap.java */
    /* loaded from: classes2.dex */
    public class b extends f1<K, V>.f {
        public b() {
            super();
        }

        @Override // com.google.protobuf.f1.f, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public final Iterator<Map.Entry<K, V>> iterator() {
            return new a();
        }
    }

    /* compiled from: SmallSortedMap.java */
    /* loaded from: classes2.dex */
    public static class c {

        /* renamed from: a, reason: collision with root package name */
        public static final a f10369a = new a();

        /* renamed from: b, reason: collision with root package name */
        public static final b f10370b = new b();

        /* compiled from: SmallSortedMap.java */
        /* loaded from: classes2.dex */
        public class a implements Iterator<Object> {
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
        /* loaded from: classes2.dex */
        public class b implements Iterable<Object> {
            @Override // java.lang.Iterable
            public final Iterator<Object> iterator() {
                return c.f10369a;
            }
        }
    }

    /* compiled from: SmallSortedMap.java */
    /* loaded from: classes2.dex */
    public class d implements Map.Entry<K, V>, Comparable<f1<K, V>.d> {

        /* renamed from: a, reason: collision with root package name */
        public final K f10371a;

        /* renamed from: b, reason: collision with root package name */
        public V f10372b;

        public d() {
            throw null;
        }

        public d(K k10, V v4) {
            this.f10371a = k10;
            this.f10372b = v4;
        }

        @Override // java.lang.Comparable
        public final int compareTo(Object obj) {
            return this.f10371a.compareTo(((d) obj).f10371a);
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
            K k10 = this.f10371a;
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
                V v4 = this.f10372b;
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
            return this.f10371a;
        }

        @Override // java.util.Map.Entry
        public final V getValue() {
            return this.f10372b;
        }

        @Override // java.util.Map.Entry
        public final int hashCode() {
            int hashCode;
            int i10 = 0;
            K k10 = this.f10371a;
            if (k10 == null) {
                hashCode = 0;
            } else {
                hashCode = k10.hashCode();
            }
            V v4 = this.f10372b;
            if (v4 != null) {
                i10 = v4.hashCode();
            }
            return i10 ^ hashCode;
        }

        @Override // java.util.Map.Entry
        public final V setValue(V v4) {
            int i10 = f1.f10357p;
            f1.this.d();
            V v10 = this.f10372b;
            this.f10372b = v4;
            return v10;
        }

        public final String toString() {
            return this.f10371a + "=" + this.f10372b;
        }
    }

    /* compiled from: SmallSortedMap.java */
    /* loaded from: classes2.dex */
    public class e implements Iterator<Map.Entry<K, V>> {

        /* renamed from: a, reason: collision with root package name */
        public int f10374a = -1;

        /* renamed from: b, reason: collision with root package name */
        public boolean f10375b;

        /* renamed from: c, reason: collision with root package name */
        public Iterator<Map.Entry<K, V>> f10376c;

        public e() {
        }

        public final Iterator<Map.Entry<K, V>> a() {
            if (this.f10376c == null) {
                this.f10376c = f1.this.f10360c.entrySet().iterator();
            }
            return this.f10376c;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            int i10 = this.f10374a + 1;
            f1 f1Var = f1.this;
            if (i10 < f1Var.f10359b.size()) {
                return true;
            }
            if (!f1Var.f10360c.isEmpty() && a().hasNext()) {
                return true;
            }
            return false;
        }

        @Override // java.util.Iterator
        public final Object next() {
            this.f10375b = true;
            int i10 = this.f10374a + 1;
            this.f10374a = i10;
            f1 f1Var = f1.this;
            if (i10 < f1Var.f10359b.size()) {
                return f1Var.f10359b.get(this.f10374a);
            }
            return a().next();
        }

        @Override // java.util.Iterator
        public final void remove() {
            if (this.f10375b) {
                this.f10375b = false;
                int i10 = f1.f10357p;
                f1 f1Var = f1.this;
                f1Var.d();
                if (this.f10374a < f1Var.f10359b.size()) {
                    int i11 = this.f10374a;
                    this.f10374a = i11 - 1;
                    f1Var.l(i11);
                    return;
                }
                a().remove();
                return;
            }
            throw new IllegalStateException("remove() was called before next()");
        }
    }

    /* compiled from: SmallSortedMap.java */
    /* loaded from: classes2.dex */
    public class f extends AbstractSet<Map.Entry<K, V>> {
        public f() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean add(Object obj) {
            Map.Entry entry = (Map.Entry) obj;
            if (!contains(entry)) {
                f1.this.put((Comparable) entry.getKey(), entry.getValue());
                return true;
            }
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final void clear() {
            f1.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean contains(Object obj) {
            Map.Entry entry = (Map.Entry) obj;
            Object obj2 = f1.this.get(entry.getKey());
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
                f1.this.remove(entry.getKey());
                return true;
            }
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final int size() {
            return f1.this.size();
        }
    }

    public f1(int i10) {
        this.f10358a = i10;
    }

    public final int a(K k10) {
        int size = this.f10359b.size() - 1;
        if (size >= 0) {
            int compareTo = k10.compareTo(this.f10359b.get(size).f10371a);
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
            int compareTo2 = k10.compareTo(this.f10359b.get(i11).f10371a);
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
        if (!this.f10359b.isEmpty()) {
            this.f10359b.clear();
        }
        if (!this.f10360c.isEmpty()) {
            this.f10360c.clear();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        if (a(comparable) < 0 && !this.f10360c.containsKey(comparable)) {
            return false;
        }
        return true;
    }

    public final void d() {
        if (!this.f10361d) {
        } else {
            throw new UnsupportedOperationException();
        }
    }

    public final Map.Entry<K, V> e(int i10) {
        return this.f10359b.get(i10);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set<Map.Entry<K, V>> entrySet() {
        if (this.f10362e == null) {
            this.f10362e = new f();
        }
        return this.f10362e;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f1)) {
            return super.equals(obj);
        }
        f1 f1Var = (f1) obj;
        int size = size();
        if (size != f1Var.size()) {
            return false;
        }
        int f10 = f();
        if (f10 != f1Var.f()) {
            return entrySet().equals(f1Var.entrySet());
        }
        for (int i10 = 0; i10 < f10; i10++) {
            if (!e(i10).equals(f1Var.e(i10))) {
                return false;
            }
        }
        if (f10 == size) {
            return true;
        }
        return this.f10360c.equals(f1Var.f10360c);
    }

    public final int f() {
        return this.f10359b.size();
    }

    public final Iterable<Map.Entry<K, V>> g() {
        if (this.f10360c.isEmpty()) {
            return c.f10370b;
        }
        return this.f10360c.entrySet();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractMap, java.util.Map
    public final V get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int a10 = a(comparable);
        if (a10 >= 0) {
            return this.f10359b.get(a10).f10372b;
        }
        return this.f10360c.get(comparable);
    }

    public final SortedMap<K, V> h() {
        d();
        if (this.f10360c.isEmpty() && !(this.f10360c instanceof TreeMap)) {
            TreeMap treeMap = new TreeMap();
            this.f10360c = treeMap;
            this.f10363f = treeMap.descendingMap();
        }
        return (SortedMap) this.f10360c;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        int f10 = f();
        int i10 = 0;
        for (int i11 = 0; i11 < f10; i11++) {
            i10 += this.f10359b.get(i11).hashCode();
        }
        if (this.f10360c.size() > 0) {
            return i10 + this.f10360c.hashCode();
        }
        return i10;
    }

    public void j() {
        Map<K, V> unmodifiableMap;
        Map<K, V> unmodifiableMap2;
        if (!this.f10361d) {
            if (this.f10360c.isEmpty()) {
                unmodifiableMap = Collections.emptyMap();
            } else {
                unmodifiableMap = Collections.unmodifiableMap(this.f10360c);
            }
            this.f10360c = unmodifiableMap;
            if (this.f10363f.isEmpty()) {
                unmodifiableMap2 = Collections.emptyMap();
            } else {
                unmodifiableMap2 = Collections.unmodifiableMap(this.f10363f);
            }
            this.f10363f = unmodifiableMap2;
            this.f10361d = true;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public final V put(K k10, V v4) {
        d();
        int a10 = a(k10);
        if (a10 >= 0) {
            return this.f10359b.get(a10).setValue(v4);
        }
        d();
        boolean isEmpty = this.f10359b.isEmpty();
        int i10 = this.f10358a;
        if (isEmpty && !(this.f10359b instanceof ArrayList)) {
            this.f10359b = new ArrayList(i10);
        }
        int i11 = -(a10 + 1);
        if (i11 >= i10) {
            return h().put(k10, v4);
        }
        if (this.f10359b.size() == i10) {
            f1<K, V>.d remove = this.f10359b.remove(i10 - 1);
            h().put(remove.f10371a, remove.f10372b);
        }
        this.f10359b.add(i11, new d(k10, v4));
        return null;
    }

    public final V l(int i10) {
        d();
        V v4 = this.f10359b.remove(i10).f10372b;
        if (!this.f10360c.isEmpty()) {
            Iterator<Map.Entry<K, V>> it = h().entrySet().iterator();
            List<f1<K, V>.d> list = this.f10359b;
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
        if (this.f10360c.isEmpty()) {
            return null;
        }
        return this.f10360c.remove(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.f10360c.size() + this.f10359b.size();
    }
}
