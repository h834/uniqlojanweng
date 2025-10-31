package yb;

import android.os.Bundle;
import java.util.Iterator;
import w.g;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@22.1.2 */
/* loaded from: classes.dex */
public final class t extends i0 {

    /* renamed from: c, reason: collision with root package name */
    public final w.b f37301c;

    /* renamed from: d, reason: collision with root package name */
    public final w.b f37302d;

    /* renamed from: e, reason: collision with root package name */
    public long f37303e;

    public t(d2 d2Var) {
        super(d2Var);
        this.f37302d = new w.b();
        this.f37301c = new w.b();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void p(long j10) {
        k4 t7 = m().t(false);
        w.b bVar = this.f37301c;
        Iterator it = ((g.c) bVar.keySet()).iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            s(str, j10 - ((Long) bVar.getOrDefault(str, null)).longValue(), t7);
        }
        if (!bVar.isEmpty()) {
            r(j10 - this.f37303e, t7);
        }
        t(j10);
    }

    public final void q(long j10, String str) {
        if (str != null && str.length() != 0) {
            zzl().r(new a(this, str, j10, 0));
        } else {
            zzj().f37404i.a("Ad unit id must be a non-empty string");
        }
    }

    public final void r(long j10, k4 k4Var) {
        if (k4Var == null) {
            zzj().f37411w.a("Not logging ad exposure. No active activity");
            return;
        }
        if (j10 < 1000) {
            w0 zzj = zzj();
            zzj.f37411w.b("Not logging ad exposure. Less than 1000 ms. exposure", Long.valueOf(j10));
        } else {
            Bundle bundle = new Bundle();
            bundle.putLong("_xt", j10);
            e6.L(k4Var, bundle, true);
            l().Q("am", "_xa", bundle);
        }
    }

    public final void s(String str, long j10, k4 k4Var) {
        if (k4Var == null) {
            zzj().f37411w.a("Not logging ad unit exposure. No active activity");
            return;
        }
        if (j10 < 1000) {
            w0 zzj = zzj();
            zzj.f37411w.b("Not logging ad unit exposure. Less than 1000 ms. exposure", Long.valueOf(j10));
        } else {
            Bundle bundle = new Bundle();
            bundle.putString("_ai", str);
            bundle.putLong("_xt", j10);
            e6.L(k4Var, bundle, true);
            l().Q("am", "_xu", bundle);
        }
    }

    public final void t(long j10) {
        w.b bVar = this.f37301c;
        Iterator it = ((g.c) bVar.keySet()).iterator();
        while (it.hasNext()) {
            bVar.put((String) it.next(), Long.valueOf(j10));
        }
        if (!bVar.isEmpty()) {
            this.f37303e = j10;
        }
    }

    public final void u(long j10, String str) {
        if (str != null && str.length() != 0) {
            zzl().r(new h0(this, str, j10));
        } else {
            zzj().f37404i.a("Ad unit id must be a non-empty string");
        }
    }
}
