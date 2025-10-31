package com.google.android.gms.common.api.internal;

import android.app.job.JobParameters;
import android.os.Bundle;
import android.os.RemoteException;
import yb.a5;
import yb.h2;
import yb.m4;
import yb.s5;
import yb.u5;

/* compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* loaded from: classes.dex */
public final class s1 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8635a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f8636b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f8637c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f8638d;

    public /* synthetic */ s1(int i10, Object obj, Object obj2, Object obj3) {
        this.f8635a = i10;
        this.f8638d = obj;
        this.f8636b = obj2;
        this.f8637c = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Bundle bundle;
        int i10 = this.f8635a;
        Object obj = this.f8637c;
        Object obj2 = this.f8636b;
        Object obj3 = this.f8638d;
        switch (i10) {
            case 0:
                t1 t1Var = (t1) obj3;
                if (t1Var.f8642b > 0) {
                    LifecycleCallback lifecycleCallback = (LifecycleCallback) obj2;
                    Bundle bundle2 = t1Var.f8643c;
                    if (bundle2 != null) {
                        bundle = bundle2.getBundle((String) obj);
                    } else {
                        bundle = null;
                    }
                    lifecycleCallback.onCreate(bundle);
                }
                if (t1Var.f8642b >= 2) {
                    ((LifecycleCallback) obj2).onStart();
                }
                if (t1Var.f8642b >= 3) {
                    ((LifecycleCallback) obj2).onResume();
                }
                if (t1Var.f8642b >= 4) {
                    ((LifecycleCallback) obj2).onStop();
                }
                if (t1Var.f8642b >= 5) {
                    ((LifecycleCallback) obj2).onDestroy();
                    return;
                }
                return;
            case 1:
                h2 h2Var = (h2) obj3;
                h2Var.f36980a.X();
                yb.d dVar = (yb.d) obj2;
                Object X = dVar.f36871c.X();
                s5 s5Var = h2Var.f36980a;
                if (X == null) {
                    s5Var.q(dVar, (u5) obj);
                    return;
                } else {
                    s5Var.E(dVar, (u5) obj);
                    return;
                }
            case 2:
                h2 h2Var2 = (h2) obj3;
                h2Var2.f36980a.X();
                h2Var2.f36980a.r((yb.z) obj2, (String) obj);
                return;
            case 3:
                m4 m4Var = (m4) obj3;
                yb.m0 m0Var = m4Var.f37145e;
                if (m0Var == null) {
                    m4Var.zzj().f37404i.a("Failed to send default event parameters to service");
                    return;
                }
                try {
                    com.google.android.gms.common.internal.r.j((u5) obj2);
                    m0Var.mo8d((Bundle) obj, (u5) obj2);
                    return;
                } catch (RemoteException e10) {
                    m4Var.zzj().f37404i.b("Failed to send default event parameters to service", e10);
                    return;
                }
            default:
                a5 a5Var = (a5) obj2;
                a5Var.getClass();
                ((yb.w0) obj).f37411w.a("AppMeasurementJobService processed last upload request.");
                a5Var.f36773a.b((JobParameters) obj3);
                return;
        }
    }

    public /* synthetic */ s1(a5 a5Var, yb.w0 w0Var, JobParameters jobParameters) {
        this.f8635a = 4;
        this.f8636b = a5Var;
        this.f8637c = w0Var;
        this.f8638d = jobParameters;
    }
}
