package xd;

import com.google.j2objc.annotations.RetainedWith;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import xd.o0;
import xd.r;

/* compiled from: ImmutableMap.java */
/* loaded from: classes2.dex */
public abstract class u<K, V> implements Map<K, V>, Serializable {

    /* renamed from: a, reason: collision with root package name */
    @RetainedWith
    public transient x<Map.Entry<K, V>> f35511a;

    /* renamed from: b, reason: collision with root package name */
    @RetainedWith
    public transient x<K> f35512b;

    /* renamed from: c, reason: collision with root package name */
    @RetainedWith
    public transient r<V> f35513c;

    /* compiled from: ImmutableMap.java */
    /* loaded from: classes2.dex */
    public static class a<K, V> {

        /* renamed from: a, reason: collision with root package name */
        public Object[] f35514a;

        /* renamed from: b, reason: collision with root package name */
        public int f35515b = 0;

        /* renamed from: c, reason: collision with root package name */
        public C0517a f35516c;

        /* compiled from: ImmutableMap.java */
        /* renamed from: xd.u$a$a, reason: collision with other inner class name */
        /* loaded from: classes2.dex */
        public static final class C0517a {

            /* renamed from: a, reason: collision with root package name */
            public final Object f35517a;

            /* renamed from: b, reason: collision with root package name */
            public final Object f35518b;

            /* renamed from: c, reason: collision with root package name */
            public final Object f35519c;

            public C0517a(Object obj, Object obj2, Object obj3) {
                this.f35517a = obj;
                this.f35518b = obj2;
                this.f35519c = obj3;
            }

            public final IllegalArgumentException a() {
                StringBuilder sb2 = new StringBuilder("Multiple entries with same key: ");
                Object obj = this.f35517a;
                sb2.append(obj);
                sb2.append("=");
                sb2.append(this.f35518b);
                sb2.append(" and ");
                sb2.append(obj);
                sb2.append("=");
                sb2.append(this.f35519c);
                return new IllegalArgumentException(sb2.toString());
            }
        }

        public a(int i10) {
            this.f35514a = new Object[i10 * 2];
        }

        public final o0 a() {
            C0517a c0517a = this.f35516c;
            if (c0517a == null) {
                o0 l10 = o0.l(this.f35515b, this.f35514a, this);
                C0517a c0517a2 = this.f35516c;
                if (c0517a2 == null) {
                    return l10;
                }
                throw c0517a2.a();
            }
            throw c0517a.a();
        }

        public final void b(Object obj, Object obj2) {
            int i10 = (this.f35515b + 1) * 2;
            Object[] objArr = this.f35514a;
            if (i10 > objArr.length) {
                this.f35514a = Arrays.copyOf(objArr, r.b.a(objArr.length, i10));
            }
            c0.a(obj, obj2);
            Object[] objArr2 = this.f35514a;
            int i11 = this.f35515b;
            int i12 = i11 * 2;
            objArr2[i12] = obj;
            objArr2[i12 + 1] = obj2;
            this.f35515b = i11 + 1;
        }
    }

    public static <K, V> a<K, V> a(int i10) {
        c0.b(i10, "expectedSize");
        return new a<>(i10);
    }

    public static <K, V> u<K, V> d(Map<? extends K, ? extends V> map) {
        int i10;
        if ((map instanceof u) && !(map instanceof SortedMap)) {
            u<K, V> uVar = (u) map;
            uVar.j();
            return uVar;
        }
        Set<Map.Entry<? extends K, ? extends V>> entrySet = map.entrySet();
        boolean z10 = entrySet instanceof Collection;
        if (z10) {
            i10 = entrySet.size();
        } else {
            i10 = 4;
        }
        a aVar = new a(i10);
        if (z10) {
            int size = (entrySet.size() + aVar.f35515b) * 2;
            Object[] objArr = aVar.f35514a;
            if (size > objArr.length) {
                aVar.f35514a = Arrays.copyOf(objArr, r.b.a(objArr.length, size));
            }
        }
        Iterator<T> it = entrySet.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            aVar.b(entry.getKey(), entry.getValue());
        }
        return aVar.a();
    }

    @Override // java.util.Map
    @Deprecated
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        if (get(obj) != null) {
            return true;
        }
        return false;
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        return values().contains(obj);
    }

    public abstract o0.a e();

    @Override // java.util.Map
    public final Set entrySet() {
        x<Map.Entry<K, V>> xVar = this.f35511a;
        if (xVar == null) {
            o0.a e10 = e();
            this.f35511a = e10;
            return e10;
        }
        return xVar;
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        return g0.a(this, obj);
    }

    public abstract o0.b f();

    public abstract o0.c g();

    @Override // java.util.Map
    public abstract V get(Object obj);

    @Override // java.util.Map
    public final V getOrDefault(Object obj, V v4) {
        V v10 = get(obj);
        if (v10 != null) {
            return v10;
        }
        return v4;
    }

    public final x<Map.Entry<K, V>> h() {
        x<Map.Entry<K, V>> xVar = this.f35511a;
        if (xVar == null) {
            o0.a e10 = e();
            this.f35511a = e10;
            return e10;
        }
        return xVar;
    }

    @Override // java.util.Map
    public final int hashCode() {
        o0.a aVar = this.f35511a;
        if (aVar == null) {
            aVar = e();
            this.f35511a = aVar;
        }
        return w0.c(aVar);
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        if (size() == 0) {
            return true;
        }
        return false;
    }

    public abstract void j();

    @Override // java.util.Map
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public final r<V> values() {
        r<V> rVar = this.f35513c;
        if (rVar == null) {
            o0.c g4 = g();
            this.f35513c = g4;
            return g4;
        }
        return rVar;
    }

    @Override // java.util.Map
    public final Set keySet() {
        x<K> xVar = this.f35512b;
        if (xVar == null) {
            o0.b f10 = f();
            this.f35512b = f10;
            return f10;
        }
        return xVar;
    }

    @Override // java.util.Map
    @Deprecated
    public final V put(K k10, V v4) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    @Deprecated
    public final void putAll(Map<? extends K, ? extends V> map) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    @Deprecated
    public final V remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    public final String toString() {
        int size = size();
        c0.b(size, "size");
        StringBuilder sb2 = new StringBuilder((int) Math.min(size * 8, 1073741824L));
        sb2.append('{');
        boolean z10 = true;
        for (Map.Entry entry : entrySet()) {
            if (!z10) {
                sb2.append(", ");
            }
            sb2.append(entry.getKey());
            sb2.append('=');
            sb2.append(entry.getValue());
            z10 = false;
        }
        sb2.append('}');
        return sb2.toString();
    }
}
