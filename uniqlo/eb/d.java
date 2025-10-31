package eb;

import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.io.IOException;
import yb.d2;
import yb.i3;
import yb.j4;
import yb.m0;
import yb.m4;
import yb.p3;

/* compiled from: com.google.android.gms:play-services-cloud-messaging@@17.2.0 */
/* loaded from: classes.dex */
public final /* synthetic */ class d implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12718a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f12719b;

    public /* synthetic */ d(Object obj, int i10) {
        this.f12718a = i10;
        this.f12719b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i10 = this.f12718a;
        Object obj = this.f12719b;
        switch (i10) {
            case 0:
                if (((TaskCompletionSource) obj).trySetException(new IOException("TIMEOUT"))) {
                    Log.w("Rpc", "No response");
                    return;
                }
                return;
            case 1:
                i3 i3Var = (i3) obj;
                i3Var.i();
                if (i3Var.g().D.b()) {
                    i3Var.zzj().f37410v.a("Deferred Deep Link already retrieved. Not fetching again.");
                    return;
                }
                long a10 = i3Var.g().E.a();
                i3Var.g().E.b(1 + a10);
                int i11 = 1;
                if (a10 >= 5) {
                    i3Var.zzj().f37407r.a("Permanently failed to retrieve Deferred Deep Link. Reached maximum retries.");
                    i3Var.g().D.a(true);
                    return;
                } else {
                    if (i3Var.B == null) {
                        i3Var.B = new p3(i3Var, (d2) i3Var.f15764b, i11);
                    }
                    i3Var.B.b(0L);
                    return;
                }
            case 2:
                j4 j4Var = (j4) obj;
                j4Var.f37051f = j4Var.f37056s;
                return;
            default:
                m4 m4Var = (m4) obj;
                m0 m0Var = m4Var.f37145e;
                if (m0Var == null) {
                    m4Var.zzj().f37404i.a("Failed to send Dma consent settings to service");
                    return;
                }
                try {
                    m0Var.K(m4Var.F(false));
                    m4Var.E();
                    return;
                } catch (RemoteException e10) {
                    m4Var.zzj().f37404i.b("Failed to send Dma consent settings to the service", e10);
                    return;
                }
        }
    }
}
