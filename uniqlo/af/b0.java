package af;

import af.g0;

/* compiled from: AutoValue_StaticSessionData.java */
/* loaded from: classes2.dex */
public final class b0 extends g0 {

    /* renamed from: a, reason: collision with root package name */
    public final g0.a f639a;

    /* renamed from: b, reason: collision with root package name */
    public final g0.c f640b;

    /* renamed from: c, reason: collision with root package name */
    public final g0.b f641c;

    public b0(c0 c0Var, e0 e0Var, d0 d0Var) {
        this.f639a = c0Var;
        this.f640b = e0Var;
        this.f641c = d0Var;
    }

    @Override // af.g0
    public final g0.a a() {
        return this.f639a;
    }

    @Override // af.g0
    public final g0.b b() {
        return this.f641c;
    }

    @Override // af.g0
    public final g0.c c() {
        return this.f640b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof g0)) {
            return false;
        }
        g0 g0Var = (g0) obj;
        if (this.f639a.equals(g0Var.a()) && this.f640b.equals(g0Var.c()) && this.f641c.equals(g0Var.b())) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.f639a.hashCode() ^ 1000003) * 1000003) ^ this.f640b.hashCode()) * 1000003) ^ this.f641c.hashCode();
    }

    public final String toString() {
        return "StaticSessionData{appData=" + this.f639a + ", osData=" + this.f640b + ", deviceData=" + this.f641c + "}";
    }
}
