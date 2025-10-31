package eg;

/* compiled from: AutoValue_RateLimit.java */
/* loaded from: classes2.dex */
public final class b extends n {

    /* renamed from: a, reason: collision with root package name */
    public final String f12915a;

    /* renamed from: b, reason: collision with root package name */
    public final long f12916b;

    /* renamed from: c, reason: collision with root package name */
    public final long f12917c;

    public b(String str, long j10, long j11) {
        this.f12915a = str;
        this.f12916b = j10;
        this.f12917c = j11;
    }

    @Override // eg.n
    public final long a() {
        return this.f12916b;
    }

    @Override // eg.n
    public final String b() {
        return this.f12915a;
    }

    @Override // eg.n
    public final long c() {
        return this.f12917c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        if (this.f12915a.equals(nVar.b()) && this.f12916b == nVar.a() && this.f12917c == nVar.c()) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = (this.f12915a.hashCode() ^ 1000003) * 1000003;
        long j10 = this.f12916b;
        long j11 = this.f12917c;
        return ((hashCode ^ ((int) (j10 ^ (j10 >>> 32)))) * 1000003) ^ ((int) (j11 ^ (j11 >>> 32)));
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("RateLimit{limiterKey=");
        sb2.append(this.f12915a);
        sb2.append(", limit=");
        sb2.append(this.f12916b);
        sb2.append(", timeToLiveMillis=");
        return a2.p.j(sb2, this.f12917c, "}");
    }
}
