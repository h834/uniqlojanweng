package np;

import java.util.Random;
import java.util.concurrent.TimeUnit;
import np.j;

/* compiled from: ExponentialBackoffPolicy.java */
/* loaded from: classes2.dex */
public final class k0 implements j {

    /* renamed from: a, reason: collision with root package name */
    public final Random f24964a = new Random();

    /* renamed from: b, reason: collision with root package name */
    public final long f24965b;

    /* renamed from: c, reason: collision with root package name */
    public final double f24966c;

    /* renamed from: d, reason: collision with root package name */
    public final double f24967d;

    /* renamed from: e, reason: collision with root package name */
    public long f24968e;

    /* compiled from: ExponentialBackoffPolicy.java */
    /* loaded from: classes2.dex */
    public static final class a implements j.a {
    }

    public k0() {
        long nanos = TimeUnit.SECONDS.toNanos(1L);
        this.f24965b = TimeUnit.MINUTES.toNanos(2L);
        this.f24966c = 1.6d;
        this.f24967d = 0.2d;
        this.f24968e = nanos;
    }

    public final long a() {
        boolean z10;
        long j10 = this.f24968e;
        double d5 = j10;
        this.f24968e = Math.min((long) (this.f24966c * d5), this.f24965b);
        double d10 = this.f24967d;
        double d11 = (-d10) * d5;
        double d12 = d10 * d5;
        if (d12 >= d11) {
            z10 = true;
        } else {
            z10 = false;
        }
        aj.t.q(z10);
        return j10 + ((long) ((this.f24964a.nextDouble() * (d12 - d11)) + d11));
    }
}
