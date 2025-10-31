package yb;

import android.os.Bundle;
import android.os.RemoteException;
import android.text.TextUtils;
import com.google.android.gms.internal.measurement.zzad;
import com.google.android.gms.internal.measurement.zzb;
import com.google.android.gms.internal.measurement.zzc;
import com.google.android.gms.internal.measurement.zzdo;
import java.util.HashMap;

/* compiled from: com.google.android.gms:play-services-measurement@@22.1.2 */
/* loaded from: classes.dex */
public final class s2 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f37267a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ u5 f37268b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f37269c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f37270d;

    public /* synthetic */ s2(h2 h2Var, gb.a aVar, u5 u5Var, int i10) {
        this.f37267a = i10;
        this.f37270d = aVar;
        this.f37268b = u5Var;
        this.f37269c = h2Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x009d  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        Object[] objArr;
        r1 r1Var;
        y yVar;
        int i10 = this.f37267a;
        String str = null;
        zzb zzbVar = null;
        String str2 = null;
        String str3 = null;
        u5 u5Var = this.f37268b;
        Object obj = this.f37270d;
        Object obj2 = this.f37269c;
        switch (i10) {
            case 0:
                h2 h2Var = (h2) obj2;
                z zVar = (z) obj;
                h2Var.getClass();
                boolean z10 = false;
                if ("_cmp".equals(zVar.f37456a) && (yVar = zVar.f37457b) != null) {
                    Bundle bundle = yVar.f37441a;
                    if (bundle.size() != 0) {
                        String string = bundle.getString("_cis");
                        if ("referrer broadcast".equals(string) || "referrer API".equals(string)) {
                            objArr = true;
                            s5 s5Var = h2Var.f36980a;
                            if (objArr != false) {
                                s5Var.zzj().u.b("Event has been filtered ", zVar.toString());
                                zVar = new z("_cmpx", zVar.f37457b, zVar.f37458c, zVar.f37459d);
                            }
                            String str4 = zVar.f37456a;
                            r1Var = s5Var.f37277a;
                            a6 a6Var = s5Var.f37283i;
                            s5.t(r1Var);
                            if (r1Var.E(u5Var.f37339a)) {
                                h2Var.b0(zVar, u5Var);
                                return;
                            }
                            y0 y0Var = s5Var.zzj().f37411w;
                            String str5 = u5Var.f37339a;
                            y0Var.b("EES config found for", str5);
                            r1 r1Var2 = s5Var.f37277a;
                            s5.t(r1Var2);
                            if (!TextUtils.isEmpty(str5)) {
                                zzbVar = r1Var2.f37248s.get(str5);
                            }
                            if (zzbVar == null) {
                                s5Var.zzj().f37411w.b("EES not loaded for", str5);
                                h2Var.b0(zVar, u5Var);
                                return;
                            }
                            try {
                                s5.t(a6Var);
                                HashMap A = a6.A(zVar.f37457b.Y(), true);
                                String p10 = nd.d.p(str4, mp.t.A0, mp.t.f23589y0);
                                if (p10 == null) {
                                    p10 = str4;
                                }
                                z10 = zzbVar.zza(new zzad(p10, zVar.f37459d, A));
                            } catch (zzc unused) {
                                s5Var.zzj().f37404i.c("EES error. appId, eventName", u5Var.f37340b, str4);
                            }
                            if (!z10) {
                                s5Var.zzj().f37411w.b("EES was not applied to event", str4);
                                h2Var.b0(zVar, u5Var);
                                return;
                            }
                            if (zzbVar.zzd()) {
                                s5Var.zzj().f37411w.b("EES edited event", str4);
                                s5.t(a6Var);
                                h2Var.b0(a6.C(zzbVar.zza().zzb()), u5Var);
                            } else {
                                h2Var.b0(zVar, u5Var);
                            }
                            if (zzbVar.zzc()) {
                                for (zzad zzadVar : zzbVar.zza().zzc()) {
                                    s5Var.zzj().f37411w.b("EES logging created event", zzadVar.zzb());
                                    s5.t(a6Var);
                                    h2Var.b0(a6.C(zzadVar), u5Var);
                                }
                                return;
                            }
                            return;
                        }
                    }
                }
                objArr = false;
                s5 s5Var2 = h2Var.f36980a;
                if (objArr != false) {
                }
                String str42 = zVar.f37456a;
                r1Var = s5Var2.f37277a;
                a6 a6Var2 = s5Var2.f37283i;
                s5.t(r1Var);
                if (r1Var.E(u5Var.f37339a)) {
                }
                break;
            case 1:
                h2 h2Var2 = (h2) obj2;
                h2Var2.f36980a.X();
                z5 z5Var = (z5) obj;
                Object X = z5Var.X();
                s5 s5Var3 = h2Var2.f36980a;
                if (X == null) {
                    s5Var3.n(z5Var.f37478b, u5Var);
                    return;
                } else {
                    s5Var3.u(z5Var, u5Var);
                    return;
                }
            default:
                try {
                    if (!((m4) obj2).g().w().q()) {
                        ((m4) obj2).zzj().f37409t.a("Analytics storage consent denied; will not get app instance id");
                        ((m4) obj2).l().P(null);
                        ((m4) obj2).g().f36993q.b(null);
                        return;
                    }
                    m0 m0Var = ((m4) obj2).f37145e;
                    if (m0Var == null) {
                        ((m4) obj2).zzj().f37404i.a("Failed to get app instance id");
                        return;
                    }
                    com.google.android.gms.common.internal.r.j(u5Var);
                    String h = m0Var.h(u5Var);
                    if (h != null) {
                        ((m4) obj2).l().P(h);
                        ((m4) obj2).g().f36993q.b(h);
                    }
                    ((m4) obj2).E();
                    ((m4) obj2).h().I(h, (zzdo) obj);
                    return;
                } catch (RemoteException e10) {
                    ((m4) obj2).zzj().f37404i.b("Failed to get app instance id", e10);
                    return;
                } finally {
                    ((m4) obj2).h().I(null, (zzdo) obj);
                }
        }
    }

    public s2(m4 m4Var, u5 u5Var, zzdo zzdoVar) {
        this.f37267a = 2;
        this.f37268b = u5Var;
        this.f37270d = zzdoVar;
        this.f37269c = m4Var;
    }
}
