package p9;

/* compiled from: CardSettingViewModel.kt */
/* loaded from: classes.dex */
public final class s0<T> implements yq.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ t0 f27323a;

    public s0(t0 t0Var) {
        this.f27323a = t0Var;
    }

    @Override // yq.e
    public final void accept(Object obj) {
        ((Number) obj).intValue();
        t0 t0Var = this.f27323a;
        boolean u = t0Var.f27340p.u();
        h1.n nVar = t0Var.f27345v;
        if (nVar.f15069b != u) {
            t0Var.f27346w.s(true);
            nVar.s(u);
        }
    }
}
