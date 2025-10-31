package eb;

import android.os.RemoteException;
import yb.m0;
import yb.m4;
import yb.x4;

/* compiled from: com.google.android.gms:play-services-cloud-messaging@@17.2.0 */
/* loaded from: classes.dex */
public final /* synthetic */ class p implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12741a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f12742b;

    public /* synthetic */ p(Object obj, int i10) {
        this.f12741a = i10;
        this.f12742b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f12741a) {
            case 0:
                s sVar = (s) this.f12742b;
                synchronized (sVar) {
                    if (sVar.f12746a == 1) {
                        sVar.a(1, "Timed out while binding");
                    }
                }
                return;
            case 1:
                m4 m4Var = (m4) this.f12742b;
                m0 m0Var = m4Var.f37145e;
                if (m0Var == null) {
                    m4Var.zzj().f37404i.a("Failed to send storage consent settings to service");
                    return;
                }
                try {
                    m0Var.Q(m4Var.F(false));
                    m4Var.E();
                    return;
                } catch (RemoteException e10) {
                    m4Var.zzj().f37404i.b("Failed to send storage consent settings to the service", e10);
                    return;
                }
            default:
                m4 m4Var2 = ((x4) this.f12742b).f37436c;
                m4Var2.f37145e = null;
                m4Var2.D();
                return;
        }
    }
}
