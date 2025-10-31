package fo;

/* compiled from: ProductHelper.kt */
/* loaded from: classes2.dex */
public final class n1 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k1 f14167a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ wl.i1 f14168b;

    public n1(k1 k1Var, wl.i1 i1Var) {
        this.f14167a = k1Var;
        this.f14168b = i1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        k1 k1Var = this.f14167a;
        gp.l lVar = k1Var.f14121e;
        wl.i1 i1Var = this.f14168b;
        lVar.C(new f0(i1Var));
        k1Var.f14121e.B(new e0(i1Var));
    }
}
