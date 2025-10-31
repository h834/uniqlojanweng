package b3;

/* compiled from: SeekPoint.java */
/* loaded from: classes.dex */
public final class e0 {

    /* renamed from: c, reason: collision with root package name */
    public static final e0 f6466c = new e0(0, 0);

    /* renamed from: a, reason: collision with root package name */
    public final long f6467a;

    /* renamed from: b, reason: collision with root package name */
    public final long f6468b;

    public e0(long j10, long j11) {
        this.f6467a = j10;
        this.f6468b = j11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || e0.class != obj.getClass()) {
            return false;
        }
        e0 e0Var = (e0) obj;
        if (this.f6467a == e0Var.f6467a && this.f6468b == e0Var.f6468b) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return (((int) this.f6467a) * 31) + ((int) this.f6468b);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("[timeUs=");
        sb2.append(this.f6467a);
        sb2.append(", position=");
        return a2.p.j(sb2, this.f6468b, "]");
    }
}
