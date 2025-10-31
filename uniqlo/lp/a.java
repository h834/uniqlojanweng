package lp;

/* compiled from: DoubleCheck.java */
/* loaded from: classes2.dex */
public final class a<T> implements d<T>, jp.a<T> {

    /* renamed from: c, reason: collision with root package name */
    public static final Object f22718c = new Object();

    /* renamed from: a, reason: collision with root package name */
    public volatile d<T> f22719a;

    /* renamed from: b, reason: collision with root package name */
    public volatile Object f22720b = f22718c;

    public a(d<T> dVar) {
        this.f22719a = dVar;
    }

    public static <P extends wr.a<T>, T> jp.a<T> a(P p10) {
        p10.getClass();
        d eVar = new e(p10);
        if (eVar instanceof jp.a) {
            return (jp.a) eVar;
        }
        return new a(eVar);
    }

    public static <P extends d<T>, T> d<T> b(P p10) {
        if (p10 instanceof a) {
            return p10;
        }
        return new a(p10);
    }

    @Override // wr.a
    public final T get() {
        boolean z10;
        T t7 = (T) this.f22720b;
        Object obj = f22718c;
        if (t7 == obj) {
            synchronized (this) {
                t7 = (T) this.f22720b;
                if (t7 == obj) {
                    t7 = this.f22719a.get();
                    Object obj2 = this.f22720b;
                    if (obj2 != obj) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (z10 && obj2 != t7) {
                        throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj2 + " & " + t7 + ". This is likely due to a circular dependency.");
                    }
                    this.f22720b = t7;
                    this.f22719a = null;
                }
            }
        }
        return t7;
    }
}
