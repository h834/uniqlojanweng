package androidx.datastore.preferences.protobuf;

import java.util.Iterator;
import java.util.Map;

/* compiled from: LazyField.java */
/* loaded from: classes.dex */
public final class a0 extends b0 {

    /* compiled from: LazyField.java */
    /* loaded from: classes.dex */
    public static class a<K> implements Map.Entry<K, Object> {

        /* renamed from: a, reason: collision with root package name */
        public final Map.Entry<K, a0> f3078a;

        public a() {
            throw null;
        }

        public a(Map.Entry entry) {
            this.f3078a = entry;
        }

        @Override // java.util.Map.Entry
        public final K getKey() {
            return this.f3078a.getKey();
        }

        @Override // java.util.Map.Entry
        public final Object getValue() {
            a0 value = this.f3078a.getValue();
            if (value == null) {
                return null;
            }
            return value.a(null);
        }

        @Override // java.util.Map.Entry
        public final Object setValue(Object obj) {
            if (obj instanceof o0) {
                a0 value = this.f3078a.getValue();
                o0 o0Var = value.f3083a;
                value.f3084b = null;
                value.f3083a = (o0) obj;
                return o0Var;
            }
            throw new IllegalArgumentException("LazyField now only used for MessageSet, and the value of MessageSet must be an instance of MessageLite");
        }
    }

    /* compiled from: LazyField.java */
    /* loaded from: classes.dex */
    public static class b<K> implements Iterator<Map.Entry<K, Object>> {

        /* renamed from: a, reason: collision with root package name */
        public final Iterator<Map.Entry<K, Object>> f3079a;

        public b(Iterator<Map.Entry<K, Object>> it) {
            this.f3079a = it;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f3079a.hasNext();
        }

        @Override // java.util.Iterator
        public final Object next() {
            Map.Entry<K, Object> next = this.f3079a.next();
            if (next.getValue() instanceof a0) {
                return new a(next);
            }
            return next;
        }

        @Override // java.util.Iterator
        public final void remove() {
            this.f3079a.remove();
        }
    }

    @Override // androidx.datastore.preferences.protobuf.b0
    public final boolean equals(Object obj) {
        return a(null).equals(obj);
    }

    @Override // androidx.datastore.preferences.protobuf.b0
    public final int hashCode() {
        return a(null).hashCode();
    }

    public final String toString() {
        return a(null).toString();
    }
}
