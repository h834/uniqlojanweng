package sa;

import android.content.SharedPreferences;
import android.database.sqlite.SQLiteDatabase;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.SparseArray;
import com.google.android.gms.internal.gtm.zzbe;
import com.google.android.gms.internal.gtm.zzbi;
import com.google.android.gms.internal.gtm.zzbv;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import yb.b0;
import yb.d2;
import yb.e6;
import yb.f1;
import yb.g6;
import yb.h2;
import yb.i1;
import yb.i3;
import yb.i4;
import yb.j1;
import yb.k0;
import yb.m0;
import yb.m4;
import yb.m5;
import yb.n1;
import yb.n5;
import yb.r1;
import yb.s5;
import yb.u5;
import yb.x2;
import yb.z2;
import yb.z4;
import yb.z5;

/* compiled from: com.google.android.gms:play-services-analytics-impl@@17.0.1 */
/* loaded from: classes.dex */
public final class q implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f30673a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f30674b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f30675c;

    public /* synthetic */ q(int i10, Object obj, Object obj2) {
        this.f30673a = i10;
        this.f30675c = obj;
        this.f30674b = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean contains;
        boolean z10 = true;
        switch (this.f30673a) {
            case 0:
                n nVar = (n) this.f30674b;
                g gVar = nVar.f30666a;
                gVar.getClass();
                zzbe zzbeVar = (zzbe) nVar.a(zzbe.class);
                boolean isEmpty = TextUtils.isEmpty(zzbeVar.zze());
                zzbv zzbvVar = gVar.f30655d;
                if (isEmpty) {
                    zzbeVar.zzj(zzbvVar.zzi().zzb());
                }
                if (gVar.f30656e && TextUtils.isEmpty(zzbeVar.zzd())) {
                    zzbi zze = zzbvVar.zze();
                    zzbeVar.zzi(zze.zza());
                    zzbeVar.zzh(zze.zzb());
                }
                Iterator it = ((v) this.f30675c).f30681b.iterator();
                while (it.hasNext()) {
                    ((w) it.next()).zza();
                }
                com.google.android.gms.common.internal.r.i("deliver should be called from worker thread");
                com.google.android.gms.common.internal.r.a("Measurement must be submitted", nVar.f30668c);
                ArrayList<x> arrayList = nVar.h;
                if (!arrayList.isEmpty()) {
                    HashSet hashSet = new HashSet();
                    for (x xVar : arrayList) {
                        Uri zzb = xVar.zzb();
                        if (!hashSet.contains(zzb)) {
                            hashSet.add(zzb);
                            xVar.a(nVar);
                        }
                    }
                    return;
                }
                return;
            case 1:
                ((x2) this.f30674b).zzd();
                if (o1.d.b()) {
                    ((x2) this.f30674b).zzl().r(this);
                    return;
                }
                if (((yb.p) this.f30675c).f37190c == 0) {
                    z10 = false;
                }
                ((yb.p) this.f30675c).f37190c = 0L;
                if (z10) {
                    ((yb.p) this.f30675c).c();
                    return;
                }
                return;
            case 2:
                h2 h2Var = (h2) this.f30674b;
                u5 u5Var = (u5) this.f30675c;
                s5 s5Var = h2Var.f36980a;
                s5Var.X();
                s5Var.Q(u5Var);
                return;
            case 3:
                h2 h2Var2 = (h2) this.f30675c;
                h2Var2.f36980a.X();
                yb.d dVar = (yb.d) this.f30674b;
                if (dVar.f36871c.X() == null) {
                    s5 s5Var2 = h2Var2.f36980a;
                    s5Var2.getClass();
                    String str = dVar.f36869a;
                    com.google.android.gms.common.internal.r.j(str);
                    u5 H = s5Var2.H(str);
                    if (H != null) {
                        s5Var2.q(dVar, H);
                        return;
                    }
                    return;
                }
                s5 s5Var3 = h2Var2.f36980a;
                s5Var3.getClass();
                String str2 = dVar.f36869a;
                com.google.android.gms.common.internal.r.j(str2);
                u5 H2 = s5Var3.H(str2);
                if (H2 != null) {
                    s5Var3.E(dVar, H2);
                    return;
                }
                return;
            case 4:
                i3 i3Var = (i3) this.f30674b;
                List<m5> list = (List) this.f30675c;
                i3Var.i();
                if (Build.VERSION.SDK_INT >= 30) {
                    SparseArray<Long> u = i3Var.g().u();
                    for (m5 m5Var : list) {
                        contains = u.contains(m5Var.f37153c);
                        if (!contains || u.get(m5Var.f37153c).longValue() < m5Var.f37152b) {
                            i3Var.H().add(m5Var);
                        }
                    }
                    i3Var.M();
                    return;
                }
                return;
            case 5:
                i3 i3Var2 = (i3) this.f30675c;
                Bundle bundle = (Bundle) this.f30674b;
                i3Var2.i();
                i3Var2.p();
                com.google.android.gms.common.internal.r.j(bundle);
                String string = bundle.getString("name");
                String string2 = bundle.getString("origin");
                com.google.android.gms.common.internal.r.f(string);
                com.google.android.gms.common.internal.r.f(string2);
                com.google.android.gms.common.internal.r.j(bundle.get("value"));
                if (!((d2) i3Var2.f15764b).e()) {
                    i3Var2.zzj().f37411w.a("Conditional property not set since app measurement is disabled");
                    return;
                }
                z5 z5Var = new z5(string, string2, bundle.getLong("triggered_timestamp"), bundle.get("value"));
                try {
                    e6 h = i3Var2.h();
                    bundle.getString("app_id");
                    yb.z x10 = h.x(bundle.getString("triggered_event_name"), bundle.getBundle("triggered_event_params"), string2, 0L, true);
                    e6 h10 = i3Var2.h();
                    bundle.getString("app_id");
                    yb.z x11 = h10.x(bundle.getString("timed_out_event_name"), bundle.getBundle("timed_out_event_params"), string2, 0L, true);
                    e6 h11 = i3Var2.h();
                    bundle.getString("app_id");
                    i3Var2.n().u(new yb.d(bundle.getString("app_id"), string2, z5Var, bundle.getLong("creation_timestamp"), false, bundle.getString("trigger_event_name"), x11, bundle.getLong("trigger_timeout"), x10, bundle.getLong("time_to_live"), h11.x(bundle.getString("expired_event_name"), bundle.getBundle("expired_event_params"), string2, 0L, true)));
                    return;
                } catch (IllegalArgumentException unused) {
                    return;
                }
            case 6:
                synchronized (((AtomicReference) this.f30674b)) {
                    try {
                        ((AtomicReference) this.f30674b).set(Integer.valueOf(((i3) this.f30675c).e().o(((i3) this.f30675c).j().s(), b0.P)));
                    } finally {
                        ((AtomicReference) this.f30674b).notify();
                    }
                }
                return;
            case 7:
                i3 i3Var3 = (i3) this.f30675c;
                i1 g4 = i3Var3.g();
                yb.r rVar = (yb.r) this.f30674b;
                g4.i();
                if (z2.i(rVar.f37233a, g4.v().f37233a)) {
                    SharedPreferences.Editor edit = g4.t().edit();
                    edit.putString("dma_consent_settings", rVar.f37234b);
                    edit.apply();
                } else {
                    z10 = false;
                }
                if (z10) {
                    i3Var3.zzj().f37411w.b("Setting DMA consent(FE)", rVar);
                    if (i3Var3.n().B()) {
                        m4 n10 = i3Var3.n();
                        n10.i();
                        n10.p();
                        n10.s(new eb.d(n10, 3));
                        return;
                    }
                    i3Var3.n().w(false);
                    return;
                }
                i3Var3.zzj().u.b("Lower precedence consent source ignored, proposed source", Integer.valueOf(rVar.f37233a));
                return;
            case 8:
                Object obj = this.f30674b;
                Object obj2 = this.f30675c;
                m4 m4Var = (m4) obj2;
                m0 m0Var = m4Var.f37145e;
                if (m0Var == null) {
                    m4Var.zzj().f37407r.a("Failed to send app backgrounded");
                    return;
                }
                try {
                    com.google.android.gms.common.internal.r.j((u5) obj);
                    m0Var.n((u5) obj);
                    ((m4) obj2).E();
                    return;
                } catch (RemoteException e10) {
                    m4Var.zzj().f37404i.b("Failed to send app backgrounded to the service", e10);
                    return;
                }
            default:
                s5 s5Var4 = (s5) this.f30675c;
                s5Var4.zzl().i();
                s5Var4.f37287s = new n1(s5Var4);
                yb.j jVar = new yb.j(s5Var4);
                jVar.n();
                s5Var4.f37279c = jVar;
                yb.e M = s5Var4.M();
                r1 r1Var = s5Var4.f37277a;
                com.google.android.gms.common.internal.r.j(r1Var);
                M.f36907e = r1Var;
                z4 z4Var = new z4(s5Var4);
                z4Var.n();
                s5Var4.f37285q = z4Var;
                g6 g6Var = new g6(s5Var4);
                g6Var.n();
                s5Var4.f37282f = g6Var;
                i4 i4Var = new i4(s5Var4);
                i4Var.n();
                s5Var4.f37284p = i4Var;
                n5 n5Var = new n5(s5Var4);
                n5Var.n();
                s5Var4.f37281e = n5Var;
                s5Var4.f37280d = new f1(s5Var4);
                if (s5Var4.f37293z != s5Var4.A) {
                    s5Var4.zzj().f37404i.c("Not all upload components initialized", Integer.valueOf(s5Var4.f37293z), Integer.valueOf(s5Var4.A));
                }
                s5Var4.u = true;
                s5Var4.zzl().i();
                yb.j jVar2 = s5Var4.f37279c;
                s5.t(jVar2);
                jVar2.x0();
                yb.j jVar3 = s5Var4.f37279c;
                s5.t(jVar3);
                jVar3.i();
                jVar3.m();
                if (jVar3.W()) {
                    k0<Long> k0Var = b0.f36797h0;
                    if (k0Var.a(null).longValue() != 0) {
                        SQLiteDatabase q10 = jVar3.q();
                        ((mp.t) jVar3.zzb()).getClass();
                        int delete = q10.delete("trigger_uris", "abs(timestamp_millis - ?) > cast(? as integer)", new String[]{String.valueOf(System.currentTimeMillis()), String.valueOf(k0Var.a(null))});
                        if (delete > 0) {
                            jVar3.zzj().f37411w.b("Deleted stale trigger uris. rowsDeleted", Integer.valueOf(delete));
                        }
                    }
                }
                if (s5Var4.f37285q.f37474q.a() == 0) {
                    j1 j1Var = s5Var4.f37285q.f37474q;
                    ((mp.t) s5Var4.zzb()).getClass();
                    j1Var.b(System.currentTimeMillis());
                }
                s5Var4.A();
                return;
        }
    }

    public /* synthetic */ q(Object obj, Object obj2, int i10) {
        this.f30673a = i10;
        this.f30674b = obj;
        this.f30675c = obj2;
    }
}
