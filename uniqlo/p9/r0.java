package p9;

/* compiled from: CardSettingViewModel.kt */
/* loaded from: classes.dex */
public final class r0<T> implements yq.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ t0 f27321a;

    public r0(t0 t0Var) {
        this.f27321a = t0Var;
    }

    @Override // yq.e
    public final void accept(Object obj) {
        boolean z10;
        int intValue = ((Number) obj).intValue();
        h1.n nVar = this.f27321a.f27347x;
        if (intValue > 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        nVar.s(z10);
    }
}
