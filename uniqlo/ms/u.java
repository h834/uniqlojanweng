package ms;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: PropertyReference.java */
/* loaded from: classes2.dex */
public abstract class u extends b implements ts.h {

    /* renamed from: i, reason: collision with root package name */
    public final boolean f23712i;

    public u() {
        this.f23712i = false;
    }

    public final ts.a e() {
        if (this.f23712i) {
            return this;
        }
        ts.a aVar = this.f23696a;
        if (aVar == null) {
            ts.a b9 = b();
            this.f23696a = b9;
            return b9;
        }
        return aVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof u) {
            u uVar = (u) obj;
            if (d().equals(uVar.d()) && this.f23699d.equals(uVar.f23699d) && this.f23700e.equals(uVar.f23700e) && Intrinsics.a(this.f23697b, uVar.f23697b)) {
                return true;
            }
            return false;
        }
        if (!(obj instanceof ts.h)) {
            return false;
        }
        return obj.equals(e());
    }

    public final ts.h f() {
        if (!this.f23712i) {
            ts.a e10 = e();
            if (e10 != this) {
                return (ts.h) e10;
            }
            throw new ks.b();
        }
        throw new UnsupportedOperationException("Kotlin reflection is not yet supported for synthetic Java properties");
    }

    public final int hashCode() {
        return this.f23700e.hashCode() + a0.a.d(this.f23699d, d().hashCode() * 31, 31);
    }

    public final String toString() {
        ts.a e10 = e();
        if (e10 != this) {
            return e10.toString();
        }
        return a0.a.n(new StringBuilder("property "), this.f23699d, " (Kotlin reflection is not available)");
    }

    public u(Object obj, Class cls, String str, String str2, int i10) {
        super(obj, cls, str, str2, (i10 & 1) == 1);
        this.f23712i = (i10 & 2) == 2;
    }
}
