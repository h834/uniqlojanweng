package ol;

/* compiled from: OnboardingViewModel.kt */
/* loaded from: classes2.dex */
public final class q<T> implements yq.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ s f26671a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f26672b;

    public q(s sVar, boolean z10) {
        this.f26671a = sVar;
        this.f26672b = z10;
    }

    @Override // yq.e
    public final void accept(Object obj) {
        boolean z10;
        boolean booleanValue = ((Boolean) obj).booleanValue();
        h1.n nVar = this.f26671a.f26680w;
        if (!booleanValue && !this.f26672b) {
            z10 = true;
        } else {
            z10 = false;
        }
        nVar.s(z10);
    }
}
