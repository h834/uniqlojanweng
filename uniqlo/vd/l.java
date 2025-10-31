package vd;

/* compiled from: com.google.android.play:integrity@@1.3.0 */
/* loaded from: classes2.dex */
public final class l extends m {

    /* renamed from: a, reason: collision with root package name */
    public final int f33373a;

    /* renamed from: b, reason: collision with root package name */
    public final long f33374b;

    public l(int i10, long j10) {
        this.f33373a = i10;
        this.f33374b = j10;
    }

    @Override // vd.m
    public final int a() {
        return this.f33373a;
    }

    @Override // vd.m
    public final long b() {
        return this.f33374b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof m) {
            m mVar = (m) obj;
            if (this.f33373a == mVar.a() && this.f33374b == mVar.b()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long j10 = this.f33374b;
        return ((int) ((j10 >>> 32) ^ j10)) ^ ((this.f33373a ^ 1000003) * 1000003);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("EventRecord{eventType=");
        sb2.append(this.f33373a);
        sb2.append(", eventTimestamp=");
        return a2.p.j(sb2, this.f33374b, "}");
    }
}
