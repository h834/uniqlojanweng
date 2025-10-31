package xd;

import java.io.Serializable;

/* compiled from: ImmutableEntry.java */
/* loaded from: classes2.dex */
public final class s<K, V> extends e<K, V> implements Serializable {

    /* renamed from: a, reason: collision with root package name */
    public final K f35499a;

    /* renamed from: b, reason: collision with root package name */
    public final V f35500b;

    public s(K k10, V v4) {
        this.f35499a = k10;
        this.f35500b = v4;
    }

    @Override // xd.e, java.util.Map.Entry
    public final K getKey() {
        return this.f35499a;
    }

    @Override // xd.e, java.util.Map.Entry
    public final V getValue() {
        return this.f35500b;
    }

    @Override // java.util.Map.Entry
    public final V setValue(V v4) {
        throw new UnsupportedOperationException();
    }
}
