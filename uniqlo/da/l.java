package da;

/* compiled from: AutoValue_LogResponse.java */
/* loaded from: classes.dex */
public final class l extends v {

    /* renamed from: a, reason: collision with root package name */
    public final long f11905a;

    public l(long j10) {
        this.f11905a = j10;
    }

    @Override // da.v
    public final long b() {
        return this.f11905a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof v) && this.f11905a == ((v) obj).b()) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        long j10 = this.f11905a;
        return ((int) ((j10 >>> 32) ^ j10)) ^ 1000003;
    }

    public final String toString() {
        return a2.p.j(new StringBuilder("LogResponse{nextRequestWaitMillis="), this.f11905a, "}");
    }
}
