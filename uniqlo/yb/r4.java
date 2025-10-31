package yb;

import android.os.RemoteException;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@22.1.2 */
/* loaded from: classes.dex */
public final class r4 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f37258a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ u5 f37259b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ m4 f37260c;

    public /* synthetic */ r4(m4 m4Var, u5 u5Var, int i10) {
        this.f37258a = i10;
        this.f37259b = u5Var;
        this.f37260c = m4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i10 = this.f37258a;
        m4 m4Var = this.f37260c;
        u5 u5Var = this.f37259b;
        switch (i10) {
            case 0:
                m0 m0Var = m4Var.f37145e;
                if (m0Var == null) {
                    m4Var.zzj().f37404i.a("Failed to reset data on the service: not connected to service");
                    return;
                }
                try {
                    com.google.android.gms.common.internal.r.j(u5Var);
                    m0Var.y(u5Var);
                } catch (RemoteException e10) {
                    m4Var.zzj().f37404i.b("Failed to reset data on the service: remote exception", e10);
                }
                m4Var.E();
                return;
            default:
                m0 m0Var2 = m4Var.f37145e;
                if (m0Var2 == null) {
                    m4Var.zzj().f37404i.a("Failed to send consent settings to service");
                    return;
                }
                try {
                    com.google.android.gms.common.internal.r.j(u5Var);
                    m0Var2.E(u5Var);
                    m4Var.E();
                    return;
                } catch (RemoteException e11) {
                    m4Var.zzj().f37404i.b("Failed to send consent settings to the service", e11);
                    return;
                }
        }
    }
}
