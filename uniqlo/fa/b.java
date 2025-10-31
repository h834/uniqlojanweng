package fa;

import a2.p;
import fa.g;

/* compiled from: AutoValue_BackendResponse.java */
/* loaded from: classes.dex */
public final class b extends g {

    /* renamed from: a, reason: collision with root package name */
    public final g.a f13646a;

    /* renamed from: b, reason: collision with root package name */
    public final long f13647b;

    public b(g.a aVar, long j10) {
        if (aVar != null) {
            this.f13646a = aVar;
            this.f13647b = j10;
            return;
        }
        throw new NullPointerException("Null status");
    }

    @Override // fa.g
    public final long a() {
        return this.f13647b;
    }

    @Override // fa.g
    public final g.a b() {
        return this.f13646a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        if (this.f13646a.equals(gVar.b()) && this.f13647b == gVar.a()) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = (this.f13646a.hashCode() ^ 1000003) * 1000003;
        long j10 = this.f13647b;
        return hashCode ^ ((int) ((j10 >>> 32) ^ j10));
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("BackendResponse{status=");
        sb2.append(this.f13646a);
        sb2.append(", nextRequestWaitMillis=");
        return p.j(sb2, this.f13647b, "}");
    }
}
