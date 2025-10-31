package yb;

/* compiled from: com.google.android.gms:play-services-measurement@@22.1.2 */
/* loaded from: classes.dex */
public final class m2 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f37140a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ u5 f37141b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h2 f37142c;

    public /* synthetic */ m2(h2 h2Var, u5 u5Var, int i10) {
        this.f37140a = i10;
        this.f37141b = u5Var;
        this.f37142c = h2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i10 = this.f37140a;
        u5 u5Var = this.f37141b;
        h2 h2Var = this.f37142c;
        switch (i10) {
            case 0:
                h2Var.f36980a.X();
                s5 s5Var = h2Var.f36980a;
                s5Var.zzl().i();
                s5Var.Y();
                com.google.android.gms.common.internal.r.f(u5Var.f37339a);
                s5Var.g(u5Var);
                return;
            default:
                h2Var.f36980a.X();
                h2Var.f36980a.O(u5Var);
                return;
        }
    }
}
