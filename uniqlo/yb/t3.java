package yb;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@22.1.2 */
/* loaded from: classes.dex */
public final class t3 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f37308a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ i3 f37309b;

    public t3(i3 i3Var, long j10) {
        this.f37308a = j10;
        this.f37309b = i3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        i3 i3Var = this.f37309b;
        j1 j1Var = i3Var.g().u;
        long j10 = this.f37308a;
        j1Var.b(j10);
        w0 zzj = i3Var.zzj();
        zzj.f37410v.b("Session timeout duration set", Long.valueOf(j10));
    }
}
