package yb;

import android.app.Activity;
import android.os.Bundle;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@22.1.2 */
/* loaded from: classes.dex */
public final class j4 extends h1 {

    /* renamed from: d, reason: collision with root package name */
    public volatile k4 f37049d;

    /* renamed from: e, reason: collision with root package name */
    public volatile k4 f37050e;

    /* renamed from: f, reason: collision with root package name */
    public k4 f37051f;

    /* renamed from: i, reason: collision with root package name */
    public final ConcurrentHashMap f37052i;

    /* renamed from: p, reason: collision with root package name */
    public Activity f37053p;

    /* renamed from: q, reason: collision with root package name */
    public volatile boolean f37054q;

    /* renamed from: r, reason: collision with root package name */
    public volatile k4 f37055r;

    /* renamed from: s, reason: collision with root package name */
    public k4 f37056s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f37057t;
    public final Object u;

    public j4(d2 d2Var) {
        super(d2Var);
        this.u = new Object();
        this.f37052i = new ConcurrentHashMap();
    }

    @Override // yb.h1
    public final boolean r() {
        return false;
    }

    public final String s(Class cls) {
        String str;
        String canonicalName = cls.getCanonicalName();
        if (canonicalName == null) {
            return "Activity";
        }
        String[] split = canonicalName.split("\\.");
        if (split.length > 0) {
            str = split[split.length - 1];
        } else {
            str = "";
        }
        if (str.length() > e().l(null, false)) {
            return str.substring(0, e().l(null, false));
        }
        return str;
    }

    public final k4 t(boolean z10) {
        p();
        i();
        if (!z10) {
            return this.f37051f;
        }
        k4 k4Var = this.f37051f;
        if (k4Var != null) {
            return k4Var;
        }
        return this.f37056s;
    }

    public final void u(Activity activity, Bundle bundle) {
        Bundle bundle2;
        if (!e().y() || bundle == null || (bundle2 = bundle.getBundle("com.google.app_measurement.screen_service")) == null) {
            return;
        }
        this.f37052i.put(Integer.valueOf(activity.hashCode()), new k4(bundle2.getString("name"), bundle2.getString("referrer_name"), bundle2.getLong("id")));
    }

    public final void v(Activity activity, k4 k4Var, boolean z10) {
        k4 k4Var2;
        k4 k4Var3;
        String str;
        if (this.f37049d == null) {
            k4Var2 = this.f37050e;
        } else {
            k4Var2 = this.f37049d;
        }
        k4 k4Var4 = k4Var2;
        if (k4Var.f37076b == null) {
            if (activity != null) {
                str = s(activity.getClass());
            } else {
                str = null;
            }
            k4Var3 = new k4(k4Var.f37075a, str, k4Var.f37077c, k4Var.f37079e, k4Var.f37080f);
        } else {
            k4Var3 = k4Var;
        }
        this.f37050e = this.f37049d;
        this.f37049d = k4Var3;
        ((mp.t) zzb()).getClass();
        zzl().r(new l4(this, k4Var3, k4Var4, SystemClock.elapsedRealtime(), z10));
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x00a4, code lost:
    
        if (r7 != 0) goto L49;
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00be  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void w(k4 k4Var, k4 k4Var2, long j10, boolean z10, Bundle bundle) {
        boolean z11;
        Bundle bundle2;
        String str;
        long j11;
        i();
        boolean z12 = false;
        if (k4Var2 != null) {
            if (k4Var2.f37077c == k4Var.f37077c && Objects.equals(k4Var2.f37076b, k4Var.f37076b) && Objects.equals(k4Var2.f37075a, k4Var.f37075a)) {
                z11 = false;
                if (z10 && this.f37051f != null) {
                    z12 = true;
                }
                if (z11) {
                    if (bundle != null) {
                        bundle2 = new Bundle(bundle);
                    } else {
                        bundle2 = new Bundle();
                    }
                    e6.L(k4Var, bundle2, true);
                    if (k4Var2 != null) {
                        String str2 = k4Var2.f37075a;
                        if (str2 != null) {
                            bundle2.putString("_pn", str2);
                        }
                        String str3 = k4Var2.f37076b;
                        if (str3 != null) {
                            bundle2.putString("_pc", str3);
                        }
                        bundle2.putLong("_pi", k4Var2.f37077c);
                    }
                    if (z12) {
                        g5 g5Var = o().f36867i;
                        long j12 = j10 - g5Var.f36966b;
                        g5Var.f36966b = j10;
                        if (j12 > 0) {
                            h().z(bundle2, j12);
                        }
                    }
                    if (!e().y()) {
                        bundle2.putLong("_mst", 1L);
                    }
                    if (k4Var.f37079e) {
                        str = "app";
                    } else {
                        str = "auto";
                    }
                    String str4 = str;
                    ((mp.t) zzb()).getClass();
                    long currentTimeMillis = System.currentTimeMillis();
                    if (k4Var.f37079e) {
                        j11 = k4Var.f37080f;
                    }
                    j11 = currentTimeMillis;
                    l().x(str4, "_vs", bundle2, j11);
                }
                if (z12) {
                    x(this.f37051f, true, j10);
                }
                this.f37051f = k4Var;
                if (k4Var.f37079e) {
                    this.f37056s = k4Var;
                }
                m4 n10 = n();
                n10.i();
                n10.p();
                n10.s(new com.google.android.gms.common.api.internal.p0(3, n10, k4Var));
            }
        }
        z11 = true;
        if (z10) {
            z12 = true;
        }
        if (z11) {
        }
        if (z12) {
        }
        this.f37051f = k4Var;
        if (k4Var.f37079e) {
        }
        m4 n102 = n();
        n102.i();
        n102.p();
        n102.s(new com.google.android.gms.common.api.internal.p0(3, n102, k4Var));
    }

    public final void x(k4 k4Var, boolean z10, long j10) {
        boolean z11;
        t h = ((d2) this.f15764b).h();
        ((mp.t) zzb()).getClass();
        h.p(SystemClock.elapsedRealtime());
        if (k4Var != null && k4Var.f37078d) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (o().f36867i.a(j10, z11, z10) && k4Var != null) {
            k4Var.f37078d = false;
        }
    }

    public final k4 y(@NonNull Activity activity) {
        com.google.android.gms.common.internal.r.j(activity);
        k4 k4Var = (k4) this.f37052i.get(Integer.valueOf(activity.hashCode()));
        if (k4Var == null) {
            k4 k4Var2 = new k4(null, s(activity.getClass()), h().v0());
            this.f37052i.put(Integer.valueOf(activity.hashCode()), k4Var2);
            k4Var = k4Var2;
        }
        if (this.f37055r != null) {
            return this.f37055r;
        }
        return k4Var;
    }
}
