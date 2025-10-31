package yb;

import android.os.Bundle;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@22.1.2 */
/* loaded from: classes.dex */
public final class v3 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f37378a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f37379b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f37380c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bundle f37381d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f37382e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f37383f;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ boolean f37384i;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ String f37385p = null;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ i3 f37386q;

    public v3(i3 i3Var, String str, String str2, long j10, Bundle bundle, boolean z10, boolean z11, boolean z12) {
        this.f37378a = str;
        this.f37379b = str2;
        this.f37380c = j10;
        this.f37381d = bundle;
        this.f37382e = z10;
        this.f37383f = z11;
        this.f37384i = z12;
        this.f37386q = i3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f37386q.v(this.f37378a, this.f37379b, this.f37380c, this.f37381d, this.f37382e, this.f37383f, this.f37384i, this.f37385p);
    }
}
