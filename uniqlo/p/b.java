package p;

import androidx.annotation.NonNull;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* compiled from: SafeIterableMap.java */
/* loaded from: classes.dex */
public class b<K, V> implements Iterable<Map.Entry<K, V>> {

    /* renamed from: a, reason: collision with root package name */
    public c<K, V> f26938a;

    /* renamed from: b, reason: collision with root package name */
    public c<K, V> f26939b;

    /* renamed from: c, reason: collision with root package name */
    public final WeakHashMap<f<K, V>, Boolean> f26940c = new WeakHashMap<>();

    /* renamed from: d, reason: collision with root package name */
    public int f26941d = 0;

    /* compiled from: SafeIterableMap.java */
    /* loaded from: classes.dex */
    public static class a<K, V> extends e<K, V> {
        public a(c<K, V> cVar, c<K, V> cVar2) {
            super(cVar, cVar2);
        }

        @Override // p.b.e
        public final c<K, V> b(c<K, V> cVar) {
            return cVar.f26945d;
        }

        @Override // p.b.e
        public final c<K, V> c(c<K, V> cVar) {
            return cVar.f26944c;
        }
    }

    /* compiled from: SafeIterableMap.java */
    /* renamed from: p.b$b, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0355b<K, V> extends e<K, V> {
        public C0355b(c<K, V> cVar, c<K, V> cVar2) {
            super(cVar, cVar2);
        }

        @Override // p.b.e
        public final c<K, V> b(c<K, V> cVar) {
            return cVar.f26944c;
        }

        @Override // p.b.e
        public final c<K, V> c(c<K, V> cVar) {
            return cVar.f26945d;
        }
    }

    /* compiled from: SafeIterableMap.java */
    /* loaded from: classes.dex */
    public static class c<K, V> implements Map.Entry<K, V> {

        /* renamed from: a, reason: collision with root package name */
        @NonNull
        public final K f26942a;

        /* renamed from: b, reason: collision with root package name */
        @NonNull
        public final V f26943b;

        /* renamed from: c, reason: collision with root package name */
        public c<K, V> f26944c;

        /* renamed from: d, reason: collision with root package name */
        public c<K, V> f26945d;

        public c(@NonNull K k10, @NonNull V v4) {
            this.f26942a = k10;
            this.f26943b = v4;
        }

        @Override // java.util.Map.Entry
        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            if (this.f26942a.equals(cVar.f26942a) && this.f26943b.equals(cVar.f26943b)) {
                return true;
            }
            return false;
        }

        @Override // java.util.Map.Entry
        @NonNull
        public final K getKey() {
            return this.f26942a;
        }

        @Override // java.util.Map.Entry
        @NonNull
        public final V getValue() {
            return this.f26943b;
        }

        @Override // java.util.Map.Entry
        public final int hashCode() {
            return this.f26942a.hashCode() ^ this.f26943b.hashCode();
        }

        @Override // java.util.Map.Entry
        public final V setValue(V v4) {
            throw new UnsupportedOperationException("An entry modification is not supported");
        }

