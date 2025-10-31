package vd;

/* compiled from: com.google.android.play:integrity@@1.3.0 */
/* loaded from: classes2.dex */
public final class f implements i {

    /* renamed from: c, reason: collision with root package name */
    public static final Object f33368c = new Object();

    /* renamed from: a, reason: collision with root package name */
    public volatile i f33369a;

    /* renamed from: b, reason: collision with root package name */
    public volatile Object f33370b = f33368c;

    public f(g gVar) {
        this.f33369a = gVar;
    }

    public static i b(g gVar) {
        if (gVar instanceof f) {
            return gVar;
        }
        return new f(gVar);
    }

    @Override // vd.i
    public final Object a() {
        Object obj = this.f33370b;
        Object obj2 = f33368c;
        if (obj == obj2) {
            synchronized (this) {
                obj = this.f33370b;
                if (obj == obj2) {
                    obj = this.f33369a.a();
                    Object obj3 = this.f33370b;
                    if (obj3 != obj2 && obj3 != obj) {
                        throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj3 + " & " + obj + ". This is likely due to a circular dependency.");
                    }
                    this.f33370b = obj;
                    this.f33369a = null;
                }
            }
        }
        return obj;
    }
}
