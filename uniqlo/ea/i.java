package ea;

/* compiled from: AutoValue_SendRequest.java */
/* loaded from: classes.dex */
public final class i extends r {

    /* renamed from: a, reason: collision with root package name */
    public final s f12663a;

    /* renamed from: b, reason: collision with root package name */
    public final String f12664b;

    /* renamed from: c, reason: collision with root package name */
    public final ba.d<?> f12665c;

    /* renamed from: d, reason: collision with root package name */
    public final ba.g<?, byte[]> f12666d;

    /* renamed from: e, reason: collision with root package name */
    public final ba.c f12667e;

    public i(s sVar, String str, ba.d dVar, ba.g gVar, ba.c cVar) {
        this.f12663a = sVar;
        this.f12664b = str;
        this.f12665c = dVar;
        this.f12666d = gVar;
        this.f12667e = cVar;
    }

    @Override // ea.r
    public final ba.c a() {
        return this.f12667e;
    }

    @Override // ea.r
    public final ba.d<?> b() {
        return this.f12665c;
    }

    @Override // ea.r
    public final ba.g<?, byte[]> c() {
        return this.f12666d;
    }

    @Override // ea.r
    public final s d() {
        return this.f12663a;
    }

    @Override // ea.r
    public final String e() {
        return this.f12664b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        if (this.f12663a.equals(rVar.d()) && this.f12664b.equals(rVar.e()) && this.f12665c.equals(rVar.b()) && this.f12666d.equals(rVar.c()) && this.f12667e.equals(rVar.a())) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return ((((((((this.f12663a.hashCode() ^ 1000003) * 1000003) ^ this.f12664b.hashCode()) * 1000003) ^ this.f12665c.hashCode()) * 1000003) ^ this.f12666d.hashCode()) * 1000003) ^ this.f12667e.hashCode();
    }

    public final String toString() {
        return "SendRequest{transportContext=" + this.f12663a + ", transportName=" + this.f12664b + ", event=" + this.f12665c + ", transformer=" + this.f12666d + ", encoding=" + this.f12667e + "}";
    }
}
