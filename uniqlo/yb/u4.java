package yb;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@22.1.2 */
/* loaded from: classes.dex */
public final class u4 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ u5 f37335a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f37336b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d f37337c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m4 f37338d;

    public u4(m4 m4Var, u5 u5Var, boolean z10, d dVar, d dVar2) {
        this.f37335a = u5Var;
        this.f37336b = z10;
        this.f37337c = dVar;
        this.f37338d = m4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        d dVar;
        m4 m4Var = this.f37338d;
        m0 m0Var = m4Var.f37145e;
        if (m0Var == null) {
            m4Var.zzj().f37404i.a("Discarding data. Failed to send conditional user property to service");
            return;
        }
        u5 u5Var = this.f37335a;
        com.google.android.gms.common.internal.r.j(u5Var);
        if (this.f37336b) {
            dVar = null;
        } else {
            dVar = this.f37337c;
        }
        m4Var.v(m0Var, dVar, u5Var);
        m4Var.E();
    }
}
