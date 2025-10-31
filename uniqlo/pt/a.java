package pt;

import java.util.AbstractSet;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* compiled from: AbstractMultimap.java */
/* loaded from: classes2.dex */
public abstract class a<K, V, C extends Collection<V>> implements Map<K, C> {

    /* renamed from: a, reason: collision with root package name */
    public final Map<K, C> f27966a;

    public a(HashMap hashMap) {
        this.f27966a = hashMap;
    }

    public abstract AbstractSet a();

    @Override // java.util.Map
    public final synchronized void clear() {
        this.f27966a.clear();
    }

    @Override // java.util.Map
    public final synchronized boolean containsKey(Object obj) {
        return this.f27966a.containsKey(obj);
    }

    @Override // java.util.Map
    public final synchronized boolean containsValue(Object obj) {
        return this.f27966a.containsValue(obj);
    }

    public final synchronized void d(Integer num, Object obj) {
        C c10 = this.f27966a.get(num);
        if (c10 == null) {
            c10 = a();
            this.f27966a.put(num, c10);
        }
        c10.add(obj);
        c10.size();
    }

    @Override // java.util.Map
    public final synchronized Set<Map.Entry<K, C>> entrySet() {
        return this.f27966a.entrySet();
    }

    @Override // java.util.Map
    public final synchronized boolean equals(Object obj) {
        return this.f27966a.equals(obj);
    }

    @Override // java.util.Map
    public final Object get(Object obj) {
        C c10;
        synchronized (this) {
            c10 = this.f27966a.get(obj);
        }
        return c10;
    }

    @Override // java.util.Map
    public final synchronized int hashCode() {
        return this.f27966a.hashCode();
    }

    @Override // java.util.Map
    public final synchronized boolean isEmpty() {
        return this.f27966a.isEmpty();
    }

    @Override // java.util.Map
    public final synchronized Set<K> keySet() {
        return this.f27966a.keySet();
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        Collection collection;
        Collection collection2 = (Collection) obj2;
        synchronized (this) {
            collection = (Collection) this.f27966a.put(obj, collection2);
        }
        return collection;
    }

    @Override // java.util.Map
    public final void putAll(Map<? extends K, ? extends C> map) {
        this.f27966a.putAll(map);
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        C remove;
        synchronized (this) {
            remove = this.f27966a.remove(obj);
        }
        return remove;
    }

    @Override // java.util.Map
    public final synchronized int size() {
        return this.f27966a.size();
    }

    @Override // java.util.Map
    public final synchronized Collection<C> values() {
        return this.f27966a.values();
    }
}
