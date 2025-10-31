package ag;

/* compiled from: AutoValue_InstallationIdResult.java */
/* loaded from: classes2.dex */
public final class d extends b0 {

    /* renamed from: a, reason: collision with root package name */
    public final String f862a;

    /* renamed from: b, reason: collision with root package name */
    public final gg.f f863b;

    public d(String str, gg.f fVar) {
        if (str != null) {
            this.f862a = str;
            if (fVar != null) {
                this.f863b = fVar;
                return;
            }
            throw new NullPointerException("Null installationTokenResult");
        }
        throw new NullPointerException("Null installationId");
    }

    @Override // ag.b0
    public final String a() {
        return this.f862a;
    }

    @Override // ag.b0
    public final gg.f b() {
        return this.f863b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b0)) {
            return false;
        }
        b0 b0Var = (b0) obj;
        if (this.f862a.equals(b0Var.a()) && this.f863b.equals(b0Var.b())) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f862a.hashCode() ^ 1000003) * 1000003) ^ this.f863b.hashCode();
    }

    public final String toString() {
        return "InstallationIdResult{installationId=" + this.f862a + ", installationTokenResult=" + this.f863b + "}";
    }
}
