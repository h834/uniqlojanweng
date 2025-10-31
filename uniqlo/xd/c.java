package xd;

import java.util.Collection;
import java.util.Map;

/* compiled from: AbstractListMultimap.java */
/* loaded from: classes2.dex */
public abstract class c<K, V> extends d<K, V> {
    public c(Map<K, Collection<V>> map) {
        super(map);
    }

    @Override // xd.f, xd.h0
    public final Map<K, Collection<V>> a() {
        Map<K, Collection<V>> map = this.f35429c;
        if (map == null) {
            Map<K, Collection<V>> c10 = c();
            this.f35429c = c10;
            return c10;
        }
        return map;
    }

    @Override // xd.f
    public final boolean equals(Object obj) {
        return super.equals(obj);
    }
}
