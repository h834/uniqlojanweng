package ms;

import java.io.Serializable;

/* compiled from: CallableReference.java */
/* loaded from: classes2.dex */
public abstract class b implements ts.a, Serializable {

    /* renamed from: a, reason: collision with root package name */
    public transient ts.a f23696a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f23697b;

    /* renamed from: c, reason: collision with root package name */
    public final Class f23698c;

    /* renamed from: d, reason: collision with root package name */
    public final String f23699d;

    /* renamed from: e, reason: collision with root package name */
    public final String f23700e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f23701f;

    /* compiled from: CallableReference.java */
    /* loaded from: classes2.dex */
    public static class a implements Serializable {

        /* renamed from: a, reason: collision with root package name */
        public static final a f23702a = new a();
    }

    public b() {
        this(a.f23702a, null, null, null, false);
    }

    public abstract ts.a b();

    public final c d() {
        Class cls = this.f23698c;
        if (cls == null) {
            return null;
        }
        if (this.f23701f) {
            z.f23717a.getClass();
            return new n(cls);
        }
        return z.a(cls);
    }

    public b(Object obj, Class cls, String str, String str2, boolean z10) {
        this.f23697b = obj;
        this.f23698c = cls;
        this.f23699d = str;
        this.f23700e = str2;
        this.f23701f = z10;
    }
}
