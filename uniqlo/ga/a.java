package ga;

/* compiled from: DoubleCheck.java */
/* loaded from: classes.dex */
public final class a<T> implements wr.a<T> {

    /* renamed from: c, reason: collision with root package name */
    public static final Object f14701c = new Object();

    /* renamed from: a, reason: collision with root package name */
    public volatile wr.a<T> f14702a;

    /* renamed from: b, reason: collision with root package name */
    public volatile Object f14703b = f14701c;

    public a(b bVar) {
        this.f14702a = bVar;
    }

    public static wr.a a(b bVar) {
        if (bVar instanceof a) {
            return bVar;
        }
        return new a(bVar);
    }

    @Override // wr.a
    public final T get() {
        boolean z10;
        T t7 = (T) this.f14703b;
        Object obj = f14701c;
        if (t7 == obj) {
            synchronized (this) {
                t7 = (T) this.f14703b;
                if (t7 == obj) {
                    t7 = this.f14702a.get();
                    Object obj2 = this.f14703b;
                    if (obj2 != obj) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (z10 && obj2 != t7) {
                        throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj2 + " & " + t7 + ". This is likely due to a circular dependency.");
                    }
                    this.f14703b = t7;
                    this.f14702a = null;
                }
            }
        }
        return t7;
    }
}
