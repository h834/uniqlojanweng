package xd;

import com.google.j2objc.annotations.Weak;
import java.io.Serializable;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.locks.ReentrantLock;
import wd.e;
import xd.e0.h;
import xd.e0.m;

/* compiled from: MapMakerInternalMap.java */
/* loaded from: classes2.dex */
public final class e0<K, V, E extends h<K, V, E>, S extends m<K, V, E, S>> extends AbstractMap<K, V> implements ConcurrentMap<K, V>, Serializable {

    /* renamed from: r, reason: collision with root package name */
    public static final a f35376r = new a();

    /* renamed from: a, reason: collision with root package name */
    public final transient int f35377a;

    /* renamed from: b, reason: collision with root package name */
    public final transient int f35378b;

    /* renamed from: c, reason: collision with root package name */
    public final transient m<K, V, E, S>[] f35379c;

    /* renamed from: d, reason: collision with root package name */
    public final int f35380d = Math.min(4, 65536);

    /* renamed from: e, reason: collision with root package name */
    public final wd.e<Object> f35381e;

    /* renamed from: f, reason: collision with root package name */
    public final transient i<K, V, E, S> f35382f;

    /* renamed from: i, reason: collision with root package name */
    public transient k f35383i;

    /* renamed from: p, reason: collision with root package name */
    public transient t f35384p;

    /* renamed from: q, reason: collision with root package name */
    public transient f f35385q;

    /* compiled from: MapMakerInternalMap.java */
    /* loaded from: classes2.dex */
    public static final class a0<K, V, E extends h<K, V, E>> extends WeakReference<V> implements z<K, V, E> {

        /* renamed from: a, reason: collision with root package name */
        @Weak
        public final E f35386a;

        public a0(ReferenceQueue<V> referenceQueue, V v4, E e10) {
            super(v4, referenceQueue);
            this.f35386a = e10;
        }

        @Override // xd.e0.z
        public final z a(ReferenceQueue referenceQueue, y yVar) {
            return new a0(referenceQueue, get(), yVar);
        }

        @Override // xd.e0.z
        public final E b() {
            return this.f35386a;
        }
    }

    /* compiled from: MapMakerInternalMap.java */
    /* loaded from: classes2.dex */
    public static abstract class b<K, V, E extends h<K, V, E>> implements h<K, V, E> {

        /* renamed from: a, reason: collision with root package name */
        public final K f35387a;

        /* renamed from: b, reason: collision with root package name */
        public final int f35388b;

        public b(K k10, int i10) {
            this.f35387a = k10;
            this.f35388b = i10;
        }

        @Override // xd.e0.h
        public E a() {
            return null;
        }

        @Override // xd.e0.h
        public final int c() {
            return this.f35388b;
        }

        @Override // xd.e0.h
        public final K getKey() {
            return this.f35387a;
        }
    }

    /* compiled from: MapMakerInternalMap.java */
    /* loaded from: classes2.dex */
    public final class b0 extends xd.e<K, V> {

        /* renamed from: a, reason: collision with root package name */
        public final K f35389a;

        /* renamed from: b, reason: collision with root package name */
        public V f35390b;

        public b0(K k10, V v4) {
            this.f35389a = k10;
            this.f35390b = v4;
        }

        @Override // xd.e, java.util.Map.Entry
        public final boolean equals(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            if (!this.f35389a.equals(entry.getKey()) || !this.f35390b.equals(entry.getValue())) {
                return false;
            }
            return true;
        }

        @Override // xd.e, java.util.Map.Entry
        public final K getKey() {
            return this.f35389a;
        }

        @Override // xd.e, java.util.Map.Entry
        public final V getValue() {
            return this.f35390b;
        }

        @Override // xd.e, java.util.Map.Entry
        public final int hashCode() {
            return this.f35389a.hashCode() ^ this.f35390b.hashCode();
        }

        @Override // java.util.Map.Entry
        public final V setValue(V v4) {
            V v10 = (V) e0.this.put(this.f35389a, v4);
            this.f35390b = v4;
            return v10;
        }
    }

    /* compiled from: MapMakerInternalMap.java */
    /* loaded from: classes2.dex */
    public static abstract class c<K, V, E extends h<K, V, E>> extends WeakReference<K> implements h<K, V, E> {

        /* renamed from: a, reason: collision with root package name */
        public final int f35392a;

        public c(ReferenceQueue<K> referenceQueue, K k10, int i10) {
            super(k10, referenceQueue);
            this.f35392a = i10;
        }

        @Override // xd.e0.h
        public E a() {
            return null;
        }

        @Override // xd.e0.h
        public final int c() {
            return this.f35392a;
        }

        @Override // xd.e0.h
        public final K getKey() {
            return get();
        }
    }

    /* compiled from: MapMakerInternalMap.java */
    /* loaded from: classes2.dex */
    public static final class d implements h<Object, Object, d> {
        public d() {
            throw new AssertionError();
        }

        @Override // xd.e0.h
        public final d a() {
            throw new AssertionError();
        }

        @Override // xd.e0.h
        public final int c() {
            throw new AssertionError();
        }

        @Override // xd.e0.h
        public final Object getKey() {
            throw new AssertionError();
        }

        @Override // xd.e0.h
        public final Object getValue() {
            throw new AssertionError();
        }
    }

    /* compiled from: MapMakerInternalMap.java */
    /* loaded from: classes2.dex */
    public final class e extends e0<K, V, E, S>.g<Map.Entry<K, V>> {
        public e(e0 e0Var) {
            super();
        }

        @Override // java.util.Iterator
        public final Object next() {
            return c();
        }
    }

