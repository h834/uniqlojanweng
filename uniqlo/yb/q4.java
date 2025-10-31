package yb;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.internal.measurement.zzdo;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@22.1.2 */
/* loaded from: classes.dex */
public final class q4 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f37227a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f37228b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f37229c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f37230d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f37231e;

    public /* synthetic */ q4(Object obj, Object obj2, Object obj3, Object obj4, int i10) {
        this.f37227a = i10;
        this.f37229c = obj2;
        this.f37230d = obj3;
        this.f37231e = obj4;
        this.f37228b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        m0 m0Var;
        switch (this.f37227a) {
            case 0:
                synchronized (((AtomicReference) this.f37229c)) {
                    try {
                        obj = this.f37228b;
                        m0Var = ((m4) obj).f37145e;
                    } catch (RemoteException e10) {
                        ((m4) this.f37228b).zzj().f37404i.b("Failed to get trigger URIs; remote exception", e10);
                    } finally {
                        ((AtomicReference) this.f37229c).notify();
                    }
                    if (m0Var == null) {
                        ((m4) obj).zzj().f37404i.a("Failed to get trigger URIs; not connected to service");
                        return;
                    }
                    com.google.android.gms.common.internal.r.j((u5) this.f37230d);
                    ((AtomicReference) this.f37229c).set(m0Var.d((Bundle) this.f37231e, (u5) this.f37230d));
                    ((m4) this.f37228b).E();
                    return;
                }
            case 1:
                Object obj2 = this.f37231e;
                Object obj3 = this.f37228b;
                byte[] bArr = null;
                try {
                    m0 m0Var2 = ((m4) obj3).f37145e;
                    if (m0Var2 == null) {
                        ((m4) obj3).zzj().f37404i.a("Discarding data. Failed to send event to service to bundle");
                    } else {
                        bArr = m0Var2.C((z) this.f37229c, (String) this.f37230d);
                        ((m4) obj3).E();
                        e6 h = ((m4) obj3).h();
                        zzdo zzdoVar = (zzdo) obj2;
                        h.H(zzdoVar, bArr);
                        obj2 = zzdoVar;
                        obj3 = h;
                    }
                    return;
                } catch (RemoteException e11) {
                    ((m4) obj3).zzj().f37404i.b("Failed to send event to the service to bundle", e11);
                    return;
                } finally {
                    ((m4) obj3).h().H((zzdo) obj2, bArr);
                }
            default:
                x1 x1Var = (x1) this.f37228b;
                e6 W = ((s5) x1Var.f37430b).W();
                String str = (String) this.f37229c;
                String str2 = (String) this.f37230d;
                Bundle bundle = (Bundle) this.f37231e;
                ((mp.t) ((s5) x1Var.f37430b).zzb()).getClass();
                z x10 = W.x(str2, bundle, "auto", System.currentTimeMillis(), false);
                s5 s5Var = (s5) x1Var.f37430b;
                com.google.android.gms.common.internal.r.j(x10);
                s5Var.r(x10, str);
                return;
        }
    }
}
