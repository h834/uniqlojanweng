package yb;

import android.os.SystemClock;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@22.1.2 */
/* loaded from: classes.dex */
public final class i5 extends p {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g5 f37019e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i5(g5 g5Var, d2 d2Var) {
        super(d2Var);
        this.f37019e = g5Var;
    }

    @Override // yb.p
    public final void c() {
        g5 g5Var = this.f37019e;
        g5Var.f36968d.i();
        c5 c5Var = g5Var.f36968d;
        ((mp.t) c5Var.zzb()).getClass();
        g5Var.a(SystemClock.elapsedRealtime(), false, false);
        t h = ((d2) c5Var.f15764b).h();
        ((mp.t) c5Var.zzb()).getClass();
        h.p(SystemClock.elapsedRealtime());
    }
}
