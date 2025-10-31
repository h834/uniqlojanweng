package yb;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@22.1.2 */
/* loaded from: classes.dex */
public final class s3 extends p {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f37271e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ h1 f37272f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ s3(h1 h1Var, x2 x2Var, int i10) {
        super(x2Var);
        this.f37271e = i10;
        this.f37272f = h1Var;
    }

    @Override // yb.p
    public final void c() {
        int i10 = this.f37271e;
        h1 h1Var = this.f37272f;
        switch (i10) {
            case 0:
                ((i3) h1Var).L();
                return;
            default:
                ((m4) h1Var).zzj().f37407r.a("Tasks have been queued for a long time");
                return;
        }
    }
}
