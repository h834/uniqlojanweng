package sj;

/* compiled from: AccountSettingViewModel.kt */
/* loaded from: classes2.dex */
public final class e<T> implements yq.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f f30846a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f30847b;

    public e(f fVar, boolean z10) {
        this.f30846a = fVar;
        this.f30847b = z10;
    }

    @Override // yq.e
    public final void accept(Object obj) {
        boolean booleanValue = ((Boolean) obj).booleanValue();
        f fVar = this.f30846a;
        fVar.f30853v.s(booleanValue);
        if (this.f30847b) {
            f.x(fVar, true, false, 2);
        }
    }
}
