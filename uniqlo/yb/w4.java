package yb;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.internal.measurement.zzdo;
import java.util.ArrayList;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@22.1.2 */
/* loaded from: classes.dex */
public final class w4 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f37419a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f37420b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ u5 f37421c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ zzdo f37422d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m4 f37423e;

    public w4(m4 m4Var, String str, String str2, u5 u5Var, zzdo zzdoVar) {
        this.f37419a = str;
        this.f37420b = str2;
        this.f37421c = u5Var;
        this.f37422d = zzdoVar;
        this.f37423e = m4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        u5 u5Var = this.f37421c;
        String str = this.f37420b;
        String str2 = this.f37419a;
        zzdo zzdoVar = this.f37422d;
        m4 m4Var = this.f37423e;
        ArrayList<Bundle> arrayList = new ArrayList<>();
        try {
            m0 m0Var = m4Var.f37145e;
            if (m0Var == null) {
                m4Var.zzj().f37404i.c("Failed to get conditional properties; not connected to service", str2, str);
                return;
            }
            com.google.android.gms.common.internal.r.j(u5Var);
            ArrayList<Bundle> c02 = e6.c0(m0Var.x(str2, str, u5Var));
            m4Var.E();
            m4Var.h().F(zzdoVar, c02);
        } catch (RemoteException e10) {
            m4Var.zzj().f37404i.d("Failed to get conditional properties; remote exception", str2, str, e10);
        } finally {
            m4Var.h().F(zzdoVar, arrayList);
        }
    }
}
