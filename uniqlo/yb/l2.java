package yb;

/* compiled from: com.google.android.gms:play-services-measurement@@22.1.2 */
/* loaded from: classes.dex */
public final class l2 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f37116a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ u5 f37117b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h2 f37118c;

    public /* synthetic */ l2(h2 h2Var, u5 u5Var, int i10) {
        this.f37116a = i10;
        this.f37117b = u5Var;
        this.f37118c = h2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i10 = this.f37116a;
        u5 u5Var = this.f37117b;
        h2 h2Var = this.f37118c;
        switch (i10) {
            case 0:
                h2Var.f36980a.X();
                h2Var.f36980a.L(u5Var);
                return;
            default:
                h2Var.f36980a.X();
                s5 s5Var = h2Var.f36980a;
                s5Var.zzl().i();
                s5Var.Y();
                com.google.android.gms.common.internal.r.f(u5Var.f37339a);
                s5Var.R(u5Var);
                s5Var.Q(u5Var);
                return;
        }
    }
}
