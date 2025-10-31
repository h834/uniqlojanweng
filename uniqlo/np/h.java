package np;

import java.util.concurrent.atomic.AtomicLong;
import java.util.logging.Logger;

/* compiled from: AtomicBackoff.java */
/* loaded from: classes2.dex */
public final class h {

    /* renamed from: c, reason: collision with root package name */
    public static final Logger f24898c = Logger.getLogger(h.class.getName());

    /* renamed from: a, reason: collision with root package name */
    public final String f24899a;

    /* renamed from: b, reason: collision with root package name */
    public final AtomicLong f24900b;

    /* compiled from: AtomicBackoff.java */
    /* loaded from: classes2.dex */
    public final class a {

        /* renamed from: a, reason: collision with root package name */
        public final long f24901a;

        public a(long j10) {
            this.f24901a = j10;
        }
    }

    public h(long j10) {
        boolean z10;
        AtomicLong atomicLong = new AtomicLong();
        this.f24900b = atomicLong;
        if (j10 > 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        aj.t.n("value must be positive", z10);
        this.f24899a = "keepalive time nanos";
        atomicLong.set(j10);
    }
}
