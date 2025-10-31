package yb;

import android.content.SharedPreferences;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@22.1.2 */
/* loaded from: classes.dex */
public final class l1 {

    /* renamed from: a, reason: collision with root package name */
    public final String f37112a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f37113b;

    /* renamed from: c, reason: collision with root package name */
    public String f37114c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i1 f37115d;

    public l1(i1 i1Var, String str) {
        this.f37115d = i1Var;
        com.google.android.gms.common.internal.r.f(str);
        this.f37112a = str;
    }

    public final String a() {
        if (!this.f37113b) {
            this.f37113b = true;
            this.f37114c = this.f37115d.t().getString(this.f37112a, null);
        }
        return this.f37114c;
    }

    public final void b(String str) {
        SharedPreferences.Editor edit = this.f37115d.t().edit();
        edit.putString(this.f37112a, str);
        edit.apply();
        this.f37114c = str;
    }
}