        public final String toString() {
            return this.f26942a + "=" + this.f26943b;
        }
    }

    /* compiled from: SafeIterableMap.java */
    /* loaded from: classes.dex */
    public class d extends f<K, V> implements Iterator<Map.Entry<K, V>> {

        /* renamed from: a, reason: collision with root package name */
        public c<K, V> f26946a;

        /* renamed from: b, reason: collision with root package name */
        public boolean f26947b = true;

        public d() {
        }

        @Override // p.b.f
        public final void a(@NonNull c<K, V> cVar) {
            boolean z10;
            c<K, V> cVar2 = this.f26946a;
            if (cVar == cVar2) {
                c<K, V> cVar3 = cVar2.f26945d;
                this.f26946a = cVar3;
                if (cVar3 == null) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                this.f26947b = z10;
            }
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            if (this.f26947b) {
                if (b.this.f26938a != null) {
                    return true;
                }
                return false;
            }
            c<K, V> cVar = this.f26946a;
            if (cVar != null && cVar.f26944c != null) {
                return true;
            }
            return false;
        }

        @Override // java.util.Iterator
        public final Object next() {
            c<K, V> cVar;
            if (this.f26947b) {
                this.f26947b = false;
                this.f26946a = b.this.f26938a;
            } else {
                c<K, V> cVar2 = this.f26946a;
                if (cVar2 != null) {
                    cVar = cVar2.f26944c;
                } else {
                    cVar = null;
                }
                this.f26946a = cVar;
            }
            return this.f26946a;
        }
    }

    /* compiled from: SafeIterableMap.java */
    /* loaded from: classes.dex */
    public static abstract class e<K, V> extends f<K, V> implements Iterator<Map.Entry<K, V>> {

        /* renamed from: a, reason: collision with root package name */
        public c<K, V> f26949a;

        /* renamed from: b, reason: collision with root package name */
        public c<K, V> f26950b;

        public e(c<K, V> cVar, c<K, V> cVar2) {
            this.f26949a = cVar2;
            this.f26950b = cVar;
        }

        @Override // p.b.f
        public final void a(@NonNull c<K, V> cVar) {
            c<K, V> cVar2 = null;
            if (this.f26949a == cVar && cVar == this.f26950b) {
                this.f26950b = null;
                this.f26949a = null;
            }
            c<K, V> cVar3 = this.f26949a;
            if (cVar3 == cVar) {
                this.f26949a = b(cVar3);
            }
            c<K, V> cVar4 = this.f26950b;
            if (cVar4 == cVar) {
                c<K, V> cVar5 = this.f26949a;
                if (cVar4 != cVar5 && cVar5 != null) {
                    cVar2 = c(cVar4);
                }
                this.f26950b = cVar2;
            }
        }

        public abstract c<K, V> b(c<K, V> cVar);

        public abstract c<K, V> c(c<K, V> cVar);

        @Override // java.util.Iterator
        public final boolean hasNext() {
            if (this.f26950b != null) {
                return true;
            }
            return false;
        }

        @Override // java.util.Iterator
        public final Object next() {
            c<K, V> cVar;
            c<K, V> cVar2 = this.f26950b;
            c<K, V> cVar3 = this.f26949a;
            if (cVar2 != cVar3 && cVar3 != null) {
                cVar = c(cVar2);
            } else {
                cVar = null;
            }
            this.f26950b = cVar;
            return cVar2;
        }
    }

    /* compiled from: SafeIterableMap.java */
    /* loaded from: classes.dex */
    public static abstract class f<K, V> {
        public abstract void a(@NonNull c<K, V> cVar);
    }

    public c<K, V> a(K k10) {
        c<K, V> cVar = this.f26938a;
        while (cVar != null && !cVar.f26942a.equals(k10)) {
            cVar = cVar.f26944c;
        }
        return cVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0048, code lost:
    
        if (r3.hasNext() != false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0050, code lost:
    
        if (((p.b.e) r7).hasNext() != false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:?, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0054, code lost:
    
        return false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        if (this.f26941d != bVar.f26941d) {
            return false;
        }
        Iterator<Map.Entry<K, V>> it = iterator();
        Iterator<Map.Entry<K, V>> it2 = bVar.iterator();
        while (true) {
            e eVar = (e) it;
            if (!eVar.hasNext()) {
                break;
            }
            e eVar2 = (e) it2;
            if (!eVar2.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) eVar.next();
            Object next = eVar2.next();
            if ((entry != null || next == null) && (entry == null || entry.equals(next))) {
            }
        }
        return false;
    }

    public V h(@NonNull K k10, @NonNull V v4) {
        c<K, V> a10 = a(k10);
        if (a10 != null) {
            return a10.f26943b;
        }
        c<K, V> cVar = new c<>(k10, v4);
        this.f26941d++;
        c<K, V> cVar2 = this.f26939b;
        if (cVar2 == null) {
            this.f26938a = cVar;
            this.f26939b = cVar;
            return null;
        }
        cVar2.f26944c = cVar;
        cVar.f26945d = cVar2;
        this.f26939b = cVar;
        return null;
    }

    public final int hashCode() {
        Iterator<Map.Entry<K, V>> it = iterator();
        int i10 = 0;
        while (true) {
            e eVar = (e) it;
            if (eVar.hasNext()) {
                i10 += ((Map.Entry) eVar.next()).hashCode();
            } else {
                return i10;
            }
        }
    }

    public V i(@NonNull K k10) {
        c<K, V> a10 = a(k10);
        if (a10 == null) {
            return null;
        }
        this.f26941d--;
        WeakHashMap<f<K, V>, Boolean> weakHashMap = this.f26940c;
        if (!weakHashMap.isEmpty()) {
            Iterator<f<K, V>> it = weakHashMap.keySet().iterator();
            while (it.hasNext()) {
                it.next().a(a10);
            }
        }
        c<K, V> cVar = a10.f26945d;
        if (cVar != null) {
            cVar.f26944c = a10.f26944c;
        } else {
            this.f26938a = a10.f26944c;
        }
        c<K, V> cVar2 = a10.f26944c;
        if (cVar2 != null) {
            cVar2.f26945d = cVar;
        } else {
            this.f26939b = cVar;
        }
        a10.f26944c = null;
        a10.f26945d = null;
        return a10.f26943b;
    }

    @Override // java.lang.Iterable
    @NonNull
    public final Iterator<Map.Entry<K, V>> iterator() {
        a aVar = new a(this.f26938a, this.f26939b);
        this.f26940c.put(aVar, Boolean.FALSE);
        return aVar;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("[");
        Iterator<Map.Entry<K, V>> it = iterator();
        while (true) {
            e eVar = (e) it;
            if (eVar.hasNext()) {
                sb2.append(((Map.Entry) eVar.next()).toString());
                if (eVar.hasNext()) {
                    sb2.append(", ");
                }
            } else {
                sb2.append("]");
                return sb2.toString();
            }
        }
    }
}
