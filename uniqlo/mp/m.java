package mp;

/* compiled from: ConnectivityStateInfo.java */
/* loaded from: classes2.dex */
public final class m {

    /* renamed from: a, reason: collision with root package name */
    public final l f23515a;

    /* renamed from: b, reason: collision with root package name */
    public final l0 f23516b;

    public m(l lVar, l0 l0Var) {
        aj.t.t(lVar, "state is null");
        this.f23515a = lVar;
        aj.t.t(l0Var, "status is null");
        this.f23516b = l0Var;
    }

    public static m a(l lVar) {
        boolean z10;
        if (lVar != l.TRANSIENT_FAILURE) {
            z10 = true;
        } else {
            z10 = false;
        }
        aj.t.n("state is TRANSIENT_ERROR. Use forError() instead", z10);
        return new m(lVar, l0.f23500e);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        if (!this.f23515a.equals(mVar.f23515a) || !this.f23516b.equals(mVar.f23516b)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.f23515a.hashCode() ^ this.f23516b.hashCode();
    }

    public final String toString() {
        l0 l0Var = this.f23516b;
        boolean f10 = l0Var.f();
        l lVar = this.f23515a;
        if (f10) {
            return lVar.toString();
        }
        return lVar + "(" + l0Var + ")";
    }
}
