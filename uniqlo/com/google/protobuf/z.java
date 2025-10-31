package com.google.protobuf;

import java.util.Iterator;
import java.util.Map;

/* compiled from: LazyField.java */
/* loaded from: classes2.dex */
public final class z extends a0 {

    /* compiled from: LazyField.java */
    /* loaded from: classes2.dex */
    public static class a<K> implements Map.Entry<K, Object> {

        /* renamed from: a, reason: collision with root package name */
        public final Map.Entry<K, z> f10495a;

        public a() {
            throw null;
        }

        public a(Map.Entry entry) {
            this.f10495a = entry;
        }

        @Override // java.util.Map.Entry
        public final K getKey() {
            return this.f10495a.getKey();
        }

        @Override // java.util.Map.Entry
        public final Object getValue() {
            z value = this.f10495a.getValue();
            if (value == null) {
                return null;
            }
            return value.a(null);
        }

        @Override // java.util.Map.Entry
        public final Object setValue(Object obj) {
            if (obj instanceof n0) {
                z value = this.f10495a.getValue();
                n0 n0Var = value.f10329a;
                value.f10330b = null;
                value.f10329a = (n0) obj;
                return n0Var;
            }
            throw new IllegalArgumentException("LazyField now only used for MessageSet, and the value of MessageSet must be an instance of MessageLite");
        }
    }

    /* compiled from: LazyField.java */
    /* loaded from: classes2.dex */
    public static class b<K> implements Iterator<Map.Entry<K, Object>> {

        /* renamed from: a, reason: collision with root package name */
        public final Iterator<Map.Entry<K, Object>> f10496a;

        public b(Iterator<Map.Entry<K, Object>> it) {
            this.f10496a = it;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f10496a.hasNext();
        }

        @Override // java.util.Iterator
        public final Object next() {
            Map.Entry<K, Object> next = this.f10496a.next();
            if (next.getValue() instanceof z) {
                return new a(next);
            }
            return next;
        }

        @Override // java.util.Iterator
        public final void remove() {
            this.f10496a.remove();
        }
    }

    @Override // com.google.protobuf.a0
    public final boolean equals(Object obj) {
        return a(null).equals(obj);
    }

    @Override // com.google.protobuf.a0
    public final int hashCode() {
        return a(null).hashCode();
    }

    public final String toString() {
        return a(null).toString();
    }
}
