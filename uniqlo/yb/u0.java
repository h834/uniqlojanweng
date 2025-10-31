package yb;

import android.content.Context;
import android.os.SystemClock;
import com.google.android.gms.common.internal.w;
import java.time.Duration;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@22.1.2 */
/* loaded from: classes.dex */
public final class u0 {

    /* renamed from: d, reason: collision with root package name */
    public static u0 f37320d;

    /* renamed from: e, reason: collision with root package name */
    public static final Duration f37321e = Duration.ofMinutes(30);

    /* renamed from: a, reason: collision with root package name */
    public final d2 f37322a;

    /* renamed from: b, reason: collision with root package name */
    public final hb.d f37323b;

    /* renamed from: c, reason: collision with root package name */
    public final AtomicLong f37324c = new AtomicLong(-1);

    public u0(Context context, d2 d2Var) {
        com.google.android.gms.common.internal.w wVar = com.google.android.gms.common.internal.w.f8800b;
        w.a aVar = new w.a();
        aVar.f8802a = "measurement:api";
        this.f37323b = new hb.d(context, new com.google.android.gms.common.internal.w(aVar.f8802a));
        this.f37322a = d2Var;
    }

    public static u0 a(d2 d2Var) {
        if (f37320d == null) {
            f37320d = new u0(d2Var.f36886a, d2Var);
        }
        return f37320d;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0036 A[Catch: all -> 0x006b, TRY_ENTER, TRY_LEAVE, TryCatch #0 {, blocks: (B:4:0x0003, B:12:0x0036, B:16:0x001d), top: B:3:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0034 A[DONT_GENERATE] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized void b(int i10, int i11, long j10, long j11) {
        boolean z10;
        this.f37322a.f36898v.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (this.f37324c.get() != -1 && elapsedRealtime - this.f37324c.get() <= f37321e.toMillis()) {
            z10 = false;
            if (z10) {
                return;
            }
            this.f37323b.a(new com.google.android.gms.common.internal.v(0, Arrays.asList(new com.google.android.gms.common.internal.o(36301, i10, 0, j10, j11, null, null, 0, i11)))).addOnFailureListener(new aq.c(elapsedRealtime, this));
            return;
        }
        z10 = true;
        if (z10) {
        }
    }
}
