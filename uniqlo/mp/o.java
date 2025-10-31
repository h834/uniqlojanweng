package mp;

import java.util.Arrays;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

/* compiled from: Deadline.java */
/* loaded from: classes2.dex */
public final class o implements Comparable<o> {

    /* renamed from: d, reason: collision with root package name */
    public static final a f23527d = new a();

    /* renamed from: e, reason: collision with root package name */
    public static final long f23528e;

    /* renamed from: f, reason: collision with root package name */
    public static final long f23529f;

    /* renamed from: i, reason: collision with root package name */
    public static final long f23530i;

    /* renamed from: a, reason: collision with root package name */
    public final b f23531a;

    /* renamed from: b, reason: collision with root package name */
    public final long f23532b;

    /* renamed from: c, reason: collision with root package name */
    public volatile boolean f23533c;

    /* compiled from: Deadline.java */
    /* loaded from: classes2.dex */
    public static class a extends b {
    }

    /* compiled from: Deadline.java */
    /* loaded from: classes2.dex */
    public static abstract class b {
    }

    static {
        long nanos = TimeUnit.DAYS.toNanos(36500L);
        f23528e = nanos;
        f23529f = -nanos;
        f23530i = TimeUnit.SECONDS.toNanos(1L);
    }

    public o(long j10) {
        boolean z10;
        a aVar = f23527d;
        long nanoTime = System.nanoTime();
        this.f23531a = aVar;
        long min = Math.min(f23528e, Math.max(f23529f, j10));
        this.f23532b = nanoTime + min;
        if (min <= 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        this.f23533c = z10;
    }

    @Override // java.lang.Comparable
    public final int compareTo(o oVar) {
        o oVar2 = oVar;
        d(oVar2);
        long j10 = this.f23532b - oVar2.f23532b;
        if (j10 < 0) {
            return -1;
        }
        if (j10 > 0) {
            return 1;
        }
        return 0;
    }

    public final void d(o oVar) {
        b bVar = oVar.f23531a;
        b bVar2 = this.f23531a;
        if (bVar2 == bVar) {
            return;
        }
        throw new AssertionError("Tickers (" + bVar2 + " and " + oVar.f23531a + ") don't match. Custom Ticker should only be used in tests!");
    }

    public final boolean e() {
        if (!this.f23533c) {
            long j10 = this.f23532b;
            ((a) this.f23531a).getClass();
            if (j10 - System.nanoTime() <= 0) {
                this.f23533c = true;
            } else {
                return false;
            }
        }
        return true;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        b bVar = this.f23531a;
        if (bVar != null ? bVar != oVar.f23531a : oVar.f23531a != null) {
            return false;
        }
        if (this.f23532b == oVar.f23532b) {
            return true;
        }
        return false;
    }

    public final long h(TimeUnit timeUnit) {
        ((a) this.f23531a).getClass();
        long nanoTime = System.nanoTime();
        if (!this.f23533c && this.f23532b - nanoTime <= 0) {
            this.f23533c = true;
        }
        return timeUnit.convert(this.f23532b - nanoTime, TimeUnit.NANOSECONDS);
    }

    public final int hashCode() {
        return Arrays.asList(this.f23531a, Long.valueOf(this.f23532b)).hashCode();
    }

    public final String toString() {
        long h = h(TimeUnit.NANOSECONDS);
        long abs = Math.abs(h);
        long j10 = f23530i;
        long j11 = abs / j10;
        long abs2 = Math.abs(h) % j10;
        StringBuilder sb2 = new StringBuilder();
        if (h < 0) {
            sb2.append('-');
        }
        sb2.append(j11);
        if (abs2 > 0) {
            sb2.append(String.format(Locale.US, ".%09d", Long.valueOf(abs2)));
        }
        sb2.append("s from now");
        a aVar = f23527d;
        b bVar = this.f23531a;
        if (bVar != aVar) {
            sb2.append(" (ticker=" + bVar + ")");
        }
        return sb2.toString();
    }
}
