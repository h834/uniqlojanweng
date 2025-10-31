package yb;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@22.1.2 */
/* loaded from: classes.dex */
public final class e5 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f36920a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c5 f36921b;

    public e5(c5 c5Var, long j10) {
        this.f36920a = j10;
        this.f36921b = c5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long j10 = this.f36920a;
        c5 c5Var = this.f36921b;
        c5Var.i();
        c5Var.s();
        w0 zzj = c5Var.zzj();
        zzj.f37411w.b("Activity paused, time", Long.valueOf(j10));
        n6.s sVar = c5Var.f36868p;
        c5 c5Var2 = (c5) sVar.f24249b;
        ((mp.t) c5Var2.zzb()).getClass();
        f5 f5Var = new f5(sVar, System.currentTimeMillis(), j10);
        sVar.f24248a = f5Var;
        c5Var2.f36864d.postDelayed(f5Var, 2000L);
        if (c5Var.e().y()) {
            c5Var.f36867i.f36967c.a();
        }
    }
}