    /* compiled from: MapMakerInternalMap.java */
    /* loaded from: classes2.dex */
    public final class f extends l<Map.Entry<K, V>> {
        public f() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final void clear() {
            e0.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean contains(Object obj) {
            Map.Entry entry;
            Object key;
            e0 e0Var;
            Object obj2;
            if (!(obj instanceof Map.Entry) || (key = (entry = (Map.Entry) obj).getKey()) == null || (obj2 = (e0Var = e0.this).get(key)) == null || !e0Var.f35382f.b().defaultEquivalence().c(entry.getValue(), obj2)) {
                return false;
            }
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean isEmpty() {
            return e0.this.isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public final Iterator<Map.Entry<K, V>> iterator() {
            return new e(e0.this);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean remove(Object obj) {
            Map.Entry entry;
            Object key;
            if (!(obj instanceof Map.Entry) || (key = (entry = (Map.Entry) obj).getKey()) == null || !e0.this.remove(key, entry.getValue())) {
                return false;
            }
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final int size() {
            return e0.this.size();
        }
    }

    /* compiled from: MapMakerInternalMap.java */
    /* loaded from: classes2.dex */
    public abstract class g<T> implements Iterator<T> {

        /* renamed from: a, reason: collision with root package name */
        public int f35394a;

        /* renamed from: b, reason: collision with root package name */
        public int f35395b = -1;

        /* renamed from: c, reason: collision with root package name */
        public m<K, V, E, S> f35396c;

        /* renamed from: d, reason: collision with root package name */
        public AtomicReferenceArray<E> f35397d;

        /* renamed from: e, reason: collision with root package name */
        public E f35398e;

        /* renamed from: f, reason: collision with root package name */
        public e0<K, V, E, S>.b0 f35399f;

        /* renamed from: i, reason: collision with root package name */
        public e0<K, V, E, S>.b0 f35400i;

        public g() {
            this.f35394a = e0.this.f35379c.length - 1;
            a();
        }

        public final void a() {
            boolean z10;
            this.f35399f = null;
            E e10 = this.f35398e;
            if (e10 != null) {
                while (true) {
                    E e11 = (E) e10.a();
                    this.f35398e = e11;
                    if (e11 == null) {
                        break;
                    }
                    if (b(e11)) {
                        z10 = true;
                        break;
                    }
                    e10 = this.f35398e;
                }
            }
            z10 = false;
            if (z10 || d()) {
                return;
            }
            while (true) {
                int i10 = this.f35394a;
                if (i10 >= 0) {
                    m<K, V, E, S>[] mVarArr = e0.this.f35379c;
                    this.f35394a = i10 - 1;
                    m<K, V, E, S> mVar = mVarArr[i10];
                    this.f35396c = mVar;
                    if (mVar.f35405b != 0) {
                        this.f35397d = this.f35396c.f35408e;
                        this.f35395b = r0.length() - 1;
                        if (d()) {
                            return;
                        }
                    }
                } else {
                    return;
                }
            }
        }

        public final boolean b(E e10) {
            Object value;
            e0 e0Var = e0.this;
            try {
                Object key = e10.getKey();
                e0Var.getClass();
                if (e10.getKey() == null) {
                    value = null;
                } else {
                    value = e10.getValue();
                }
                if (value != null) {
                    this.f35399f = new b0(key, value);
                    this.f35396c.g();
                    return true;
                }
                this.f35396c.g();
                return false;
            } catch (Throwable th2) {
                this.f35396c.g();
                throw th2;
            }
        }

        public final e0<K, V, E, S>.b0 c() {
            e0<K, V, E, S>.b0 b0Var = this.f35399f;
            if (b0Var != null) {
                this.f35400i = b0Var;
                a();
                return this.f35400i;
            }
            throw new NoSuchElementException();
        }

        public final boolean d() {
            while (true) {
                int i10 = this.f35395b;
                boolean z10 = false;
                if (i10 < 0) {
                    return false;
                }
                AtomicReferenceArray<E> atomicReferenceArray = this.f35397d;
                this.f35395b = i10 - 1;
                E e10 = atomicReferenceArray.get(i10);
                this.f35398e = e10;
                if (e10 != null) {
                    if (b(e10)) {
                        break;
                    }
                    E e11 = this.f35398e;
                    if (e11 != null) {
                        while (true) {
                            E e12 = (E) e11.a();
                            this.f35398e = e12;
                            if (e12 == null) {
                                break;
                            }
                            if (b(e12)) {
                                z10 = true;
                                break;
                            }
                            e11 = this.f35398e;
                        }
                    }
                    if (z10) {
                        break;
                    }
                }
            }
            return true;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            if (this.f35399f != null) {
                return true;
            }
            return false;
        }

        @Override // java.util.Iterator
        public final void remove() {
            boolean z10;
            if (this.f35400i != null) {
                z10 = true;
            } else {
                z10 = false;
            }
            aj.t.D("no calls to next() since the last call to remove()", z10);
            e0.this.remove(this.f35400i.f35389a);
            this.f35400i = null;
        }
    }

    /* compiled from: MapMakerInternalMap.java */
    /* loaded from: classes2.dex */
    public interface h<K, V, E extends h<K, V, E>> {
        E a();

        int c();

        K getKey();

        V getValue();
    }

    /* compiled from: MapMakerInternalMap.java */
    /* loaded from: classes2.dex */
    public interface i<K, V, E extends h<K, V, E>, S extends m<K, V, E, S>> {
        E a(S s10, K k10, int i10, E e10);

        n b();

        void c(S s10, E e10, V v4);

        S d(e0<K, V, E, S> e0Var, int i10);

        E e(S s10, E e10, E e11);
    }

    /* compiled from: MapMakerInternalMap.java */
    /* loaded from: classes2.dex */
    public final class j extends e0<K, V, E, S>.g<K> {
        public j(e0 e0Var) {
            super();
        }

        @Override // java.util.Iterator
        public final K next() {
            return c().f35389a;
        }
    }

    /* compiled from: MapMakerInternalMap.java */
    /* loaded from: classes2.dex */
    public final class k extends l<K> {
        public k() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final void clear() {
            e0.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean contains(Object obj) {
            return e0.this.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean isEmpty() {
            return e0.this.isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public final Iterator<K> iterator() {
            return new j(e0.this);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean remove(Object obj) {
            if (e0.this.remove(obj) != null) {
                return true;
            }
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final int size() {
            return e0.this.size();
        }
    }

    /* compiled from: MapMakerInternalMap.java */
    /* loaded from: classes2.dex */
    public static abstract class l<E> extends AbstractSet<E> {
        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final Object[] toArray() {
            return e0.a(this).toArray();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final <T> T[] toArray(T[] tArr) {
            return (T[]) e0.a(this).toArray(tArr);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: MapMakerInternalMap.java */
    /* loaded from: classes2.dex */
    public static abstract class n {
        public static final n STRONG = new a("STRONG", 0);
        public static final n WEAK = new b("WEAK", 1);
        private static final /* synthetic */ n[] $VALUES = $values();

        /* compiled from: MapMakerInternalMap.java */
        /* loaded from: classes2.dex */
        public enum a extends n {
            public a(String str, int i10) {
                super(str, i10, null);
            }

            @Override // xd.e0.n
            public wd.e<Object> defaultEquivalence() {
                return e.a.f34174a;
            }
        }

        /* compiled from: MapMakerInternalMap.java */
        /* loaded from: classes2.dex */
        public enum b extends n {
            public b(String str, int i10) {
                super(str, i10, null);
            }

            @Override // xd.e0.n
            public wd.e<Object> defaultEquivalence() {
                return e.b.f34175a;
            }
        }

        private static /* synthetic */ n[] $values() {
            return new n[]{STRONG, WEAK};
        }

        private n(String str, int i10) {
        }

        public static n valueOf(String str) {
            return (n) Enum.valueOf(n.class, str);
        }

        public static n[] values() {
            return (n[]) $VALUES.clone();
        }

        public abstract wd.e<Object> defaultEquivalence();

        public /* synthetic */ n(String str, int i10, a aVar) {
            this(str, i10);
        }
    }

    /* compiled from: MapMakerInternalMap.java */
    /* loaded from: classes2.dex */
    public static class o<K, V> extends b<K, V, o<K, V>> {

        /* renamed from: c, reason: collision with root package name */
        public volatile V f35410c;

        /* compiled from: MapMakerInternalMap.java */
        /* loaded from: classes2.dex */
        public static final class a<K, V> implements i<K, V, o<K, V>, p<K, V>> {

            /* renamed from: a, reason: collision with root package name */
            public static final a<?, ?> f35411a = new a<>();

            @Override // xd.e0.i
            public final h a(m mVar, Object obj, int i10, h hVar) {
                o oVar = (o) hVar;
                if (oVar == null) {
                    return new o(obj, i10);
                }
                return new b(obj, i10, oVar);
            }

            @Override // xd.e0.i
            public final n b() {
                return n.STRONG;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // xd.e0.i
            public final void c(m mVar, h hVar, Object obj) {
                ((o) hVar).f35410c = obj;
            }

            @Override // xd.e0.i
            public final m d(e0 e0Var, int i10) {
                return new p(e0Var, i10);
            }

            @Override // xd.e0.i
            public final h e(m mVar, h hVar, h hVar2) {
                o bVar;
                o oVar = (o) hVar;
                o oVar2 = (o) hVar2;
                K k10 = oVar.f35387a;
                int i10 = oVar.f35388b;
                if (oVar2 == null) {
                    bVar = new o(k10, i10);
                } else {
                    bVar = new b(k10, i10, oVar2);
                }
                bVar.f35410c = oVar.f35410c;
                return bVar;
            }
        }

        /* compiled from: MapMakerInternalMap.java */
        /* loaded from: classes2.dex */
        public static final class b<K, V> extends o<K, V> {

            /* renamed from: d, reason: collision with root package name */
            public final o<K, V> f35412d;

            public b(K k10, int i10, o<K, V> oVar) {
                super(k10, i10);
                this.f35412d = oVar;
            }

            @Override // xd.e0.b, xd.e0.h
            public final h a() {
                return this.f35412d;
            }
        }

        public o() {
            throw null;
        }

        public o(Object obj, int i10) {
            super(obj, i10);
            this.f35410c = null;
        }

        @Override // xd.e0.h
        public final V getValue() {
            return this.f35410c;
        }
    }

    /* compiled from: MapMakerInternalMap.java */
    /* loaded from: classes2.dex */
    public static class q<K, V> extends b<K, V, q<K, V>> implements y<K, V, q<K, V>> {

        /* renamed from: c, reason: collision with root package name */
        public volatile z<K, V, q<K, V>> f35413c;

        /* compiled from: MapMakerInternalMap.java */
        /* loaded from: classes2.dex */
        public static final class a<K, V> implements i<K, V, q<K, V>, r<K, V>> {

            /* renamed from: a, reason: collision with root package name */
            public static final a<?, ?> f35414a = new a<>();

            @Override // xd.e0.i
            public final h a(m mVar, Object obj, int i10, h hVar) {
                q qVar = (q) hVar;
                if (qVar == null) {
                    return new q(obj, i10);
                }
                return new b(obj, i10, qVar);
            }

            @Override // xd.e0.i
            public final n b() {
                return n.WEAK;
            }

            @Override // xd.e0.i
            public final void c(m mVar, h hVar, Object obj) {
                q qVar = (q) hVar;
                z<K, V, q<K, V>> zVar = qVar.f35413c;
                qVar.f35413c = new a0(((r) mVar).f35416p, obj, qVar);
                zVar.clear();
            }

            @Override // xd.e0.i
            public final m d(e0 e0Var, int i10) {
                return new r(e0Var, i10);
            }

            @Override // xd.e0.i
            public final h e(m mVar, h hVar, h hVar2) {
                boolean z10;
                q bVar;
                r rVar = (r) mVar;
                q qVar = (q) hVar;
                q qVar2 = (q) hVar2;
                int i10 = m.f35403i;
                if (qVar.getValue() == null) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (z10) {
                    return null;
                }
                K k10 = qVar.f35387a;
                int i11 = qVar.f35388b;
                if (qVar2 == null) {
                    bVar = new q(k10, i11);
                } else {
                    bVar = new b(k10, i11, qVar2);
                }
                bVar.f35413c = qVar.f35413c.a(rVar.f35416p, bVar);
                return bVar;
            }
        }

        /* compiled from: MapMakerInternalMap.java */
        /* loaded from: classes2.dex */
        public static final class b<K, V> extends q<K, V> {

            /* renamed from: d, reason: collision with root package name */
            public final q<K, V> f35415d;

            public b(K k10, int i10, q<K, V> qVar) {
                super(k10, i10);
                this.f35415d = qVar;
            }

            @Override // xd.e0.b, xd.e0.h
            public final h a() {
                return this.f35415d;
            }
        }

        public q() {
            throw null;
        }

        public q(Object obj, int i10) {
            super(obj, i10);
            this.f35413c = e0.f35376r;
        }

        @Override // xd.e0.y
        public final z<K, V, q<K, V>> b() {
            return this.f35413c;
        }

        @Override // xd.e0.h
        public final V getValue() {
            return this.f35413c.get();
        }
    }

    /* compiled from: MapMakerInternalMap.java */
    /* loaded from: classes2.dex */
    public final class s extends e0<K, V, E, S>.g<V> {
        public s(e0 e0Var) {
            super();
        }

        @Override // java.util.Iterator
        public final V next() {
            return c().f35390b;
        }
    }

    /* compiled from: MapMakerInternalMap.java */
    /* loaded from: classes2.dex */
    public final class t extends AbstractCollection<V> {
        public t() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final void clear() {
            e0.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final boolean contains(Object obj) {
            return e0.this.containsValue(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final boolean isEmpty() {
            return e0.this.isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public final Iterator<V> iterator() {
            return new s(e0.this);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final int size() {
            return e0.this.size();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final Object[] toArray() {
            return e0.a(this).toArray();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final <T> T[] toArray(T[] tArr) {
            return (T[]) e0.a(this).toArray(tArr);
        }
    }

    /* compiled from: MapMakerInternalMap.java */
    /* loaded from: classes2.dex */
    public static class u<K, V> extends c<K, V, u<K, V>> {

        /* renamed from: b, reason: collision with root package name */
        public volatile V f35418b;

        /* compiled from: MapMakerInternalMap.java */
        /* loaded from: classes2.dex */
        public static final class a<K, V> implements i<K, V, u<K, V>, v<K, V>> {

            /* renamed from: a, reason: collision with root package name */
            public static final a<?, ?> f35419a = new a<>();

            @Override // xd.e0.i
            public final h a(m mVar, Object obj, int i10, h hVar) {
                v vVar = (v) mVar;
                u uVar = (u) hVar;
                if (uVar == null) {
                    return new u(vVar.f35421p, obj, i10);
                }
                return new b(vVar.f35421p, obj, i10, uVar);
            }

            @Override // xd.e0.i
            public final n b() {
                return n.STRONG;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // xd.e0.i
            public final void c(m mVar, h hVar, Object obj) {
                ((u) hVar).f35418b = obj;
            }

            @Override // xd.e0.i
            public final m d(e0 e0Var, int i10) {
                return new v(e0Var, i10);
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r6v2, types: [xd.e0$u] */
            @Override // xd.e0.i
            public final h e(m mVar, h hVar, h hVar2) {
                b bVar;
                v vVar = (v) mVar;
                u uVar = (u) hVar;
                u uVar2 = (u) hVar2;
                K k10 = uVar.get();
                if (k10 == null) {
                    return null;
                }
                int i10 = uVar.f35392a;
                if (uVar2 == null) {
                    bVar = new u(vVar.f35421p, k10, i10);
                } else {
                    bVar = new b(vVar.f35421p, k10, i10, uVar2);
                }
                bVar.f35418b = uVar.f35418b;
                return bVar;
            }
        }

        /* compiled from: MapMakerInternalMap.java */
        /* loaded from: classes2.dex */
        public static final class b<K, V> extends u<K, V> {

            /* renamed from: c, reason: collision with root package name */
            public final u<K, V> f35420c;

            public b(ReferenceQueue referenceQueue, Object obj, int i10, u uVar) {
                super(referenceQueue, obj, i10);
                this.f35420c = uVar;
            }

            @Override // xd.e0.c, xd.e0.h
            public final h a() {
                return this.f35420c;
            }
        }

        public u() {
            throw null;
        }

        public u(ReferenceQueue referenceQueue, Object obj, int i10) {
            super(referenceQueue, obj, i10);
            this.f35418b = null;
        }

        @Override // xd.e0.h
        public final V getValue() {
            return this.f35418b;
        }
    }

    /* compiled from: MapMakerInternalMap.java */
    /* loaded from: classes2.dex */
    public static class w<K, V> extends c<K, V, w<K, V>> implements y<K, V, w<K, V>> {

        /* renamed from: b, reason: collision with root package name */
        public volatile z<K, V, w<K, V>> f35422b;

        /* compiled from: MapMakerInternalMap.java */
        /* loaded from: classes2.dex */
        public static final class a<K, V> implements i<K, V, w<K, V>, x<K, V>> {

            /* renamed from: a, reason: collision with root package name */
            public static final a<?, ?> f35423a = new a<>();

            @Override // xd.e0.i
            public final h a(m mVar, Object obj, int i10, h hVar) {
                x xVar = (x) mVar;
                w wVar = (w) hVar;
                if (wVar == null) {
                    return new w(xVar.f35425p, obj, i10);
                }
                return new b(xVar.f35425p, obj, i10, wVar);
            }

            @Override // xd.e0.i
            public final n b() {
                return n.WEAK;
            }

            @Override // xd.e0.i
            public final void c(m mVar, h hVar, Object obj) {
                w wVar = (w) hVar;
                z<K, V, w<K, V>> zVar = wVar.f35422b;
                wVar.f35422b = new a0(((x) mVar).f35426q, obj, wVar);
                zVar.clear();
            }

            @Override // xd.e0.i
            public final m d(e0 e0Var, int i10) {
                return new x(e0Var, i10);
            }

            @Override // xd.e0.i
            public final h e(m mVar, h hVar, h hVar2) {
                boolean z10;
                w bVar;
                x xVar = (x) mVar;
                w wVar = (w) hVar;
                w wVar2 = (w) hVar2;
                K k10 = wVar.get();
                if (k10 != null) {
                    int i10 = m.f35403i;
                    if (wVar.getValue() == null) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (!z10) {
                        int i11 = wVar.f35392a;
                        if (wVar2 == null) {
                            bVar = new w(xVar.f35425p, k10, i11);
                        } else {
                            bVar = new b(xVar.f35425p, k10, i11, wVar2);
                        }
                        bVar.f35422b = wVar.f35422b.a(xVar.f35426q, bVar);
                        return bVar;
                    }
                }
                return null;
            }
        }

        /* compiled from: MapMakerInternalMap.java */
        /* loaded from: classes2.dex */
        public static final class b<K, V> extends w<K, V> {

            /* renamed from: c, reason: collision with root package name */
            public final w<K, V> f35424c;

            public b(ReferenceQueue<K> referenceQueue, K k10, int i10, w<K, V> wVar) {
                super(referenceQueue, k10, i10);
                this.f35424c = wVar;
            }

            @Override // xd.e0.c, xd.e0.h
            public final h a() {
                return this.f35424c;
            }
        }

        public w(ReferenceQueue<K> referenceQueue, K k10, int i10) {
            super(referenceQueue, k10, i10);
            this.f35422b = e0.f35376r;
        }

        @Override // xd.e0.y
        public final z<K, V, w<K, V>> b() {
            return this.f35422b;
        }

        @Override // xd.e0.h
        public final V getValue() {
            return this.f35422b.get();
        }
    }

    /* compiled from: MapMakerInternalMap.java */
    /* loaded from: classes2.dex */
    public interface y<K, V, E extends h<K, V, E>> extends h<K, V, E> {
        z<K, V, E> b();
    }

    /* compiled from: MapMakerInternalMap.java */
    /* loaded from: classes2.dex */
    public interface z<K, V, E extends h<K, V, E>> {
        z a(ReferenceQueue referenceQueue, y yVar);

        E b();

        void clear();

        V get();
    }

    public e0(d0 d0Var, i<K, V, E, S> iVar) {
        this.f35381e = (wd.e) wd.h.a(null, d0Var.a().defaultEquivalence());
        this.f35382f = iVar;
        int min = Math.min(16, 1073741824);
        int i10 = 0;
        int i11 = 1;
        int i12 = 0;
        int i13 = 1;
        while (i13 < this.f35380d) {
            i12++;
            i13 <<= 1;
        }
        this.f35378b = 32 - i12;
        this.f35377a = i13 - 1;
        this.f35379c = new m[i13];
        int i14 = min / i13;
        while (i11 < (i13 * i14 < min ? i14 + 1 : i14)) {
            i11 <<= 1;
        }
        while (true) {
            m<K, V, E, S>[] mVarArr = this.f35379c;
            if (i10 < mVarArr.length) {
                mVarArr[i10] = this.f35382f.d(this, i11);
                i10++;
            } else {
                return;
            }
        }
    }

    public static ArrayList a(Collection collection) {
        ArrayList arrayList = new ArrayList(collection.size());
        Iterator it = collection.iterator();
        it.getClass();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        m<K, V, E, S>[] mVarArr = this.f35379c;
        int length = mVarArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            m<K, V, E, S> mVar = mVarArr[i10];
            if (mVar.f35405b != 0) {
                mVar.lock();
                try {
                    AtomicReferenceArray<E> atomicReferenceArray = mVar.f35408e;
                    for (int i11 = 0; i11 < atomicReferenceArray.length(); i11++) {
                        atomicReferenceArray.set(i11, null);
                    }
                    mVar.e();
                    mVar.f35409f.set(0);
                    mVar.f35406c++;
                    mVar.f35405b = 0;
                } finally {
                    mVar.unlock();
                }
            }
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        h d5;
        boolean z10 = false;
        if (obj == null) {
            return false;
        }
        int d10 = d(obj);
        m<K, V, E, S> e10 = e(d10);
        e10.getClass();
        try {
            if (e10.f35405b != 0 && (d5 = e10.d(d10, obj)) != null) {
                if (d5.getValue() != null) {
                    z10 = true;
                }
            }
            return z10;
        } finally {
            e10.g();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1, types: [int] */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v1, types: [int] */
    /* JADX WARN: Type inference failed for: r13v3 */
    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsValue(Object obj) {
        Object value;
        boolean z10 = false;
        if (obj == null) {
            return false;
        }
        m<K, V, E, S>[] mVarArr = this.f35379c;
        long j10 = -1;
        int i10 = 0;
        while (i10 < 3) {
            int length = mVarArr.length;
            long j11 = 0;
            for (?? r10 = z10; r10 < length; r10++) {
                m<K, V, E, S> mVar = mVarArr[r10];
                int i11 = mVar.f35405b;
                AtomicReferenceArray<E> atomicReferenceArray = mVar.f35408e;
                for (?? r13 = z10; r13 < atomicReferenceArray.length(); r13++) {
                    for (E e10 = atomicReferenceArray.get(r13); e10 != null; e10 = e10.a()) {
                        if (e10.getKey() == null) {
                            mVar.m();
                        } else {
                            value = e10.getValue();
                            if (value == null) {
                                mVar.m();
                            }
                            if (value == null && this.f35382f.b().defaultEquivalence().c(obj, value)) {
                                return true;
                            }
                        }
                        value = null;
                        if (value == null) {
                        }
                    }
                }
                j11 += mVar.f35406c;
                z10 = false;
            }
            if (j11 == j10) {
                return false;
            }
            i10++;
            j10 = j11;
            z10 = false;
        }
        return z10;
    }

    public final int d(Object obj) {
        int b9;
        wd.e<Object> eVar = this.f35381e;
        if (obj == null) {
            eVar.getClass();
            b9 = 0;
        } else {
            b9 = eVar.b(obj);
        }
        int i10 = b9 + ((b9 << 15) ^ (-12931));
        int i11 = i10 ^ (i10 >>> 10);
        int i12 = i11 + (i11 << 3);
        int i13 = i12 ^ (i12 >>> 6);
        int i14 = (i13 << 2) + (i13 << 14) + i13;
        return (i14 >>> 16) ^ i14;
    }

    public final m<K, V, E, S> e(int i10) {
        return this.f35379c[(i10 >>> this.f35378b) & this.f35377a];
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set<Map.Entry<K, V>> entrySet() {
        f fVar = this.f35385q;
        if (fVar == null) {
            f fVar2 = new f();
            this.f35385q = fVar2;
            return fVar2;
        }
        return fVar;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final V get(Object obj) {
        V v4 = null;
        if (obj == null) {
            return null;
        }
        int d5 = d(obj);
        m<K, V, E, S> e10 = e(d5);
        e10.getClass();
        try {
            h d10 = e10.d(d5, obj);
            if (d10 != null && (v4 = (V) d10.getValue()) == null) {
                e10.m();
            }
            return v4;
        } finally {
            e10.g();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean isEmpty() {
        m<K, V, E, S>[] mVarArr = this.f35379c;
        long j10 = 0;
        for (int i10 = 0; i10 < mVarArr.length; i10++) {
            if (mVarArr[i10].f35405b != 0) {
                return false;
            }
            j10 += mVarArr[i10].f35406c;
        }
        if (j10 == 0) {
            return true;
        }
        for (int i11 = 0; i11 < mVarArr.length; i11++) {
            if (mVarArr[i11].f35405b != 0) {
                return false;
            }
            j10 -= mVarArr[i11].f35406c;
        }
        if (j10 != 0) {
            return false;
        }
        return true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set<K> keySet() {
        k kVar = this.f35383i;
        if (kVar == null) {
            k kVar2 = new k();
            this.f35383i = kVar2;
            return kVar2;
        }
        return kVar;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final V put(K k10, V v4) {
        k10.getClass();
        v4.getClass();
        int d5 = d(k10);
        return (V) e(d5).h(d5, k10, v4, false);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void putAll(Map<? extends K, ? extends V> map) {
        for (Map.Entry<? extends K, ? extends V> entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public final V putIfAbsent(K k10, V v4) {
        k10.getClass();
        v4.getClass();
        int d5 = d(k10);
        return (V) e(d5).h(d5, k10, v4, true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x003a, code lost:
    
        r11 = (V) r7.getValue();
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x003e, code lost:
    
        if (r11 == null) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x004c, code lost:
    
        r2.f35406c++;
        r0 = r2.i(r6, r7);
        r1 = r2.f35405b - 1;
        r3.set(r4, r0);
        r2.f35405b = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:?, code lost:
    
        return r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0045, code lost:
    
        if (r7.getValue() != null) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0047, code lost:
    
        r1 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x004a, code lost:
    
        if (r1 == false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0049, code lost:
    
        r1 = false;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractMap, java.util.Map
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final V remove(Object obj) {
        if (obj == null) {
            return null;
        }
        int d5 = d(obj);
        m<K, V, E, S> e10 = e(d5);
        e10.lock();
        try {
            e10.j();
            AtomicReferenceArray<E> atomicReferenceArray = e10.f35408e;
            int length = (atomicReferenceArray.length() - 1) & d5;
            h hVar = (h) atomicReferenceArray.get(length);
            h hVar2 = hVar;
            while (true) {
                if (hVar2 == null) {
                    break;
                }
                Object key = hVar2.getKey();
                if (hVar2.c() == d5 && key != null && e10.f35404a.f35381e.c(obj, key)) {
                    break;
                }
                hVar2 = hVar2.a();
            }
            return null;
        } finally {
            e10.unlock();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0075, code lost:
    
        return null;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final V replace(K k10, V v4) {
        k10.getClass();
        v4.getClass();
        int d5 = d(k10);
        m<K, V, E, S> e10 = e(d5);
        e10.lock();
        try {
            e10.j();
            AtomicReferenceArray<E> atomicReferenceArray = e10.f35408e;
            int length = (atomicReferenceArray.length() - 1) & d5;
            h hVar = (h) atomicReferenceArray.get(length);
            h hVar2 = hVar;
            while (true) {
                if (hVar2 == null) {
                    break;
                }
                Object key = hVar2.getKey();
                if (hVar2.c() == d5 && key != null && e10.f35404a.f35381e.c(k10, key)) {
                    V v10 = (V) hVar2.getValue();
                    if (v10 == null) {
                        if (hVar2.getValue() == null) {
                            e10.f35406c++;
                            h i10 = e10.i(hVar, hVar2);
                            int i11 = e10.f35405b - 1;
                            atomicReferenceArray.set(length, i10);
                            e10.f35405b = i11;
                        }
                    } else {
                        e10.f35406c++;
                        e10.l(hVar2, v4);
                        return v10;
                    }
                } else {
                    hVar2 = hVar2.a();
                }
            }
        } finally {
            e10.unlock();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        long j10 = 0;
        for (int i10 = 0; i10 < this.f35379c.length; i10++) {
            j10 += r0[i10].f35405b;
        }
        return ae.a.c(j10);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection<V> values() {
        t tVar = this.f35384p;
        if (tVar == null) {
            t tVar2 = new t();
            this.f35384p = tVar2;
            return tVar2;
        }
        return tVar;
    }

    /* compiled from: MapMakerInternalMap.java */
    /* loaded from: classes2.dex */
    public class a implements z<Object, Object, d> {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // xd.e0.z
        public final z a(ReferenceQueue referenceQueue, y yVar) {
            return this;
        }

        @Override // xd.e0.z
        public final /* bridge */ /* synthetic */ d b() {
            return null;
        }

        @Override // xd.e0.z
        public final Object get() {
            return null;
        }

        @Override // xd.e0.z
        public final void clear() {
        }
    }

    /* compiled from: MapMakerInternalMap.java */
    /* loaded from: classes2.dex */
    public static abstract class m<K, V, E extends h<K, V, E>, S extends m<K, V, E, S>> extends ReentrantLock {

        /* renamed from: i, reason: collision with root package name */
        public static final /* synthetic */ int f35403i = 0;

        /* renamed from: a, reason: collision with root package name */
        @Weak
        public final e0<K, V, E, S> f35404a;

        /* renamed from: b, reason: collision with root package name */
        public volatile int f35405b;

        /* renamed from: c, reason: collision with root package name */
        public int f35406c;

        /* renamed from: d, reason: collision with root package name */
        public int f35407d;

        /* renamed from: e, reason: collision with root package name */
        public volatile AtomicReferenceArray<E> f35408e;

        /* renamed from: f, reason: collision with root package name */
        public final AtomicInteger f35409f = new AtomicInteger();

        public m(e0<K, V, E, S> e0Var, int i10) {
            this.f35404a = e0Var;
            AtomicReferenceArray<E> atomicReferenceArray = new AtomicReferenceArray<>(i10);
            this.f35407d = (atomicReferenceArray.length() * 3) / 4;
            this.f35408e = atomicReferenceArray;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final void a(ReferenceQueue<K> referenceQueue) {
            int i10 = 0;
            do {
                Reference<? extends K> poll = referenceQueue.poll();
                if (poll != null) {
                    h hVar = (h) poll;
                    e0<K, V, E, S> e0Var = this.f35404a;
                    e0Var.getClass();
                    int c10 = hVar.c();
                    m<K, V, E, S> e10 = e0Var.e(c10);
                    e10.lock();
                    try {
                        AtomicReferenceArray<E> atomicReferenceArray = e10.f35408e;
                        int length = c10 & (atomicReferenceArray.length() - 1);
                        h hVar2 = (h) atomicReferenceArray.get(length);
                        h hVar3 = hVar2;
                        while (true) {
                            if (hVar3 == null) {
                                break;
                            }
                            if (hVar3 == hVar) {
                                e10.f35406c++;
                                h i11 = e10.i(hVar2, hVar3);
                                int i12 = e10.f35405b - 1;
                                atomicReferenceArray.set(length, i11);
                                e10.f35405b = i12;
                                break;
                            }
                            hVar3 = hVar3.a();
                        }
                        e10.unlock();
                        i10++;
                    } catch (Throwable th2) {
                        e10.unlock();
                        throw th2;
                    }
                } else {
                    return;
                }
            } while (i10 != 16);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final void b(ReferenceQueue<V> referenceQueue) {
            int i10 = 0;
            do {
                Reference<? extends V> poll = referenceQueue.poll();
                if (poll != null) {
                    z<K, V, E> zVar = (z) poll;
                    e0<K, V, E, S> e0Var = this.f35404a;
                    e0Var.getClass();
                    E b9 = zVar.b();
                    int c10 = b9.c();
                    m<K, V, E, S> e10 = e0Var.e(c10);
                    Object key = b9.getKey();
                    e10.lock();
                    try {
                        AtomicReferenceArray<E> atomicReferenceArray = e10.f35408e;
                        int length = (atomicReferenceArray.length() - 1) & c10;
                        h hVar = (h) atomicReferenceArray.get(length);
                        h hVar2 = hVar;
                        while (true) {
                            if (hVar2 == null) {
                                break;
                            }
                            Object key2 = hVar2.getKey();
                            if (hVar2.c() == c10 && key2 != null && e10.f35404a.f35381e.c(key, key2)) {
                                if (((y) hVar2).b() == zVar) {
                                    e10.f35406c++;
                                    h i11 = e10.i(hVar, hVar2);
                                    int i12 = e10.f35405b - 1;
                                    atomicReferenceArray.set(length, i11);
                                    e10.f35405b = i12;
                                }
                            } else {
                                hVar2 = hVar2.a();
                            }
                        }
                        e10.unlock();
                        i10++;
                    } catch (Throwable th2) {
                        e10.unlock();
                        throw th2;
                    }
                } else {
                    return;
                }
            } while (i10 != 16);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final void c() {
            AtomicReferenceArray<E> atomicReferenceArray = this.f35408e;
            int length = atomicReferenceArray.length();
            if (length >= 1073741824) {
                return;
            }
            int i10 = this.f35405b;
            qq.g gVar = (AtomicReferenceArray<E>) new AtomicReferenceArray(length << 1);
            this.f35407d = (gVar.length() * 3) / 4;
            int length2 = gVar.length() - 1;
            for (int i11 = 0; i11 < length; i11++) {
                E e10 = atomicReferenceArray.get(i11);
                if (e10 != null) {
                    h a10 = e10.a();
                    int c10 = e10.c() & length2;
                    if (a10 == null) {
                        gVar.set(c10, e10);
                    } else {
                        h hVar = e10;
                        while (a10 != null) {
                            int c11 = a10.c() & length2;
                            if (c11 != c10) {
                                hVar = a10;
                                c10 = c11;
                            }
                            a10 = a10.a();
                        }
                        gVar.set(c10, hVar);
                        while (e10 != hVar) {
                            int c12 = e10.c() & length2;
                            h e11 = this.f35404a.f35382f.e(k(), e10, (h) gVar.get(c12));
                            if (e11 != null) {
                                gVar.set(c12, e11);
                            } else {
                                i10--;
                            }
                            e10 = e10.a();
                        }
                    }
                }
            }
            this.f35408e = gVar;
            this.f35405b = i10;
        }

        public final h d(int i10, Object obj) {
            if (this.f35405b != 0) {
                for (E e10 = this.f35408e.get((r0.length() - 1) & i10); e10 != null; e10 = e10.a()) {
                    if (e10.c() == i10) {
                        Object key = e10.getKey();
                        if (key == null) {
                            m();
                        } else if (this.f35404a.f35381e.c(obj, key)) {
                            return e10;
                        }
                    }
                }
            }
            return null;
        }

        public final void g() {
            if ((this.f35409f.incrementAndGet() & 63) == 0) {
                j();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final Object h(int i10, Object obj, Object obj2, boolean z10) {
            lock();
            try {
                j();
                int i11 = this.f35405b + 1;
                if (i11 > this.f35407d) {
                    c();
                    i11 = this.f35405b + 1;
                }
                AtomicReferenceArray<E> atomicReferenceArray = this.f35408e;
                int length = (atomicReferenceArray.length() - 1) & i10;
                h hVar = (h) atomicReferenceArray.get(length);
                for (h hVar2 = hVar; hVar2 != null; hVar2 = hVar2.a()) {
                    Object key = hVar2.getKey();
                    if (hVar2.c() == i10 && key != null && this.f35404a.f35381e.c(obj, key)) {
                        Object value = hVar2.getValue();
                        if (value == null) {
                            this.f35406c++;
                            l(hVar2, obj2);
                            this.f35405b = this.f35405b;
                            return null;
                        }
                        if (z10) {
                            return value;
                        }
                        this.f35406c++;
                        l(hVar2, obj2);
                        return value;
                    }
                }
                this.f35406c++;
                h a10 = this.f35404a.f35382f.a(k(), obj, i10, hVar);
                l(a10, obj2);
                atomicReferenceArray.set(length, a10);
                this.f35405b = i11;
                return null;
            } finally {
                unlock();
            }
        }

        public final E i(E e10, E e11) {
            int i10 = this.f35405b;
            E e12 = (E) e11.a();
            while (e10 != e11) {
                Object e13 = this.f35404a.f35382f.e(k(), e10, e12);
                if (e13 != null) {
                    e12 = (E) e13;
                } else {
                    i10--;
                }
                e10 = (E) e10.a();
            }
            this.f35405b = i10;
            return e12;
        }

        public final void j() {
            if (tryLock()) {
                try {
                    f();
                    this.f35409f.set(0);
                } finally {
                    unlock();
                }
            }
        }

        public abstract S k();

        public final void l(E e10, V v4) {
            this.f35404a.f35382f.c(k(), e10, v4);
        }

        public final void m() {
            if (tryLock()) {
                try {
                    f();
                } finally {
                    unlock();
                }
            }
        }

        public void e() {
        }

        public void f() {
        }
    }

    /* compiled from: MapMakerInternalMap.java */
    /* loaded from: classes2.dex */
    public static final class p<K, V> extends m<K, V, o<K, V>, p<K, V>> {
        public p(e0<K, V, o<K, V>, p<K, V>> e0Var, int i10) {
            super(e0Var, i10);
        }

        @Override // xd.e0.m
        public final m k() {
            return this;
        }
    }

    /* compiled from: MapMakerInternalMap.java */
    /* loaded from: classes2.dex */
    public static final class r<K, V> extends m<K, V, q<K, V>, r<K, V>> {

        /* renamed from: p, reason: collision with root package name */
        public final ReferenceQueue<V> f35416p;

        public r(e0<K, V, q<K, V>, r<K, V>> e0Var, int i10) {
            super(e0Var, i10);
            this.f35416p = new ReferenceQueue<>();
        }

        @Override // xd.e0.m
        public final void e() {
            do {
            } while (this.f35416p.poll() != null);
        }

        @Override // xd.e0.m
        public final void f() {
            b(this.f35416p);
        }

        @Override // xd.e0.m
        public final m k() {
            return this;
        }
    }

    /* compiled from: MapMakerInternalMap.java */
    /* loaded from: classes2.dex */
    public static final class v<K, V> extends m<K, V, u<K, V>, v<K, V>> {

        /* renamed from: p, reason: collision with root package name */
        public final ReferenceQueue<K> f35421p;

        public v(e0<K, V, u<K, V>, v<K, V>> e0Var, int i10) {
            super(e0Var, i10);
            this.f35421p = new ReferenceQueue<>();
        }

        @Override // xd.e0.m
        public final void e() {
            do {
            } while (this.f35421p.poll() != null);
        }

        @Override // xd.e0.m
        public final void f() {
            a(this.f35421p);
        }

        @Override // xd.e0.m
        public final m k() {
            return this;
        }
    }

    /* compiled from: MapMakerInternalMap.java */
    /* loaded from: classes2.dex */
    public static final class x<K, V> extends m<K, V, w<K, V>, x<K, V>> {

        /* renamed from: p, reason: collision with root package name */
        public final ReferenceQueue<K> f35425p;

        /* renamed from: q, reason: collision with root package name */
        public final ReferenceQueue<V> f35426q;

        public x(e0<K, V, w<K, V>, x<K, V>> e0Var, int i10) {
            super(e0Var, i10);
            this.f35425p = new ReferenceQueue<>();
            this.f35426q = new ReferenceQueue<>();
        }

        @Override // xd.e0.m
        public final void e() {
            do {
            } while (this.f35425p.poll() != null);
        }

        @Override // xd.e0.m
        public final void f() {
            a(this.f35425p);
            b(this.f35426q);
        }

        @Override // xd.e0.m
        public final m k() {
            return this;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0051, code lost:
    
        if (r2.f35404a.f35382f.b().defaultEquivalence().c(r12, r7.getValue()) == false) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0053, code lost:
    
        r0 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0060, code lost:
    
        r2.f35406c++;
        r11 = r2.i(r6, r7);
        r12 = r2.f35405b - 1;
        r3.set(r4, r11);
        r2.f35405b = r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0059, code lost:
    
        if (r7.getValue() != null) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x005b, code lost:
    
        r11 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x005e, code lost:
    
        if (r11 == false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x005d, code lost:
    
        r11 = false;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean remove(Object obj, Object obj2) {
        boolean z10 = false;
        if (obj == null || obj2 == null) {
            return false;
        }
        int d5 = d(obj);
        m<K, V, E, S> e10 = e(d5);
        e10.lock();
        try {
            e10.j();
            AtomicReferenceArray<E> atomicReferenceArray = e10.f35408e;
            int length = (atomicReferenceArray.length() - 1) & d5;
            h hVar = (h) atomicReferenceArray.get(length);
            h hVar2 = hVar;
            while (true) {
                if (hVar2 == null) {
                    break;
                }
                Object key = hVar2.getKey();
                if (hVar2.c() == d5 && key != null && e10.f35404a.f35381e.c(obj, key)) {
                    break;
                }
                hVar2 = hVar2.a();
            }
            return z10;
        } finally {
            e10.unlock();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public final boolean replace(K k10, V v4, V v10) {
        k10.getClass();
        v10.getClass();
        if (v4 == null) {
            return false;
        }
        int d5 = d(k10);
        m<K, V, E, S> e10 = e(d5);
        e10.lock();
        try {
            e10.j();
            AtomicReferenceArray<E> atomicReferenceArray = e10.f35408e;
            int length = (atomicReferenceArray.length() - 1) & d5;
            h hVar = (h) atomicReferenceArray.get(length);
            h hVar2 = hVar;
            while (true) {
                if (hVar2 == null) {
                    break;
                }
                Object key = hVar2.getKey();
                if (hVar2.c() == d5 && key != null && e10.f35404a.f35381e.c(k10, key)) {
                    Object value = hVar2.getValue();
                    if (value == null) {
                        if (hVar2.getValue() == null) {
                            e10.f35406c++;
                            h i10 = e10.i(hVar, hVar2);
                            int i11 = e10.f35405b - 1;
                            atomicReferenceArray.set(length, i10);
                            e10.f35405b = i11;
                        }
                    } else if (e10.f35404a.f35382f.b().defaultEquivalence().c(v4, value)) {
                        e10.f35406c++;
                        e10.l(hVar2, v10);
                        return true;
                    }
                } else {
                    hVar2 = hVar2.a();
                }
            }
            return false;
        } finally {
            e10.unlock();
        }
    }
}
