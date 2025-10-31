package yb;

import android.os.Handler;
import com.google.android.gms.internal.measurement.zzdh;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@22.1.2 */
/* loaded from: classes.dex */
public abstract class p {

    /* renamed from: d, reason: collision with root package name */
    public static volatile zzdh f37187d;

    /* renamed from: a, reason: collision with root package name */
    public final x2 f37188a;

    /* renamed from: b, reason: collision with root package name */
    public final sa.q f37189b;

    /* renamed from: c, reason: collision with root package name */
    public volatile long f37190c;

    public p(x2 x2Var) {
        com.google.android.gms.common.internal.r.j(x2Var);
        this.f37188a = x2Var;
        this.f37189b = new sa.q(1, this, x2Var);
    }

    public final void a() {
        this.f37190c = 0L;
        d().removeCallbacks(this.f37189b);
    }

    public final void b(long j10) {
        a();
        if (j10 >= 0) {
            ((mp.t) this.f37188a.zzb()).getClass();
            this.f37190c = System.currentTimeMillis();
            if (!d().postDelayed(this.f37189b, j10)) {
                this.f37188a.zzj().f37404i.b("Failed to schedule delayed post. time", Long.valueOf(j10));
            }
        }
    }

    public abstract void c();

    public final Handler d() {
        zzdh zzdhVar;
        if (f37187d != null) {
            return f37187d;
        }
        synchronized (p.class) {
            if (f37187d == null) {
                f37187d = new zzdh(this.f37188a.zza().getMainLooper());
            }
            zzdhVar = f37187d;
        }
        return zzdhVar;
    }
}
