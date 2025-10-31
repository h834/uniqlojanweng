package yb;

import android.content.SharedPreferences;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@22.1.2 */
/* loaded from: classes.dex */
public final class g1 {

    /* renamed from: a, reason: collision with root package name */
    public final String f36944a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f36945b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f36946c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f36947d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i1 f36948e;

    public g1(i1 i1Var, String str, boolean z10) {
        this.f36948e = i1Var;
        com.google.android.gms.common.internal.r.f(str);
        this.f36944a = str;
        this.f36945b = z10;
    }

    public final void a(boolean z10) {
        SharedPreferences.Editor edit = this.f36948e.t().edit();
        edit.putBoolean(this.f36944a, z10);
        edit.apply();
        this.f36947d = z10;
    }

    public final boolean b() {
        if (!this.f36946c) {
            this.f36946c = true;
            this.f36947d = this.f36948e.t().getBoolean(this.f36944a, this.f36945b);
        }
        return this.f36947d;
    }
}
