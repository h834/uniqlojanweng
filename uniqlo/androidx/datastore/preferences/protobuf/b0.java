package androidx.datastore.preferences.protobuf;

/* compiled from: LazyFieldLite.java */
/* loaded from: classes.dex */
public class b0 {

    /* renamed from: a, reason: collision with root package name */
    public volatile o0 f3083a;

    /* renamed from: b, reason: collision with root package name */
    public volatile h f3084b;

    static {
        o.a();
    }

    public final o0 a(o0 o0Var) {
        if (this.f3083a == null) {
            synchronized (this) {
                if (this.f3083a == null) {
                    try {
                        this.f3083a = o0Var;
                        this.f3084b = h.f3133b;
                    } catch (InvalidProtocolBufferException unused) {
                        this.f3083a = o0Var;
                        this.f3084b = h.f3133b;
                    }
                }
            }
        }
        return this.f3083a;
    }

    public final h b() {
        if (this.f3084b != null) {
            return this.f3084b;
        }
        synchronized (this) {
            if (this.f3084b != null) {
                return this.f3084b;
            }
            if (this.f3083a == null) {
                this.f3084b = h.f3133b;
            } else {
                this.f3084b = this.f3083a.e();
            }
            return this.f3084b;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b0)) {
            return false;
        }
        b0 b0Var = (b0) obj;
        o0 o0Var = this.f3083a;
        o0 o0Var2 = b0Var.f3083a;
        if (o0Var == null && o0Var2 == null) {
            return b().equals(b0Var.b());
        }
        if (o0Var != null && o0Var2 != null) {
            return o0Var.equals(o0Var2);
        }
        if (o0Var != null) {
            return o0Var.equals(b0Var.a(o0Var.d()));
        }
        return a(o0Var2.d()).equals(o0Var2);
    }

    public int hashCode() {
        return 1;
    }
}
