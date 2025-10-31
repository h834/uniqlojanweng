package xd;

import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.NavigableMap;
import java.util.NavigableSet;
import java.util.Objects;
import java.util.RandomAccess;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;
import xd.b0;
import xd.f;
import xd.g0;

/* compiled from: AbstractMapBasedMultimap.java */
/* loaded from: classes2.dex */
public abstract class d<K, V> extends xd.f<K, V> implements Serializable {

    /* renamed from: d, reason: collision with root package name */
    public final transient Map<K, Collection<V>> f35342d;

    /* renamed from: e, reason: collision with root package name */
    public transient int f35343e;

    /* compiled from: AbstractMapBasedMultimap.java */
    /* loaded from: classes2.dex */
    public class b extends g0.d<K, Collection<V>> {

        /* renamed from: c, reason: collision with root package name */
        public final transient Map<K, Collection<V>> f35344c;

        /* compiled from: AbstractMapBasedMultimap.java */
        /* loaded from: classes2.dex */
        public class a extends g0.a<K, Collection<V>> {
            public a() {
            }

            @Override // xd.g0.a, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public final boolean contains(Object obj) {
                Set<Map.Entry<K, Collection<V>>> entrySet = b.this.f35344c.entrySet();
                entrySet.getClass();
                try {
                    return entrySet.contains(obj);
                } catch (ClassCastException | NullPointerException unused) {
                    return false;
                }
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public final Iterator<Map.Entry<K, Collection<V>>> iterator() {
                return new C0514b();
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public final boolean remove(Object obj) {
                Collection<V> collection;
                if (!contains(obj)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                Objects.requireNonNull(entry);
                d dVar = d.this;
                Object key = entry.getKey();
                Map<K, Collection<V>> map = dVar.f35342d;
                map.getClass();
                try {
                    collection = map.remove(key);
                } catch (ClassCastException | NullPointerException unused) {
                    collection = null;
                }
                Collection<V> collection2 = collection;
                if (collection2 != null) {
                    int size = collection2.size();
                    collection2.clear();
                    dVar.f35343e -= size;
                    return true;
                }
                return true;
            }
        }

        /* compiled from: AbstractMapBasedMultimap.java */
        /* renamed from: xd.d$b$b, reason: collision with other inner class name */
        /* loaded from: classes2.dex */
        public class C0514b implements Iterator<Map.Entry<K, Collection<V>>> {

            /* renamed from: a, reason: collision with root package name */
            public final Iterator<Map.Entry<K, Collection<V>>> f35347a;

            /* renamed from: b, reason: collision with root package name */
            public Collection<V> f35348b;

            public C0514b() {
                this.f35347a = b.this.f35344c.entrySet().iterator();
            }

            @Override // java.util.Iterator
            public final boolean hasNext() {
                return this.f35347a.hasNext();
            }

            @Override // java.util.Iterator
            public final Object next() {
                Map.Entry<K, Collection<V>> next = this.f35347a.next();
                this.f35348b = next.getValue();
                return b.this.a(next);
            }

            @Override // java.util.Iterator
            public final void remove() {
                boolean z10;
                if (this.f35348b != null) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                aj.t.D("no calls to next() since the last call to remove()", z10);
                this.f35347a.remove();
                d.this.f35343e -= this.f35348b.size();
                this.f35348b.clear();
                this.f35348b = null;
            }
        }

        public b(Map<K, Collection<V>> map) {
            this.f35344c = map;
        }

        public final s a(Map.Entry entry) {
            Object kVar;
            Object key = entry.getKey();
            Collection collection = (Collection) entry.getValue();
            xd.c cVar = (xd.c) d.this;
            cVar.getClass();
            List list = (List) collection;
            if (list instanceof RandomAccess) {
                kVar = new g(cVar, key, list, null);
            } else {
                kVar = new k(key, list, null);
            }
            return new s(key, kVar);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public final void clear() {
            d dVar = d.this;
            if (this.f35344c == dVar.f35342d) {
                dVar.clear();
                return;
            }
            C0514b c0514b = new C0514b();
            while (c0514b.hasNext()) {
                c0514b.next();
                c0514b.remove();
            }
        }

        @Override // java.util.AbstractMap, java.util.Map
        public final boolean containsKey(Object obj) {
            Map<K, Collection<V>> map = this.f35344c;
            map.getClass();
            try {
                return map.containsKey(obj);
            } catch (ClassCastException | NullPointerException unused) {
                return false;
            }
        }

        @Override // java.util.AbstractMap, java.util.Map
        public final boolean equals(Object obj) {
            if (this != obj && !this.f35344c.equals(obj)) {
                return false;
            }
            return true;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public final Object get(Object obj) {
            Collection<V> collection;
            Object kVar;
            Map<K, Collection<V>> map = this.f35344c;
            map.getClass();
            try {
                collection = map.get(obj);
            } catch (ClassCastException | NullPointerException unused) {
                collection = null;
            }
            Collection<V> collection2 = collection;
            if (collection2 == null) {
                return null;
            }
            xd.c cVar = (xd.c) d.this;
            cVar.getClass();
            List list = (List) collection2;
            if (list instanceof RandomAccess) {
                kVar = new g(cVar, obj, list, null);
            } else {
                kVar = new k(obj, list, null);
            }
            return kVar;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public final int hashCode() {
            return this.f35344c.hashCode();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Set<K> keySet() {
            d dVar = d.this;
            Set<K> set = dVar.f35427a;
            if (set == null) {
                Set<K> d5 = dVar.d();
                dVar.f35427a = d5;
                return d5;
            }
            return set;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public final Object remove(Object obj) {
            Collection<V> remove = this.f35344c.remove(obj);
            if (remove == null) {
                return null;
            }
            d dVar = d.this;
            List<V> list = ((j0) dVar).f35440f.get();
            list.addAll(remove);
            dVar.f35343e -= remove.size();
            remove.clear();
            return list;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public final int size() {
            return this.f35344c.size();
        }

        @Override // java.util.AbstractMap
        public final String toString() {
            return this.f35344c.toString();
        }
    }

    /* compiled from: AbstractMapBasedMultimap.java */
    /* loaded from: classes2.dex */
    public abstract class c<T> implements Iterator<T> {

        /* renamed from: a, reason: collision with root package name */
        public final Iterator<Map.Entry<K, Collection<V>>> f35350a;

        /* renamed from: b, reason: collision with root package name */
        public K f35351b = null;

        /* renamed from: c, reason: collision with root package name */
        public Collection<V> f35352c = null;

        /* renamed from: d, reason: collision with root package name */
        public Iterator<V> f35353d = b0.b.INSTANCE;

        public c() {
            this.f35350a = d.this.f35342d.entrySet().iterator();
        }

        public abstract T a(K k10, V v4);

        @Override // java.util.Iterator
        public final boolean hasNext() {
            if (!this.f35350a.hasNext() && !this.f35353d.hasNext()) {
                return false;
            }
            return true;
        }

        @Override // java.util.Iterator
        public final T next() {
            if (!this.f35353d.hasNext()) {
                Map.Entry<K, Collection<V>> next = this.f35350a.next();
                this.f35351b = next.getKey();
                Collection<V> value = next.getValue();
                this.f35352c = value;
                this.f35353d = value.iterator();
            }
            return a(this.f35351b, this.f35353d.next());
        }

        @Override // java.util.Iterator
        public final void remove() {
            this.f35353d.remove();
            Collection<V> collection = this.f35352c;
            Objects.requireNonNull(collection);
            if (collection.isEmpty()) {
                this.f35350a.remove();
            }
            d dVar = d.this;
            dVar.f35343e--;
        }
    }

    /* compiled from: AbstractMapBasedMultimap.java */
    /* renamed from: xd.d$d, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public class C0515d extends g0.b<K, Collection<V>> {

        /* compiled from: AbstractMapBasedMultimap.java */
        /* renamed from: xd.d$d$a */
        /* loaded from: classes2.dex */
        public class a implements Iterator<K> {

            /* renamed from: a, reason: collision with root package name */
            public Map.Entry<K, Collection<V>> f35356a;

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ Iterator f35357b;

            public a(Iterator it) {
                this.f35357b = it;
            }

            @Override // java.util.Iterator
            public final boolean hasNext() {
                return this.f35357b.hasNext();
            }

            @Override // java.util.Iterator
            public final K next() {
                Map.Entry<K, Collection<V>> entry = (Map.Entry) this.f35357b.next();
                this.f35356a = entry;
                return entry.getKey();
            }

            @Override // java.util.Iterator
            public final void remove() {
                boolean z10;
                if (this.f35356a != null) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                aj.t.D("no calls to next() since the last call to remove()", z10);
                Collection<V> value = this.f35356a.getValue();
                this.f35357b.remove();
                d.this.f35343e -= value.size();
                value.clear();
                this.f35356a = null;
            }
        }

        public C0515d(Map<K, Collection<V>> map) {
            super(map);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final void clear() {
            Iterator<K> it = iterator();
            while (true) {
                a aVar = (a) it;
                if (aVar.hasNext()) {
                    aVar.next();
                    aVar.remove();
                } else {
                    return;
                }
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean containsAll(Collection<?> collection) {
            return this.f35431a.keySet().containsAll(collection);
        }

        @Override // java.util.AbstractSet, java.util.Collection, java.util.Set
        public final boolean equals(Object obj) {
            if (this != obj && !this.f35431a.keySet().equals(obj)) {
                return false;
            }
            return true;
        }

        @Override // java.util.AbstractSet, java.util.Collection, java.util.Set
        public final int hashCode() {
            return this.f35431a.keySet().hashCode();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public final Iterator<K> iterator() {
            return new a(this.f35431a.entrySet().iterator());
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean remove(Object obj) {
            int i10;
            Collection collection = (Collection) this.f35431a.remove(obj);
            if (collection != null) {
                i10 = collection.size();
                collection.clear();
                d.this.f35343e -= i10;
            } else {
                i10 = 0;
            }
            if (i10 <= 0) {
                return false;
            }
            return true;
        }
    }

    /* compiled from: AbstractMapBasedMultimap.java */
    /* loaded from: classes2.dex */
    public class e extends d<K, V>.h implements NavigableMap<K, Collection<V>> {
        public e(NavigableMap<K, Collection<V>> navigableMap) {
            super(navigableMap);
        }

        @Override // java.util.NavigableMap
        public final Map.Entry<K, Collection<V>> ceilingEntry(K k10) {
            Map.Entry<K, Collection<V>> ceilingEntry = f().ceilingEntry(k10);
            if (ceilingEntry == null) {
                return null;
            }
            return a(ceilingEntry);
        }

        @Override // java.util.NavigableMap
        public final K ceilingKey(K k10) {
            return f().ceilingKey(k10);
        }

        @Override // xd.d.h
        public final SortedSet d() {
            return new f(f());
        }

        @Override // java.util.NavigableMap
        public final NavigableSet<K> descendingKeySet() {
            return ((e) descendingMap()).navigableKeySet();
        }

        @Override // java.util.NavigableMap
        public final NavigableMap<K, Collection<V>> descendingMap() {
            return new e(f().descendingMap());
        }

        @Override // xd.d.h
        /* renamed from: e */
        public final SortedSet keySet() {
            return (NavigableSet) super.keySet();
        }

        @Override // java.util.NavigableMap
        public final Map.Entry<K, Collection<V>> firstEntry() {
            Map.Entry<K, Collection<V>> firstEntry = f().firstEntry();
            if (firstEntry == null) {
                return null;
            }
            return a(firstEntry);
        }

        @Override // java.util.NavigableMap
        public final Map.Entry<K, Collection<V>> floorEntry(K k10) {
            Map.Entry<K, Collection<V>> floorEntry = f().floorEntry(k10);
            if (floorEntry == null) {
                return null;
            }
            return a(floorEntry);
        }

        @Override // java.util.NavigableMap
        public final K floorKey(K k10) {
            return f().floorKey(k10);
        }

        public final s g(Iterator it) {
            if (!it.hasNext()) {
                return null;
            }
            Map.Entry entry = (Map.Entry) it.next();
            List<V> list = ((j0) d.this).f35440f.get();
            list.addAll((Collection) entry.getValue());
            it.remove();
            return new s(entry.getKey(), Collections.unmodifiableList(list));
        }

        @Override // xd.d.h
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public final NavigableMap<K, Collection<V>> f() {
            return (NavigableMap) ((SortedMap) this.f35344c);
        }

        @Override // xd.d.h, java.util.SortedMap, java.util.NavigableMap
        public final SortedMap headMap(Object obj) {
            return headMap(obj, false);
        }

        @Override // java.util.NavigableMap
        public final Map.Entry<K, Collection<V>> higherEntry(K k10) {
            Map.Entry<K, Collection<V>> higherEntry = f().higherEntry(k10);
            if (higherEntry == null) {
                return null;
            }
            return a(higherEntry);
        }

        @Override // java.util.NavigableMap
        public final K higherKey(K k10) {
            return f().higherKey(k10);
        }

        @Override // xd.d.h, xd.d.b, java.util.AbstractMap, java.util.Map
        public final Set keySet() {
            return (NavigableSet) super.keySet();
        }

        @Override // java.util.NavigableMap
        public final Map.Entry<K, Collection<V>> lastEntry() {
            Map.Entry<K, Collection<V>> lastEntry = f().lastEntry();
            if (lastEntry == null) {
                return null;
            }
            return a(lastEntry);
        }

        @Override // java.util.NavigableMap
        public final Map.Entry<K, Collection<V>> lowerEntry(K k10) {
            Map.Entry<K, Collection<V>> lowerEntry = f().lowerEntry(k10);
            if (lowerEntry == null) {
                return null;
            }
            return a(lowerEntry);
        }

        @Override // java.util.NavigableMap
        public final K lowerKey(K k10) {
            return f().lowerKey(k10);
        }

        @Override // java.util.NavigableMap
        public final NavigableSet<K> navigableKeySet() {
            return (NavigableSet) super.keySet();
        }

        @Override // java.util.NavigableMap
        public final Map.Entry<K, Collection<V>> pollFirstEntry() {
            return g(((b.a) entrySet()).iterator());
        }

        @Override // java.util.NavigableMap
        public final Map.Entry<K, Collection<V>> pollLastEntry() {
            return g(((b.a) ((g0.d) descendingMap()).entrySet()).iterator());
        }

        @Override // xd.d.h, java.util.SortedMap, java.util.NavigableMap
        public final SortedMap subMap(Object obj, Object obj2) {
            return subMap(obj, true, obj2, false);
        }

        @Override // xd.d.h, java.util.SortedMap, java.util.NavigableMap
        public final SortedMap tailMap(Object obj) {
            return tailMap(obj, true);
        }

        @Override // java.util.NavigableMap
        public final NavigableMap<K, Collection<V>> headMap(K k10, boolean z10) {
            return new e(f().headMap(k10, z10));
        }

        @Override // java.util.NavigableMap
        public final NavigableMap<K, Collection<V>> subMap(K k10, boolean z10, K k11, boolean z11) {
            return new e(f().subMap(k10, z10, k11, z11));
        }

        @Override // java.util.NavigableMap
        public final NavigableMap<K, Collection<V>> tailMap(K k10, boolean z10) {
            return new e(f().tailMap(k10, z10));
        }
    }

    /* compiled from: AbstractMapBasedMultimap.java */
    /* loaded from: classes2.dex */
    public class f extends d<K, V>.i implements NavigableSet<K> {
        public f(NavigableMap<K, Collection<V>> navigableMap) {
            super(navigableMap);
        }

        @Override // java.util.NavigableSet
        public final K ceiling(K k10) {
            return a().ceilingKey(k10);
        }

        @Override // java.util.NavigableSet
        public final Iterator<K> descendingIterator() {
            return ((C0515d) descendingSet()).iterator();
        }

        @Override // java.util.NavigableSet
        public final NavigableSet<K> descendingSet() {
            return new f(a().descendingMap());
        }

        @Override // java.util.NavigableSet
        public final K floor(K k10) {
            return a().floorKey(k10);
        }

        @Override // xd.d.i
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public final NavigableMap<K, Collection<V>> a() {
            return (NavigableMap) ((SortedMap) this.f35431a);
        }

        @Override // xd.d.i, java.util.SortedSet, java.util.NavigableSet
        public final SortedSet headSet(Object obj) {
            return headSet(obj, false);
        }

        @Override // java.util.NavigableSet
        public final K higher(K k10) {
            return a().higherKey(k10);
        }

        @Override // java.util.NavigableSet
        public final K lower(K k10) {
            return a().lowerKey(k10);
        }

        @Override // java.util.NavigableSet
        public final K pollFirst() {
            C0515d.a aVar = (C0515d.a) iterator();
            if (aVar.hasNext()) {
                K k10 = (K) aVar.next();
                aVar.remove();
                return k10;
            }
            return null;
        }

        @Override // java.util.NavigableSet
        public final K pollLast() {
            Iterator<K> descendingIterator = descendingIterator();
            if (descendingIterator.hasNext()) {
                K next = descendingIterator.next();
                descendingIterator.remove();
                return next;
            }
            return null;
        }

        @Override // xd.d.i, java.util.SortedSet, java.util.NavigableSet
        public final SortedSet subSet(Object obj, Object obj2) {
            return subSet(obj, true, obj2, false);
        }

        @Override // xd.d.i, java.util.SortedSet, java.util.NavigableSet
        public final SortedSet tailSet(Object obj) {
            return tailSet(obj, true);
        }

        @Override // java.util.NavigableSet
        public final NavigableSet<K> headSet(K k10, boolean z10) {
            return new f(a().headMap(k10, z10));
        }

        @Override // java.util.NavigableSet
        public final NavigableSet<K> subSet(K k10, boolean z10, K k11, boolean z11) {
            return new f(a().subMap(k10, z10, k11, z11));
        }

        @Override // java.util.NavigableSet
        public final NavigableSet<K> tailSet(K k10, boolean z10) {
            return new f(a().tailMap(k10, z10));
        }
    }

    /* compiled from: AbstractMapBasedMultimap.java */
    /* loaded from: classes2.dex */
    public class g extends d<K, V>.k implements RandomAccess {
        public g(d dVar, K k10, List<V> list, d<K, V>.j jVar) {
            super(k10, list, jVar);
        }
    }

    /* compiled from: AbstractMapBasedMultimap.java */
    /* loaded from: classes2.dex */
    public class h extends d<K, V>.b implements SortedMap<K, Collection<V>> {

        /* renamed from: e, reason: collision with root package name */
        public SortedSet<K> f35361e;

        public h(SortedMap<K, Collection<V>> sortedMap) {
            super(sortedMap);
        }

        @Override // java.util.SortedMap
        public final Comparator<? super K> comparator() {
            return f().comparator();
        }

        public SortedSet<K> d() {
            return new i(f());
        }

        @Override // xd.d.b, java.util.AbstractMap, java.util.Map
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public SortedSet<K> keySet() {
            SortedSet<K> sortedSet = this.f35361e;
            if (sortedSet == null) {
                SortedSet<K> d5 = d();
                this.f35361e = d5;
                return d5;
            }
            return sortedSet;
        }

        public SortedMap<K, Collection<V>> f() {
            return (SortedMap) this.f35344c;
        }

        @Override // java.util.SortedMap
        public final K firstKey() {
            return f().firstKey();
        }

        public SortedMap<K, Collection<V>> headMap(K k10) {
            return new h(f().headMap(k10));
        }

        @Override // java.util.SortedMap
        public final K lastKey() {
            return f().lastKey();
        }

        public SortedMap<K, Collection<V>> subMap(K k10, K k11) {
            return new h(f().subMap(k10, k11));
        }

        public SortedMap<K, Collection<V>> tailMap(K k10) {
            return new h(f().tailMap(k10));
        }
    }

    /* compiled from: AbstractMapBasedMultimap.java */
    /* loaded from: classes2.dex */
    public class i extends d<K, V>.C0515d implements SortedSet<K> {
        public i(SortedMap<K, Collection<V>> sortedMap) {
            super(sortedMap);
        }

        public SortedMap<K, Collection<V>> a() {
            return (SortedMap) this.f35431a;
        }

        @Override // java.util.SortedSet
        public final Comparator<? super K> comparator() {
            return a().comparator();
        }

        @Override // java.util.SortedSet
        public final K first() {
            return a().firstKey();
        }

        public SortedSet<K> headSet(K k10) {
            return new i(a().headMap(k10));
        }

        @Override // java.util.SortedSet
        public final K last() {
            return a().lastKey();
        }

        public SortedSet<K> subSet(K k10, K k11) {
            return new i(a().subMap(k10, k11));
        }

        public SortedSet<K> tailSet(K k10) {
            return new i(a().tailMap(k10));
        }
    }

    public d(Map<K, Collection<V>> map) {
        aj.t.q(map.isEmpty());
        this.f35342d = map;
    }

    @Override // xd.h0
    public final void clear() {
        Map<K, Collection<V>> map = this.f35342d;
        Iterator<Collection<V>> it = map.values().iterator();
        while (it.hasNext()) {
            it.next().clear();
        }
        map.clear();
        this.f35343e = 0;
    }

    @Override // xd.f
    public final Iterator<V> e() {
        return new a(this);
    }

    public final Collection<V> f() {
        return new f.a();
    }

    public final Collection<V> g() {
        Collection<V> collection = this.f35428b;
        if (collection == null) {
            Collection<V> f10 = f();
            this.f35428b = f10;
            return f10;
        }
        return collection;
    }

    @Override // xd.h0
    public final int size() {
        return this.f35343e;
    }

    /* compiled from: AbstractMapBasedMultimap.java */
    /* loaded from: classes2.dex */
    public class k extends d<K, V>.j implements List<V> {

        /* compiled from: AbstractMapBasedMultimap.java */
        /* loaded from: classes2.dex */
        public class a extends d<K, V>.j.a implements ListIterator<V> {
            public a() {
                super();
            }

            @Override // java.util.ListIterator
            public final void add(V v4) {
                k kVar = k.this;
                boolean isEmpty = kVar.isEmpty();
                b().add(v4);
                d.this.f35343e++;
                if (isEmpty) {
                    kVar.a();
                }
            }

            public final ListIterator<V> b() {
                a();
                return (ListIterator) this.f35369a;
            }

            @Override // java.util.ListIterator
            public final boolean hasPrevious() {
                return b().hasPrevious();
            }

            @Override // java.util.ListIterator
            public final int nextIndex() {
                return b().nextIndex();
            }

            @Override // java.util.ListIterator
            public final V previous() {
                return b().previous();
            }

            @Override // java.util.ListIterator
            public final int previousIndex() {
                return b().previousIndex();
            }

            @Override // java.util.ListIterator
            public final void set(V v4) {
                b().set(v4);
            }

            public a(int i10) {
                super(((List) k.this.f35365b).listIterator(i10));
            }
        }

        public k(K k10, List<V> list, d<K, V>.j jVar) {
            super(k10, list, jVar);
        }

        @Override // java.util.List
        public final void add(int i10, V v4) {
            h();
            boolean isEmpty = this.f35365b.isEmpty();
            ((List) this.f35365b).add(i10, v4);
            d.this.f35343e++;
            if (isEmpty) {
                a();
            }
        }

        @Override // java.util.List
        public final boolean addAll(int i10, Collection<? extends V> collection) {
            if (collection.isEmpty()) {
                return false;
            }
            int size = size();
            boolean addAll = ((List) this.f35365b).addAll(i10, collection);
            if (addAll) {
                d.this.f35343e += this.f35365b.size() - size;
                if (size == 0) {
                    a();
                }
            }
            return addAll;
        }

        @Override // java.util.List
        public final V get(int i10) {
            h();
            return (V) ((List) this.f35365b).get(i10);
        }

        @Override // java.util.List
        public final int indexOf(Object obj) {
            h();
            return ((List) this.f35365b).indexOf(obj);
        }

        @Override // java.util.List
        public final int lastIndexOf(Object obj) {
            h();
            return ((List) this.f35365b).lastIndexOf(obj);
        }

        @Override // java.util.List
        public final ListIterator<V> listIterator() {
            h();
            return new a();
        }

        @Override // java.util.List
        public final V remove(int i10) {
            h();
            V v4 = (V) ((List) this.f35365b).remove(i10);
            d dVar = d.this;
            dVar.f35343e--;
            i();
            return v4;
        }

        @Override // java.util.List
        public final V set(int i10, V v4) {
            h();
            return (V) ((List) this.f35365b).set(i10, v4);
        }

        @Override // java.util.List
        public final List<V> subList(int i10, int i11) {
            h();
            List subList = ((List) this.f35365b).subList(i10, i11);
            d<K, V>.j jVar = this.f35366c;
            if (jVar == null) {
                jVar = this;
            }
            d dVar = d.this;
            dVar.getClass();
            boolean z10 = subList instanceof RandomAccess;
            K k10 = this.f35364a;
            if (z10) {
                return new g(dVar, k10, subList, jVar);
            }
            return new k(k10, subList, jVar);
        }

        @Override // java.util.List
        public final ListIterator<V> listIterator(int i10) {
            h();
            return new a(i10);
        }
    }

    /* compiled from: AbstractMapBasedMultimap.java */
    /* loaded from: classes2.dex */
    public class j extends AbstractCollection<V> {

        /* renamed from: a, reason: collision with root package name */
        public final K f35364a;

        /* renamed from: b, reason: collision with root package name */
        public Collection<V> f35365b;

        /* renamed from: c, reason: collision with root package name */
        public final d<K, V>.j f35366c;

        /* renamed from: d, reason: collision with root package name */
        public final Collection<V> f35367d;

        public j(K k10, Collection<V> collection, d<K, V>.j jVar) {
            Collection<V> collection2;
            this.f35364a = k10;
            this.f35365b = collection;
            this.f35366c = jVar;
            if (jVar == null) {
                collection2 = null;
            } else {
                collection2 = jVar.f35365b;
            }
            this.f35367d = collection2;
        }

        public final void a() {
            d<K, V>.j jVar = this.f35366c;
            if (jVar != null) {
                jVar.a();
            } else {
                d.this.f35342d.put(this.f35364a, this.f35365b);
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final boolean add(V v4) {
            h();
            boolean isEmpty = this.f35365b.isEmpty();
            boolean add = this.f35365b.add(v4);
            if (add) {
                d.this.f35343e++;
                if (isEmpty) {
                    a();
                }
            }
            return add;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final boolean addAll(Collection<? extends V> collection) {
            if (collection.isEmpty()) {
                return false;
            }
            int size = size();
            boolean addAll = this.f35365b.addAll(collection);
            if (addAll) {
                d.this.f35343e += this.f35365b.size() - size;
                if (size == 0) {
                    a();
                }
            }
            return addAll;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final void clear() {
            int size = size();
            if (size == 0) {
                return;
            }
            this.f35365b.clear();
            d.this.f35343e -= size;
            i();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final boolean contains(Object obj) {
            h();
            return this.f35365b.contains(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final boolean containsAll(Collection<?> collection) {
            h();
            return this.f35365b.containsAll(collection);
        }

        @Override // java.util.Collection
        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            h();
            return this.f35365b.equals(obj);
        }

        public final void h() {
            Collection<V> collection;
            d<K, V>.j jVar = this.f35366c;
            if (jVar != null) {
                jVar.h();
                if (jVar.f35365b != this.f35367d) {
                    throw new ConcurrentModificationException();
                }
            } else if (this.f35365b.isEmpty() && (collection = d.this.f35342d.get(this.f35364a)) != null) {
                this.f35365b = collection;
            }
        }

        @Override // java.util.Collection
        public final int hashCode() {
            h();
            return this.f35365b.hashCode();
        }

        public final void i() {
            d<K, V>.j jVar = this.f35366c;
            if (jVar != null) {
                jVar.i();
            } else if (this.f35365b.isEmpty()) {
                d.this.f35342d.remove(this.f35364a);
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public final Iterator<V> iterator() {
            h();
            return new a();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final boolean remove(Object obj) {
            h();
            boolean remove = this.f35365b.remove(obj);
            if (remove) {
                d dVar = d.this;
                dVar.f35343e--;
                i();
            }
            return remove;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final boolean removeAll(Collection<?> collection) {
            if (collection.isEmpty()) {
                return false;
            }
            int size = size();
            boolean removeAll = this.f35365b.removeAll(collection);
            if (removeAll) {
                d.this.f35343e += this.f35365b.size() - size;
                i();
            }
            return removeAll;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final boolean retainAll(Collection<?> collection) {
            collection.getClass();
            int size = size();
            boolean retainAll = this.f35365b.retainAll(collection);
            if (retainAll) {
                d.this.f35343e += this.f35365b.size() - size;
                i();
            }
            return retainAll;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final int size() {
            h();
            return this.f35365b.size();
        }

        @Override // java.util.AbstractCollection
        public final String toString() {
            h();
            return this.f35365b.toString();
        }

        /* compiled from: AbstractMapBasedMultimap.java */
        /* loaded from: classes2.dex */
        public class a implements Iterator<V> {

            /* renamed from: a, reason: collision with root package name */
            public final Iterator<V> f35369a;

            /* renamed from: b, reason: collision with root package name */
            public final Collection<V> f35370b;

            public a() {
                Iterator<V> it;
                Collection<V> collection = j.this.f35365b;
                this.f35370b = collection;
                if (collection instanceof List) {
                    it = ((List) collection).listIterator();
                } else {
                    it = collection.iterator();
                }
                this.f35369a = it;
            }

            public final void a() {
                j jVar = j.this;
                jVar.h();
                if (jVar.f35365b == this.f35370b) {
                } else {
                    throw new ConcurrentModificationException();
                }
            }

            @Override // java.util.Iterator
            public final boolean hasNext() {
                a();
                return this.f35369a.hasNext();
            }

            @Override // java.util.Iterator
            public final V next() {
                a();
                return this.f35369a.next();
            }

            @Override // java.util.Iterator
            public final void remove() {
                this.f35369a.remove();
                j jVar = j.this;
                d dVar = d.this;
                dVar.f35343e--;
                jVar.i();
            }

            public a(ListIterator listIterator) {
                this.f35370b = j.this.f35365b;
                this.f35369a = listIterator;
            }
        }
    }

    /* compiled from: AbstractMapBasedMultimap.java */
    /* loaded from: classes2.dex */
    public class a extends d<K, V>.c<V> {
        public a(d dVar) {
            super();
        }

        @Override // xd.d.c
        public final V a(K k10, V v4) {
            return v4;
        }
    }
}
