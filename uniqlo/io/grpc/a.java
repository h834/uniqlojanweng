package io.grpc;

import java.util.Arrays;
import java.util.IdentityHashMap;
import java.util.Map;

/* compiled from: Attributes.java */
/* loaded from: classes2.dex */
public final class a {

    /* renamed from: b, reason: collision with root package name */
    public static final a f17174b = new a(new IdentityHashMap());

    /* renamed from: a, reason: collision with root package name */
    public final IdentityHashMap<b<?>, Object> f17175a;

    /* compiled from: Attributes.java */
    /* renamed from: io.grpc.a$a, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0241a {

        /* renamed from: a, reason: collision with root package name */
        public a f17176a;

        /* renamed from: b, reason: collision with root package name */
        public IdentityHashMap<b<?>, Object> f17177b;

        public C0241a(a aVar) {
            this.f17176a = aVar;
        }

        public final a a() {
            if (this.f17177b != null) {
                for (Map.Entry<b<?>, Object> entry : this.f17176a.f17175a.entrySet()) {
                    if (!this.f17177b.containsKey(entry.getKey())) {
                        this.f17177b.put(entry.getKey(), entry.getValue());
                    }
                }
                this.f17176a = new a(this.f17177b);
                this.f17177b = null;
            }
            return this.f17176a;
        }

        public final void b(b bVar) {
            if (this.f17176a.f17175a.containsKey(bVar)) {
                IdentityHashMap identityHashMap = new IdentityHashMap(this.f17176a.f17175a);
                identityHashMap.remove(bVar);
                this.f17176a = new a(identityHashMap);
            }
            IdentityHashMap<b<?>, Object> identityHashMap2 = this.f17177b;
            if (identityHashMap2 != null) {
                identityHashMap2.remove(bVar);
            }
        }

        public final void c(b bVar, Object obj) {
            if (this.f17177b == null) {
                this.f17177b = new IdentityHashMap<>(1);
            }
            this.f17177b.put(bVar, obj);
        }
    }

    /* compiled from: Attributes.java */
    /* loaded from: classes2.dex */
    public static final class b<T> {

        /* renamed from: a, reason: collision with root package name */
        public final String f17178a;

        public b(String str) {
            this.f17178a = str;
        }

        public final String toString() {
            return this.f17178a;
        }
    }

    public /* synthetic */ a() {
        throw null;
    }

    public a(IdentityHashMap<b<?>, Object> identityHashMap) {
        this.f17175a = identityHashMap;
    }

    public final <T> T a(b<T> bVar) {
        return (T) this.f17175a.get(bVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || a.class != obj.getClass()) {
            return false;
        }
        a aVar = (a) obj;
        IdentityHashMap<b<?>, Object> identityHashMap = this.f17175a;
        if (identityHashMap.size() != aVar.f17175a.size()) {
            return false;
        }
        for (Map.Entry<b<?>, Object> entry : identityHashMap.entrySet()) {
            b<?> key = entry.getKey();
            IdentityHashMap<b<?>, Object> identityHashMap2 = aVar.f17175a;
            if (!identityHashMap2.containsKey(key) || !a7.g.I(entry.getValue(), identityHashMap2.get(entry.getKey()))) {
                return false;
            }
        }
        return true;
    }

    public final int hashCode() {
        int i10 = 0;
        for (Map.Entry<b<?>, Object> entry : this.f17175a.entrySet()) {
            i10 += Arrays.hashCode(new Object[]{entry.getKey(), entry.getValue()});
        }
        return i10;
    }

    public final String toString() {
        return this.f17175a.toString();
    }
}
