package yb;

import android.content.ComponentName;
import android.os.RemoteException;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: com.google.android.gms:play-services-measurement@@22.1.2 */
/* loaded from: classes.dex */
public final /* synthetic */ class j2 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f37043a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f37044b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f37045c;

    public /* synthetic */ j2(int i10, Object obj, Object obj2) {
        this.f37043a = i10;
        this.f37044b = obj;
        this.f37045c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z10;
        switch (this.f37043a) {
            case 0:
                h2 h2Var = (h2) this.f37044b;
                u5 u5Var = (u5) this.f37045c;
                s5 s5Var = h2Var.f36980a;
                s5Var.X();
                s5Var.R(u5Var);
                return;
            case 1:
                i3 i3Var = (i3) this.f37044b;
                String str = (String) this.f37045c;
                q0 j10 = i3Var.j();
                String str2 = j10.f37217y;
                if (str2 != null && !str2.equals(str)) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                j10.f37217y = str;
                if (z10) {
                    i3Var.j().u();
                    return;
                }
                return;
            case 2:
                synchronized (((AtomicReference) this.f37044b)) {
                    try {
                        ((AtomicReference) this.f37044b).set(Double.valueOf(((i3) this.f37045c).e().j(((i3) this.f37045c).j().s(), b0.Q)));
                    } finally {
                        ((AtomicReference) this.f37044b).notify();
                    }
                }
                return;
            case 3:
                Object obj = this.f37045c;
                Object obj2 = this.f37044b;
                m4 m4Var = (m4) obj2;
                m0 m0Var = m4Var.f37145e;
                if (m0Var == null) {
                    m4Var.zzj().f37404i.a("Failed to send measurementEnabled to service");
                    return;
                }
                try {
                    com.google.android.gms.common.internal.r.j((u5) obj);
                    m0Var.P((u5) obj);
                    ((m4) obj2).E();
                    return;
                } catch (RemoteException e10) {
                    m4Var.zzj().f37404i.b("Failed to send measurementEnabled to the service", e10);
                    return;
                }
            default:
                m4 m4Var2 = ((x4) this.f37045c).f37436c;
                ComponentName componentName = (ComponentName) this.f37044b;
                m4Var2.i();
                if (m4Var2.f37145e != null) {
                    m4Var2.f37145e = null;
                    m4Var2.zzj().f37411w.b("Disconnected from device MeasurementService", componentName);
                    m4Var2.i();
                    m4Var2.x();
                    return;
                }
                return;
        }
    }

    public /* synthetic */ j2(Object obj, Object obj2, int i10) {
        this.f37043a = i10;
        this.f37044b = obj2;
        this.f37045c = obj;
    }
}
