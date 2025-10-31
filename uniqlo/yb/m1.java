package yb;

import android.content.SharedPreferences;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@22.1.2 */
/* loaded from: classes.dex */
public final class m1 {

    /* renamed from: a, reason: collision with root package name */
    public final String f37135a;

    /* renamed from: b, reason: collision with root package name */
    public final String f37136b;

    /* renamed from: c, reason: collision with root package name */
    public final String f37137c;

    /* renamed from: d, reason: collision with root package name */
    public final long f37138d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i1 f37139e;

    public m1(i1 i1Var, long j10) {
        boolean z10;
        this.f37139e = i1Var;
        com.google.android.gms.common.internal.r.f("health_monitor");
        if (j10 > 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        com.google.android.gms.common.internal.r.b(z10);
        this.f37135a = "health_monitor:start";
        this.f37136b = "health_monitor:count";
        this.f37137c = "health_monitor:value";
        this.f37138d = j10;
    }

    public final void a() {
        i1 i1Var = this.f37139e;
        i1Var.i();
        ((mp.t) i1Var.zzb()).getClass();
        long currentTimeMillis = System.currentTimeMillis();
        SharedPreferences.Editor edit = i1Var.t().edit();
        edit.remove(this.f37136b);
        edit.remove(this.f37137c);
        edit.putLong(this.f37135a, currentTimeMillis);
        edit.apply();
    }
}
