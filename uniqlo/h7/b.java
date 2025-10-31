package h7;

/* compiled from: CachedHashCodeArrayMap.java */
/* loaded from: classes.dex */
public final class b<K, V> extends w.b<K, V> {

    /* renamed from: q, reason: collision with root package name */
    public int f15598q;

    @Override // w.h, java.util.Map
    public final void clear() {
        this.f15598q = 0;
        super.clear();
    }

    @Override // w.h, java.util.Map
    public final int hashCode() {
        if (this.f15598q == 0) {
            this.f15598q = super.hashCode();
        }
        return this.f15598q;
    }

    @Override // w.h
    public final void l(w.b bVar) {
        this.f15598q = 0;
        super.l(bVar);
    }

    @Override // w.h
    public final V m(int i10) {
        this.f15598q = 0;
        return (V) super.m(i10);
    }

    @Override // w.h
    public final V n(int i10, V v4) {
        this.f15598q = 0;
        return (V) super.n(i10, v4);
    }

    @Override // w.h, java.util.Map
    public final V put(K k10, V v4) {
        this.f15598q = 0;
        return (V) super.put(k10, v4);
    }
}
