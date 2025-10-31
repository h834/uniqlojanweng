package yb;

import android.content.SharedPreferences;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@22.1.2 */
/* loaded from: classes.dex */
public final class j1 {

    /* renamed from: a, reason: collision with root package name */
    public final String f37038a;

    /* renamed from: b, reason: collision with root package name */
    public final long f37039b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f37040c;

    /* renamed from: d, reason: collision with root package name */
    public long f37041d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i1 f37042e;

    public j1(i1 i1Var, String str, long j10) {
        this.f37042e = i1Var;
        com.google.android.gms.common.internal.r.f(str);
        this.f37038a = str;
        this.f37039b = j10;
    }

    public final long a() {
        if (!this.f37040c) {
            this.f37040c = true;
            this.f37041d = this.f37042e.t().getLong(this.f37038a, this.f37039b);
        }
        return this.f37041d;
    }

    public final void b(long j10) {
        SharedPreferences.Editor edit = this.f37042e.t().edit();
        edit.putLong(this.f37038a, j10);
        edit.apply();
        this.f37041d = j10;
    }
}
