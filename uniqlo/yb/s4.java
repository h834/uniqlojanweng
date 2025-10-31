package yb;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@22.1.2 */
/* loaded from: classes.dex */
public final class s4 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ u5 f37273a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f37274b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ z f37275c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m4 f37276d;

    public s4(m4 m4Var, u5 u5Var, boolean z10, z zVar, String str) {
        this.f37273a = u5Var;
        this.f37274b = z10;
        this.f37275c = zVar;
        this.f37276d = m4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        z zVar;
        m4 m4Var = this.f37276d;
        m0 m0Var = m4Var.f37145e;
        if (m0Var == null) {
            m4Var.zzj().f37404i.a("Discarding data. Failed to send event to service");
            return;
        }
        u5 u5Var = this.f37273a;
        com.google.android.gms.common.internal.r.j(u5Var);
        if (this.f37274b) {
            zVar = null;
        } else {
            zVar = this.f37275c;
        }
        m4Var.v(m0Var, zVar, u5Var);
        m4Var.E();
    }
}
