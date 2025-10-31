package h1;

import h1.s;

/* compiled from: ObservableArrayMap.java */
/* loaded from: classes.dex */
public final class m<K, V> extends w.b<K, V> implements s<K, V> {

    /* renamed from: q, reason: collision with root package name */
    public transient j f15068q;

    @Override // h1.s
    public final void b(s.a<? extends s<K, V>, K, V> aVar) {
        j jVar = this.f15068q;
        if (jVar != null) {
            jVar.g(aVar);
        }
    }

    @Override // h1.s
    public final void c(s.a<? extends s<K, V>, K, V> aVar) {
        if (this.f15068q == null) {
            this.f15068q = new j();
        }
        this.f15068q.b(aVar);
    }

    @Override // w.h, java.util.Map
    public final void clear() {
        if (!isEmpty()) {
            super.clear();
            p(null);
        }
    }

    @Override // w.h
    public final V m(int i10) {
        K k10 = k(i10);
        V v4 = (V) super.m(i10);
        if (v4 != null) {
            p(k10);
        }
        return v4;
    }

    @Override // w.h
    public final V n(int i10, V v4) {
        K k10 = k(i10);
        V v10 = (V) super.n(i10, v4);
        p(k10);
        return v10;
    }

    public final void p(Object obj) {
        j jVar = this.f15068q;
        if (jVar != null) {
            jVar.d(0, this, obj);
        }
    }

    @Override // w.h, java.util.Map
    public final V put(K k10, V v4) {
        super.put(k10, v4);
        p(k10);
        return v4;
    }
}
