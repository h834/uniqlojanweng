package yb;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@22.1.2 */
/* loaded from: classes.dex */
public final class k0<V> {

    /* renamed from: f, reason: collision with root package name */
    public static final Object f37062f = new Object();

    /* renamed from: a, reason: collision with root package name */
    public final String f37063a;

    /* renamed from: b, reason: collision with root package name */
    public final j0<V> f37064b;

    /* renamed from: c, reason: collision with root package name */
    public final V f37065c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f37066d;

    /* renamed from: e, reason: collision with root package name */
    public volatile V f37067e;

    public k0() {
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public k0(String str, Object obj, j0 j0Var) {
        this.f37066d = new Object();
        this.f37067e = null;
        this.f37063a = str;
        this.f37065c = obj;
        this.f37064b = j0Var;
    }

    public final V a(V v4) {
        V v10;
        synchronized (this.f37066d) {
        }
        if (v4 != null) {
            return v4;
        }
        if (a3.f36766a == null) {
            return this.f37065c;
        }
        synchronized (f37062f) {
            if (o1.d.b()) {
                if (this.f37067e == null) {
                    v10 = this.f37065c;
                } else {
                    v10 = this.f37067e;
                }
                return v10;
            }
            try {
                for (k0<?> k0Var : b0.f36778a) {
                    if (!o1.d.b()) {
                        V v11 = null;
                        try {
                            j0<?> j0Var = k0Var.f37064b;
                            if (j0Var != null) {
                                v11 = (V) j0Var.zza();
                            }
                        } catch (IllegalStateException unused) {
                        }
                        synchronized (f37062f) {
                            k0Var.f37067e = v11;
                        }
                    } else {
                        throw new IllegalStateException("Refreshing flag cache must be done on a worker thread.");
                    }
                }
            } catch (SecurityException unused2) {
            }
            j0<V> j0Var2 = this.f37064b;
            if (j0Var2 == null) {
                return this.f37065c;
            }
            try {
                return j0Var2.zza();
            } catch (IllegalStateException unused3) {
                return this.f37065c;
            } catch (SecurityException unused4) {
                return this.f37065c;
            }
        }
    }
}
