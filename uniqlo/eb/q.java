package eb;

import android.content.ComponentName;
import com.google.android.gms.common.api.internal.g0;
import yb.b0;
import yb.c5;
import yb.f5;
import yb.g5;
import yb.i3;
import yb.k0;
import yb.m4;
import yb.x4;

/* compiled from: com.google.android.gms:play-services-cloud-messaging@@17.2.0 */
/* loaded from: classes.dex */
public final /* synthetic */ class q implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12743a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f12744b;

    public /* synthetic */ q(Object obj, int i10) {
        this.f12743a = i10;
        this.f12744b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i10 = this.f12743a;
        Object obj = this.f12744b;
        switch (i10) {
            case 0:
                ((s) obj).a(2, "Service disconnected");
                return;
            case 1:
                ((g0) obj).h();
                return;
            case 2:
                x4 x4Var = (x4) obj;
                m4 m4Var = x4Var.f37436c;
                ComponentName componentName = new ComponentName(x4Var.f37436c.zza(), "com.google.android.gms.measurement.AppMeasurementService");
                m4Var.i();
                if (m4Var.f37145e != null) {
                    m4Var.f37145e = null;
                    m4Var.zzj().f37411w.b("Disconnected from device MeasurementService", componentName);
                    m4Var.i();
                    m4Var.x();
                    return;
                }
                return;
            default:
                f5 f5Var = (f5) obj;
                n6.s sVar = f5Var.f36940c;
                ((c5) sVar.f24249b).i();
                c5 c5Var = (c5) sVar.f24249b;
                c5Var.zzj().f37410v.a("Application going to the background");
                c5Var.g().C.a(true);
                c5Var.i();
                c5Var.f36865e = true;
                boolean z10 = false;
                if (!c5Var.e().y()) {
                    boolean v4 = c5Var.e().v(null, b0.O0);
                    g5 g5Var = c5Var.f36867i;
                    long j10 = f5Var.f36939b;
                    if (v4) {
                        g5Var.a(j10, false, false);
                        g5Var.f36967c.a();
                    } else {
                        g5Var.f36967c.a();
                        g5Var.a(j10, false, false);
                    }
                }
                c5Var.zzj().u.b("Application backgrounded at: timestamp_millis", Long.valueOf(f5Var.f36938a));
                yb.e e10 = c5Var.e();
                k0<Boolean> k0Var = b0.f36786c1;
                if (e10.v(null, k0Var)) {
                    i3 l10 = c5Var.l();
                    l10.i();
                    l10.p();
                    if (l10.e().v(null, k0Var)) {
                        m4 n10 = l10.n();
                        n10.i();
                        n10.p();
                        if (!n10.C() || n10.h().n0() >= 242600) {
                            z10 = true;
                        }
                        if (z10) {
                            m4 n11 = l10.n();
                            n11.i();
                            n11.p();
                            n11.s(new sa.q(8, n11, n11.F(true)));
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
