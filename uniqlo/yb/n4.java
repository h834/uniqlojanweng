package yb;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@22.1.2 */
/* loaded from: classes.dex */
public final class n4 extends p {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m4 f37164e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n4(m4 m4Var, x2 x2Var) {
        super(x2Var);
        this.f37164e = m4Var;
    }

    @Override // yb.p
    public final void c() {
        m4 m4Var = this.f37164e;
        m4Var.i();
        if (m4Var.z()) {
            m4Var.zzj().f37411w.a("Inactivity, disconnecting from the service");
            m4Var.y();
        }
    }
}
