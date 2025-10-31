package re;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* compiled from: Component.java */
/* loaded from: classes2.dex */
public final class a<T> {

    /* renamed from: a, reason: collision with root package name */
    public final String f29613a;

    /* renamed from: b, reason: collision with root package name */
    public final Set<q<? super T>> f29614b;

    /* renamed from: c, reason: collision with root package name */
    public final Set<k> f29615c;

    /* renamed from: d, reason: collision with root package name */
    public final int f29616d;

    /* renamed from: e, reason: collision with root package name */
    public final int f29617e;

    /* renamed from: f, reason: collision with root package name */
    public final d<T> f29618f;

    /* renamed from: g, reason: collision with root package name */
    public final Set<Class<?>> f29619g;

    public a(String str, Set<q<? super T>> set, Set<k> set2, int i10, int i11, d<T> dVar, Set<Class<?>> set3) {
        this.f29613a = str;
        this.f29614b = Collections.unmodifiableSet(set);
        this.f29615c = Collections.unmodifiableSet(set2);
        this.f29616d = i10;
        this.f29617e = i11;
        this.f29618f = dVar;
        this.f29619g = Collections.unmodifiableSet(set3);
    }

    public static <T> C0409a<T> a(Class<T> cls) {
        return new C0409a<>(cls, new Class[0]);
    }

    public static <T> C0409a<T> b(q<T> qVar) {
        return new C0409a<>(qVar, new q[0]);
    }

    @SafeVarargs
    public static <T> a<T> c(T t7, Class<T> cls, Class<? super T>... clsArr) {
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        hashSet.add(q.a(cls));
        for (Class<? super T> cls2 : clsArr) {
            if (cls2 != null) {
                hashSet.add(q.a(cls2));
            } else {
                throw new NullPointerException("Null interface");
            }
        }
        return new a<>(null, new HashSet(hashSet), new HashSet(hashSet2), 0, 0, new a1.c(t7, 0), hashSet3);
    }

    public final String toString() {
        return "Component<" + Arrays.toString(this.f29614b.toArray()) + ">{" + this.f29616d + ", type=" + this.f29617e + ", deps=" + Arrays.toString(this.f29615c.toArray()) + "}";
    }

    /* compiled from: Component.java */
    /* renamed from: re.a$a, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static class C0409a<T> {

        /* renamed from: a, reason: collision with root package name */
        public String f29620a = null;

        /* renamed from: b, reason: collision with root package name */
        public final HashSet f29621b;

        /* renamed from: c, reason: collision with root package name */
        public final HashSet f29622c;

        /* renamed from: d, reason: collision with root package name */
        public int f29623d;

        /* renamed from: e, reason: collision with root package name */
        public int f29624e;

        /* renamed from: f, reason: collision with root package name */
        public d<T> f29625f;

        /* renamed from: g, reason: collision with root package name */
        public final HashSet f29626g;

        public C0409a(Class cls, Class[] clsArr) {
            HashSet hashSet = new HashSet();
            this.f29621b = hashSet;
            this.f29622c = new HashSet();
            this.f29623d = 0;
            this.f29624e = 0;
            this.f29626g = new HashSet();
            hashSet.add(q.a(cls));
            for (Class cls2 : clsArr) {
                if (cls2 != null) {
                    this.f29621b.add(q.a(cls2));
                } else {
                    throw new NullPointerException("Null interface");
                }
            }
        }

        public final void a(k kVar) {
            if (!this.f29621b.contains(kVar.f29645a)) {
                this.f29622c.add(kVar);
                return;
            }
            throw new IllegalArgumentException("Components are not allowed to depend on interfaces they themselves provide.");
        }

        public final a<T> b() {
            boolean z10;
            if (this.f29625f != null) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                return new a<>(this.f29620a, new HashSet(this.f29621b), new HashSet(this.f29622c), this.f29623d, this.f29624e, this.f29625f, this.f29626g);
            }
            throw new IllegalStateException("Missing required property: factory.");
        }

        public final void c(int i10) {
            boolean z10;
            if (this.f29623d == 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                this.f29623d = i10;
                return;
            }
            throw new IllegalStateException("Instantiation type has already been set.");
        }

        public C0409a(q qVar, q[] qVarArr) {
            HashSet hashSet = new HashSet();
            this.f29621b = hashSet;
            this.f29622c = new HashSet();
            this.f29623d = 0;
            this.f29624e = 0;
            this.f29626g = new HashSet();
            hashSet.add(qVar);
            for (q qVar2 : qVarArr) {
                if (qVar2 == null) {
                    throw new NullPointerException("Null interface");
                }
            }
            Collections.addAll(this.f29621b, qVarArr);
        }
    }
}
