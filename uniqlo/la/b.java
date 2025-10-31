package la;

/* compiled from: AutoValue_PersistedEvent.java */
/* loaded from: classes.dex */
public final class b extends i {

    /* renamed from: a, reason: collision with root package name */
    public final long f22355a;

    /* renamed from: b, reason: collision with root package name */
    public final ea.s f22356b;

    /* renamed from: c, reason: collision with root package name */
    public final ea.n f22357c;

    public b(long j10, ea.s sVar, ea.n nVar) {
        this.f22355a = j10;
        if (sVar != null) {
            this.f22356b = sVar;
            if (nVar != null) {
                this.f22357c = nVar;
                return;
            }
            throw new NullPointerException("Null event");
        }
        throw new NullPointerException("Null transportContext");
    }

    @Override // la.i
    public final ea.n a() {
        return this.f22357c;
    }

    @Override // la.i
    public final long b() {
        return this.f22355a;
    }

    @Override // la.i
    public final ea.s c() {
        return this.f22356b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        if (this.f22355a == iVar.b() && this.f22356b.equals(iVar.c()) && this.f22357c.equals(iVar.a())) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        long j10 = this.f22355a;
        return ((((((int) ((j10 >>> 32) ^ j10)) ^ 1000003) * 1000003) ^ this.f22356b.hashCode()) * 1000003) ^ this.f22357c.hashCode();
    }

    public final String toString() {
        return "PersistedEvent{id=" + this.f22355a + ", transportContext=" + this.f22356b + ", event=" + this.f22357c + "}";
    }
}
