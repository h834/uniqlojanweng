package d2;

/* compiled from: TimestampAdjuster.java */
/* loaded from: classes.dex */
public final class v {

    /* renamed from: a, reason: collision with root package name */
    public long f11356a;

    /* renamed from: b, reason: collision with root package name */
    public long f11357b;

    /* renamed from: c, reason: collision with root package name */
    public long f11358c;

    /* renamed from: d, reason: collision with root package name */
    public final ThreadLocal<Long> f11359d = new ThreadLocal<>();

    public v(long j10) {
        d(j10);
    }

    public final synchronized long a(long j10) {
        if (j10 == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        if (this.f11357b == -9223372036854775807L) {
            long j11 = this.f11356a;
            if (j11 == 9223372036854775806L) {
                Long l10 = this.f11359d.get();
                l10.getClass();
                j11 = l10.longValue();
            }
            this.f11357b = j11 - j10;
            notifyAll();
        }
        this.f11358c = j10;
        return j10 + this.f11357b;
    }

    public final synchronized long b(long j10) {
        if (j10 == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        long j11 = this.f11358c;
        if (j11 != -9223372036854775807L) {
            long j12 = (j11 * 90000) / 1000000;
            long j13 = (4294967296L + j12) / 8589934592L;
            long j14 = ((j13 - 1) * 8589934592L) + j10;
            j10 += j13 * 8589934592L;
            if (Math.abs(j14 - j12) < Math.abs(j10 - j12)) {
                j10 = j14;
            }
        }
        return a((j10 * 1000000) / 90000);
    }

    public final synchronized long c() {
        long j10;
        j10 = this.f11356a;
        if (j10 == Long.MAX_VALUE || j10 == 9223372036854775806L) {
            j10 = -9223372036854775807L;
        }
        return j10;
    }

    public final synchronized void d(long j10) {
        long j11;
        this.f11356a = j10;
        if (j10 == Long.MAX_VALUE) {
            j11 = 0;
        } else {
            j11 = -9223372036854775807L;
        }
        this.f11357b = j11;
        this.f11358c = -9223372036854775807L;
    }
}
