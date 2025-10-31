package la;

/* compiled from: AutoValue_EventStoreConfig.java */
/* loaded from: classes.dex */
public final class a extends e {

    /* renamed from: b, reason: collision with root package name */
    public final long f22350b;

    /* renamed from: c, reason: collision with root package name */
    public final int f22351c;

    /* renamed from: d, reason: collision with root package name */
    public final int f22352d;

    /* renamed from: e, reason: collision with root package name */
    public final long f22353e;

    /* renamed from: f, reason: collision with root package name */
    public final int f22354f;

    public a(long j10, int i10, int i11, long j11, int i12) {
        this.f22350b = j10;
        this.f22351c = i10;
        this.f22352d = i11;
        this.f22353e = j11;
        this.f22354f = i12;
    }

    @Override // la.e
    public final int a() {
        return this.f22352d;
    }

    @Override // la.e
    public final long b() {
        return this.f22353e;
    }

    @Override // la.e
    public final int c() {
        return this.f22351c;
    }

    @Override // la.e
    public final int d() {
        return this.f22354f;
    }

    @Override // la.e
    public final long e() {
        return this.f22350b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        if (this.f22350b == eVar.e() && this.f22351c == eVar.c() && this.f22352d == eVar.a() && this.f22353e == eVar.b() && this.f22354f == eVar.d()) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        long j10 = this.f22350b;
        int i10 = (((((((int) (j10 ^ (j10 >>> 32))) ^ 1000003) * 1000003) ^ this.f22351c) * 1000003) ^ this.f22352d) * 1000003;
        long j11 = this.f22353e;
        return ((i10 ^ ((int) ((j11 >>> 32) ^ j11))) * 1000003) ^ this.f22354f;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("EventStoreConfig{maxStorageSizeInBytes=");
        sb2.append(this.f22350b);
        sb2.append(", loadBatchSize=");
        sb2.append(this.f22351c);
        sb2.append(", criticalSectionEnterTimeoutMs=");
        sb2.append(this.f22352d);
        sb2.append(", eventCleanUpAge=");
        sb2.append(this.f22353e);
        sb2.append(", maxBlobByteSizePerRow=");
        return a0.f.k(sb2, this.f22354f, "}");
    }
}
