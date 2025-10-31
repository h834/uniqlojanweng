package re;

/* compiled from: Lazy.java */
/* loaded from: classes2.dex */
public final class m<T> implements fg.b<T> {

    /* renamed from: c, reason: collision with root package name */
    public static final Object f29651c = new Object();

    /* renamed from: a, reason: collision with root package name */
    public volatile Object f29652a = f29651c;

    /* renamed from: b, reason: collision with root package name */
    public volatile fg.b<T> f29653b;

    public m(fg.b<T> bVar) {
        this.f29653b = bVar;
    }

    @Override // fg.b
    public final T get() {
        T t7 = (T) this.f29652a;
        Object obj = f29651c;
        if (t7 == obj) {
            synchronized (this) {
                t7 = (T) this.f29652a;
                if (t7 == obj) {
                    t7 = this.f29653b.get();
                    this.f29652a = t7;
                    this.f29653b = null;
                }
            }
        }
        return t7;
    }
}
