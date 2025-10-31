package zl;

/* compiled from: ProductListUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class e1<T> implements yq.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j0 f38574a;

    public e1(j0 j0Var) {
        this.f38574a = j0Var;
    }

    @Override // yq.e
    public final void accept(Object obj) {
        boolean booleanValue = ((Boolean) obj).booleanValue();
        j0 j0Var = this.f38574a;
        if (booleanValue) {
            j0Var.D5();
        } else {
            j0Var.E5();
        }
    }
}
