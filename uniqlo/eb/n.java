package eb;

import android.os.IBinder;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.cloudmessaging.zzt;
import com.google.android.gms.common.api.internal.j;
import com.google.firebase.FirebaseException;
import java.util.ArrayList;
import yb.i3;
import yb.m0;
import yb.m4;
import yb.s5;
import yb.u5;
import yb.x4;

/* compiled from: com.google.android.gms:play-services-cloud-messaging@@17.2.0 */
/* loaded from: classes.dex */
public final /* synthetic */ class n implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12736a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f12737b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f12738c;

    public /* synthetic */ n(int i10, Object obj, Object obj2) {
        this.f12736a = i10;
        this.f12737b = obj;
        this.f12738c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i10 = 0;
        switch (this.f12736a) {
            case 0:
                s sVar = (s) this.f12737b;
                IBinder iBinder = (IBinder) this.f12738c;
                synchronized (sVar) {
                    try {
                        if (iBinder == null) {
                            sVar.a(0, "Null service connection");
                        } else {
                            try {
                                sVar.f12748c = new t(iBinder);
                                sVar.f12746a = 2;
                                sVar.f12751f.f12760b.execute(new o(sVar, i10));
                            } catch (RemoteException e10) {
                                sVar.a(0, e10.getMessage());
                            }
                        }
                    } finally {
                    }
                }
                return;
            case 1:
                s sVar2 = (s) this.f12737b;
                int i11 = ((v) this.f12738c).f12754a;
                synchronized (sVar2) {
                    v vVar = (v) sVar2.f12750e.get(i11);
                    if (vVar != null) {
                        Log.w("MessengerIpcClient", "Timing out request: " + i11);
                        sVar2.f12750e.remove(i11);
                        vVar.c(new zzt("Timed out waiting for response", null));
                        sVar2.c();
                    }
                }
                return;
            case 2:
                com.google.android.gms.common.api.internal.j jVar = (com.google.android.gms.common.api.internal.j) this.f12737b;
                j.b bVar = (j.b) this.f12738c;
                Object obj = jVar.f8574b;
                if (obj == null) {
                    bVar.onNotifyListenerFailed();
                    return;
                }
                try {
                    bVar.notifyListener(obj);
                    return;
                } catch (RuntimeException e11) {
                    bVar.onNotifyListenerFailed();
                    throw e11;
                }
            case 3:
                ((i3) this.f12738c).u((Boolean) this.f12737b, true);
                return;
            case 4:
                Object obj2 = this.f12737b;
                Object obj3 = this.f12738c;
                m4 m4Var = (m4) obj3;
                m0 m0Var = m4Var.f37145e;
                if (m0Var == null) {
                    m4Var.zzj().f37404i.a("Discarding data. Failed to send app launch");
                    return;
                }
                try {
                    com.google.android.gms.common.internal.r.j((u5) obj2);
                    m0Var.q((u5) obj2);
                    ((m4) obj3).k().v();
                    ((m4) obj3).v(m0Var, null, (u5) obj2);
                    ((m4) obj3).E();
                    return;
                } catch (RemoteException e12) {
                    m4Var.zzj().f37404i.b("Failed to send app launch to the service", e12);
                    return;
                }
            case 5:
                synchronized (((x4) this.f12738c)) {
                    ((x4) this.f12738c).f37434a = false;
                    if (!((x4) this.f12738c).f37436c.z()) {
                        ((x4) this.f12738c).f37436c.zzj().f37410v.a("Connected to remote service");
                        m4 m4Var2 = ((x4) this.f12738c).f37436c;
                        m0 m0Var2 = (m0) this.f12737b;
                        m4Var2.i();
                        com.google.android.gms.common.internal.r.j(m0Var2);
                        m4Var2.f37145e = m0Var2;
                        m4Var2.E();
                        m4Var2.D();
                    }
                }
                return;
            case 6:
                s5 s5Var = (s5) this.f12737b;
                s5Var.X();
                Runnable runnable = (Runnable) this.f12738c;
                s5Var.zzl().i();
                if (s5Var.f37291x == null) {
                    s5Var.f37291x = new ArrayList();
                }
                s5Var.f37291x.add(runnable);
                s5Var.Z();
                return;
            default:
                ((pe.r) this.f12737b).onVerificationFailed((FirebaseException) this.f12738c);
                return;
        }
    }

    public /* synthetic */ n(Object obj, Object obj2, int i10) {
        this.f12736a = i10;
        this.f12737b = obj2;
        this.f12738c = obj;
    }

    public n(s5 s5Var, Runnable runnable) {
        this.f12736a = 6;
        this.f12737b = s5Var;
        this.f12738c = runnable;
    }
}
