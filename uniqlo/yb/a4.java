package yb;

import com.google.android.gms.internal.measurement.zznm;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@22.1.2 */
/* loaded from: classes.dex */
public final class a4 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ z2 f36767a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f36768b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f36769c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f36770d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z2 f36771e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ i3 f36772f;

    public a4(i3 i3Var, z2 z2Var, long j10, long j11, boolean z10, z2 z2Var2) {
        this.f36767a = z2Var;
        this.f36768b = j10;
        this.f36769c = j11;
        this.f36770d = z10;
        this.f36771e = z2Var2;
        this.f36772f = i3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        i3 i3Var = this.f36772f;
        z2 z2Var = this.f36767a;
        i3Var.D(z2Var);
        if (!zznm.zza() || !i3Var.e().v(null, b0.W0)) {
            i3Var.s(this.f36768b, false);
        }
        i3.F(this.f36772f, this.f36767a, this.f36769c, true, this.f36770d);
        i3.G(i3Var, z2Var, this.f36771e);
    }
}
