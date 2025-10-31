package zl;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProductListUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class f1<T, R> implements yq.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j0 f38594a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f38595b;

    public f1(j0 j0Var, boolean z10) {
        this.f38594a = j0Var;
        this.f38595b = z10;
    }

    @Override // yq.j
    public final Object apply(Object obj) {
        ((Boolean) obj).booleanValue();
        j0 j0Var = this.f38594a;
        ir.k D = j0Var.f38685j.D();
        t0 t0Var = new t0(j0Var, this.f38595b);
        D.getClass();
        ir.s sVar = new ir.s(new ir.d(D, t0Var), u0.f38947a);
        Intrinsics.checkNotNullExpressionValue(sVar, "onErrorResumeNext(...)");
        return sVar;
    }
}
