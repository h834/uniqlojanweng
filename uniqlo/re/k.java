package re;

import ag.x;

/* compiled from: Dependency.java */
/* loaded from: classes2.dex */
public final class k {

    /* renamed from: a, reason: collision with root package name */
    public final q<?> f29645a;

    /* renamed from: b, reason: collision with root package name */
    public final int f29646b;

    /* renamed from: c, reason: collision with root package name */
    public final int f29647c;

    public k(int i10, int i11, Class cls) {
        this((q<?>) q.a(cls), i10, i11);
    }

    public static k a(Class<?> cls) {
        return new k(0, 1, cls);
    }

    public static k b(Class<?> cls) {
        return new k(1, 0, cls);
    }

    public static k c(q<?> qVar) {
        return new k(qVar, 1, 0);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        if (!this.f29645a.equals(kVar.f29645a) || this.f29646b != kVar.f29646b || this.f29647c != kVar.f29647c) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return ((((this.f29645a.hashCode() ^ 1000003) * 1000003) ^ this.f29646b) * 1000003) ^ this.f29647c;
    }

    public final String toString() {
        String str;
        String str2;
        StringBuilder sb2 = new StringBuilder("Dependency{anInterface=");
        sb2.append(this.f29645a);
        sb2.append(", type=");
        int i10 = this.f29646b;
        if (i10 == 1) {
            str = "required";
        } else if (i10 == 0) {
            str = "optional";
        } else {
            str = "set";
        }
        sb2.append(str);
        sb2.append(", injection=");
        int i11 = this.f29647c;
        if (i11 != 0) {
            if (i11 != 1) {
                if (i11 == 2) {
                    str2 = "deferred";
                } else {
                    throw new AssertionError(x.f("Unsupported injection: ", i11));
                }
            } else {
                str2 = "provider";
            }
        } else {
            str2 = "direct";
        }
        return a0.a.n(sb2, str2, "}");
    }

    public k(q<?> qVar, int i10, int i11) {
        if (qVar != null) {
            this.f29645a = qVar;
            this.f29646b = i10;
            this.f29647c = i11;
            return;
        }
        throw new NullPointerException("Null dependency anInterface.");
    }
}
