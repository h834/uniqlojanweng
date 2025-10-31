package com.google.android.gms.common.api.internal;

import android.os.RemoteException;
import com.google.android.gms.internal.measurement.zzdo;
import yb.c5;
import yb.d2;
import yb.e6;
import yb.h2;
import yb.i3;
import yb.k4;
import yb.m4;
import yb.s5;
import yb.u5;

/* compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* loaded from: classes.dex */
public final /* synthetic */ class p0 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8613a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f8614b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f8615c;

    public /* synthetic */ p0(int i10, Object obj, Object obj2) {
        this.f8613a = i10;
        this.f8614b = obj2;
        this.f8615c = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0079 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0066  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        Long valueOf;
        int i10 = this.f8613a;
        Object obj = this.f8614b;
        Object obj2 = this.f8615c;
        switch (i10) {
            case 1:
                h2 h2Var = (h2) obj2;
                h2Var.f36980a.X();
                u5 u5Var = (u5) obj;
                s5 s5Var = h2Var.f36980a;
                s5Var.zzl().i();
                s5Var.Y();
                com.google.android.gms.common.internal.r.j(u5Var);
                String str = u5Var.f37339a;
                com.google.android.gms.common.internal.r.f(str);
                if (s5Var.M().v(null, yb.b0.f36783b1)) {
                    int i11 = 0;
                    if (s5Var.M().v(null, yb.b0.f36803j0)) {
                        ((mp.t) s5Var.zzb()).getClass();
                        long currentTimeMillis = System.currentTimeMillis();
                        int o10 = s5Var.M().o(null, yb.b0.U);
                        s5Var.M();
                        long longValue = currentTimeMillis - yb.b0.f36790e.a(null).longValue();
                        while (i11 < o10 && s5Var.w(longValue, null)) {
                            i11++;
                        }
                    } else {
                        s5Var.M();
                        long intValue = yb.b0.f36808l.a(null).intValue();
                        while (i11 < intValue && s5Var.w(0L, str)) {
                            i11++;
                        }
                    }
                    if (s5Var.M().v(null, yb.b0.f36806k0)) {
                        s5Var.z();
                        return;
                    }
                    return;
                }
                return;
            case 2:
                i3 i3Var = (i3) obj2;
                c5 o11 = i3Var.o();
                if (!o11.g().w().q()) {
                    o11.zzj().f37409t.a("Analytics storage consent denied; will not get session id");
                } else {
                    yb.i1 g4 = o11.g();
                    ((mp.t) o11.zzb()).getClass();
                    if (!g4.p(System.currentTimeMillis()) && o11.g().A.a() != 0) {
                        valueOf = Long.valueOf(o11.g().A.a());
                        if (valueOf == null) {
                            e6 e6Var = ((d2) i3Var.f15764b).f36897t;
                            d2.c(e6Var);
                            e6Var.D((zzdo) obj, valueOf.longValue());
                            return;
                        } else {
                            try {
                                ((zzdo) obj).zza(null);
                                return;
                            } catch (RemoteException e10) {
                                yb.w0 w0Var = ((d2) i3Var.f15764b).f36894q;
                                d2.d(w0Var);
                                w0Var.f37404i.b("getSessionId failed with exception", e10);
                                return;
                            }
                        }
                    }
                }
                valueOf = null;
                if (valueOf == null) {
                }
                break;
            default:
                m4 m4Var = (m4) obj2;
                yb.m0 m0Var = m4Var.f37145e;
                if (m0Var == null) {
                    m4Var.zzj().f37404i.a("Failed to send current screen to service");
                    return;
                }
                try {
                    if (((k4) obj) == null) {
                        m0Var.t(0L, null, null, ((m4) obj2).zza().getPackageName());
                    } else {
                        m0Var.t(((k4) obj).f37077c, ((k4) obj).f37075a, ((k4) obj).f37076b, ((m4) obj2).zza().getPackageName());
                    }
                    ((m4) obj2).E();
                    return;
                } catch (RemoteException e11) {
                    m4Var.zzj().f37404i.b("Failed to send current screen to the service", e11);
                    return;
                }
        }
    }
}
