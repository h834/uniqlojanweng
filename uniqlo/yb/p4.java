package yb;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@22.1.2 */
/* loaded from: classes.dex */
public final class p4 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ u5 f37200a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f37201b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ z5 f37202c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m4 f37203d;

    public p4(m4 m4Var, u5 u5Var, boolean z10, z5 z5Var) {
        this.f37200a = u5Var;
        this.f37201b = z10;
        this.f37202c = z5Var;
        this.f37203d = m4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        z5 z5Var;
        m4 m4Var = this.f37203d;
        m0 m0Var = m4Var.f37145e;
        if (m0Var == null) {
            m4Var.zzj().f37404i.a("Discarding data. Failed to set user property");
            return;
        }
        u5 u5Var = this.f37200a;
        com.google.android.gms.common.internal.r.j(u5Var);
        if (this.f37201b) {
            z5Var = null;
        } else {
            z5Var = this.f37202c;
        }
        m4Var.v(m0Var, z5Var, u5Var);
        m4Var.E();
    }
}
