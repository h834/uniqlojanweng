package fe;

import a2.p;

/* compiled from: AutoValue_StartupTime.java */
/* loaded from: classes2.dex */
public final class a extends i {

    /* renamed from: a, reason: collision with root package name */
    public final long f13764a;

    /* renamed from: b, reason: collision with root package name */
    public final long f13765b;

    /* renamed from: c, reason: collision with root package name */
    public final long f13766c;

    public a(long j10, long j11, long j12) {
        this.f13764a = j10;
        this.f13765b = j11;
        this.f13766c = j12;
    }

    @Override // fe.i
    public final long a() {
        return this.f13765b;
    }

    @Override // fe.i
    public final long b() {
        return this.f13764a;
    }

    @Override // fe.i
    public final long c() {
        return this.f13766c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        if (this.f13764a == iVar.b() && this.f13765b == iVar.a() && this.f13766c == iVar.c()) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        long j10 = this.f13764a;
        long j11 = this.f13765b;
        int i10 = (((((int) (j10 ^ (j10 >>> 32))) ^ 1000003) * 1000003) ^ ((int) (j11 ^ (j11 >>> 32)))) * 1000003;
        long j12 = this.f13766c;
        return i10 ^ ((int) ((j12 >>> 32) ^ j12));
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("StartupTime{epochMillis=");
        sb2.append(this.f13764a);
        sb2.append(", elapsedRealtime=");
        sb2.append(this.f13765b);
        sb2.append(", uptimeMillis=");
        return p.j(sb2, this.f13766c, "}");
    }
}
