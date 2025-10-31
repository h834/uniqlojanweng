package jg;

import gg.i;
import java.util.concurrent.TimeUnit;

/* compiled from: RequestLimiter.java */
/* loaded from: classes2.dex */
public final class e {

    /* renamed from: d, reason: collision with root package name */
    public static final long f18031d = TimeUnit.HOURS.toMillis(24);

    /* renamed from: e, reason: collision with root package name */
    public static final long f18032e = TimeUnit.MINUTES.toMillis(30);

    /* renamed from: a, reason: collision with root package name */
    public final i f18033a = i.a();

    /* renamed from: b, reason: collision with root package name */
    public long f18034b;

    /* renamed from: c, reason: collision with root package name */
    public int f18035c;

    public final synchronized void a(int i10) {
        boolean z10;
        long min;
        boolean z11 = false;
        if ((i10 < 200 || i10 >= 300) && i10 != 401 && i10 != 404) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (z10) {
            synchronized (this) {
                this.f18035c = 0;
            }
            return;
        }
        this.f18035c++;
        synchronized (this) {
            if (i10 == 429 || (i10 >= 500 && i10 < 600)) {
                z11 = true;
            }
            if (!z11) {
                min = f18031d;
            } else {
                double pow = Math.pow(2.0d, this.f18035c);
                this.f18033a.getClass();
                min = (long) Math.min(pow + ((long) (Math.random() * 1000.0d)), f18032e);
            }
            this.f18033a.f14784a.getClass();
            this.f18034b = System.currentTimeMillis() + min;
        }
        return;
    }
}
