package wd;

/* compiled from: Suppliers.java */
/* loaded from: classes2.dex */
public final class t<T> implements r<T> {

    /* renamed from: c, reason: collision with root package name */
    public static final h2.r f34205c = new h2.r(1);

    /* renamed from: a, reason: collision with root package name */
    public volatile r<T> f34206a;

    /* renamed from: b, reason: collision with root package name */
    public T f34207b;

    public t(r<T> rVar) {
        this.f34206a = rVar;
    }

    @Override // wd.r
    public final T get() {
        r<T> rVar = this.f34206a;
        h2.r rVar2 = f34205c;
        if (rVar != rVar2) {
            synchronized (this) {
                if (this.f34206a != rVar2) {
                    T t7 = this.f34206a.get();
                    this.f34207b = t7;
                    this.f34206a = rVar2;
                    return t7;
                }
            }
        }
        return this.f34207b;
    }

    public final String toString() {
        Object obj = this.f34206a;
        StringBuilder sb2 = new StringBuilder("Suppliers.memoize(");
        if (obj == f34205c) {
            obj = "<supplier that returned " + this.f34207b + ">";
        }
        sb2.append(obj);
        sb2.append(")");
        return sb2.toString();
    }
}
