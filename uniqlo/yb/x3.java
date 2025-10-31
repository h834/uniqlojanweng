package yb;

import java.util.concurrent.atomic.AtomicReference;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@22.1.2 */
/* loaded from: classes.dex */
public final class x3 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f37431a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f37432b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h1 f37433c;

    public /* synthetic */ x3(h1 h1Var, long j10, int i10) {
        this.f37431a = i10;
        this.f37432b = j10;
        this.f37433c = h1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i10 = this.f37431a;
        long j10 = this.f37432b;
        h1 h1Var = this.f37433c;
        switch (i10) {
            case 0:
                i3 i3Var = (i3) h1Var;
                i3Var.s(j10, true);
                i3Var.n().t(new AtomicReference<>());
                return;
            default:
                c5 c5Var = (c5) h1Var;
                c5Var.i();
                c5Var.s();
                w0 zzj = c5Var.zzj();
                zzj.f37411w.b("Activity resumed, time", Long.valueOf(j10));
                boolean v4 = c5Var.e().v(null, b0.N0);
                g5 g5Var = c5Var.f36867i;
                if (v4) {
                    if (c5Var.e().y() || c5Var.f36865e) {
                        g5Var.f36968d.i();
                        g5Var.f36967c.a();
                        g5Var.f36965a = j10;
                        g5Var.f36966b = j10;
                    }
                } else if (c5Var.e().y() || c5Var.g().C.b()) {
                    g5Var.f36968d.i();
                    g5Var.f36967c.a();
                    g5Var.f36965a = j10;
                    g5Var.f36966b = j10;
                }
                n6.s sVar = c5Var.f36868p;
                c5 c5Var2 = (c5) sVar.f24249b;
                c5Var2.i();
                f5 f5Var = (f5) sVar.f24248a;
                if (f5Var != null) {
                    c5Var2.f36864d.removeCallbacks(f5Var);
                }
                c5Var2.g().C.a(false);
                c5Var2.i();
                c5Var2.f36865e = false;
                if (c5Var2.e().v(null, b0.K0) && c5Var2.l().f37014v) {
                    c5Var2.zzj().f37411w.a("Retrying trigger URI registration in foreground");
                    c5Var2.l().M();
                }
                h5 h5Var = c5Var.f36866f;
                h5Var.f36986a.i();
                c5 c5Var3 = h5Var.f36986a;
                if (((d2) c5Var3.f15764b).e()) {
                    ((mp.t) c5Var3.zzb()).getClass();
                    h5Var.b(System.currentTimeMillis(), false);
                    return;
                }
                return;
        }
    }
}
