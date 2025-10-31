package tf;

/* compiled from: DoubleCheck.java */
/* loaded from: classes2.dex */
public final class a<T> implements wr.a<T> {

    /* renamed from: c, reason: collision with root package name */
    public static final Object f31688c = new Object();

    /* renamed from: a, reason: collision with root package name */
    public volatile wr.a<T> f31689a;

    /* renamed from: b, reason: collision with root package name */
    public volatile Object f31690b = f31688c;

    public a(wr.a<T> aVar) {
        this.f31689a = aVar;
    }

    public static <P extends wr.a<T>, T> wr.a<T> a(P p10) {
        if (p10 instanceof a) {
            return p10;
        }
        return new a(p10);
    }

    @Override // wr.a
    public final T get() {
        boolean z10;
        T t7 = (T) this.f31690b;
        Object obj = f31688c;
        if (t7 == obj) {
            synchronized (this) {
                t7 = (T) this.f31690b;
                if (t7 == obj) {
                    t7 = this.f31689a.get();
                    Object obj2 = this.f31690b;
                    if (obj2 != obj) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (z10 && obj2 != t7) {
                        throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj2 + " & " + t7 + ". This is likely due to a circular dependency.");
                    }
                    this.f31690b = t7;
                    this.f31689a = null;
                }
            }
        }
        return t7;
    }
}
