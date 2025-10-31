package re;

import com.google.firebase.components.DependencyException;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* compiled from: RestrictedComponentContainer.java */
/* loaded from: classes2.dex */
public final class r implements b {

    /* renamed from: a, reason: collision with root package name */
    public final Set<q<?>> f29663a;

    /* renamed from: b, reason: collision with root package name */
    public final Set<q<?>> f29664b;

    /* renamed from: c, reason: collision with root package name */
    public final Set<q<?>> f29665c;

    /* renamed from: d, reason: collision with root package name */
    public final Set<q<?>> f29666d;

    /* renamed from: e, reason: collision with root package name */
    public final Set<q<?>> f29667e;

    /* renamed from: f, reason: collision with root package name */
    public final b f29668f;

    /* compiled from: RestrictedComponentContainer.java */
    /* loaded from: classes2.dex */
    public static class a implements nf.c {

        /* renamed from: a, reason: collision with root package name */
        public final nf.c f29669a;

        public a(nf.c cVar) {
            this.f29669a = cVar;
        }
    }

    public r(re.a aVar, i iVar) {
        boolean z10;
        boolean z11;
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        HashSet hashSet4 = new HashSet();
        HashSet hashSet5 = new HashSet();
        for (k kVar : aVar.f29615c) {
            int i10 = kVar.f29647c;
            if (i10 == 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            int i11 = kVar.f29646b;
            q<?> qVar = kVar.f29645a;
            if (z10) {
                if (i11 == 2) {
                    hashSet4.add(qVar);
                } else {
                    hashSet.add(qVar);
                }
            } else {
                if (i10 == 2) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (z11) {
                    hashSet3.add(qVar);
                } else if (i11 == 2) {
                    hashSet5.add(qVar);
                } else {
                    hashSet2.add(qVar);
                }
            }
        }
        if (!aVar.f29619g.isEmpty()) {
            hashSet.add(q.a(nf.c.class));
        }
        this.f29663a = Collections.unmodifiableSet(hashSet);
        this.f29664b = Collections.unmodifiableSet(hashSet2);
        this.f29665c = Collections.unmodifiableSet(hashSet3);
        this.f29666d = Collections.unmodifiableSet(hashSet4);
        this.f29667e = Collections.unmodifiableSet(hashSet5);
        this.f29668f = iVar;
    }

    @Override // re.b
    public final <T> T a(Class<T> cls) {
        if (this.f29663a.contains(q.a(cls))) {
            T t7 = (T) this.f29668f.a(cls);
            if (!cls.equals(nf.c.class)) {
                return t7;
            }
            return (T) new a((nf.c) t7);
        }
        throw new DependencyException(String.format("Attempting to request an undeclared dependency %s.", cls));
    }

    @Override // re.b
    public final <T> fg.b<Set<T>> b(q<T> qVar) {
        if (this.f29667e.contains(qVar)) {
            return this.f29668f.b(qVar);
        }
        throw new DependencyException(String.format("Attempting to request an undeclared dependency Provider<Set<%s>>.", qVar));
    }

    @Override // re.b
    public final <T> T c(q<T> qVar) {
        if (this.f29663a.contains(qVar)) {
            return (T) this.f29668f.c(qVar);
        }
        throw new DependencyException(String.format("Attempting to request an undeclared dependency %s.", qVar));
    }

    @Override // re.b
    public final <T> fg.a<T> d(q<T> qVar) {
        if (this.f29665c.contains(qVar)) {
            return this.f29668f.d(qVar);
        }
        throw new DependencyException(String.format("Attempting to request an undeclared dependency Deferred<%s>.", qVar));
    }

    @Override // re.b
    public final <T> fg.b<T> e(Class<T> cls) {
        return f(q.a(cls));
    }

    @Override // re.b
    public final <T> fg.b<T> f(q<T> qVar) {
        if (this.f29664b.contains(qVar)) {
            return this.f29668f.f(qVar);
        }
        throw new DependencyException(String.format("Attempting to request an undeclared dependency Provider<%s>.", qVar));
    }

    @Override // re.b
    public final <T> Set<T> g(q<T> qVar) {
        if (this.f29666d.contains(qVar)) {
            return this.f29668f.g(qVar);
        }
        throw new DependencyException(String.format("Attempting to request an undeclared dependency Set<%s>.", qVar));
    }

    @Override // re.b
    public final <T> fg.a<T> h(Class<T> cls) {
        return d(q.a(cls));
    }
}
