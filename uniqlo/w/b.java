package w;

import java.util.Collection;
import java.util.Map;
import java.util.Set;
import w.g;

/* compiled from: ArrayMap.java */
/* loaded from: classes.dex */
public class b<K, V> extends h<K, V> implements Map<K, V> {

    /* renamed from: p, reason: collision with root package name */
    public a f33662p;

    public b() {
    }

    @Override // java.util.Map
    public final Set<Map.Entry<K, V>> entrySet() {
        if (this.f33662p == null) {
            this.f33662p = new a(this);
        }
        a aVar = this.f33662p;
        if (aVar.f33679a == null) {
            aVar.f33679a = new g.b();
        }
        return aVar.f33679a;
    }

    @Override // java.util.Map
    public final Set<K> keySet() {
        if (this.f33662p == null) {
            this.f33662p = new a(this);
        }
        a aVar = this.f33662p;
        if (aVar.f33680b == null) {
            aVar.f33680b = new g.c();
        }
        return aVar.f33680b;
    }

    @Override // java.util.Map
    public final void putAll(Map<? extends K, ? extends V> map) {
        d(map.size() + this.f33700c);
        for (Map.Entry<? extends K, ? extends V> entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.Map
    public final Collection<V> values() {
        if (this.f33662p == null) {
            this.f33662p = new a(this);
        }
        a aVar = this.f33662p;
        if (aVar.f33681c == null) {
            aVar.f33681c = new g.e();
        }
        return aVar.f33681c;
    }

    public b(int i10) {
        super(i10);
    }

    public b(b bVar) {
        if (bVar != null) {
            l(bVar);
        }
    }
}
