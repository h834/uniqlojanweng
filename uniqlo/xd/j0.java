package xd;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.NavigableMap;
import java.util.Set;
import java.util.SortedMap;
import xd.d;

/* compiled from: Multimaps.java */
/* loaded from: classes2.dex */
public final class j0<K, V> extends c<K, V> {

    /* renamed from: f, reason: collision with root package name */
    public final transient wd.r<? extends List<V>> f35440f;

    public j0(Map map, i0 i0Var) {
        super(map);
        this.f35440f = i0Var;
    }

    @Override // xd.f
    public final Map<K, Collection<V>> c() {
        Map<K, Collection<V>> map = this.f35342d;
        if (map instanceof NavigableMap) {
            return new d.e((NavigableMap) map);
        }
        if (map instanceof SortedMap) {
            return new d.h((SortedMap) map);
        }
        return new d.b(map);
    }

    @Override // xd.f
    public final Set<K> d() {
        Map<K, Collection<V>> map = this.f35342d;
        if (map instanceof NavigableMap) {
            return new d.f((NavigableMap) map);
        }
        if (map instanceof SortedMap) {
            return new d.i((SortedMap) map);
        }
        return new d.C0515d(map);
    }
}
