package xd;

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* compiled from: ImmutableMultimap.java */
/* loaded from: classes2.dex */
public abstract class w<K, V> extends g<K, V> implements Serializable {

    /* renamed from: d, reason: collision with root package name */
    public final transient u<K, ? extends r<V>> f35526d;

    /* renamed from: e, reason: collision with root package name */
    public final transient int f35527e;

    public w(o0 o0Var, int i10) {
        this.f35526d = o0Var;
        this.f35527e = i10;
    }

    @Override // xd.f
    public final boolean b(Object obj) {
        if (obj != null && super.b(obj)) {
            return true;
        }
        return false;
    }

    @Override // xd.f
    public final Map<K, Collection<V>> c() {
        throw new AssertionError("should never be called");
    }

    @Override // xd.h0
    @Deprecated
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // xd.f
    public final Set<K> d() {
        throw new AssertionError("unreachable");
    }

    @Override // xd.f
    public final Iterator e() {
        return new v(this);
    }

    @Override // xd.f, xd.h0
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public u<K, Collection<V>> a() {
        return this.f35526d;
    }

    @Override // xd.h0
    public final int size() {
        return this.f35527e;
    }
}
