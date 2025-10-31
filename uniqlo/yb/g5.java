package yb;

import android.os.Bundle;
import android.os.SystemClock;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@22.1.2 */
/* loaded from: classes.dex */
public final class g5 {

    /* renamed from: a, reason: collision with root package name */
    public long f36965a;

    /* renamed from: b, reason: collision with root package name */
    public long f36966b;

    /* renamed from: c, reason: collision with root package name */
    public final i5 f36967c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c5 f36968d;

    public g5(c5 c5Var) {
        this.f36968d = c5Var;
        this.f36967c = new i5(this, (d2) c5Var.f15764b);
        ((mp.t) c5Var.zzb()).getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        this.f36965a = elapsedRealtime;
        this.f36966b = elapsedRealtime;
    }

    public final boolean a(long j10, boolean z10, boolean z11) {
        c5 c5Var = this.f36968d;
        c5Var.i();
        c5Var.p();
        if (((d2) c5Var.f15764b).e()) {
            i1 g4 = c5Var.g();
            ((mp.t) c5Var.zzb()).getClass();
            g4.f37001z.b(System.currentTimeMillis());
        }
        long j11 = j10 - this.f36965a;
        if (!z10 && j11 < 1000) {
            c5Var.zzj().f37411w.b("Screen exposed for less than 1000 ms. Event not sent. time", Long.valueOf(j11));
            return false;
        }
        if (!z11) {
            j11 = j10 - this.f36966b;
            this.f36966b = j10;
        }
        c5Var.zzj().f37411w.b("Recording user engagement, ms", Long.valueOf(j11));
        Bundle bundle = new Bundle();
        bundle.putLong("_et", j11);
        e6.L(c5Var.m().t(!c5Var.e().y()), bundle, true);
        if (!z11) {
            c5Var.l().Q("auto", "_e", bundle);
        }
        this.f36965a = j10;
        i5 i5Var = this.f36967c;
        i5Var.a();
        i5Var.b(b0.f36785c0.a(null).longValue());
        return true;
    }
}
