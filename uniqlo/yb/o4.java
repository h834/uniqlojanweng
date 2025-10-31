package yb;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.internal.measurement.zzdo;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@22.1.2 */
/* loaded from: classes.dex */
public final class o4 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f37180a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f37181b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ u5 f37182c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f37183d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ zzdo f37184e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ m4 f37185f;

    public o4(m4 m4Var, String str, String str2, u5 u5Var, boolean z10, zzdo zzdoVar) {
        this.f37180a = str;
        this.f37181b = str2;
        this.f37182c = u5Var;
        this.f37183d = z10;
        this.f37184e = zzdoVar;
        this.f37185f = m4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        u5 u5Var = this.f37182c;
        String str = this.f37180a;
        zzdo zzdoVar = this.f37184e;
        m4 m4Var = this.f37185f;
        Bundle bundle = new Bundle();
        try {
            m0 m0Var = m4Var.f37145e;
            String str2 = this.f37181b;
            if (m0Var == null) {
                m4Var.zzj().f37404i.c("Failed to get user properties; not connected to service", str, str2);
                return;
            }
            com.google.android.gms.common.internal.r.j(u5Var);
            Bundle t7 = e6.t(m0Var.f(str, str2, this.f37183d, u5Var));
            m4Var.E();
            m4Var.h().E(zzdoVar, t7);
        } catch (RemoteException e10) {
            m4Var.zzj().f37404i.c("Failed to get user properties; remote exception", str, e10);
        } finally {
            m4Var.h().E(zzdoVar, bundle);
        }
    }
}
