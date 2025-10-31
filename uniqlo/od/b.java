package od;

/* compiled from: com.google.android.play:app-update@@2.1.0 */
/* loaded from: classes2.dex */
public final class b implements c {

    /* renamed from: c, reason: collision with root package name */
    public static final Object f25777c = new Object();

    /* renamed from: a, reason: collision with root package name */
    public volatile c f25778a;

    /* renamed from: b, reason: collision with root package name */
    public volatile Object f25779b = f25777c;

    public b(c cVar) {
        this.f25778a = cVar;
    }

    public static c a(c cVar) {
        if (cVar instanceof b) {
            return cVar;
        }
        return new b(cVar);
    }

    @Override // od.c
    public final Object zza() {
        Object obj = this.f25779b;
        Object obj2 = f25777c;
        if (obj == obj2) {
            synchronized (this) {
                obj = this.f25779b;
                if (obj == obj2) {
                    obj = this.f25778a.zza();
                    Object obj3 = this.f25779b;
                    if (obj3 != obj2 && obj3 != obj) {
                        throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj3 + " & " + obj + ". This is likely due to a circular dependency.");
                    }
                    this.f25779b = obj;
                    this.f25778a = null;
                }
            }
        }
        return obj;
    }
}
