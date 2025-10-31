package rf;

/* compiled from: DoubleCheck.java */
/* loaded from: classes2.dex */
public final class a<T> implements wr.a<T> {

    /* renamed from: c, reason: collision with root package name */
    public static final Object f29672c = new Object();

    /* renamed from: a, reason: collision with root package name */
    public volatile wr.a<T> f29673a;

    /* renamed from: b, reason: collision with root package name */
    public volatile Object f29674b = f29672c;

    public a(b bVar) {
        this.f29673a = bVar;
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
        T t7 = (T) this.f29674b;
        Object obj = f29672c;
        if (t7 == obj) {
            synchronized (this) {
                t7 = (T) this.f29674b;
                if (t7 == obj) {
                    t7 = this.f29673a.get();
                    Object obj2 = this.f29674b;
                    if (obj2 != obj) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (z10 && obj2 != t7) {
                        throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj2 + " & " + t7 + ". This is likely due to a circular dependency.");
                    }
                    this.f29674b = t7;
                    this.f29673a = null;
                }
            }
        }
        return t7;
    }
}
